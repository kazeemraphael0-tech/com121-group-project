package com.group8.studentmanagement.controller;

import com.group8.studentmanagement.model.Student;
import com.group8.studentmanagement.service.StudentService;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;

@Controller
@RequestMapping("/students")
public class StudentController {
    private final StudentService students; private final JdbcTemplate db;
    public StudentController(StudentService students, JdbcTemplate db){this.students=students;this.db=db;}
    @GetMapping public String list(@RequestParam(required=false) String q,@RequestParam(required=false) Integer departmentId,@RequestParam(required=false) Integer level,Model m){
        String term=q==null?"":q.trim();
        List<Student> rows=db.query("SELECT * FROM students WHERE (?='' OR matric_no LIKE ? OR first_name LIKE ? OR last_name LIKE ? OR email LIKE ?) AND (? IS NULL OR department_id=?) AND (? IS NULL OR level=?) ORDER BY created_at DESC, student_id DESC",
            (rs,n)->{Student s=new Student();s.setStudentId(rs.getInt("student_id"));s.setMatricNo(rs.getString("matric_no"));s.setFirstName(rs.getString("first_name"));s.setLastName(rs.getString("last_name"));s.setEmail(rs.getString("email"));s.setPhone(rs.getString("phone"));s.setDepartmentId((Integer)rs.getObject("department_id"));s.setLevel(rs.getInt("level"));s.setGender(rs.getString("gender"));java.sql.Date d=rs.getDate("date_of_birth");if(d!=null)s.setDateOfBirth(d.toLocalDate());return s;},term,"%"+term+"%","%"+term+"%","%"+term+"%","%"+term+"%",departmentId,departmentId,level,level);
        m.addAttribute("students",rows);m.addAttribute("departments",db.queryForList("SELECT department_id,department_name FROM departments ORDER BY department_name"));m.addAttribute("q",term);m.addAttribute("departmentId",departmentId);m.addAttribute("level",level);return "students/list";}
    @GetMapping("/new") public String create(Model m){m.addAttribute("student",new Student());m.addAttribute("departments",db.queryForList("SELECT department_id,department_name FROM departments ORDER BY department_name"));m.addAttribute("pageTitle","Add student");return "students/form";}
    @GetMapping("/{id}/edit") public String edit(@PathVariable Integer id,Model m){Student s=students.getStudentById(id).orElseThrow(()->new com.group8.studentmanagement.exception.NotFoundException("Student not found."));m.addAttribute("student",s);m.addAttribute("departments",db.queryForList("SELECT department_id,department_name FROM departments ORDER BY department_name"));m.addAttribute("pageTitle","Edit student");return "students/form";}
    @PostMapping public String save(@ModelAttribute Student s,RedirectAttributes flash){try{if(s.getMatricNo()==null||s.getMatricNo().isBlank()||s.getFirstName()==null||s.getFirstName().isBlank()||s.getLastName()==null||s.getLastName().isBlank()||s.getEmail()==null||s.getEmail().isBlank())throw new IllegalArgumentException("Matric number, name and email are required.");if(s.getLevel()==null||(s.getLevel()!=1&&s.getLevel()!=2))throw new IllegalArgumentException("Select ND1 or ND2.");if(s.getGender()==null||!(s.getGender().equalsIgnoreCase("Male")||s.getGender().equalsIgnoreCase("Female")))throw new IllegalArgumentException("Select Male or Female.");if(s.getDepartmentId()!=null){Integer dept=db.queryForObject("SELECT COUNT(*) FROM departments WHERE department_id=?",Integer.class,s.getDepartmentId());if(dept==null||dept==0)throw new IllegalArgumentException("Select a valid department.");}String matric=s.getMatricNo().trim().toUpperCase();String email=s.getEmail().trim().toLowerCase();Integer id=s.getStudentId();Integer duplicate=db.queryForObject("SELECT COUNT(*) FROM students WHERE (UPPER(matric_no)=? OR LOWER(email)=?) AND student_id<>COALESCE(?,0)",Integer.class,matric,email,id);if(duplicate!=null&&duplicate>0)throw new IllegalArgumentException("That matric number or email is already registered.");s.setMatricNo(matric);s.setEmail(email);s.setFirstName(s.getFirstName().trim());s.setLastName(s.getLastName().trim());students.addStudent(s);flash.addFlashAttribute("successMessage","Student saved successfully.");return "redirect:/students";}catch(Exception e){flash.addFlashAttribute("errorMessage",e instanceof IllegalArgumentException?e.getMessage():"The student could not be saved. Check the details and try again.");return s.getStudentId()==null?"redirect:/students/new":"redirect:/students/"+s.getStudentId()+"/edit";}}
    @PostMapping("/{id}/delete") public String delete(@PathVariable Integer id,RedirectAttributes flash){try{Integer count=db.queryForObject("SELECT COUNT(*) FROM course_registrations WHERE student_id=?",Integer.class,id);if(count!=null&&count>0)throw new IllegalArgumentException("This student has course registrations and cannot be deleted.");students.deleteStudent(id);flash.addFlashAttribute("successMessage","Student deleted.");}catch(Exception e){flash.addFlashAttribute("errorMessage",e.getMessage());}return "redirect:/students";}
}
