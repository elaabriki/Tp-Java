public class Elaa {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        String nom = "elaa";
        int age = 21;
        double moy = 16.5;

        System.out.println("le nom est " + nom);
        System.out.println("le age est " + age);
        System.out.println("le moyenne est " + Math.round(moy));
        double myDouble = age;
        System.out.println(age);
        System.out.println(myDouble);

        int myInt = (int) moy;

        System.out.println(myDouble);
        System.out.println(myInt);
        int x = 12;
        int y = 14;
        System.out.println(x);
        System.out.println(y);
        System.out.println(x + y);
        System.out.println(x - y);
        System.out.println(x * y);
        System.out.println(x / y);
        System.out.println(x % y);
        String txt = nom;
        System.out.println("The length of the txt string is: " + txt.length());
        System.out.println(txt.charAt(0));
        System.out.println(txt.toUpperCase());
        System.out.println(txt.indexOf("a"));
        if (moy >= 10) {
            System.out.println("admis");

        } else if (moy >= 15) {
            System.out.println("admis avec mention");
        } else {
            System.out.println("non admis");
        }

        String mot = "mariem";
        System.out.println(mot);
        while (mot == nom) {
            System.out.println("bravo!");


        }
        {

            System.out.println("incorrect,reessayez!");

        }


        for (int i = 1; i < age; i++) {
            System.out.println(i);
        }
        for (int i = 1; i <= 3; i++) {

            System.out.println("*****");

        }
    }


}








