public class LutadorMédio extends Lutador{
    public LutadorMédio(String nome) {
        super(nome, 200, 40, 35);
    }

    @Override
    public void atacar(Lutador op) {
        op.vida -= this.forca;
        this.energia += 15;
    }

    @Override
    public void especial(Lutador op) {
        if(this.energia <= 80) {
            System.out.println("Soltando especial: ");
            op.vida -= 68;
            this.energia -= 80;
        } else {
            System.out.println("Tá sem energia!!!");
        }
    }
}
