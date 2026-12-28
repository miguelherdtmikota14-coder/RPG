package rpg;

public class Paladino extends Ser {

    public Paladino() {
        this.setNome("Paladino");
        this.setSaude(125);
        this.setForca(18);
        this.setMoeda(15);
    }

    public void golpeSagrado() {
        this.setDano(24);
        System.out.println("Preparou Golpe Sagrado (+24 de dano)!");
    }

    public void luzCurativa() {
        this.setSaude(this.getSaude() + 20);
        System.out.println("Usou Luz Curativa (+20 de saúde)! Saúde atual: " + this.getSaude());
    }

    @Override
    public void status() {
        super.status();
        System.out.println("Ataques / Habilidades:");
        System.out.println("- Golpe Sagrado (+24 de dano)");
        System.out.println("- Luz Curativa (+20 de saúde)");
    }
}
