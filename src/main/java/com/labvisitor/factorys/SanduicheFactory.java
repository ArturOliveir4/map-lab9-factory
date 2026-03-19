package com.labvisitor.factorys;

import com.labvisitor.produtoFinal.Sanduiche;
import com.labvisitor.produtos.Ovo;
import com.labvisitor.produtos.Pao;
import com.labvisitor.produtos.Presunto;
import com.labvisitor.produtos.Queijo;


public abstract class SanduicheFactory {
    public abstract Queijo criarQueijo();
    public abstract Pao criarPao();
    public abstract Presunto criarPresunto();
    public abstract Ovo criarOvo();

    public Sanduiche montarSanduiche(){
        return new Sanduiche(criarPao(), criarQueijo(), criarPresunto(), criarOvo());
    }
}
