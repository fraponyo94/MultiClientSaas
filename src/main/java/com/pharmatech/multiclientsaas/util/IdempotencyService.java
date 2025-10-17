package com.pharmatech.multiclientsaas.util;

import org.springframework.stereotype.Service;
import org.springframework.jdbc.core.JdbcTemplate;

@Service
public class IdempotencyService {
    private final JdbcTemplate jdbc;

    public IdempotencyService(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    public boolean isProcessed(String eventId) {
        try {
            Integer cnt = jdbc.queryForObject("select count(*) from processed_webhook_event where event_id = ?", Integer.class, eventId);
            return cnt != null && cnt > 0;
        } catch (Exception e) {
            return false;
        }
    }

    public void markProcessed(String eventId) {
        jdbc.update("insert into processed_webhook_event(event_id) values(?)", eventId);
    }
}
