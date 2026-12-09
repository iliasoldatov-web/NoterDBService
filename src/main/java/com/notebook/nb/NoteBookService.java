package com.notebook.nb;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoteBookService {
    private JdbcTemplate jdbcTemplate;
    @Autowired
    AddNoteService addService;
    @Autowired
    GetNoteService getService;

    @Autowired
    DelNoteService delService;

    @Autowired
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Note> getNotes(String tgUserId, String what) {
        return getService.getNotes(tgUserId, what);
    }

    public List<Note> getNote(String tgUserId, String id) {
        return getService.getNote(tgUserId, id);
    }

    public Request getParse(String what, String requestType) {
        RequestParser requestParser = new RequestParser(what, requestType);
        Request request = requestParser.parse();
        return request;
    }

    public String addNote(Request request) {
        return addService.addNote(request);
    }

    public String delNotes(String tgUserId, String id) {
        return delService.delNote(tgUserId, id);
    }
}
