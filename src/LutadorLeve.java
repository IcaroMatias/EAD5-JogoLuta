public class LutadorLeve extends Lutador {
    public LutadorLeve(String nome) {
        super(nome, 100, 20, 20);
    }

    @Override
    public void atacar(Lutador op) {
        op.vida -= this.forca;
        this.energia += 10;
    }

    @Override
    public void especial(Lutador op) {
        if(this.energia <= 60) {
            System.out.println("Soltando especial: ");
            op.vida -= 50;
            this.energia -= 60;
        } else {
            System.out.println("Tá sem energia!!!");
        }
    }
}
