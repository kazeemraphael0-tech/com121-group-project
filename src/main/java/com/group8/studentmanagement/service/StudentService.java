package com.group8.studentmanagement.service;

import com.group8.studentmanagement.dto.StudentForm;
import com.group8.studentmanagement.exception.BusinessRuleException;
import com.group8.studentmanagement.exception.DuplicateFieldException;
import com.group8.studentmanagement.exception.NotFoundException;
import com.group8.studentmanagement.model.Student;
import com.group8.studentmanagement.repository.CourseRegistrationRepository;
import com.group8.studentmanagement.repository.DepartmentRepository;
import com.group8.studentmanagement.repository.QueryRepository;
import com.group8.studentmanagement.repository.StudentRepository;
import com.group8.studentmanagement.util.DbText;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

@Service
public class StudentService {

    private static final String FROM =
            " FROM students s LEFT JOIN departments d ON d.department_id = s.department_id";

    private final StudentRepository studentRepository;
    private final DepartmentRepository departmentRepository;
    private final CourseRegistrationRepository registrationRepository;
    private final QueryRepository query;

    public StudentService(StudentRepository studentRepository,
                          DepartmentRepository departmentRepository,
                          CourseRegistrationRepository registrationRepository,
                          QueryRepository query) {
        this.studentRepository = studentRepository;
        this.departmentRepository = departmentRepository;
        this.registrationRepository = registrationRepository;
        this.query = query;
    }

    // ---- Existing methods (unchanged signatures) ----

    // Add a new student
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    // Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Search for a student by ID
    public Optional<Student> getStudentById(Integer id) {
        return studentRepository.findById(id);
    }

    // Remove a student
    public void deleteStudent(Integer id) {
        studentRepository.deleteById(id);
    }

    // Get total number of registered students
    public long getTotalStudents() {
        return studentRepository.count();
    }

    // ---- Phase 1 additions ----

    @Transactional(readOnly = true)
    public Page<Map<String, Object>> search(String q, Integer departmentId, Integer level, int page, int size) {
        StringBuilder where = new StringBuilder(" WHERE 1=1");
        List<Object> args = new ArrayList<>();
        if (q != null && !q.isBlank()) {
            where.append(" AND (s.matric_no LIKE ? OR s.first_name LIKE ? OR s.last_name LIKE ?"
                    + " OR CONCAT(s.first_name, ' ', s.last_name) LIKE ?"
                    + " OR CONCAT(s.last_name, ' ', s.first_name) LIKE ? OR s.email LIKE ?)");
            String like = DbText.like(q);
            for (int i = 0; i < 6; i++) {
                args.add(like);
            }
        }
        if (departmentId != null) {
            where.append(" AND s.department_id = ?");
            args.add(departmentId);
        }
        if (level != null) {
            where.append(" AND s.level = ?");
            args.add(level);
        }
        String select = "SELECT s.student_id AS id, s.matric_no AS matricNo, "
                + "CONCAT(s.first_name, ' ', s.last_name) AS fullName, s.email AS email, s.phone AS phone, "
                + "CONCAT('ND', s.level) AS levelLabel, s.gender AS gender, "
                + "d.department_name AS departmentName, d.faculty AS faculty"
                + FROM + where + " ORDER BY s.last_name, s.first_name";
        return query.page(select, "SELECT COUNT(*)" + FROM + where, PageRequest.of(page, size), args.toArray());
    }

    @Transactional(readOnly = true)
    public Student get(Integer id) {
        return studentRepository.findById(id).orElseThrow(() -> new NotFoundException("Student not found."));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> departmentOf(Student s) {
        if (s.getDepartmentId() == null) {
            return null;
        }
        return query.one("SELECT department_name AS name, faculty AS faculty FROM departments WHERE department_id = ?",
                s.getDepartmentId());
    }

    public StudentForm toForm(Student s) {
        StudentForm f = new StudentForm();
        f.setMatricNo(s.getMatricNo());
        f.setFirstName(s.getFirstName());
        f.setLastName(s.getLastName());
        f.setEmail(s.getEmail());
        f.setPhone(s.getPhone());
        f.setDepartmentId(s.getDepartmentId());
        f.setLevel(s.getLevel());
        f.setGender(s.getGender());
        f.setDateOfBirth(s.getDateOfBirth());
        return f;
    }

    @Transactional
    public Student create(StudentForm form) {
        String matric = normaliseMatric(form.getMatricNo());
        String email = normaliseEmail(form.getEmail());
        if (studentRepository.existsByMatricNoIgnoreCase(matric)) {
            throw new DuplicateFieldException("matricNo", "A student with this matriculation number already exists.");
        }
        if (studentRepository.existsByEmailIgnoreCase(email)) {
            throw new DuplicateFieldException("email", "A student with this email address already exists.");
        }
        requireDepartment(form.getDepartmentId());
        Student s = new Student();
        apply(s, form, matric, email);
        Student saved = studentRepository.save(s);
        return saved;
    }

    @Transactional
    public Student update(Integer id, StudentForm form) {
        Student s = get(id);
        String matric = normaliseMatric(form.getMatricNo());
        String email = normaliseEmail(form.getEmail());
        if (studentRepository.existsByMatricNoIgnoreCaseAndStudentIdNot(matric, id)) {
            throw new DuplicateFieldException("matricNo", "A student with this matriculation number already exists.");
        }
        if (studentRepository.existsByEmailIgnoreCaseAndStudentIdNot(email, id)) {
            throw new DuplicateFieldException("email", "A student with this email address already exists.");
        }
        requireDepartment(form.getDepartmentId());
        apply(s, form, matric, email);
        Student saved = studentRepository.save(s);
        return saved;
    }

    @Transactional
    public void deleteSafely(Integer id) {
        Student s = get(id);
        long regs = registrationRepository.countByStudentId(id);
        if (regs > 0) {
            throw new BusinessRuleException(s.getFirstName() + " " + s.getLastName() + " cannot be deleted because "
                    + regs + " course registration(s) exist. Remove the registrations first.");
        }
        studentRepository.delete(s);
    }

    private void apply(Student s, StudentForm f, String matric, String email) {
        s.setMatricNo(matric);
        s.setFirstName(DbText.clean(f.getFirstName()));
        s.setLastName(DbText.clean(f.getLastName()));
        s.setEmail(email);
        s.setPhone(DbText.blankToNull(f.getPhone()));
        s.setDepartmentId(f.getDepartmentId());
        s.setLevel(f.getLevel());
        s.setGender(f.getGender());
        s.setDateOfBirth(f.getDateOfBirth());
    }

    private void requireDepartment(Integer id) {
        if (id == null || !departmentRepository.existsById(id)) {
            throw new DuplicateFieldException("departmentId", "Select a valid department.");
        }
    }

    private static String normaliseMatric(String raw) {
        return raw.trim().toUpperCase(Locale.ROOT);
    }

    private static String normaliseEmail(String raw) {
        return raw.trim().toLowerCase(Locale.ROOT);
    }
}
