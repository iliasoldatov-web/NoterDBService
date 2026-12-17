package com.notebook.nb;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoteBookService {
    @Autowired
    AddNoteService addService;
    @Autowired
    GetNoteService getService;

    @Autowired
    GetHashService getHashService;

    @Autowired
    DelNoteService delService;

    public NoteDto getNotes(String tgUserId, String what) {
        return getService.getNotes(tgUserId, what);
    }

    public NoteDto getLastNotes(String tgUserId, String cnt) {
        return getService.getLastNotes(tgUserId, cnt);
    }

    public NoteDto getNote(String tgUserId, String id) {
        return getService.getNote(tgUserId, id);
    }

    public NoteDto getHashs(String tgUserId, String what) {
        return getHashService.getHashs(tgUserId, what);
    }

    public Request getParse(String what, String requestType) {
        RequestParser requestParser = new RequestParser(what, requestType);
        Request request = requestParser.parse();
        return request;
    }

    public ResponseEntity<Note> addNote(Request request) {
        return addService.addNote(request);
    }

    public String delNotes(String tgUserId, String id) {
        return delService.delNote(tgUserId, id);
    }
}
