import java.util.*;

public class B1 {
    public static Scanner sc = new Scanner(System.in);

    public static double sumProduct(List<Double> lists) {
        double sum = 0;
        for(Double price : lists){
            System.out.println(price);
            sum += price;
        }

        System.out.println("Tổng giá trị hành hoá: " + sum + "VND");

        return sum;
    }

    public  static void avgPriceProduct(int size,double sum){
        double avg = sum/size;
        System.out.println("Giá trung bình: "+avg+" VND");
    }

    public static void listSet (List<Double> lists){
        Set<Double> listsSet = new HashSet<>();

        for (Double price : lists){
            listsSet.add(price);
        }

        System.out.println("Danh sách giá sau khi loại bỏ trùng lặp");
        for (Double price : listsSet){
            System.out.println(price);
        }

        System.out.println("Số mức giá khác nhau: "+listsSet.size());
    }

    public static void main(String[] args) {
        System.out.print("Nhập số lượng phần tử: ");
        int n = sc.nextInt();
        sc.nextLine();

        if(n<=0){
            System.out.println("Lỗi: Số sản phẩm phải >0.");
            return;
        }

        List<Double> lists = new ArrayList<>();

        for(int i=0; i<n; i++){
            System.out.printf("Nhập giá sản phẩm thứ %d: ", i+1);
            double price = sc.nextDouble();
            sc.nextLine();
            lists.add(price);
        }

        System.out.println("======KẾT QUẢ======");
        double sum = sumProduct(lists);
        avgPriceProduct(lists.size(), sum);

        int countLeft = 0;
        int countRigth = 0;
        for(Double price : lists){
            if(price > 1000000){
                countRigth += 1;
            } else if (price <100000) {
                countLeft += 1;
            }
        }

        System.out.printf("Số sản phẩm có giá > 1.000.000: %d\n", countRigth);
        System.out.printf("Số sản phẩm có giá < 100.000: %d\n", countLeft);

        listSet(lists);



    }
}