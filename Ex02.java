import java.util.HashMap;
import java.util.Scanner;

public class Ex02 {
    public static void main(String[] args) {
        HashMap<String, String> drugs = new HashMap<>();
        drugs.put("T01", "Paracetamol");
        drugs.put("T02", "Ibuprofen");
        drugs.put("T03", "Vitamin A");
        drugs.put("T04", "Vitamin B");
        drugs.put("T05", "Vitamin C");
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập mã thuốc: ");
        String code = sc.nextLine();
        if (drugs.containsKey(code)) {
            System.out.println("Tên thuốc: " + drugs.get(code));
        } else {
            System.out.println("Thuốc không tồn tại");
        }
        sc.close();
    }
}