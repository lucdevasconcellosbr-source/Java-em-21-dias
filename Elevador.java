public class Elevador {
    int andarAtual = 0;
    int velocidade;
    int totalAndares = 21;
    int capacidade;


    void subir(int andar) {
        for (int i = 0; i < andar; i++) {
            System.out.println("subindo para o proximo andar: " + andar);
    }
    }

    void descer(int andar){
        for (int i = 0; i < andar; i++) {
        System.out.println("subindo para o proximo andar: " + andar);
        }
    }
}