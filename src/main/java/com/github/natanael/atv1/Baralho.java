package com.github.natanael.atv1;

public class Baralho {

    private Carta[] cartasBaralho = new Carta[56];
    private int lenghtBaralho = 0;

    public Baralho() {
        for (Naipe naipe : Naipe.values()) {
            if (naipe == Naipe.CORINGA) {
                for (int i = 0; i < 4; i++) {
                    Carta carta = new Carta(NomeCarta.CORINGA, naipe);
                    addCarta(carta);
                }
            } else {
                for (NomeCarta nomeCarta : NomeCarta.values()) {
                    if (nomeCarta != NomeCarta.CORINGA) {
                        Carta carta = new Carta(nomeCarta, naipe);
                        addCarta(carta);
                    } else {
                        break;
                    }
                }
            }
        }
    }

    private void addCarta(Carta carta) {
        cartasBaralho[lenghtBaralho] = carta;
        this.lenghtBaralho++;
    }

    public void imprimirBaralho() {
        for (Carta carta : cartasBaralho) {
            if (carta != null){
                System.out.println("A carta é: " + carta.getNome() + " de " + carta.getNaipe());
            }else{
                System.out.println("Sem carta!");
            }
        }
    }

    public void embaralhar() {
        int numEmb = (int) (Math.random() * 80);
        for (int i = 0; i < numEmb; i++) {
            int pos1 = (int) (Math.random() * 56);
            int pos2 = (int) (Math.random() * 56);
            Carta cartaPos1 = cartasBaralho[pos1];
            Carta cartaPos2 = cartasBaralho[pos2];
            cartasBaralho[pos1] = cartaPos2;
            cartasBaralho[pos2] = cartaPos1;
        }
    }

    public void distribuirCarta() {
        if (cartasBaralho != null && lenghtBaralho != 0) {
            cartasBaralho[lenghtBaralho - 1] = null;
            this.lenghtBaralho--;
        }
    }

    public boolean hasCarta() {
        return lenghtBaralho != 0;
    }

    public void quantidadeCartas() {
        int quantCarta = 0;
        for (Carta carta : cartasBaralho) {
            if (carta != null) {
                quantCarta++;
            }
        }
        System.out.println(quantCarta);
    }
}
