package com.labvisitor.factorys;

import com.labvisitor.produtos.Ovo;
import com.labvisitor.produtos.OvoGranja;
import com.labvisitor.produtos.Pao;
import com.labvisitor.produtos.PaoFrances;
import com.labvisitor.produtos.Presunto;
import com.labvisitor.produtos.PresuntoFrango;
import com.labvisitor.produtos.Queijo;
import com.labvisitor.produtos.QueijoPrato;

public class SanduicheTradicionalFactory extends SanduicheFactory {

    @Override
    public Pao criarPao(){
        return new PaoFrances();
    }

    @Override
    public Queijo criarQueijo(){
        return new QueijoPrato();
    }

    @Override
    public Presunto criarPresunto(){
        return new PresuntoFrango();
    }

    @Override
    public Ovo criarOvo(){
        return new OvoGranja();
    }
}
