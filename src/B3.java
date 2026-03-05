import java.util.*;

public class B3 {
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();

        System.out.print("Nhập vào biểu thức (nhập chuỗi): ");
        String s = sc.nextLine();
        int sign = 1;

        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);

            if(c == '+'){
                sign = 1;
            }else if (c == '-'){
                sign = -1;
            }else {
                int num = c - '0';
                num = num * sign;
                System.out.println(num);
                stack.push(num);
            }

        }
        int  sum = 0;
        for (int n : stack){
            sum += n;
        }

        System.out.println("Giá trị của biểu thức: " + sum);
    }
}
