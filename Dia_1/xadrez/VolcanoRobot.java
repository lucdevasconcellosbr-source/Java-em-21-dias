package Dia_1.xadrez;
public class VolcanoRobot {
    String status;
    int speed;
    float temperatura;

    void checkTemperature(){
        if (temperatura > 600){
            status = "Voltando pra casa";
            speed = 5;
        }
    }

    void checkTemperature2(){
        if (temperatura >= 500) {
            status = "Avisar a base sobre possivel erupcao";
            speed = 15;
        }
    }

    void showAttributes() {
        System.out.println("Status: " + status);
        System.out.println("Speed: " + speed);
        System.out.println("Temperature: " + temperatura);
    }

    public static void main(String[] args){
        VolcanoRobot dante = new VolcanoRobot();
        System.out.println("---Dante---");
        dante.status = "Explorando";
        dante.speed = 2;
        dante.temperatura = 510;

        dante.showAttributes();
        System.out.println("Aumentando a velocidade para 3.");
        dante.speed = 3;
        dante.showAttributes();
        System.out.println("Mudando a temperatura para 670.");
        dante.temperatura = 670;
        dante.showAttributes();
        System.out.println("Checando a temperatura.");
        dante.checkTemperature();
        dante.showAttributes();

        VolcanoRobot virgil = new VolcanoRobot();
        System.out.println("---Virgil---");
        virgil.status = "Defendendo a base";
        virgil.speed = 1;
        virgil.temperatura = 300;

        virgil.showAttributes();
        System.out.println("Aumentando a temperatura para 450.");
        virgil.temperatura = 450;
        virgil.showAttributes();
        virgil.checkTemperature();
        System.out.println("Aumentando a temperatura para 510.");
        virgil.temperatura = 510;
        virgil.checkTemperature2();
        virgil.showAttributes();
    }
}