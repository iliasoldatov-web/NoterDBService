package com.notebook.nb;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class NoteBook {
    private static final Logger log = LoggerFactory.getLogger(NoteBook.class);

    NoteBookService noteBookService;

    @Autowired
    NoteBook(NoteBookService noteBookService) {
        this.noteBookService = noteBookService;
    }

    NoteBook() {
        System.out.println("NoteBook");
    }


    @RequestMapping(value = "/note", method = RequestMethod.GET)
    public NoteDto getNote(@RequestParam String tgUserId, @RequestParam String id) {
        System.out.println("user_id=<" + tgUserId + "> id=<" + id + ">");
        log.info("call for notes");
        List<Note> nl = noteBookService.getNote(tgUserId, id);
        NoteDto ndto = new NoteDto(nl);
        return ndto;

    }

    @RequestMapping(value = "/notes", method = RequestMethod.GET)
    public NoteDto getNotes(@RequestParam String tgUserId, @RequestParam String what) {
        System.out.println("user_id=<" + tgUserId + "> what=<" + what + ">");
        log.info("call for notes");
        List<Note> nl = noteBookService.getNotes(tgUserId, what);
        NoteDto ndto = new NoteDto(nl);
        return ndto;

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
    public String addNote(@RequestBody Request request) {
        System.out.println("add note user_id=<" + request.getTgUserId() + "> what=<" + request.getHash() + ">" + " " + request.getMessage());
        log.info("call for add note");
        String result = noteBookService.addNote(request);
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
