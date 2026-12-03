package com.notebook.nb;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Base64;
import java.util.List;

/**Добавление заметки
 *
 */
@Service
public class AddService {
    private JdbcTemplate jdbcTemplate;

    @Autowired
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    public String addNote(Command command){
        String tgUserId = command.getTgUserId();
        String hash = command.getHash();
        String message = command.getMessage();
        String fileBase64 = command.getFileBase64();
        String fileName = command.getFileName();
        String mimeType = command.getMimeType();

        String[] splitHash = hash.split("#");

        //добавляем само сообщение

            List<BigDecimal> resultIdNote = jdbcTemplate.query("select nextval('nb_seq') id;", (ResultSet resultSet, int rowNum) -> new BigDecimal(resultSet.getInt("id")));
            BigDecimal idNote = resultIdNote.get(0);
            System.out.println("idNote="+idNote);

            List<BigDecimal> resultId = jdbcTemplate.query("select id from nb_tg_users where tg_id=?", new Object[]{tgUserId}, (ResultSet resultSet, int rowNum) -> new BigDecimal(resultSet.getInt("id")));
            BigDecimal userId = resultId.get(0);
            System.out.println("userId="+userId);
            //если есть файл то его нужно записать в поле
            byte[] fileBytes=null;
            if(fileBase64!=null && fileBase64.length()>0){
                // Убираем префикс data:..., если он присутствует
                if (fileBase64.contains(",")) {
                    fileBase64 = fileBase64.split(",")[1];
                }
                fileBytes = Base64.getDecoder().decode(fileBase64);
            }

            jdbcTemplate.update("insert into nb_notes(id, tg_user_id, msg, hash, doc, file_name, mime_type) values(?,?,?,?,?,?,?)", new Object[]{idNote, userId, message, hash, fileBytes, fileName, mimeType});
            System.out.println("inserted nb_notes");

            //добавляем хеши
            for(String hashToAdd : splitHash) {
                //пробуем найти такой хеш среди существующих и если не находим то добавляем его
                List<BigDecimal> resultListId = jdbcTemplate.query("select id from nb_hts where ht=? and user_id=?", new Object[]{hashToAdd,userId}, (ResultSet resultSet, int rowNum) -> new BigDecimal(resultSet.getInt("id")));
                BigDecimal htId=null;
                if(resultListId.size()>0) {
                    htId = resultListId.get(0);
                }
                if(htId==null) {
                    List<BigDecimal> resultListNbId = jdbcTemplate.query("select nextval('nb_seq') id;", (ResultSet resultSet, int rowNum) -> new BigDecimal(resultSet.getInt("id")));
                    htId = resultListNbId.get(0);

                    jdbcTemplate.update("insert into nb_hts(id, ht, user_id) values(?,?,?)", new Object[]{htId, hashToAdd, userId});
                    System.out.println("added hts = "+hashToAdd);
                }else {
                    System.out.println("found hts = "+hashToAdd);
                }
                //пишем в развязку между сообзениями и хешами
                BigDecimal htsNotesId=null;
                List<BigDecimal> resultListHtsId = jdbcTemplate.query("select nextval('nb_seq') id;",  (ResultSet resultSet, int rowNum) -> new BigDecimal(resultSet.getInt("id")));
                htsNotesId = resultListHtsId.get(0);

                jdbcTemplate.update("insert into nb_notes_hts(id, ht_id, note_id) values(?,?,?)", new Object[]{htsNotesId, htId, idNote});
                System.out.println("added to nb_notes_hts = "+hashToAdd);

            }


            //ps.getConnection().commit();
        return "OK";
    }

}
