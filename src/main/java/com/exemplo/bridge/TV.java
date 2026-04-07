package com.exemplo.bridge;

public class TV implements Dispositivo {
    private boolean ligado = false;
    private int volume = 10;

    public boolean isLigado() { return ligado; }
    public void ligar() { ligado = true; }
    public void desligar() { ligado = false; }
    public int getVolume() { return volume; }
    public void setVolume(int volume) { this.volume = volume; }
}
