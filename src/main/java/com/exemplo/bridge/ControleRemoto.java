package com.exemplo.bridge;

public class ControleRemoto {
    protected Dispositivo dispositivo;

    public ControleRemoto(Dispositivo dispositivo) {
        this.dispositivo = dispositivo;
    }

    public void ligar() { dispositivo.ligar(); }
    public void desligar() { dispositivo.desligar(); }
    public void aumentarVolume() {
        dispositivo.setVolume(dispositivo.getVolume() + 1);
    }
    public void diminuirVolume() {
        dispositivo.setVolume(dispositivo.getVolume() - 1);
    }
}
