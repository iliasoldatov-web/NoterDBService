package com.notebook.nb;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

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

    @RequestMapping(value="/notes/{what}", method= RequestMethod.GET)
    public List<Note> getNotes(String what) {
        log.info("call for notes");
        return noteBookService.getNotes(what);

    }
    @RequestMapping(value="/notes_", method= RequestMethod.GET)
    public ArrayList<String> getNotes_(String what) {
        return noteBookService.getNotes_(what);

    }
}
