package function;

public class latihan1 {
static int luas(int p, int l) {
    return p * l;
}
static int keliling(int x, int y){
    return 2*(x+y);
}
static double Fahrenheit(double Celsius){
    return(Celsius * 9.0 / 5.0) + 32.0;
}
public static double Reamur(double celsius) {
    return celsius * 4.0 / 5.0;
}
public static double Kelvin(double celsius) {
    return celsius + 273.15;
}
public static void main(String[] args) {
    int lu = luas(4, 2);
    int ke = keliling(4, 2);
    System.out.println("Luas Persegi panjang = "+lu);
    System.out.println("Keliling Persegi Panjang = "+ke);
    double c = 25.0;
    System.out.println("Celcius = "+c);
    System.out.println("Fahrenheit = " + Fahrenheit(c));
    System.out.println("Reamur = " + Reamur(c));
    System.out.println("Kelvin = " + Kelvin(c));
}
}
