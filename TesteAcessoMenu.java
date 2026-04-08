import java.util.Scanner;

public class TesteAcessoMenu {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Musica musica = new Musica(); 
        int opcao;

        do {
            imprimirMenu();
            opcao = recebeOp(scanner);

            switch (opcao) {
                case 1:
                    System.out.println(musica.toString());
                    break;
                case 2:
                    alterarTitulo(musica, scanner);
                    break;
                case 3:
                    alterarArtista(musica, scanner);
                    break;
                case 4:
                    musica.status();
                    break;
                case 5:
                    alterarDuracao(musica, scanner);
                    break;
                case 6:
                    musica.tocarMusica();
                    break;
                case 0:
                    System.out.println("Programa finalizado!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        scanner.close();
    }

    public static void imprimirMenu() {
        System.out.println("\n=== Sistema de Playlist Musical ===");
        System.out.println("1. Mostrar detalhes (toString)");
        System.out.println("2. Alterar Título");
        System.out.println("3. Alterar Artista");
        System.out.println("4. Ver status rápido");
        System.out.println("5. Alterar Duração (segundos)");
        System.out.println("6. Dar Play ▶️");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    public static int recebeOp(Scanner scanner){
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Erro: Digite um número válido!");
            return -1;
        }
    }

    public static void alterarTitulo(Musica musica, Scanner scanner) {
        System.out.print("Digite o novo título: ");
        String novoTitulo = scanner.nextLine();
        if (Validacoes.isTextoValido(novoTitulo)) {
            musica.setTitulo(novoTitulo);
            System.out.println("Título atualizado!");
        } else {
            System.out.println("Erro: Título inválido.");
        }
    }

    public static void alterarArtista(Musica musica, Scanner scanner) {
        System.out.print("Digite o nome do artista: ");
        String novoArtista = scanner.nextLine();
        if (Validacoes.isTextoValido(novoArtista)) {
            musica.setArtista(novoArtista);
            System.out.println("Artista atualizado!");
        } else {
            System.out.println("Erro: Nome inválido.");
        }
    }

    public static void alterarDuracao(Musica musica, Scanner scanner) {
        System.out.print("Digite a duração em segundos: ");
        try {
            int novaDuracao = Integer.parseInt(scanner.nextLine());
            if (Validacoes.isDuracaoValida(novaDuracao)) {
                musica.setDuracaoSegundos(novaDuracao);
                System.out.println("Duração atualizada!");
            } else {
                System.out.println("Erro: Duração inválida (deve ser entre 1 e 3600).");
            }
        } catch (NumberFormatException e) {
            System.out.println("Erro: Digite um número inteiro.");
        }
    }
}