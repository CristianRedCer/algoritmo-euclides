public class Euclides {

    public static int mcd(int a, int b) {
        int resto;
        while (b != 0) {
            resto = a % b;
            a = b;
            b = resto;
        }
        return a;
    }

    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Uso: java Euclides <numero1> <numero2>");
            return;
        }
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        System.out.println("El mcd de " + a + " y " + b + " es " + mcd(a, b));
    }
}
