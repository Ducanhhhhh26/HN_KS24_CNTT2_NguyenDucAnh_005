import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Ex01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so luong don hang: ");
        int n;
        try {
            n = sc.nextInt();
        } catch (Exception e) {
            System.out.println("Gia tri khong hop le. Ket thuc chuong trinh.");
            sc.close();
            return;
        }
        sc.nextLine();

        if (n <= 0) {
            System.out.println("So luong don hang khong hop le.");
            sc.close();
            return;
        }

        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            Integer value = null;
            while (value == null) {
                System.out.print("Nhap gia tri so cho don hang thu " + (i + 1) + ": ");
                try {
                    value = Integer.parseInt(sc.nextLine().trim());
                } catch (NumberFormatException ex) {
                    System.out.println("Vui long nhap mot so nguyen hop le.");
                }
            }
            list.add(value);
        }

        System.out.println("Danh sach don hang vua nhap: " + list);

        // Cau 1a: Tim min va max (so nguyen)
        int min = list.get(0);
        int max = list.get(0);
        for (int v : list) {
            if (v < min) min = v;
            if (v > max) max = v;
        }
        System.out.println("Min: " + min);
        System.out.println("Max: " + max);

        // Cau 1b: Tong va trung binh
        int sum = 0;
        for (int v : list) sum += v;
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + (double) sum / list.size());

        // Cau 1c: Danh sach khong trung lap, sap xep giam dan
        List<Integer> uniqueList = new ArrayList<>();
        Set<Integer> seen = new HashSet<>();
        for (int v : list) {
            if (!seen.contains(v)) {
                seen.add(v);
                uniqueList.add(v);
            }
        }
        Collections.sort(uniqueList, Collections.reverseOrder());
        System.out.println("Unique (Desc): " + uniqueList);

        // Cau 1d: Dem so don hang >= 50
        int count = 0;
        for (int v : list) {
            if (v >= 50) count++;
        }
        System.out.println("Express : " + count);

        sc.close();
    }
}
