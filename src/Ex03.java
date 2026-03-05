import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Ex03 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập biểu thức: ");
        String input = sc.nextLine();
        Map<Character, Character> map = new HashMap<>();
        map.put(')', '(');
        map.put('}', '{');
        map.put(']', '[');
        java.util.Stack<Character> stack = new java.util.Stack<>();
        for (char c : input.toCharArray()) {
            if (map.containsValue(c)) {
                stack.push(c);
            } else if (map.containsKey(c)) {
                if (stack.isEmpty() || stack.pop() != map.get(c)) {
                    System.out.println("Biểu thức không hợp lệ");
                    return;
                }
            }
        }
        if (stack.isEmpty()) {
            System.out.println("Biểu thức hợp lệ");
        } else {
            System.out.println("Biểu thức không hợp lệ");
        }
    }
}
