//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner sc = new Scanner(System.in);

    Personagem arqueiro = new Arqueiro();
    Personagem mago = new Mago("Patolino", 85,10,5);
    Personagem guerreiro = new Guerreiro();

    System.out.println(mago.mostrarStatus());

    


//    int selecaoCampeao;
//    System.out.println("Selecione um Personagem: ");

//    switch (selecaoCampeao){
//        case 1:
//            System.out.println("1 - Mago");
//        break;
//        case 2:
//            System.out.println("2 - Guerreiro");
//        break;
//        case 3:
//            System.out.println("3 - Arqueiro");
//        break;
//        default:
//            System.out.println("Opção Invalida");
//        break;
//    }
}
