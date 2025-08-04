package com.pos.pos.service.common;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.init.ScriptUtils;
import org.springframework.stereotype.Service;

import java.sql.Connection;

@Configuration
@Slf4j
@Service
@RequiredArgsConstructor
public class StartupRunner implements CommandLineRunner {

    private final JdbcTemplate jdbcTemplate;

    @Value("${app.init-load-enable}")
    private boolean initLoadEnable;
    private static final String MASTER_INITIAL_DATA_SCRIPT = "db-scripts/initial-data.sql";

    @Override
    public void run(String... args) throws Exception {
        log.info("Running startup runner");
        if (initLoadEnable) {
            log.info("app.init-load-enable is true, running initialization logic");
            setupMasterTables();
        } else {
            log.info("app.init-load-enable is false, skipping database initialization");
        }
    }

    private void setupMasterTables() {
        executeScript(MASTER_INITIAL_DATA_SCRIPT, "master tables");
    }

    private void executeScript(String scriptPath, String tableName) {
        log.info("Started setup {}", tableName);
        try (Connection conn = jdbcTemplate.getDataSource().getConnection()) {
            Resource resource = new ClassPathResource(scriptPath);
            if (!resource.exists()) {
                log.error("SQL script not found at path: {}", scriptPath);
                return;
            }
            ScriptUtils.executeSqlScript(conn, resource);
            log.info("Setup {} completed", tableName);
        } catch (Exception e) {
            log.error("Failed to execute SQL script: {}", e.getMessage(), e);
        }
    }

}




