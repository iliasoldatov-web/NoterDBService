package com.notebook.nb;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class GetHashService extends CommonNoteService{

    @Autowired
    HashService hashService;

    @Autowired
    UserService userService;

    public NoteDto getHashs(String tgUserId, String what) {
        Optional<User> ouser = userService.getUserByTgId(tgUserId);
        User user=null;
        if(!ouser.isEmpty()){
            user= ouser.get();
        }
        List<Hash> hashs = hashService.getHashByUserId(user.getId());
        //фильтруем хеши по критерию поиска
        hashs = hashs.stream().filter(m -> {return m.getHash().contains(what);}).toList();
        NoteDto ndto = new NoteDto();
        ndto.setHashs(hashs);
        return ndto;
    }

}
