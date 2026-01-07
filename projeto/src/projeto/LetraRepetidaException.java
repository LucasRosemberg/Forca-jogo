package projeto;

public class LetraRepetidaException extends Exception{
	public LetraRepetidaException(char letra) {
        super("Letra '" + letra + "' já foi tentada.");
    }
}
