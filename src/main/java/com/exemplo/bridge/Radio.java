package com.exemplo.bridge;

public class Radio implements Dispositivo {
    private boolean ligado = false;
    private int volume = 5;

    public boolean isLigado() { return ligado; }
    public void ligar() { ligado = true; }
    public void desligar() { ligado = false; }
    public int getVolume() { return volume; }
    public void setVolume(int volume) { this.volume = volume; }
}
