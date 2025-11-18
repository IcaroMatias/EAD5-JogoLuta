public class LutadorMédio extends Lutador{
    public LutadorMédio(String nome) {
        super(nome, 200, 40, 35);
    }

    @Override
    public void atacar(Lutador oponente) {
        System.out.println(this.nome+ " atacou "+ oponente.nome + " e o oponente recebeu dano de: " + this.forca );
        this.energia += 15;
    }

    @Override
    public void especial(Lutador oponente) {
        if(this.energia <= 80) {
            System.out.println("Soltando especial: ");
            System.out.println(this.nome+ " atacou "+ oponente.nome + " com especial e o oponente recebeu dano de: " + 68 );
            oponente.vida -= 68;
            this.energia -= 80;
        } else {
            System.out.println("Tá sem energia!!!");
        }
    }
}
