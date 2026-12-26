package com.example.hdge.db;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.List;
import java.util.Map;

@Service
public class SQLiteForecastingEngine {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void storeData(Map<String, String> barcodes) {
        for (Map.Entry<String, String> entry : barcodes.entrySet()) {
            jdbcTemplate.update("INSERT INTO barcode_table (barcode_id, product_name, expiration_date) VALUES (?, ?, ?)",
                    entry.getKey(), entry.getValue().getProductName(), entry.getValue().getExpirationDate());
        }
    }

    public List<Map<String, Object>> predictFutureStockouts() {
        // Placeholder for actual prediction logic.
        return jdbcTemplate.queryForList("SELECT * FROM barcode_table WHERE expiration_date < CURRENT_DATE");
    }
}