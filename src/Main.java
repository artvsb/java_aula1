public class Main {
    public static void main (String[] args) {
//
//        int hora = 15;
//        int qtd = 40;
//        int sem = 4;
//        double sal;
//
//        sal = (hora * qtd) * sem;
//
//        // System.out.println("Seu salário é " + sal); digite sout + ENTER:
//        System.out.println();

        // -----------------------------------------------------------
//
//        int n1 = 600;
//        int n2 = 77;
//
//        if (n1 > n2) {
//            System.out.println("O primeiro número é maior que o segundo.");
//        } else if (n1 < n2) {
//            System.out.println("O segundo número é maior que o primeiro.");
//        } else {
//            System.out.println("Os números são iguais.");
//        }

//
        // ---------------------------------------------------------
//
        int sal = 1900;
        double n1 = sal * 0.95;
        double n2 = sal * 0.9;
        double n3 = sal * 0.8;

        if (sal <= 900) {
            System.out.println("Você é isento");
        } else if (sal > 900 && sal <= 1500) {
            System.out.println("Seu salário sofrerá um desconto de 5% e será igual a " + n1);
        } else if (sal > 1500 && sal <= 2500) {
            System.out.println("Seu salário sofrerá um desconto de 10% e será igual a " + n2);
        } else {
            System.out.println("Seu salário sofrerá um desconto de 20% e será igual a " + n3);
        }
    }
}