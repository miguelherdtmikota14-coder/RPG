package rpg;

public class Ser {
    private String nome;
    private int forca;
    private int saude;
    private int moeda;
    private int dano;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getForca() {
        return forca;
    }

    public void setForca(int forca) {
        this.forca = forca;
    }

    public int getSaude() {
        return saude;
    }

    public void setSaude(int saude) {
        this.saude = Math.max(0, saude);
    }

    public int getMoeda() {
        return moeda;
    }

    public void setMoeda(int moeda) {
        this.moeda = Math.max(0, moeda);
    }

    public int getDano() {
        return dano;
    }

    public void setDano(int dano) {
        this.dano = Math.max(0, dano);
    }

    public void status() {
        System.out.println("=== " + this.nome + " ===");
        System.out.println("Saúde: " + this.saude);
        System.out.println("Força: " + this.forca);
        System.out.println("Moedas: " + this.moeda);
        System.out.println("Dano extra atual: " + this.dano);
    }
}
