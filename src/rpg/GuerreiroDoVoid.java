package rpg;

public class GuerreiroDoVoid extends Ser {

    public GuerreiroDoVoid() {
        this.setNome("Guerreiro do Void");
        this.setSaude(110);
        this.setForca(22);
        this.setMoeda(15);
    }

    public void corteDoVoid() {
        this.setDano(30);
        System.out.println("Preparou Corte do Void (+30 de dano)!");
    }

    public void pulsoAbissal() {
        this.setDano(35);
        System.out.println("Preparou Pulso Abissal (+35 de dano)!");
    }

    public void absorverVoid() {
        this.setSaude(this.getSaude() + 12);
        System.out.println("Absorveu energia do Void (+12 de saúde)! Saúde atual: " + this.getSaude());
    }

    @Override
    public void status() {
        super.status();
        System.out.println("Ataques / Habilidades:");
        System.out.println("- Corte do Void (+30 de dano)");
        System.out.println("- Pulso Abissal (+35 de dano)");
        System.out.println("- Absorver Void (+12 de saúde)");
    }
}
