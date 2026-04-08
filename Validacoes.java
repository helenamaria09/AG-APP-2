public class Validacoes {
    
    private Validacoes() {}
    
    public static boolean isTextoValido(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }
    
    public static boolean isDuracaoValida(int duracao) {
        // Validação: Música deve ter entre 1 segundo e 1 hora (3600s)
        return duracao >= 1 && duracao <= 3600;
    }
    
    public static boolean isObjetoValido(Object obj) {
        return obj != null;
    }
}