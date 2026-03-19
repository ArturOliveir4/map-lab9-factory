package com.labvisitor.factorys;

import com.labvisitor.produtos.Ovo;
import com.labvisitor.produtos.OvoCapoeira;
import com.labvisitor.produtos.Pao;
import com.labvisitor.produtos.PaoIntegral;
import com.labvisitor.produtos.Presunto;
import com.labvisitor.produtos.PresuntoPeru;
import com.labvisitor.produtos.Queijo;
import com.labvisitor.produtos.QueijoMussarela;

public class SanduicheFitFactory extends SanduicheFactory {

    @Override
    public Pao criarPao(){
        return new PaoIntegral();
    }

    @Override
    public Queijo criarQueijo(){
        return new QueijoMussarela();
    }

    @Override
    public Presunto criarPresunto(){
        return new PresuntoPeru();
    }

    @Override
    public Ovo criarOvo(){
        return new OvoCapoeira();
    }
}
