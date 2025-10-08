//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //varags
        // System.out.println(getSum(1, 3, 4, 5));

        String[] arrayes = {"Aidana", "Adina", "Sezim", "Aziza", "Meerim"};
        System.out.println("Hello");
        for (String nam : arrayes) {
            System.out.println(nam + " is java developer");
        }
    }

    /** public static int getSum(int... num) {
     int sum = 0;
     for (int i = 0; i < num.length; i++) {
     sum += num[i];
     }
     return sum;
     }**/


}