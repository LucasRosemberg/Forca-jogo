package projeto;

public abstract class Jogo implements Jogavel{
	public abstract void jogar();

    public void exibirMensagemFinal(boolean venceu, String palavra) {
        if (venceu) {
            System.out.println("Parabéns! Você venceu!");
        } else {
            System.out.println("Você perdeu...");
        }
    }
}
