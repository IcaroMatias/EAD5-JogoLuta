public class LutadorPesado extends Lutador{
    public LutadorPesado(String nome) {
        super(nome, 300, 50, 15);
    }

    @Override
    public void atacar(Lutador op) {
        op.vida -= this.forca;
        this.energia += 25;
    }

    @Override
    public void especial(Lutador op) {
        if(this.energia <= 100) {
            System.out.println("Soltando especial: ");
            op.vida -= 80;
            this.energia -= 100;
        } else {
            System.out.println("Tá sem energia!!!");
        }
    }
}
