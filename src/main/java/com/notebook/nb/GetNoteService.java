package com.notebook.nb;

import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 * Сервис для поиска заметок
 *
 */
@Service
@Slf4j
public class GetNoteService extends CommonNoteService{

    public NoteDto getNotes(String tgUserId, String what) {
        //String tgUserId="12974543234";
        List<Note> psNote=null;
        List<Hash> psHash=null;
        RowMapper<Note> rmNote = new RowMapper<>() {
            @Override
            public Note mapRow(@NonNull ResultSet resultSet, int rowNum) throws SQLException {
                return new Note(resultSet.getInt("id")
                        , resultSet.getInt("tg_user_id")
                        , resultSet.getString("msg")
                        , resultSet.getString("hash")
                        , resultSet.getBytes("doc")
                        , resultSet.getString("file_name")
                        , resultSet.getString("mime_type")
                );

            }
        };
        RowMapper<Hash> rmHash = new RowMapper<>() {
            @Override
            public Hash mapRow(@NonNull ResultSet resultSet, int rowNum) throws SQLException {
                return new Hash(resultSet.getString("hash")
                );

            }
        };
        what = what.replace("%23", "#");
        log.info("user_id={} what={}", tgUserId, what);
        //ищем по хешам
        psNote = jdbcTemplate.query("""
                select distinct n.id, n.tg_user_id, n.msg, n.hash, n.doc, n.file_name, n.mime_type from nb_notes n, nb_tg_users u    
                where n.tg_user_id = u.id 
                and u.tg_id =?
                and n.active=true  
                and (select count(*) from nb_notes_hts nnh, nb_hts nh  where nnh.note_id =n.id and nnh.ht_id =nh.id and nh.ht in (select unnest(string_to_array(?, '#'))))
                =(select count(*) from (select unnest(string_to_array(?, '#'))))
                """, new Object[]{tgUserId, what, what}, rmNote
        );
        if(psNote!=null && psNote.size()>0 && psNote.size()<Config.MAX_RESULTS_COUNT){
            NoteDto ndto = new NoteDto(psNote, null);
            return ndto;
        }

        //Если нашли много тут то предложим уточнить
        if (psNote!=null && psNote.size()>=Config.MAX_RESULTS_COUNT){
            //формируем уточняющие критерии
            psHash = jdbcTemplate.query("""
                select distinct null id, n.tg_user_id, null msg, ?||'#'||nh_.ht hash, null doc, null file_name, null mime_type from nb_notes n, nb_tg_users u, nb_notes_hts nnh_, nb_hts nh_
                where n.tg_user_id = u.id
                and u.tg_id =?
                and active=true
                and nnh_.note_id =n.id and nnh_.ht_id =nh_.id
                and (select count(*) from nb_notes_hts nnh, nb_hts nh  where nnh.note_id =n.id and nnh.ht_id =nh.id and nh.ht in (select unnest(string_to_array(?, '#'))))
                =(select count(*) from (select unnest(string_to_array(?, '#'))))
                """, new Object[]{what.toUpperCase(), tgUserId, what.toUpperCase(), what.toUpperCase()}, rmHash
                );
            if(psHash!=null && psHash.size()>0){
                NoteDto ndto = new NoteDto(null, psHash);
                return ndto;
            }

        }


        //если ничего не нашли по точному совпадению то ищем по более слабому по like %
        if ((psNote==null || psNote.isEmpty())) {
            log.info("try to find by like %%");
            psNote = jdbcTemplate.query("""
                    select distinct n.id, n.tg_user_id, n.msg, n.hash, n.doc, n.file_name, n.mime_type from nb_notes n, nb_tg_users u, nb_notes_hts nnh, nb_hts nh   
                    where n.tg_user_id = u.id 
                    and u.tg_id =?
                    and n.active=true
                    and nnh.note_id =n.id and nnh.ht_id =nh.id
                    and n.hash like all (select '%'||unnest(string_to_array(?, '#'))||'%')
                    """, new Object[]{tgUserId, what.toUpperCase()}, rmNote
            );

        }
        if(psNote!=null && psNote.size()>0 && psNote.size()<Config.MAX_RESULTS_COUNT){
            NoteDto ndto = new NoteDto(psNote, null);
            return ndto;
        }
        //если по like нашли много заметок
        if (psNote!=null && psNote.size()>=Config.MAX_RESULTS_COUNT){
            //формируем уточняющие критерии
            psHash = jdbcTemplate.query("""
                    select distinct  null id, n.tg_user_id, null msg, n.hash, null doc, null file_name, null mime_type from nb_notes n, nb_tg_users u, nb_notes_hts nnh, nb_hts nh  \s
                                        where n.tg_user_id = u.id\s
                                        and u.tg_id =?
                                        and n.active=true
                                        and nnh.note_id =n.id and nnh.ht_id =nh.id
                                        and n.hash like all (select '%'||unnest(string_to_array(?, '#'))||'%')
                """, new Object[]{tgUserId, what.toUpperCase()}, rmHash
            );
            if(psHash!=null && psHash.size()>0){
                NoteDto ndto = new NoteDto(null, psHash);
                return ndto;
            }

        }

        //если и тут ничего не нашли, то ищем по содержимому заметок
        if ((psNote==null || psNote.isEmpty())) {
            log.info("try to find by msg %%");
            psNote = jdbcTemplate.query("""
                    select distinct n.id, n.tg_user_id, n.msg, n.hash, n.doc, n.file_name, n.mime_type from nb_notes n, nb_tg_users u, nb_notes_hts nnh, nb_hts nh   
                    where n.tg_user_id = u.id 
                    and u.tg_id =?
                    and n.active=true
                    and nnh.note_id =n.id and nnh.ht_id =nh.id
                    and upper(n.msg) like all (select '%'||unnest(string_to_array(?, '#'))||'%')
                    """, new Object[]{tgUserId, what.toUpperCase()}, rmNote
            );

        }

        if(psNote!=null && psNote.size()>0 && psNote.size()<Config.MAX_RESULTS_COUNT){
            NoteDto ndto = new NoteDto(psNote, null);
            return ndto;
        }

        //если нашли много по содержимому заметок то формируем уточняющие критерии по хеш тегам
        if (psNote!=null && psNote.size()>=Config.MAX_RESULTS_COUNT){
            log.info("try to find by msg %%");
            psHash = jdbcTemplate.query("""
                    select distinct null id, n.tg_user_id, null msg, n.hash, null doc, null file_name, null mime_type from nb_notes n, nb_tg_users u, nb_notes_hts nnh, nb_hts nh  \s
                    where n.tg_user_id = u.id\s
                    and u.tg_id =?
                    and n.active=true
                    and nnh.note_id =n.id and nnh.ht_id =nh.id
                    and upper(n.msg) like all (select '%'||unnest(string_to_array(?, '#'))||'%')
                    """, new Object[]{tgUserId, what.toUpperCase()}, rmHash
            );

        }
        NoteDto ndto = new NoteDto(null, psHash);
        return ndto;
    }

    public NoteDto getNote(String tgUserId, String id) {
        //String tgUserId="12974543234";
        List<Note> ps;
        RowMapper<Note> rm = new RowMapper<>() {
            @Override
            public Note mapRow(@NonNull ResultSet resultSet, int rowNum) throws SQLException {
                return new Note(resultSet.getInt("id")
                        , resultSet.getInt("tg_user_id")
                        , resultSet.getString("msg")
                        , resultSet.getString("hash")
                        , resultSet.getBytes("doc")
                        , resultSet.getString("file_name")
                        , resultSet.getString("mime_type")
                );

            }
        };

        log.info("user_id={} id={}", tgUserId, id);
        ps = jdbcTemplate.query("""
                select n.id, n.tg_user_id, n.msg, n.hash, n.doc, n.file_name, n.mime_type from nb_notes n, nb_tg_users u    
                where n.tg_user_id = u.id 
                and u.tg_id =?
                and n.active=true 
                and n.id=? 
                """, new Object[]{tgUserId, new BigDecimal(id)}, rm
        );
        NoteDto ndto = new NoteDto(ps, null);
        return ndto;
    }


}
