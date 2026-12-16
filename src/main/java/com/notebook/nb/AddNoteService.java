package com.notebook.nb;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

/**
 * Добавление заметки
 *
 */
@Service
@Transactional
public class AddNoteService extends CommonNoteService{
    @Autowired
    UserService userService;
    @Autowired
    NoteService noteService;
    @Autowired
    HashService hashService;
    @Autowired
    NoteHashService noteHashService;


    public String addNote_(Request request) {
        String tgUserId = request.getTgUserId();
        String hash = request.getHash();
        String message = request.getMessage();
        String fileBase64 = request.getFileBase64();
        String fileName = request.getFileName();
        String mimeType = request.getMimeType();

        String[] splitHash = hash.split("#");

        //добавляем само сообщение

        List<BigDecimal> resultIdNote = jdbcTemplate.query("select nextval('nb_seq') id;", (ResultSet resultSet, int rowNum) -> new BigDecimal(resultSet.getInt("id")));
        BigDecimal idNote = resultIdNote.get(0);
        System.out.println("idNote=" + idNote);

        List<BigDecimal> resultId = jdbcTemplate.query("select id from nb_tg_users where tg_id=?", new Object[]{tgUserId}, (ResultSet resultSet, int rowNum) -> new BigDecimal(resultSet.getInt("id")));
        BigDecimal userId = resultId.get(0);
        System.out.println("userId=" + userId);
        //если есть файл то его нужно записать в поле
        byte[] fileBytes = null;
        if (fileBase64 != null && fileBase64.length() > 0) {
            // Убираем префикс data:..., если он присутствует
            if (fileBase64.contains(",")) {
                fileBase64 = fileBase64.split(",")[1];
            }
            fileBytes = Base64.getDecoder().decode(fileBase64);
        }

        jdbcTemplate.update("insert into nb_notes(id, tg_user_id, msg, hash, doc, file_name, mime_type) values(?,?,?,?,?,?,?)", new Object[]{idNote, userId, message, hash, fileBytes, fileName, mimeType});
        System.out.println("inserted nb_notes");

        //добавляем хеши
        for (String hashToAdd : splitHash) {
            //пробуем найти такой хеш среди существующих и если не находим то добавляем его
            List<BigDecimal> resultListId = jdbcTemplate.query("select id from nb_hts where ht=? and user_id=?", new Object[]{hashToAdd, userId}, (ResultSet resultSet, int rowNum) -> new BigDecimal(resultSet.getInt("id")));
            BigDecimal htId = null;
            if (resultListId.size() > 0) {
                htId = resultListId.get(0);
            }
            if (htId == null) {
                List<BigDecimal> resultListNbId = jdbcTemplate.query("select nextval('nb_seq') id;", (ResultSet resultSet, int rowNum) -> new BigDecimal(resultSet.getInt("id")));
                htId = resultListNbId.get(0);

                jdbcTemplate.update("insert into nb_hts(id, ht, user_id) values(?,?,?)", new Object[]{htId, hashToAdd, userId});
                System.out.println("added hts = " + hashToAdd);
            } else {
                System.out.println("found hts = " + hashToAdd);
            }
            //пишем в развязку между сообзениями и хешами
            BigDecimal htsNotesId = null;
            List<BigDecimal> resultListHtsId = jdbcTemplate.query("select nextval('nb_seq') id;", (ResultSet resultSet, int rowNum) -> new BigDecimal(resultSet.getInt("id")));
            htsNotesId = resultListHtsId.get(0);

            jdbcTemplate.update("insert into nb_notes_hts(id, ht_id, note_id) values(?,?,?)", new Object[]{htsNotesId, htId, idNote});
            System.out.println("added to nb_notes_hts = " + hashToAdd);

        }

        return "OK";
    }

    public String addNote(Request request) {
        String tgUserId = request.getTgUserId();
        String hash = request.getHash();
        String message = request.getMessage();
        String fileBase64 = request.getFileBase64();
        String fileName = request.getFileName();
        String mimeType = request.getMimeType();

        String[] splitHash = hash.split("#");

        List<Integer> resultIdNote = jdbcTemplate.query("select nextval('nb_seq') id;", (ResultSet resultSet, int rowNum) -> Integer.valueOf(resultSet.getInt("id")));
        Integer idNote = resultIdNote.get(0);
        System.out.println("idNote=" + idNote);

        Optional<User> ouser = userService.getUserByTgId(tgUserId);
        User user = null;
        if(ouser.isEmpty()) {
            List<Integer> userId_ = jdbcTemplate.query("select nextval('nb_seq') id;", (ResultSet resultSet, int rowNum) -> Integer.valueOf(resultSet.getInt("id")));
            Integer userId = userId_.get(0);
            user = userService.createUser(userId, tgUserId, null);
        }else{
            user = ouser.get();
        }

        int userId = user.getId();
        System.out.println("userId=" + user.getId());

        //если есть файл то его нужно записать в поле
        byte[] fileBytes = null;
        if (fileBase64 != null && fileBase64.length() > 0) {
            // Убираем префикс data:..., если он присутствует
            if (fileBase64.contains(",")) {
                fileBase64 = fileBase64.split(",")[1];
            }
            fileBytes = Base64.getDecoder().decode(fileBase64);
        }

        Note note = noteService.createNote(idNote, userId, message, hash, fileBytes, fileName, mimeType);
        System.out.println("inserted nb_notes");

        //добавляем хеши
        for (String hashToAdd : splitHash) {
            //пробуем найти такой хеш среди существующих и если не находим то добавляем его
            Optional<Hash> addHash = hashService.getHashByUserIdAndHash(userId, hashToAdd);
            Hash newHash = null;
            if(addHash.isEmpty()){
                List<Integer> idHash_ = jdbcTemplate.query("select nextval('nb_seq') id;", (ResultSet resultSet, int rowNum) -> Integer.valueOf(resultSet.getInt("id")));
                Integer idHash = idHash_.get(0);

                newHash  = hashService.createHash(idHash, userId, hashToAdd,null);
            }else{
                newHash = addHash.get();
            }
            List<Integer> idNoteHash_ = jdbcTemplate.query("select nextval('nb_seq') id;", (ResultSet resultSet, int rowNum) -> Integer.valueOf(resultSet.getInt("id")));
            Integer idNoteHash = idNoteHash_.get(0);

            noteHashService.createNoteHash(idNoteHash, note.getId(), newHash.getId());

        }

        return "OK";
    }


}
