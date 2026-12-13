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

           do {
//==================== 1. Ventana emergente para pedir el IBAN al usuario =================================
            String iban = JOptionPane.showInputDialog(
                    null,
                    "Introduce el número IBAN español a comprobar:",
                    "Validador de IBAN",
                    JOptionPane.QUESTION_MESSAGE
            );

// ================= Si el usuario pulsa "Cancelar" o cierra la ventana (X), se sale del programa ===============
            if (iban == null) {
                break;
            }

//==================== 2. Aqui se comprueba el IBAN y mostramos el resultado en una ventana emergente ====================
            if (validador.esValido(iban)) {
                JOptionPane.showMessageDialog( //==== creador de la ventana ===========
                        null,
                        "El número IBAN introducido es CORRECTO.",
                        "Resultado de la validación",
                        JOptionPane.INFORMATION_MESSAGE
                );
            } else {
                JOptionPane.showMessageDialog(
                        null,
                        "El número IBAN introducido es INCORRECTO.\nRevisa el formato o los dígitos de control.",
                        "Resultado de la validación",
                        JOptionPane.ERROR_MESSAGE
                );
            }

//================= 3. Ventana con botones Sí / No que le pregunta al usuario si desea continuar ==================
            respuesta = JOptionPane.showConfirmDialog(
                    null,
                    "¿Deseas validar otro número IBAN?",
                    "Continuar",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
            );

        } while (respuesta == JOptionPane.YES_OPTION);

        JOptionPane.showMessageDialog(
                null,
                "Programa finalizado.",
                "Validador de IBAN",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
       JOptionPane.showMessageDialog(
                null,
                "Programa finalizado.",
                "Validador de IBAN",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}

/**
 * B) Clase que sera la encargada de comprobar si un código IBAN de España es válido
 * según el estándar internacional (Módulo 97= ISO7064, que sera la encargada de hacer el calculo matematico
 * estandar a nivel internacional que se utilizan en los bancos).
 */
class Validador {

    /**
     * Comprueba si el IBAN tiene formato español (ES + 22 dígitos)
     * y si sus dígitos de control son los correctos.
     *
     * @param iban El número IBAN introducido por el usuario.
     * @return true si el IBAN es válido, false si no lo es.
     */
    public boolean esValido(String iban) {
        if (iban == null) {
            return false;
        }

//===================== 1. Quitamos espacios y pasamos a mayúsculas ==============
        iban = iban.replace(" ", "").toUpperCase();

/*==================== 2. Se Comprueba que se empiece por ES y tenga 22 números detrás
 * (24 caracteres en total)
 * ===================================================================================
 */
        if (!iban.matches("^ES\\d{22}$")) {
            return false;
        }

//================== 3.Pasamos los 4 primeros caracteres (ej. ES91) al final============
        String reordenado = iban.substring(4) + iban.substring(0, 4);

 //========== 4. Se Sustituye la 'E' por 14 y 'S' por 28 (valores estándar ISO) ==============
        String numerico = reordenado.replace("E", "14").replace("S", "28");

//=========== 5. Dividimos entre 97; si el resto es 1, el IBAN es válido
        BigInteger numero = new BigInteger(numerico);
        return numero.mod(new BigInteger("97")).intValue() == 1;
    }
}