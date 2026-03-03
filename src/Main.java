import com.google.gson.Gson;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<Endereco> listaEnderecos = new ArrayList<>();
    static ArrayList<String> historico = new ArrayList<>();

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 4) {

            System.out.println("\n===== MENU =====");
            System.out.println("1 - Buscar endereço");
            System.out.println("2 - Excluir endereço");
            System.out.println("3 - Mostrar histórico");
            System.out.println("4 - Sair");
            System.out.print("Escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:
                    buscarEndereco(scanner);
                    break;

                case 2:
                    excluirEndereco(scanner);
                    break;

                case 3:
                    mostrarHistorico();
                    break;

                case 4:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }
    }

    public static void buscarEndereco(Scanner scanner) {

        try {
            System.out.print("Digite o CEP: ");
            String cep = scanner.nextLine();

            for (Endereco e : listaEnderecos) {
                if (e.cep != null && e.cep.equals(cep)) {
                    System.out.println("Endereço já está na lista!");
                    return;
                }
            }

            String urlString = "https://viacep.com.br/ws/" + cep + "/json/";
            URL url = new URL(urlString);
            HttpURLConnection conexao = (HttpURLConnection) url.openConnection();
            conexao.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(conexao.getInputStream())
            );

            StringBuilder resposta = new StringBuilder();
            String linha;

            while ((linha = reader.readLine()) != null) {
                resposta.append(linha);
            }

            reader.close();

            Gson gson = new Gson();
            Endereco endereco = gson.fromJson(resposta.toString(), Endereco.class);

            if (endereco.cep == null) {
                System.out.println("CEP não encontrado!");
                return;
            }

            listaEnderecos.add(endereco);
            historico.add(cep);

            System.out.println("Endereço encontrado:");
            System.out.println(endereco);

        } catch (Exception e) {
            System.out.println("Erro ao buscar CEP.");
        }
    }

    public static void excluirEndereco(Scanner scanner) {

        System.out.print("Digite o CEP para excluir: ");
        String cep = scanner.nextLine();

        boolean removido = listaEnderecos.removeIf(e -> e.cep.equals(cep));

        if (removido) {
            System.out.println("Endereço removido.");
        } else {
            System.out.println("CEP não encontrado na lista.");
        }
    }

    public static void mostrarHistorico() {

        System.out.println("\n===== HISTÓRICO =====");

        for (String cep : historico) {
            System.out.println(cep);
        }
    }
}
