public class LutadorLeve extends Lutador {
    public LutadorLeve(String nome) {
        super(nome, 100, 20, 20);
    }

    @Override
    public void atacar(Lutador oponente) {
        System.out.println(this.nome+ " atacou "+ oponente.nome + "e o oponente recebeu dano de: " + this.forca );
        oponente.vida -= this.forca;
        this.energia += 10;
    }

    @Override
    public void especial(Lutador oponente) {
        if(this.energia <= 60) {
            System.out.println("Soltando especial: ");
            System.out.println(this.nome+ " atacou "+ oponente.nome + "com especial e o oponente recebeu dano de: " + 50);
            oponente.vida -= 50;
            this.energia -= 60;
        } else {
            System.out.println("Tá sem energia!!!");
        }
    }
}
