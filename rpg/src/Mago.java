public class Mago extends Personagem{

    public Mago(String nome, int vida, int ataque, int defesa) {
        super(nome, vida, ataque, defesa);
    }

    public Mago() {
    }

    public int atacar(){
        return super.atacar() + 10;
    }

    public void receberDano(int defesa){
        defesa = defesa / 2;
        System.out.println("Seu mago recebeu dano");

    }

    public int lancarMagia(){
        System.out.println("Magic!");
        return super.atacar() + 15;
    }
}
