package clases;

import java.util.ArrayList;
import java.util.Random;

public class CuentaBancaria {
    private double saldo;
    private Persona titular;
    private int numeroCuenta;

    private static ArrayList<CuentaBancaria> listaDeCuentasBancarias = new ArrayList<>();

    //Constructor
    public CuentaBancaria( double saldo, Persona titular){
        this.saldo = saldo;
        this.titular = titular;
        this.numeroCuenta = GenerarNumeroCuenta();
        listaDeCuentasBancarias.add(this);
    }

        //Getters y Setter
    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public Persona getTitular() {
        return titular;
    }

    public void setTitular(Persona titular) {
        this.titular = titular;
    }

    public int getNumeroCuenta() {
        return numeroCuenta;
    }


    // Generar numero de cuenta de 6 digitos
    private int GenerarNumeroCuenta(){
        Random random = new Random();
        int numeroCuenta = 100000 + random.nextInt(90000);
        return numeroCuenta;
    }

    // Metodos de deposito, retiro y desplegar informacion

    public void depositar(double monto){
        if (monto > 0){
            saldo += monto;
            System.out.println("Deposito realizado de forma exitosa, por el monto de $" + monto);
        }else{
            System.out.println("El monto no es valido para depositar");
        }
    }    

    public void retirar( double monto){
        if (monto >0 && monto < saldo){
            saldo -= monto;
            System.out.println("Retiro dealizado de forma exitosa, por el monto de $" + monto);
        }else if (monto < saldo){
            System.out.println("Fondos insificiente");
        }else{
            System.out.println("Monto no valido para retiro");
        }
    }

    // Metodo para mostrar la informacion 
    public void despliegaInformacion(){
        System.out.println("Numero de cuenta: " + numeroCuenta);
        System.out.println("Titular: " + titular.getNombre() + " edad: "+ titular.getEdad() );
        System.out.println("Saldo de la cuenta: " + saldo);

    }

    //Metodo para mostrar la informacion de todas las cuentas bancarias
    public static void imprimeInformacionDeTodasLasCuentas(){
        for (CuentaBancaria cuenta : listaDeCuentasBancarias){
            cuenta.despliegaInformacion();
        }
        System.out.println("------------------------");
    }
}
