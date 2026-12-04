package com.group8.studentmanagement.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * Read-only joined queries. open-in-view is disabled, so list and report pages
 * read plain rows (Map) instead of lazy JPA relationships.
 */
@Repository
public class QueryRepository {

    private final JdbcTemplate jdbc;

    public QueryRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Map<String, Object>> rows(String sql, Object... args) {
        return jdbc.queryForList(sql, args);
    }

    public Map<String, Object> one(String sql, Object... args) {
        List<Map<String, Object>> list = jdbc.queryForList(sql, args);
        return list.isEmpty() ? null : list.get(0);
    }

    public long count(String sql, Object... args) {
        Long value = jdbc.queryForObject(sql, Long.class, args);
        return value == null ? 0L : value;
    }

    public Page<Map<String, Object>> page(String select, String countSql, Pageable pageable, Object... args) {
        long total = count(countSql, args);
        List<Object> all = new ArrayList<>(Arrays.asList(args));
        all.add(pageable.getPageSize());
        all.add(pageable.getOffset());
        List<Map<String, Object>> list = jdbc.queryForList(select + " LIMIT ? OFFSET ?", all.toArray());
        return new PageImpl<>(list, pageable, total);
    }
}
