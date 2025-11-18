public class LutadorPesado extends Lutador{
    public LutadorPesado(String nome) {
        super(nome, 300, 50, 15);
    }

    @Override
    public void atacar(Lutador oponente) {
        System.out.println(this.nome+ " atacou "+ oponente.nome + " e o oponente recebeu dano de: " + this.forca );
        oponente.vida -= this.forca;
        this.energia += 25;
    }

    @Override
    public void especial(Lutador oponente) {
        if(this.energia <= 100) {
            System.out.println("Soltando especial: ");
            System.out.println(this.nome+ " atacou "+ oponente.nome + " com especial e o oponente recebeu dano de: " + 80 );
            oponente.vida -= 80;
            this.energia -= 100;
        } else {
            System.out.println("Tá sem energia!!!");
        }
    }
}
