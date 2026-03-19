package com.labvisitor;

import com.labvisitor.factorys.SanduicheEspecialFactory;
import com.labvisitor.factorys.SanduicheFactory;
import com.labvisitor.factorys.SanduicheFitFactory;
import com.labvisitor.factorys.SanduicheTradicionalFactory;
import com.labvisitor.produtoFinal.Sanduiche;

public class Main {

    public static void main(String[] args){

        SanduicheFactory fit = new SanduicheFitFactory();
        SanduicheFactory tradicional = new SanduicheTradicionalFactory();
        SanduicheFactory premium = new SanduicheEspecialFactory();

        Sanduiche sanduiche1 = fit.montarSanduiche();
        Sanduiche sanduiche2 = tradicional.montarSanduiche();
        Sanduiche sanduiche3 = premium.montarSanduiche();

        System.out.println("\nTipos de Sanduíches:");
        sanduiche1.mostrarIngredientes();
        sanduiche2.mostrarIngredientes();
        sanduiche3.mostrarIngredientes();
    }
}