package com.notebook.nb;

public class RequestParser {
    String request;
    String requestType;

    RequestParser(String request, String requestType) {
        this.request = request;
        this.requestType = requestType;
    }

    public Request parse() {
        Request commandRequest = new Request();
        request = request.replaceAll("%23", "#");
        if (requestType != null && requestType.length() > 0) {
            //если команда уже известна заранее,
            // в случае когда ее нет это GET если тектовый запрос,
            // а если это файл то всегда ADD
            commandRequest.setType(requestType);
        } else {
            //определяем команду
            String[] str = request.split("#");
            String method = str[0];
            commandRequest.setType(method);
            System.out.println("method " + method);
        }
        String what;

        switch (commandRequest.getType().toUpperCase()) {
            case "ADD":
            case "PUT":
                String whatWithMessage = null;
                if (requestType != null && requestType.length() > 0) {
                    whatWithMessage = request.substring(0);
                } else {
                    whatWithMessage = request.substring(4);
                }
                System.out.println("whatWithMessage = " + whatWithMessage);
                int lastHash = whatWithMessage.lastIndexOf("#");
                if (lastHash == -1) {
                    commandRequest.setType("ERROR");
                    commandRequest.setMessage("Ошибка при распознавании команды добавления заметки. Формат должен быть такой ADD#HASH1#HASH2#...#HASHN#текст заметки");
                    return commandRequest;
                }

                String hash = whatWithMessage.substring(0, lastHash).toUpperCase();
                System.out.println("hash = " + hash);
                String message = whatWithMessage.substring(lastHash + 1);
                if (message == null || message.length() == 0) {
                    commandRequest.setType("ERROR");
                    commandRequest.setMessage("Ошибка при распознавании команды добавления заметки. Текст заметки не должен быть пустой.");
                    return commandRequest;
                }
                System.out.println("message = " + message);
                commandRequest.setType("ADD");
                commandRequest.setHash(hash);
                commandRequest.setMessage(message);

                break;
            case "HELP":
                commandRequest.setType("HELP");
                break;
            case "HASHS":
                String hashToFind = request.replace("HASHS#", "");
                System.out.println("hash=" + hashToFind);
                commandRequest.setType("HASHS");
                break;
            case "DEL":
                what = request.substring(4).toUpperCase();
                if (what.lastIndexOf("#") == what.length() - 1) {
                    what = what.substring(0, what.length() - 1);
                }
                System.out.println("what delete = " + what);
                commandRequest.setType("DEL");
                commandRequest.setHash(what);
                break;
            case "REM":
                break;
            case "GET":
                what = request.substring(4).toUpperCase();
                if (what.lastIndexOf("#") == what.length() - 1) {
                    what = what.substring(0, what.length() - 1);
                }
                System.out.println("what = " + what);
                commandRequest.setType("GET");
                commandRequest.setHash(what);
                commandRequest.setCnt(null);
                break;
            case "LAST":
                try {
                    int cnt = Integer.valueOf(request.substring(5));
                    System.out.println("cnt = " + cnt);
                    commandRequest.setType("LAST");
                    commandRequest.setCnt(String.valueOf(cnt));
                    commandRequest.setHash(null);
                }catch(NumberFormatException nfe){
                    commandRequest.setType("ERROR");
                    commandRequest.setMessage("Ошибка при распознавании команды LAST. Должно быть указано количество заметок. Например LAST#10");
                    return commandRequest;
                }
                break;
            default:
                what = request.substring(0).toUpperCase();
                if (what.lastIndexOf("#") == what.length() - 1) {
                    what = what.substring(0, what.length() - 1);
                }
                System.out.println("what = " + what);
                commandRequest.setType("GET");
                commandRequest.setHash(what);

        }


        return commandRequest;
    }
}
