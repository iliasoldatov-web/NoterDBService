package com.notebook.nb;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DelNoteService extends CommonNoteService{
    @Autowired
    NoteService noteService;

    @Transactional
    public String delNote(String tgUserId, String id) {
        Integer intId = Integer.valueOf(id);
        Optional<Note> note = noteService.getNoteById(intId);
        Note delNote = note.get();
        //jdbcTemplate.update("update nb_notes set active=false where tg_user_id=(select id from nb_tg_users where tg_id=?) and id=?", new Object[]{tgUserId, intId});
        noteService.deleteNote(intId);
        return "Заметка с id=" + id + " " + delNote + " успешно удалена.";
    }
}