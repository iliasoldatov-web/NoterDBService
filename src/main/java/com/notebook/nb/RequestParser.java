package com.notebook.nb;

public class RequestParser {
    String request;
    String commandType;

    RequestParser(String request, String commandType) {
        this.request = request;
        this.commandType = commandType;
    }

    public Request parse() {
        Request command = new Request();
        request = request.replaceAll("%23", "#");
        if (commandType != null && commandType.length() > 0) {
            //если команда уже известна заранее,
            // в случае когда ее нет это GET если тектовый запрос,
            // а если это файл то всегда ADD
            command.setType(commandType);
        } else {
            //определяем команду
            String[] str = request.split("#");
            String method = str[0];
            command.setType(method);
            System.out.println("method " + method);
        }
        String what;

        switch (command.getType().toUpperCase()) {
            case "ADD":
            case "PUT":
                String whatWithMessage = null;
                if (commandType != null && commandType.length() > 0) {
                    whatWithMessage = request.substring(0);
                } else {
                    whatWithMessage = request.substring(4);
                }
                System.out.println("whatWithMessage = " + whatWithMessage);
                int lastHash = whatWithMessage.lastIndexOf("#");
                if (lastHash == -1) {
                    command.setType("ERROR");
                    command.setMessage("Ошибка при распознавании команды добавления заметки. Формат должен быть такой ADD#HASH1#HASH2#...#HASHN#текст заметки");
                    return command;
                }

                String hash = whatWithMessage.substring(0, lastHash).toUpperCase();
                System.out.println("hash = " + hash);
                String message = whatWithMessage.substring(lastHash + 1);
                if (message == null || message.length() == 0) {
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
                String hashToFind = request.replace("HASHS#", "");
                System.out.println("hash=" + hashToFind);
                command.setType("HASHS");
                break;
            case "DEL":
                what = request.substring(4).toUpperCase();
                if (what.lastIndexOf("#") == what.length() - 1) {
                    what = what.substring(0, what.length() - 1);
                }
                System.out.println("what delete = " + what);
                command.setType("DEL");
                command.setHash(what);
                break;
            case "REM":
                break;
            case "GET":
                what = request.substring(4).toUpperCase();
                if (what.lastIndexOf("#") == what.length() - 1) {
                    what = what.substring(0, what.length() - 1);
                }
                System.out.println("what = " + what);
                command.setType("GET");
                command.setHash(what);
                break;
            default:
                what = request.substring(0).toUpperCase();
                if (what.lastIndexOf("#") == what.length() - 1) {
                    what = what.substring(0, what.length() - 1);
                }
                System.out.println("what = " + what);
                command.setType("GET");
                command.setHash(what);


        }


        return command;
    }
}
