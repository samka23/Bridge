package com.exemplo.bridge;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ControleRemotoTest {

    @Test
    void deveLigarDispositivo() {
        Dispositivo tv = new TV();
        ControleRemoto controle = new ControleRemoto(tv);

        controle.ligar();
        assertTrue(tv.isLigado());
    }

    @Test
    void deveAlterarVolume() {
        Dispositivo radio = new Radio();
        ControleRemoto controle = new ControleRemoto(radio);

        controle.aumentarVolume();
        assertEquals(6, radio.getVolume());
    }

    @Test
    void deveMutarVolume() {
        Dispositivo tv = new TV();
        ControleAvancado controle = new ControleAvancado(tv);

        controle.mutar();
        assertEquals(0, tv.getVolume());
    }
}
