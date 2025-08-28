package Dia_1.xadrez;

public class Peao extends PeçasDeXadrez {
    Peao(String cor) {
        this.cor = cor;
        this.startingPosition = (cor.equals("branco")) ? "2" : "7";
        this.fowardMovement = "1 casa para frente";
        this.sideMovement = "nenhum";
        this.diagonalMovement = "1 casa na diagonal, somente para capturar uma peca adversaria";
    }
}
