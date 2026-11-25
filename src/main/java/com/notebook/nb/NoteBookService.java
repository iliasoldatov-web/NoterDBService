package com.notebook.nb;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Service
public class NoteBookService {
    private JdbcTemplate jdbcTemplate;

    NbApplication nba;
    /*@Autowired
    NoteBookService(NbApplication nba){
        this.nba=nba;
    }*/
    /*
    @Autowired
    public NoteBookService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }*/
    @Autowired
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Note> getNotes(String what) {
        String tgUserId="12974543234";
        List<Note> ps=null;
            RowMapper rm = new RowMapper(){

                @Override
                public @Nullable Note mapRow(ResultSet resultSet, int rowNum) throws SQLException {
                    Note note = new Note(resultSet.getInt("id")
                            ,resultSet.getInt("tg_user_id")
                            ,resultSet.getString("msg")
                            ,resultSet.getString("hash"));
                    return note;
                }
            };

            ps=jdbcTemplate.query("select n.id, n.tg_user_id, n.msg, n.hash from nb_notes n, nb_tg_users u \n"
                    + "where n.tg_user_id = u.id \n"
                    + "and u.tg_id =? \n"
                    + "and (select count(*) from nb_notes_hts nnh, nb_hts nh  where nnh.note_id =n.id and nnh.ht_id =nh.id and nh.ht in (select unnest(string_to_array(?, '#'))))\n"
                    + "=(select count(*) from (select unnest(string_to_array(?, '#'))))\n"
                    + "", new Object[]{tgUserId, what, what}, rm
                        /*
                        (ResultSet resultSet, int rowNum) -> new Note(resultSet.getInt("id")
                                ,resultSet.getInt("tg_user_id")
                                ,resultSet.getString("msg")
                                ,resultSet.getString("hash")
                        )*/
                    );

        return ps;
    }

    public ArrayList<String> getNotes_(String what) {

        return new ArrayList();
    }


}
