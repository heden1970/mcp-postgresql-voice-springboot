package com.example.mcppostgres;

import java.util.List;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class TestRepository {
    private final JdbcTemplate jdbc;

    public TestRepository(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    public List<Map<String, Object>> findAll() {
        return jdbc.queryForList("select id, name from test order by id");
    }

    public int insert(String name) {
        return jdbc.update("insert into test(name) values (?)", name);
    }

    public int deleteById(long id) {
        return jdbc.update("delete from test where id = ?", id);
    }

    public int updateName(long id, String name) {
        return jdbc.update("update test set name = ? where id = ?", name, id);
    }
}
