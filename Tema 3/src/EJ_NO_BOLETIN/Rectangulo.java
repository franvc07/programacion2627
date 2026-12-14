package EJ_NO_BOLETIN;

public class Rectangulo {
    private double longitud;
    private double ancho;

    public Rectangulo(){
        longitud = 1;
        ancho = 1;
    }
    public Rectangulo(double l, double a){
        longitud = l;
        ancho = a;
    }

    static void main() {
        Rectangulo r = new Rectangulo(3, 4);
        System.out.print(r);
    }



}
