package strems;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

class Pessoa {
    String nome;
    String sexo;

    public Pessoa(String nome, String sexo) {
        this.nome = nome;
        this.sexo = sexo;
    }

    @Override
    public String toString() {
        return nome + " - " + sexo;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Pessoa> pessoas = new ArrayList<>();

        System.out.println("Digite nome e sexo (ex: Maria,F). Digite 'sair' para finalizar:");

        while (true) {
            String entrada = scanner.nextLine();

            if (entrada.equalsIgnoreCase("sair")) {
                break;
            }

            String[] dados = entrada.split(",");

            if (dados.length == 2) {
                String nome = dados[0].trim();
                String sexo = dados[1].trim().toUpperCase();

                pessoas.add(new Pessoa(nome, sexo));
            } else {
                System.out.println("Formato inválido! Use: nome,sexo");
            }
        }

        System.out.println("\nLista completa:");
        pessoas.forEach(p -> System.out.println(p));


        List<Pessoa> mulheres = pessoas.stream()
                .filter(p -> p.sexo.equalsIgnoreCase("F"))
                .collect(Collectors.toList());

        System.out.println("\nLista de mulheres:");
        mulheres.forEach(p -> System.out.println(p));

        scanner.close();
    }
}