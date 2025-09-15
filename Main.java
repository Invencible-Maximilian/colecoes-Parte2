import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Insira o seu gênero (masculino ou feminino): ");
        String genero = scanner.nextLine();

        System.out.print("Insira o seu nome: ");
        String nome = scanner.nextLine();

        if (genero.equalsIgnoreCase("masculino")) {
            List<String> homens = new ArrayList<>();
            homens.add(genero);
            homens.add(nome);

            System.out.println(homens);
        }
        else if (genero.equalsIgnoreCase("feminino")) {
            List<String> mulheres = new ArrayList<>();
            mulheres.add(genero);
            mulheres.add(nome);

            System.out.println(mulheres);
        }




    }
}