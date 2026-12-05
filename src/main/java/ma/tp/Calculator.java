package ma.tp;
public class Calculator {
    public int add(int a, int b) { return a + b; }
    public int subtract(int a, int b) { return a - b; }
    public static void main(String[] args) {
        System.out.println("Resultat : " + new Calculator().add(2, 3));
    }
}
