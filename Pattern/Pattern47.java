package Pattern;

public class Pattern47 {

    public static void main(String[] args) {

        for(int i = 1; i <= 5; i++) {

            for(char ch = 'A'; ch < 'A' + i; ch++) {
                System.out.print(ch);
            }

            System.out.println();
        }

        for(int i = 4; i >= 1; i--) {

            for(char ch = 'A'; ch < 'A' + i; ch++) {
                System.out.print(ch);
            }

            System.out.println();
        }
    }
}
