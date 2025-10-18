import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner leitura = new Scanner(System.in);

        ConsultaCEP consulta = new ConsultaCEP();

        System.out.println("\n==== CONSULTA DE CEP ====");
        System.out.println("Digite o CEP desejado: ");
        String cep = leitura.nextLine();

        try {
            Endereco endereco = consulta.buscarEndereco(cep);
            System.out.println(endereco);
            GeradorDeArquivo gerador = new GeradorDeArquivo();
            gerador.gerarArquivoJson(endereco);
        } catch (RuntimeException | IOException e) {
            System.out.println(e.getMessage());
            System.out.println("\nAplicação finalizada.");
        }
    }
}
