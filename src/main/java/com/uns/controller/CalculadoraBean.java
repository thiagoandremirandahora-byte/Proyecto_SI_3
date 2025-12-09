package com.uns.controller;

import jakarta.enterprise.context.RequestScoped; // Usamos Request porque no necesitamos guardar estado al cambiar de pagina
import jakarta.inject.Named;
import java.io.Serializable;

@Named
@RequestScoped
public class CalculadoraBean implements Serializable {
    
    private double num1;
    private double num2;
    private double resultado;

    public void sumar() { resultado = num1 + num2; }
    public void restar() { resultado = num1 - num2; }
    public void multiplicar() { resultado = num1 * num2; }
    public void dividir() { 
        if(num2 != 0) resultado = num1 / num2; 
        else resultado = 0; 
    }

    // Getters y Setters
    public double getNum1() { return num1; }
    public void setNum1(double num1) { this.num1 = num1; }
    public double getNum2() { return num2; }
    public void setNum2(double num2) { this.num2 = num2; }
    public double getResultado() { return resultado; }
    public void setResultado(double resultado) { this.resultado = resultado; }
}