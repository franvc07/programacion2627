package EJ_BOLETIN_4_1;

//Crear una clase Rectangulo con los atributos longitud y ancho, cada uno con un
//valor predeterminado igual a 1. Proporcionar los métodos set y get para los
//atributos longitud y ancho respectivamente. El metodo set debe verificar que
//longitud y ancho contengan números reales mayores que cero y menores que
//20. Además, proporcionar métodos que calculen el perímetro y el área del
//rectángulo
//Escribir un metodo main que solicite los datos de un rectángulo y muestre cual es
//su área y su perímetro. Probar a introducir un dato incorrecto (mayor o igual que
//20).



public class Ej_1_Rectangulo {
    private double longitud;
    private double ancho;

    public Ej_1_Rectangulo(){
        longitud = 1;
        ancho = 1;
    }
    public Ej_1_Rectangulo(double l, double a){
        longitud = l;
        ancho = a;
    }

    static void main() {
        Ej_1_Rectangulo r = new Ej_1_Rectangulo(3, 4);
        System.out.print(r);
    }



}
