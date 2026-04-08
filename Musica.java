public class Musica {
    
    private String titulo;
    private String artista;
    private String genero;
    private int duracaoSegundos;
    
    // Construtor com valores padrão (Requisito: Construtor padrão)
    public Musica() {
        this.titulo = "Desconhecido";
        this.artista = "Artista Genérico";
        this.genero = "Indefinido";
        this.duracaoSegundos = 0;
    }

        public Musica(String titulo, String artista, String genero, int duracaoSegundos) {
        this.titulo = titulo;
        this.artista = artista;
        this.genero = genero;
        this.duracaoSegundos = duracaoSegundos;
    }
    
    public void status() {
        System.out.println("🎵 " + titulo + " | Artista: " + artista + " | Gênero: " + genero + " | Duração: " + duracaoSegundos + "s");
    }

    public void tocarMusica() {
        if (duracaoSegundos > 0) {
            System.out.println("▶️ Reproduzindo agora: " + titulo + " - " + artista);
        } else {
            System.out.println("❌ Erro: A música não pode ser tocada sem duração.");
        }
    }
    
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getArtista() { return artista; }
    public void setArtista(String artista) { this.artista = artista; }
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    public int getDuracaoSegundos() { return duracaoSegundos; }
    public void setDuracaoSegundos(int duracaoSegundos) { this.duracaoSegundos = duracaoSegundos; }
    
    @Override
    public String toString() {
        return "Musica [titulo=" + titulo + ", artista=" + artista + ", genero=" + genero + ", duracao=" + duracaoSegundos + "s]";
    }
}