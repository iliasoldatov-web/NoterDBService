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

    public Request getParse(String what, String commandType) {
        RequestParser commandParser = new RequestParser(what, commandType);
        Request command = commandParser.parse();
        return command;
    }

    public String addNote(Request command) {
        return addService.addNote(command);
    }

    public String delNotes(String tgUserId, String id) {
        return delService.delNote(tgUserId, id);
    }
}
