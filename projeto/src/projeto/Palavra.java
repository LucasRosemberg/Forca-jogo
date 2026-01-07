package projeto;

public class Palavra {
    private String[][] palavras = {
            // Categorias: Animais
            {"Cachorro", "Gato", "Macaco", "Elefante", "Tigre", "Minhoca", "Mosca", "Abelha", "Cavalo", "Rinoceronte"},

            // Categorias: Objetos
            {"Cadeira", "Mesa", "Livro", "Computador", "Caneta", "Bermuda", "Amolador", "Faca", "Tapete", "Frigideira"},

            // Categorias: Frutas
            {"Goiaba", "Banana", "Laranja", "Manga", "Abacaxi", "Melancia", "Jabuticaba", "Tangerina", "Jaca", "Mirtilo"},

            // Categorias: Cores
            {"Vermelho", "Azul", "Verde", "Amarelo", "Preto", "Rosa", "Branco", "Bege", "Magenta", "Cinza"},
            
            // Categorias: Países
            {"Russia", "Argentina", "Venezuela", "Marrocos", "Vaticano", "Kosovo", "Alemanha", "China", "Catar", "Filipinas"}
    };
    private String[] categorias = {"Animais", "Objetos", "Frutas", "Cores", "Países"};

    public String[][] getPalavras() {
        return palavras;
    }

    public String[] getCategorias() {
        return categorias;
    }
}