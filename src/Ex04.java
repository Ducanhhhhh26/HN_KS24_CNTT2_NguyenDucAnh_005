import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Ex04 {
    static void main() {
            // nhap vao mot chuoi va luu vao map, sau do phan loai theo do cua tung tu trong
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập chuỗi: ");
        String input = sc.nextLine();
        input = input.trim().toLowerCase();
        String[] words = input.split(" ");
        Map<Integer, List<String>> map = new HashMap<>();
        for (String word : words) {
            int length = word.length();
            if (!map.containsKey(length)) {
                map.put(length, new java.util.ArrayList<>());
            }
            map.get(length).add(word);
        }
        for (Map.Entry<Integer, List<String>> entry : map.entrySet()) {
            System.out.print("Độ dài: " + entry.getKey());
            for (String word : entry.getValue()) {
                System.out.println("  " + word);
            }
        }
    }
}
