/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.validadordeiban;

/**
 *
 *@author Aleja.B.L <alejandra.barreto.lamela@colexio-karbo.com>
 */

import java.math.BigInteger;
import javax.swing.JOptionPane;

/**
=======================================================================================================
 * A) Esta va a ser la clase principal donde se gestiona la interacción con el usuario mediante ventanas
 * emergentes (JOptionPane) para validar números IBAN españoles.
 *=======================================================================================================
 */
public class ValidadordeIBan {

    /**
     * Aqui comienza a ejecutarse el programa donde mostrara los cuadros de diálogo para que 
     *el usuario inserte su IBAN, informar si es correcto o incorrecto y preguntar si se desea continuar.
     *
     * @param args Argumentos de línea de comandos.
     */
    public static void main(String[] args) {
        Validador validador = new Validador();
        int respuesta;

   