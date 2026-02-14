package com.github.natanael.atv1;

public class Carta {

    private NomeCarta nome;
    private Naipe naipe;

    public Carta(NomeCarta nome, Naipe naipe){
        this.nome = nome;
        this.naipe = naipe;
    }

    public NomeCarta getNome() {
        return nome;
    }

    public void setNome(NomeCarta nomeCarta) {
        this.nome = nomeCarta;
    }

    public Naipe getNaipe() {
        return naipe;
    }

    public void setNaipe(Naipe naipe) {
        this.naipe = naipe;
    }


}
