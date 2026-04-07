package com.exemplo.bridge;

public class Main {
    public static void main(String[] args) {
        Dispositivo tv = new TV();
        ControleRemoto controle = new ControleAvancado(tv);

        controle.ligar();
        controle.aumentarVolume();

        System.out.println("TV ligada: " + tv.isLigado());
        System.out.println("Volume: " + tv.getVolume());
    }
}
