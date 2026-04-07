package com.exemplo.bridge;

public class ControleAvancado extends ControleRemoto {

    public ControleAvancado(Dispositivo dispositivo) {
        super(dispositivo);
    }

    public void mutar() {
        dispositivo.setVolume(0);
    }
}
