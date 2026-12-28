package rpg;

public class ChefeDasCoins extends Ser {

    public ChefeDasCoins() {
        this.setNome("Chefe das Coins");
        this.setSaude(75);
        this.setForca(20);
        this.setMoeda(100);
    }

    public void curar() {
        this.setSaude(this.getSaude() + 15);
        System.out.println("Curou +15 de saúde! Saúde atual: " + this.getSaude());
    }

    public void rouboDeMoeda() {
        this.setMoeda(this.getMoeda() + 20);
        System.out.println("Roubou +20 moedas! Moedas atuais: " + this.getMoeda());
    }

    public void ataqueEconomico() {
        this.setDano(40);
        System.out.println("Preparou Ataque Econômico (+40 de dano)!");
    }

    @Override
    public void status() {
        super.status();
        System.out.println("Ataques / Habilidades:");
        System.out.println("- Ataque Econômico (+40 de dano)");
        System.out.println("- Roubo de Moeda (+20 moedas)");
        System.out.println("- Curar (+15 de saúde)");
    }
}
