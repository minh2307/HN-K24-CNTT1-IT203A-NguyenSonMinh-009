import javax.print.DocFlavor;
import java.sql.SQLOutput;
import java.util.*;

public class B2 {
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Nhập số một chuỗi chữa nhiều email(các email cách nhau bởi dấu ;): ");
        String string = sc.nextLine();

        if(string.equals(" ")){
            System.out.println("Lỗi: chuỗi không hợp lệ");
        }

        List<String> listEmail = Arrays.asList(string.split(";"));

        Map<Integer, String> mapEmail = new HashMap<>();
        int key = 1;

        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9+.]+$";
        for(String list1 : listEmail){
            if(list1.matches(regex)){
              mapEmail.put(key++, list1);
            }
        }


        int n = listEmail.size()-mapEmail.size();
        System.out.println("====KẾT QUẢ====");
        System.out.println("Tổng số email nhập vào: " + listEmail.size());
        System.out.println("Số email hợp lệ: " + mapEmail.size());
        System.out.println("Số email không hợp lệ: " + n);

        System.out.println("Email được sắp xếp theo alphabet: ");
        for (Map.Entry<Integer, String> entry : mapEmail.entrySet()){
            System.out.println(entry.getValue());
        }
    }
}

/*
nguyenvana@gmail.com;abc@yahoo.com;abc@@gmail.com;;test@domain;tranb@fpt.edu.vn;nguyenvana@gmail.com

*/