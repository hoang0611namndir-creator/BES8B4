//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(3, 4);
        Rectangle r2 = new Rectangle(5, 2);
        Rectangle r3 = new Rectangle(4.5, 3.5);

        Rectangle[] rectangles = {r1, r2, r3};

        System.out.println("Danh sách hình chữ nhật:");
        for (int i = 0; i < rectangles.length; i++) {
            System.out.println("R" + (i + 1) + ": " + rectangles[i]);
        }

        double maxArea = rectangles[0].getArea();

        for (int i = 1; i < rectangles.length; i++) {
            if (rectangles[i].getArea() > maxArea) {
                maxArea = rectangles[i].getArea();
            }
        }

        int count = 0;
        Rectangle largest = null;

        for (Rectangle r : rectangles) {
            if (r.getArea() == maxArea) {
                count++;
                largest = r;
            }
        }

        System.out.println("\nDiện tích lớn nhất: " + maxArea);

        if (count == 1) {
            System.out.println("Hình có diện tích lớn nhất:");
            System.out.println(largest);
        } else {
            System.out.println("Có " + count +
                    " hình chữ nhật cùng có diện tích lớn nhất.");
        }
    }
}