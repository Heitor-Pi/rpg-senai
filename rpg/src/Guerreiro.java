public class Guerreiro extends Personagem{
    public Guerreiro(String nome, int vida, int ataque, int defesa) {
        super(nome, vida, ataque, defesa);
    }

    public Guerreiro() {
    }

    public int atacar(){
        return super.atacar() + 3;
    }

    public void receberDano(int defesa){
        defesa = defesa * 3;
    }

    public void golpePesado(int ataque, int defesa){
        System.out.println("HRAAGH!");
        ataque = ataque + ((ataque * 50)/100);
        defesa = defesa + ((defesa * 10)/100);
    }
}
