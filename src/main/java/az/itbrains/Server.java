package az.itbrains;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;

public class Server {
    static final List<Student> students = new ArrayList<>();
    static final Deque<Student> queue = new ArrayDeque<>();
    static final List<Set<Student>> hobbies = new ArrayList<>();

    public static void main(String[] args) throws IOException {
        String data = "Azra,Shukurova,101,5164A1,95;Hafize,Lezgiyeva,102,5164A1,96;Busra,Huseynova,103,5162A1,91;"
                + "Azra,Qedirova,104,5164A1,99;Murad,Aliyev,105,5162A1,84;Leyla,Mammadova,106,5163A2,88;"
                + "Elnur,Karimov,107,5163A2,77;Zeliha,Rzayeva,108,5165A1,93;Kamran,Jafarov,109,5165A1,82;"
                + "Fidan,Ismayilova,110,5162A2,90;Kamran,Jafarov,111,5165A1,80;Fidan,Haciyeva,112,5162A2,90;"
                + "Fidan,Haciyeva,113,5162A1,95;Murad,Quliyev,114,5162A1,80;Azerina,Qedirova,115,5164A1,87";
        for (String row : data.split(";")) {
            String[] p = row.split(",");
            students.add(new Student(p[0], p[1], Integer.parseInt(p[2]), p[3], Integer.parseInt(p[4])));
        }
        for (int i = 0; i < 6; i++) {
            hobbies.add(new LinkedHashSet<>());
        }

        // 127.0.0.1 - yalniz oz komputerinden acilir
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 8080), 0);
        server.createContext("/api", Server::api);
        server.createContext("/", Server::file);
        server.start();
        System.out.println("Server isleyir: http://localhost:8080");
    }

    static void api(HttpExchange ex) throws IOException {
        Map<String, String> q = new HashMap<>();
        String raw = ex.getRequestURI().getRawQuery();
        if (raw != null) {
            for (String pair : raw.split("&")) {
                String[] kv = pair.split("=", 2);
                q.put(kv[0], kv.length > 1 ? URLDecoder.decode(kv[1], StandardCharsets.UTF_8) : "");
            }
        }
        String message = ex.getRequestMethod().equals("POST") ? action(q) : "";
        send(ex, 200, "application/json", "{\"message\":" + text(message) + ",\"state\":" + state() + "}");
    }

    static String action(Map<String, String> q) {
        String a = q.getOrDefault("a", "");
        if (a.equals("fill")) {
            queue.clear();
            queue.addAll(students);
            return "Bütün tələbələr növbəyə yazıldı.";
        }
        if (a.equals("next")) {
            Student first = queue.poll();
            return first == null ? "Növbə boşdur." : "İmtahana getdi: " + full(first);
        }

        Student s = students.stream()
                .filter(x -> String.valueOf(x.id).equals(q.get("id")))
                .findFirst().orElse(null);
        if (s == null) {
            return "Tələbə tapılmadı.";
        }
        switch (a) {
            case "info":
                return full(s) + ": qrup " + s.groupName + ", bal " + s.grade;
            case "group": {
                String next = switch (s.groupName) {
                    case "5164A1" -> "5164A2";
                    case "5164A2" -> "5164A1";
                    default -> q.getOrDefault("group", "").trim();
                };
                if (next.isEmpty()) {
                    return "Yeni qrupun adını yazın.";
                }
                s.groupName = next;
                return full(s) + " indi " + next + " qrupundadır.";
            }
            case "add":
                if (queue.contains(s)) {
                    return full(s) + " artıq növbədədir.";
                }
                queue.add(s);
                return full(s) + " növbəyə əlavə olundu.";
            case "join":
            case "leave": {
                String h = q.getOrDefault("hobby", "");
                if (!h.matches("[0-5]")) {
                    return "Belə hobbi yoxdur.";
                }
                Set<Student> set = hobbies.get(Integer.parseInt(h));
                if (a.equals("join")) {
                    return set.add(s) ? full(s) + " əlavə olundu." : full(s) + " artıq bu hobbidədir.";
                }
                return set.remove(s) ? full(s) + " silindi." : full(s) + " bu hobbidə deyil.";
            }
            default:
                return "Naməlum əməliyyat.";
        }
    }

    static String full(Student s) {
        return s.name + " " + s.surname;
    }

    static String text(String s) {
        return "\"" + s.replace("\\", "\\\\").replace("\"", "\\\"").replaceAll("\\p{Cntrl}", " ") + "\"";
    }

    static String ids(Collection<Student> list) {
        return list.stream().map(s -> String.valueOf(s.id)).collect(Collectors.joining(",", "[", "]"));
    }

    static String state() {
        String all = students.stream()
                .map(s -> "{\"id\":" + s.id + ",\"name\":" + text(s.name) + ",\"surname\":" + text(s.surname)
                        + ",\"group\":" + text(s.groupName) + ",\"grade\":" + s.grade + "}")
                .collect(Collectors.joining(",", "[", "]"));
        String h = hobbies.stream().map(Server::ids).collect(Collectors.joining(",", "[", "]"));
        return "{\"students\":" + all + ",\"queue\":" + ids(queue) + ",\"hobbies\":" + h + "}";
    }

    static void file(HttpExchange ex) throws IOException {
        String name = ex.getRequestURI().getPath();
        if (name.equals("/")) {
            name = "/index.html";
        }
        String type = switch (name) {
            case "/index.html" -> "text/html";
            case "/style.css" -> "text/css";
            case "/script.js" -> "text/javascript";
            default -> null;
        };
        Path path = Path.of("web" + name);
        if (type == null || !Files.exists(path)) {
            send(ex, 404, "text/plain", "Tapilmadi. web qovlugu layihenin icinde olmalidir.");
            return;
        }
        send(ex, 200, type, Files.readString(path));
    }

    static void send(HttpExchange ex, int code, String type, String body) throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type", type + "; charset=utf-8");
        ex.sendResponseHeaders(code, bytes.length);
        ex.getResponseBody().write(bytes);
        ex.close();
    }
}
