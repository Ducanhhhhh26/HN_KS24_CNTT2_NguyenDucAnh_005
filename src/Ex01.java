import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ex01 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so luong don hang: ");
        int n = sc.nextInt();
        sc.nextLine();
        List<String> list = new ArrayList<>();
        if(n <= 0) {
            System.out.println("So luong don hang khong hop le.");
            sc.close();
            return;
        }
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap gia tri cho don hang thu " + (i + 1) + ": ");
            String input = sc.nextLine();
            list.add(input);
        }
        System.out.print("Danh sach don hang vua nhap: " + list);
        // Cau 1a:
        String min = list.get(0);
        String max = list.get(0);
        for (String s : list) {
            if (s.compareTo(min) < 0) {
                min = s;
            }
            if (s.compareTo(max) > 0) {
                max = s;
            }
        }
        System.out.println("\nMin: " + min);
        System.out.println("Max: " + max);
        // Cau 1b:
        int sum = 0;
        for (String s : list) {
                sum += Integer.parseInt(s);
        }
        System.out.println("Sum: " + sum);
        if (n > 0) {
            System.out.println("Avarage: " + (double) sum / n);
        } else {
            System.out.println("Khong the tinh trung binh cong do so luong phan tu la 0.");
        }
        // cau 1c:
        List<String> uniqueList = new ArrayList<>();
        for (String s : list) {
            if (!uniqueList.contains(s)) {
                uniqueList.add(s);
            }
        }
        uniqueList.sort((a, b) -> b.compareTo(a));
        System.out.println("Unique (Desc): " + uniqueList);

        // cau 1d:
        int count = 0;
        for (String s : list) {
            if (Integer.parseInt(s) >= 50) {
                count++;
            }
        }
        System.out.println("Express : " + count);
    }
}
