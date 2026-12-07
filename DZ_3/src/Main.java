import java.util.*;

public class Main {
    public static String metodRoley(List<String> roles, List<String> textLines) {
        Map<String, List<String>> roleLines = new LinkedHashMap<>();
        for (String role : roles) {
            roleLines.put(role, new ArrayList<>()); //добавляем к ролям сценарий
        }

        for (int i = 0; i < textLines.size(); i++) {
            String line = textLines.get(i);//проходим по элементам коллекции сценария
            int idx = line.indexOf(':');    //определения индекса строки со знаком ':'
            if (idx == -1) continue;        // пропуск строки без роли
            String role = line.substring(0, idx);   //извлекаем подстроку роли до двоеточие
            String text = line.substring(idx + 1);  //извлекаем подстроку после двоеточия
            if (!text.isEmpty() && text.charAt(0) == ' ') { //проверка есть ли текс после ':' если есть срезается лиг=шний пробел
                text = text.substring(1);
            }
            List<String> list = roleLines.get(role);
            if (list != null) { //проверка есть ли для роли группа
                list.add((i + 1) + ") " + text);
            }
        }

        StringBuilder sb = new StringBuilder();
        for (String role : roles) {
            sb.append(role).append(":\n");  //добавляем в конец строки переод на новую строку
            List<String> lines = roleLines.get(role);   //возвращаем значения ролей и записываем в переменную
            for (int k = 0; k < lines.size(); k++) {
                if (k > 0)
                {
                    sb.append("\n");//добавляем в конец строки переод на новую строку
                }
                sb.append(lines.get(k));    //нумерация реплик
            }
            sb.append("\n\n");  //двойной переход на новую строку
        }
        if (sb.length() >= 2) { //проверка пустая ли строка с ролью
            sb.setLength(sb.length() - 2);  //удаляем два последних перехода на новую строку
        }
        return sb.toString();   //возвращаем строку
    }
    public static void main(String[] args) {
        List<String> roles = List.of(
                "Городничий",
                "Аммос Федорович",
                "Артемий Филиппович",
                "Лука Лукич"
        );
        List<String> textLines = List.of(
                "Городничий: Я пригласил вас, господа, с тем, чтобы сообщить вам пренеприятное известие: к нам едет ревизор.",
                "Аммос Федорович: Как ревизор?",
                "Артемий Филиппович: Как ревизор?",
                "Городничий: Ревизор из Петербурга, инкогнито. И еще с секретным предписаньем.",
                "Аммос Федорович: Вот те на!",
                "Артемий Филиппович: Вот не было заботы, так подай!",
                "Лука Лукич: Господи боже! еще и с секретным предписаньем!"
        );
        System.out.println(metodRoley(roles, textLines));
    }
}