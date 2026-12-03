package com.notebook.nb;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Service
public class NoteBookService {
    private JdbcTemplate jdbcTemplate;
    @Autowired
    AddService addService;
    @Autowired
    GetNoteService getService;

    @Autowired
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Note> getNotes(String tgUserId, String what) {
        return getService.getNotes(tgUserId, what);
    }

    public Command getParse(String what, String commandType){
        CommandParser commandParser = new CommandParser(what, commandType);
        Command command = commandParser.parse();
        return command;
    }

    public String addNote(Command command){
        return addService.addNote(command);
    }

}
