package projeto;
import java.util.Random;
import java.util.Scanner;
import java.util.HashSet;
import java.util.Set;

public class Forca extends Jogo{
	private Palavra palavraObj;
    private String[][] palavras;
    private String[] categorias;
    
    private Scanner sc;
    private Random rd;
    private StringBuilder sb;
    
    public Forca() {
        palavraObj = new Palavra();          
        palavras = palavraObj.getPalavras();
        categorias = palavraObj.getCategorias();
        
        sc = new Scanner(System.in);
        rd = new Random();
        sb = new StringBuilder();
    }
	
    private int sortearCategoria() {
		return rd.nextInt(categorias.length);
	}
	
    private String sortearPalavra(int categoriaIndex) {
        int palavraIndex = rd.nextInt(palavras[categoriaIndex].length);
        return palavras[categoriaIndex][palavraIndex];
	}
    
    @Override
    public void exibirMensagemFinal(boolean venceu, String palavra) {
        if (venceu) {
            System.out.println("Parabéns! Você acertou: " + palavra);
        } else {
            System.out.println("Você perdeu! A palavra era: " + palavra);
        }
    }
	
	@Override
	public void jogar() {
        int categoriaIndex = sortearCategoria();
        String palavra = sortearPalavra(categoriaIndex).toUpperCase();
        String dica = categorias[categoriaIndex];

        StringBuilder sb = new StringBuilder("_".repeat(palavra.length()));
        Set<Character> letrasTentadas = new HashSet<>();
        int vidas = 6;
        boolean venceu = false;

        while (vidas > 0 && !venceu) {
            System.out.println("\n" + sb + "\n");
            System.out.println("Q. de letras: " + palavra.length());
            System.out.println("Dica: " + dica);
            System.out.println("Tentativas restantes: " + vidas);
            System.out.print("Insira a letra que quer testar: ");
            char tentativa = Character.toUpperCase(sc.next().charAt(0));

            try {
                if (letrasTentadas.contains(tentativa)) {
                    throw new LetraRepetidaException(tentativa);
                }
                letrasTentadas.add(tentativa);
            } catch (LetraRepetidaException e) {
                System.out.println(e.getMessage());
                continue;
            }

            boolean acerto = false;
            for (int i = 0; i < palavra.length(); i++) {
                if (palavra.charAt(i) == tentativa) {
                    sb.setCharAt(i, tentativa);
                    acerto = true;
                }
            }

            if (!acerto) {
                vidas--;
            }

            venceu = sb.toString().equals(palavra);
        }

        exibirMensagemFinal(venceu, palavra);
    }
	
	public void exibirMenu() {
		int opcao;
        do {
            System.out.println("\nMenu:");
            System.out.println("1 - Jogar / Jogar novamente");
            System.out.println("2 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    jogar();
                    break;
                case 2:
                    System.out.println("Saindo do jogo... Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 2);
    }

}
