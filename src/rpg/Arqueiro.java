package rpg;

public class Arqueiro extends Ser {

    public Arqueiro() {
        this.setNome("Arqueiro");
        this.setSaude(90);
        this.setForca(24);
        this.setMoeda(20);
    }

    public void tiroCerto() {
        this.setDano(28);
        System.out.println("Preparou Tiro Certo (+28 de dano)!");
    }

    public void chuvaDeFlechas() {
        this.setDano(32);
        System.out.println("Preparou Chuva de Flechas (+32 de dano)!");
    }

    @Override
    public void status() {
        super.status();
        System.out.println("Ataques / Habilidades:");
        System.out.println("- Tiro Certo (+28 de dano)");
        System.out.println("- Chuva de Flechas (+32 de dano)");
    }
}
