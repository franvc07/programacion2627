package EJ_BOLETIN;

//Realizar un programa que permita gestionar el saldo de una cuenta corriente. Una
//vez introducido el saldo inicial, se mostrará un menú que permitirá efectuar las
//siguientes operaciones:
//1. Hacer un reintegro, se pedirá la cantidad a retirar.
//2. Hacer un ingreso, se pedirá la cantidad a ingresar.
//3. Consultar el saldo y el número de reintegros e ingresos
//realizados.
//4. Finalizar las operaciones. Debe confirmar si realmente desea
//salir e informar del saldo al final de todas las operaciones.
//Debe realizarse una clase Cuenta y la clase Principal.


public class cuentaCorriente {
    private double saldo;
    private double contIngreso;
    private double contReintegro;

    public cuentaCorriente(double saldo){
        this.saldo = saldo;
        saldo = 33000000;
        contIngreso = 0;
        contReintegro = 0;
    }

    public double retirarSaldo(){

    }

}
