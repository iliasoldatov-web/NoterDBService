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
import java.util.ArrayList;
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
        List<Note> psNote= new ArrayList<Note>();
        List<Hash> psHash= new ArrayList<Hash>();
        NoteDto ndto = new NoteDto(psNote, psHash);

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
                select distinct n.id, n.tg_user_id, n.msg, n.hash, null doc, n.file_name, n.mime_type from nb_notes n, nb_tg_users u    
                where n.tg_user_id = u.id 
                and u.tg_id =?
                and n.active=true  
                and (select count(*) from nb_notes_hts nnh, nb_hts nh  where nnh.note_id =n.id and nnh.ht_id =nh.id and nh.ht in (select unnest(string_to_array(?, '#'))))
                =(select count(*) from (select unnest(string_to_array(?, '#'))))
                """, new Object[]{tgUserId, what, what}, rmNote
        );
        if(psNote!=null && psNote.size()>0){
            List<Note> notes = ndto.getNotes();
            notes.addAll(psNote);
        }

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
            List<Hash> hashs = ndto.getHashs();
            hashs.addAll(psHash);
        }



        log.info("try to find by like %%");
        psNote = jdbcTemplate.query("""
                    select distinct n.id, n.tg_user_id, n.msg, n.hash, null doc, n.file_name, n.mime_type from nb_notes n, nb_tg_users u, nb_notes_hts nnh, nb_hts nh   
                    where n.tg_user_id = u.id 
                    and u.tg_id =?
                    and n.active=true
                    and nnh.note_id =n.id and nnh.ht_id =nh.id
                    and n.hash like all (select '%'||unnest(string_to_array(?, '#'))||'%')
                    """, new Object[]{tgUserId, what.toUpperCase()}, rmNote
        );

        if(psNote!=null && psNote.size()>0){
            List<Note> notes = ndto.getNotes();
            notes.addAll(psNote);
        }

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
            List<Hash> hashs = ndto.getHashs();
            hashs.addAll(psHash);
        }

        log.info("try to find by msg %%");
        psNote = jdbcTemplate.query("""
                    select distinct n.id, n.tg_user_id, n.msg, n.hash, null doc, n.file_name, n.mime_type from nb_notes n, nb_tg_users u, nb_notes_hts nnh, nb_hts nh   
                    where n.tg_user_id = u.id 
                    and u.tg_id =?
                    and n.active=true
                    and nnh.note_id =n.id and nnh.ht_id =nh.id
                    and upper(n.msg) like all (select '%'||unnest(string_to_array(?, '#'))||'%')
                    """, new Object[]{tgUserId, what.toUpperCase()}, rmNote
        );
        if(psNote!=null && psNote.size()>0){
            List<Note> notes = ndto.getNotes();
            notes.addAll(psNote);
        }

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

        if(psHash!=null && psHash.size()>0){
            List<Hash> hashs = ndto.getHashs();
            hashs.addAll(psHash);
        }

        //если в итоге заметка одна т нужно считать документ, если он есть
        if(ndto.getNotes().size()==1){
            List<Note> notes = ndto.getNotes();
            Note oneNote = notes.get(0);
            NoteDto oneNdto = this.getNote(tgUserId, String.valueOf(oneNote.getId()));
            notes.set(0,oneNdto.getNotes().get(0));
        }

        return ndto;
    }

    public NoteDto getLastNotes(String tgUserId, String cnt) {
        List<Note> psNote= new ArrayList<Note>();
        NoteDto ndto = new NoteDto(psNote, null);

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

        log.info("user_id={} cnt={}", tgUserId, cnt);
        psNote = jdbcTemplate.query("""
                select n.id, n.tg_user_id, n.msg, n.hash, null doc, n.file_name, n.mime_type from nb_notes n, nb_tg_users u    
                where n.tg_user_id = u.id 
                and u.tg_id =?
                and n.active=true  
                order by date_created desc
                limit ?
                """, new Object[]{tgUserId, Integer.valueOf(cnt)}, rmNote
        );
        if(psNote!=null && psNote.size()>0){
            List<Note> notes = ndto.getNotes();
            notes.addAll(psNote);
        }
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
