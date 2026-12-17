package EJ_BOLETIN_4_1;

public class Maquina {

    public static final int MAx_DEPOSITO_CAFE =50;
    public static final int MAx_DEPOSITO_LECHE =50;
    public static final int MAx_DEPOSITO_VASOS =60;

    public static final int MAx_DEPOSITO_LECHE =50;
    public static final int MAx_DEPOSITO_LECHE =50;
    public static final int MAx_DEPOSITO_LECHE =50;



    private int depositoCafe;
        private int depositoLeche;
        private int depositoVasos;
        private double monedero;

private double saldo;

//Constructor que asigna un saldo por defecto
    public Maquina(){
        this.saldo = 20;
    }

    /**
     * Constructor que asigna el saldo de la maquina
     * @param saldo dinero con el que se inicializa la maquina
     */
    public Maquina(double saldo){
        this.saldo = saldo;
    }

}
