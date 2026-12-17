package com.notebook.nb;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1")
public class NoteBook {
    private static final Logger log = LoggerFactory.getLogger(NoteBook.class);

    NoteBookService noteBookService;
    @Autowired
    UserService userService;

    @Autowired
    NoteBook(NoteBookService noteBookService) {
        this.noteBookService = noteBookService;
    }

    NoteBook() {
        System.out.println("NoteBook");
    }

    @RequestMapping(value = "/notes", method = RequestMethod.GET)
    public NoteDto getNotes(@RequestParam String tgUserId, @RequestParam(required = false) String what, @RequestParam(required=false) String id, @RequestParam(required=false) String cnt) {
        if(id!=null){
            log.info("call for notes by id {}" +id);
            return(noteBookService.getNote(tgUserId, id));

        }else if(what!=null && what.length()>0 && !what.equals("null")){
            log.info("call for notes by hash {}" + what);
            return (noteBookService.getNotes(tgUserId, what));
        } else {
            log.info("call for notes by cnt {}"+cnt);
            return (noteBookService.getLastNotes(tgUserId, cnt));
        }
    }

    @RequestMapping(value = "/users", method = RequestMethod.GET)
    public User getUser(@RequestParam String tgUserId, @RequestParam(required=false) String userName) {
        log.info("call for users {}" + tgUserId);
        Optional<User> ouser = userService.getUserByTgId(tgUserId);
        User user = null;
        if(!ouser.isEmpty()){
            ouser.get();
        }else{
            user = userService.createUser(tgUserId, (userName==null || userName.length()==0)? "unknown" :userName);
        }
        return (user);
    }

    @RequestMapping(value = "/hashs", method = RequestMethod.GET)
    public NoteDto getHashs(@RequestParam String tgUserId, @RequestParam(required = false) String what) {
        log.info("call for hashs {}" + what);
        return (noteBookService.getHashs(tgUserId, what));
    }
    @RequestMapping(value = "/parse", method = RequestMethod.GET)
    public Request getParse(@RequestParam String what, @RequestParam String requestType) {
        System.out.println("what=<" + what + ">");

        log.info("call for parse");
        Request request = noteBookService.getParse(what, requestType);
        return request;

    }

    @RequestMapping(value = "/notes", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Note> addNote(@RequestBody Request request) {
        System.out.println("add note user_id=<" + request.getTgUserId() + "> what=<" + request.getHash() + ">" + " " + request.getMessage());
        log.info("call for add note");
        ResponseEntity<Note> result = noteBookService.addNote(request);
        return result;

    }

    @RequestMapping(value = "/notes", method = RequestMethod.DELETE)
    public String delNotes(@RequestParam String tgUserId, @RequestParam String id) {
        System.out.println("user_id=<" + tgUserId + "> id=<" + id + ">");
        log.info("call for notes to delete");
        String response = noteBookService.delNotes(tgUserId, id);
        return response;

    }


}
