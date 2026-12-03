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
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Note> getNotes(String tgUserId, String what) {
        //String tgUserId="12974543234";
        List<Note> ps;
            RowMapper<Note> rm = new RowMapper<>(){
                @Override
                public Note mapRow(ResultSet resultSet, int rowNum) throws SQLException {
                    System.out.println(resultSet);
                    return new Note(resultSet.getInt("id")
                            ,resultSet.getInt("tg_user_id")
                            ,resultSet.getString("msg")
                            ,resultSet.getString("hash")
                            ,resultSet.getBytes("doc")
                            ,resultSet.getString("file_name")
                            ,resultSet.getString("mime_type")
                    );

                }
            };
            what = what.replaceAll("%23","#");
            System.out.println("user_id=<"+tgUserId + "> what=<"+what+">");
            ps=jdbcTemplate.query("""
                     select distinct n.id, n.tg_user_id, n.msg, n.hash, n.doc, n.file_name, n.mime_type from nb_notes n, nb_tg_users u    
                     where n.tg_user_id = u.id 
                     and u.tg_id =? 
                     and (select count(*) from nb_notes_hts nnh, nb_hts nh  where nnh.note_id =n.id and nnh.ht_id =nh.id and nh.ht in (select unnest(string_to_array(?, '#'))))
                     =(select count(*) from (select unnest(string_to_array(?, '#'))))
                     """, new Object[]{tgUserId, what, what}, rm
                     );
            for(Note note : ps){
                System.out.println("result "+ note);
            }
            //если ничего не нашли по точному совпадению то ищем по более слабому по like %
            if(ps.size()==0){
                System.out.println("try to find by like %%");
                ps=jdbcTemplate.query("""
                     select distinct n.id, n.tg_user_id, n.msg, n.hash, n.doc, n.file_name, n.mime_type from nb_notes n, nb_tg_users u, nb_notes_hts nnh, nb_hts nh   
                     where n.tg_user_id = u.id 
                     and u.tg_id =?
                     and nnh.note_id =n.id and nnh.ht_id =nh.id
                     and n.hash like all (select '%'||unnest(string_to_array(?, '#'))||'%')
                     """, new Object[]{tgUserId, what}, rm
                     );
                for(Note note : ps){
                    System.out.println("result "+ note);
                }
            }
            //если и тут ничего не нашли, то ищем по содержимому заметок
            if(ps.size()==0){
                System.out.println("try to find by msg %%");
                ps=jdbcTemplate.query("""
                         select distinct n.id, n.tg_user_id, n.msg, n.hash, n.doc, n.file_name, n.mime_type from nb_notes n, nb_tg_users u, nb_notes_hts nnh, nb_hts nh   
                         where n.tg_user_id = u.id 
                         and u.tg_id =?
                         and nnh.note_id =n.id and nnh.ht_id =nh.id
                         and upper(n.msg) like all (select '%'||unnest(string_to_array(?, '#'))||'%')
                         """, new Object[]{tgUserId, what.toUpperCase()}, rm
                );
                for(Note note : ps){
                    System.out.println("result "+ note);
                }
            }


        return ps;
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
