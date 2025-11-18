public abstract class Lutador {
    String nome;
    int vida;
    int energia;
    int forca;

    //Construtor

    public Lutador(String nome, int vida, int energia, int forca) {
        this.nome = nome;
        this.vida = vida;
        this.energia = energia;
        this.forca = forca;
    }

    //Métodos Obrigatórios

    public abstract void atacar(Lutador oponente);

    public abstract void especial(Lutador oponente);

    public void defender(Lutador oponente) {
        System.out.println("Saude "+ this.vida);
        this.energia += 5;
        this.vida -= oponente.forca / 0.4;
    }

    public void mostrarStatus(Lutador oponente) {
        System.out.println("---------------Informações Jogador---------------");
        System.out.println("Nome: " + this.nome);
        System.out.println("Vida: " + this.vida);
        System.out.println("Energia: " + this.energia);
        System.out.println("-------------------------------------------------");
    }

    public boolean estaVivo(Lutador oponente) {
        if (this.vida < 0) {
            System.out.println("Jogador vivo.");
            return true;
        } else {
            System.out.println("Jogador morto.");
            return false;
        }
    }
}