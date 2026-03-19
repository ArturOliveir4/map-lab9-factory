package com.labvisitor.factorys;

import com.labvisitor.produtos.Ovo;
import com.labvisitor.produtos.OvoCapoeira;
import com.labvisitor.produtos.Pao;
import com.labvisitor.produtos.PaoBola;
import com.labvisitor.produtos.Presunto;
import com.labvisitor.produtos.PresuntoPeru;
import com.labvisitor.produtos.Queijo;
import com.labvisitor.produtos.QueijoCheddar;

public class SanduicheEspecialFactory extends SanduicheFactory {

    @Override   
    public Pao criarPao(){
        return new PaoBola();
    }

    @Override
    public Queijo criarQueijo(){
        return new QueijoCheddar();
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
