package com.notebook.nb;

import java.util.ArrayList;

public class CommandParser {
    String request;
    CommandParser(String request){
        this.request = request;
    }

    public Command parse(){
        Command command = new Command();
        request=request.replaceAll("%23","#");
        String[] str = request.split("#");
        String method = str[0];
        System.out.println("method "+method);
        String what;
        switch(method.toUpperCase()) {
            case "ADD":
            case "PUT":
                String whatWithMessage = request.substring(4);
                System.out.println("whatWithMessage = " + whatWithMessage);
                int lastHash = whatWithMessage.lastIndexOf("#");
                if(lastHash==-1){
                    command.setType("ERROR");
                    command.setMessage("Ошибка при распознавании команды добавления заметки. Формат должен быть такой ADD#HASH1#HASH2#...#HASHN#текст заметки");
                    return command;
                }

                String hash=whatWithMessage.substring(0,lastHash).toUpperCase();
                System.out.println("hash = " + hash);
                String message = whatWithMessage.substring(lastHash+1);
                if(message==null || message.length()==0){
                    command.setType("ERROR");
                    command.setMessage("Ошибка при распознавании команды добавления заметки. Текст заметки не должен быть пустой.");
                    return command;
                }
                System.out.println("message = " + message);
                command.setType("ADD");
                command.setHash(hash);
                command.setMessage(message);

                break;
            case "HELP":
                command.setType("HELP");
                break;
            case "HASHS":
                String hashToFind = request.replace("HASHS#","");
                System.out.println("hash="+hashToFind);
                command.setType("HASHS");
                break;
            case "DEL":
                what = request.substring(4).toUpperCase();
                if(what.lastIndexOf("#")== what.length()-1) {
                    what = what.substring(0, what.length()-1);
                }
                System.out.println("what delete = " + what);
                command.setType("DEL");
                command.setHash(what);
                break;
            case "REM":
                break;
            case "GET":
                what = request.substring(4).toUpperCase();
                if(what.lastIndexOf("#")== what.length()-1) {
                    what = what.substring(0, what.length()-1);
                }
                System.out.println("what = " + what);
                command.setType("GET");
                command.setHash(what);
                break;
            default:
                what = request.substring(0).toUpperCase();
                if(what.lastIndexOf("#")== what.length()-1) {
                    what = what.substring(0, what.length()-1);
                }
                System.out.println("what = " + what);
                command.setType("GET");
                command.setHash(what);


        }




        return command;
    }
}
