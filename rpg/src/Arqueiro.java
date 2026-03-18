public class Arqueiro extends Personagem{

    public Arqueiro(String nome, int vida, int ataque, int defesa) {
        super(nome, vida, ataque, defesa);
    }

    public Arqueiro() {
    }

    public void atacar(int ataque){
        ataque = ataque * 2;
    }

    public void receberDano(int defesa){
        defesa = defesa;
    }

    public int disparoPreciso(){
        System.out.println("Twing!Twing!Twing!Twing!Twing!Twing!Twing!");
        return super.atacar() + 10;
    }
}
