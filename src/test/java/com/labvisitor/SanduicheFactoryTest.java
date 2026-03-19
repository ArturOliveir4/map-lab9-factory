package com.labvisitor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import com.labvisitor.factorys.SanduicheEspecialFactory;
import com.labvisitor.factorys.SanduicheFactory;
import com.labvisitor.factorys.SanduicheFitFactory;
import com.labvisitor.factorys.SanduicheTradicionalFactory;
import com.labvisitor.produtoFinal.Sanduiche;

public class SanduicheFactoryTest {

    @Test
    void deveCriarSanduicheFit() {
        SanduicheFactory factory = new SanduicheFitFactory();
        Sanduiche sanduiche = factory.montarSanduiche();

        assertEquals("Pão Integral", sanduiche.getPao().tipo());
        assertEquals("Queijo Mussarela", sanduiche.getQueijo().tipo());
        assertEquals("Presunto de Peru", sanduiche.getPresunto().tipo());
        assertEquals("Ovo de Capoeira", sanduiche.getOvo().tipo());
    }

    @Test
    void deveCriarSanduicheTradicional() {
        SanduicheFactory factory = new SanduicheTradicionalFactory();
        Sanduiche sanduiche = factory.montarSanduiche();

        assertEquals("Pão Francês", sanduiche.getPao().tipo());
        assertEquals("Queijo Prato", sanduiche.getQueijo().tipo());
        assertEquals("Presunto de Frango", sanduiche.getPresunto().tipo());
        assertEquals("Ovo de Granja", sanduiche.getOvo().tipo());
    }

    @Test
    void deveCriarSanduichePremium() {
        SanduicheFactory factory = new SanduicheEspecialFactory();
        Sanduiche sanduiche = factory.montarSanduiche();

        assertEquals("Pão Bola", sanduiche.getPao().tipo());
        assertEquals("Queijo Cheddar", sanduiche.getQueijo().tipo());
        assertEquals("Presunto de Peru", sanduiche.getPresunto().tipo());
        assertEquals("Ovo de Capoeira", sanduiche.getOvo().tipo());
    }

    @Test
    void deveSempreTerTomate() {
        SanduicheFactory factory = new SanduicheFitFactory();
        Sanduiche sanduiche = factory.montarSanduiche();

        assertEquals("Tomate", sanduiche.getTomate());
    }

    @Test
    void sanduichesDiferentesDevemSerDiferentes() {
        SanduicheFactory fit = new SanduicheFitFactory();
        SanduicheFactory tradicional = new SanduicheTradicionalFactory();

        Sanduiche s1 = fit.montarSanduiche();
        Sanduiche s2 = tradicional.montarSanduiche();

        assertTrue(!s1.getPao().tipo().equals(s2.getPao().tipo()));
    }

    @Test
    void deveCriarInstanciasDiferentes() {
        SanduicheFactory factory = new SanduicheFitFactory();

        Sanduiche s1 = factory.montarSanduiche();
        Sanduiche s2 = factory.montarSanduiche();

        assertTrue(s1 != s2);
    }
}