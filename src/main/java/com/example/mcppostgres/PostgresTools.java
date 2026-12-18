package com.example.mcppostgres;

import java.util.List;
import java.util.Map;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

@Component
public class PostgresTools {
    private final TestRepository repository;

    public PostgresTools(TestRepository repository) { this.repository = repository; }

    @McpTool(name = "list_test_rows", description = "List all rows from the PostgreSQL test table")
    public List<Map<String, Object>> listTestRows() {
        return repository.findAll();
    }

    @McpTool(name = "insert_test_row", description = "Insert one row into the PostgreSQL test table")
    public String insertTestRow(
            @McpToolParam(description = "The name value to insert", required = true) String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("name is required");
        repository.insert(name);
        return "Inserted: " + name;
    }

    @McpTool(name = "delete_test_row", description = "Delete one row from the PostgreSQL test table by id")
    public String deleteTestRow(@McpToolParam(description = "The row id to delete", required = true) long id) {
        int deleted = repository.deleteById(id);
        return deleted == 0 ? "No row found with id: " + id : "Deleted row: " + id;
    }

    @McpTool(name = "update_test_row", description = "Update the name of one row in the PostgreSQL test table")
    public String updateTestRow(
            @McpToolParam(description = "The row id to update", required = true) long id,
            @McpToolParam(description = "The new name value", required = true) String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("name is required");
        int updated = repository.updateName(id, name);
        return updated == 0 ? "No row found with id: " + id : "Updated row " + id + " to: " + name;
    }
}
