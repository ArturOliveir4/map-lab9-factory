package com.labvisitor.produtoFinal;

import com.labvisitor.produtos.Ovo;
import com.labvisitor.produtos.Pao;
import com.labvisitor.produtos.Presunto;
import com.labvisitor.produtos.Queijo;

public class Sanduiche {

    final private Pao pao;
    final private Queijo queijo;
    final private Presunto presunto;
    final private Ovo ovo;
    final private String tomate;

    public Sanduiche(Pao pao, Queijo queijo, Presunto presunto, Ovo ovo) {
        this.pao = pao;
        this.queijo = queijo;
        this.presunto = presunto;
        this.ovo = ovo;
        this.tomate = "Tomate";
    }

    public void mostrarIngredientes() {
        System.out.println("\nSanduíche:");
        System.out.println(pao.tipo());
        System.out.println(queijo.tipo());
        System.out.println(presunto.tipo());
        System.out.println(ovo.tipo());
        System.out.println(tomate);
        System.out.println("_____________________________");
    }

    public Pao getPao(){
        return pao;
    }

    public Queijo getQueijo(){
        return queijo;
    }

    public Presunto getPresunto(){
        return presunto;
    }

    public Ovo getOvo(){
        return ovo;
    }

    public String getTomate(){
        return tomate;
    }
}