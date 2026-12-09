package com.notebook.nb;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class DelNoteService {

    private JdbcTemplate jdbcTemplate;

    @Autowired
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Transactional
    public String delNote(String tgUserId, String id) {
        Integer intId = Integer.valueOf(id);
        jdbcTemplate.update("update nb_notes set active=false where tg_user_id=(select id from nb_tg_users where tg_id=?) and id=?", new Object[]{tgUserId, intId});

        return "Заметка с id=" + id + " успешно удалена.";
    }
}