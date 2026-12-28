package rpg;

public class MestreDoFogo extends Ser {

    public MestreDoFogo() {
        this.setNome("Mestre do Fogo");
        this.setSaude(100);
        this.setForca(25);
        this.setMoeda(10);
    }

    public void bolaDeFogo() {
        this.setDano(25);
        System.out.println("Preparou Bola de Fogo (+25 de dano)!");
    }

    public void bomba() {
        this.setDano(30);
        System.out.println("Preparou Bomba (+30 de dano)!");
    }

    public void chuvaDeFogo() {
        this.setDano(25);
        System.out.println("Preparou Chuva de Fogo (+25 de dano)!");
    }

    @Override
    public void status() {
        super.status();
        System.out.println("Ataques / Habilidades:");
        System.out.println("- Bola de Fogo (+25 de dano)");
        System.out.println("- Bomba (+30 de dano)");
        System.out.println("- Chuva de Fogo (+25 de dano)");
    }
}
