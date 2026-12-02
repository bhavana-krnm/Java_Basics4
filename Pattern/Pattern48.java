package Pattern;

public class Pattern48 {

    public static void main(String[] args) {

        for(int i = 1; i <= 5; i++) {

            for(int s = 1; s <= 5 - i; s++) {
                System.out.print(" ");
            }

            int num = i;

            for(int j = 1; j <= i; j++) {
                System.out.print(num++);
            }

            num -= 2;

            for(int j = 1; j < i; j++) {
                System.out.print(num--);
            }

            System.out.println();
        }
    }
}