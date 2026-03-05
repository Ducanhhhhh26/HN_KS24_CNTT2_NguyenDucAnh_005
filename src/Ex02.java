import java.util.Map;
import java.util.Scanner;

public class Ex02 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập danh mục: ");
        String input = sc.nextLine();
        input = input.trim().toLowerCase();
        if (input.isBlank()) {
            System.out.println("Chuoi khong hop le");
            return;
        }
        String[] items = input.split(",");
        Map<String, Integer> map = new java.util.HashMap<>();
        for (String item : items) {
            item = item.trim();
            if (map.containsKey(item)) {
                map.put(item, map.get(item) + 1);
            } else {
                map.put(item, 1);
            }
        }
        for (String key : map.keySet()) {
            System.out.println(key + " : " + map.get(key) + " lần");
        }
        // tim kiem danh muc va in ra so lan xuat hien
        System.out.println("Nhập danh mục cần tìm: ");
        String search = sc.nextLine();
        search = search.trim().toLowerCase();
        if (map.containsKey(search)) {
            System.out.println("seach" + search + " xuất hiện " + map.get(search) + " lần");
        } else {
            System.out.println(search + " không xuất hiện trong danh mục");
        }
    }
}
