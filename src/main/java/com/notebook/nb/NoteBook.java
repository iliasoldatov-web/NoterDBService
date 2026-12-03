package com.notebook.nb;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class NoteBook {
    private static final Logger log = LoggerFactory.getLogger(NoteBook.class);

    NoteBookService noteBookService;
    @Autowired
    NoteBook(NoteBookService noteBookService){
        this.noteBookService=noteBookService;
    }
    NoteBook(){
        System.out.println("NoteBook");
    }

    @RequestMapping(value="/notes", method= RequestMethod.GET)
    public NoteDto getNotes(@RequestParam String tgUserId, @RequestParam String what) {
        System.out.println("user_id=<"+tgUserId + "> what=<"+what+">");
        log.info("call for notes");
        List<Note> nl =noteBookService.getNotes(tgUserId, what);
        NoteDto ndto = new NoteDto(nl);
        return ndto;

    }

    @RequestMapping(value="/parse", method= RequestMethod.GET)
    public Command getParse(@RequestParam String what, @RequestParam String commandType ) {
        System.out.println("what=<"+what+">");

        log.info("call for parse");
        Command command =noteBookService.getParse(what, commandType);
        return command;

    }

    @RequestMapping(value="/notes", method= RequestMethod.POST)
    @ResponseBody
    public String addNote(@RequestBody Command command) {
        System.out.println("add note user_id=<"+command.getTgUserId() + "> what=<"+command.getHash()+">" + " "+ command.getMessage());
        log.info("call for add note");
        String result =noteBookService.addNote(command.getTgUserId(), command.getHash(), command.getMessage(), command.getFileBase64());
        return result;

    }


}
