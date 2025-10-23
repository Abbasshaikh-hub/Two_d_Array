import java.util.*;
public class TwoDArrays {
    static void main() {
        System.out.println("Enter your rows and cols : ");
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();

        int [][] numbers = new int[rows][cols];

        //input
        //rows
        System.out.println("Enter your numbers : ");
        for (int i=0; i<rows; i++) {
            //columns
            for (int j=0; j<cols; j++) {
                numbers[i][j] = sc.nextInt();
            }
        }

        System.out.println("Find you number : ");
        int x = sc.nextInt();

        for (int i=0; i<rows; i++) {
            for (int j=0; j<cols; j++) {
                if (numbers[i][j] == x) {
                    System.out.println("x found at location (" + i + "," + j + ")");
                }
            }
        }


    }
}