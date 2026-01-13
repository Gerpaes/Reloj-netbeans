/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exra2metodos;


import com.mycompany.pruebas.numbers_between2;

/**
 *
 * @author perut
 */
public class RelojDigital3 {

    public static void main(String[] args) {
        int[] reloj = new int[4];
        int opc;
        iniciarReloj(reloj);
        do {
            mostrarReloj(reloj);
            opc = menu();
            switch (opc) {
                case 1:
                    adelantarHora(reloj);
                    break;
                case 2:
                    retrasarHora(reloj);
                    break;
                case 3:
                    adelantarMinuto(reloj);
                    break;
                case 4:
                    retrasarMinuto(reloj);
                    break;

            }

        } while (opc != 0);
    }

    public static int menu() {
        System.out.println("Bienvenido al programa Reloj");
        System.out.println("1.Adelar un Hora");
        System.out.println("2.Atrasar una Hora");
        System.out.println("3.Adelantar un Minuto");
        System.out.println("4.Atrasar un Minuto");
        System.out.println("0.Salir");

        return numbers_between2.askForNumberBetween(0, 4, "Elige una opción (0-4):");
    }

    public static void mostrarReloj(int[] reloj) {
        System.out.println("" + reloj[0] + reloj[1] + ":" + reloj[2] + reloj[3]);
    }

    public static void iniciarReloj(int[] reloj) {
        for (int i = 0; i < reloj.length; i++) {
            reloj[i] = 0;
        }
    }

    public static void adelantarHora(int[] r) {
        if (r[1] == 9) {
            r[1] = 0;// basic
            r[0]++;// basic

        } else if (r[0] == 2 && r[1] == 3) {
            r[0] = 0;
            r[1] = 0;

        } else {
            r[1]++;// basic

        }
    }

    private static void retrasarHora(int[] r) {
        if (r[0] == 0 && r[1] == 0) {
            r[0] = 2;
            r[1] = 3;

        } else if (r[1] == 0 && r[0] == 2) {
            r[0] = 1;
            r[1] = 9;
        } else if (r[1] == 0 && r[0] == 1) {
            r[0] = 0;
            r[1] = 9;

        } else {

            r[1]--;
        }
    }

    private static void adelantarMinuto(int[] r) {
        if (r[0] == 2 && r[1] == 3 && r[3] == 9 && r[2] == 5) {
            r[0] = 0;
            r[1] = 0;
            r[2] = 0;
            r[3] = 0;

        } else if (r[3] == 9 && r[2] == 5) {
            r[3] = 0;
            r[2] = 0;

            if (r[1] == 9) {
                r[1] = 0;
                r[0]++;
            } else {
                r[1]++;
            }

        } else if (r[3] == 9) {
            r[3] = 0;
            r[2]++;

        } else {
            r[3]++;
        }

    }

    private static void retrasarMinuto(int[] r) {
        if (r[0] == 0 && r[1] == 0 && r[2] == 0 && r[3] == 0) {
            r[0] = 2;
            r[1] = 3;
            r[2] = 5;
            r[3] = 9;

        } else if (r[3] == 0 && r[2] > 0) {
            r[3] = 9;
            r[2]--;
        } else if (r[3] == 0 && r[2] == 0) {
            r[2] = 5;
            r[3] = 9;
            if (r[1] == 0) {
                r[1] = 9;
                r[0]--;

            } else {
                r[1]--;
            }
        } else {

            r[3]--;
        }
    }
}
