//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.List;
import java.util.ArrayList;

public class NomeCompleto {
    public static void main(String[] args) {
        String nome = "Maria";
        String parte3 = " Alves";
        String parte4 = " Almeida";
        String sobrenome = " Leal";
        String cidade = "Campina Grande";

        int idade = 40;
        int numeroFilhos = 3;
        int anoNascimento = 1984;

        boolean alta = false;
        boolean cabeloComprido = true;
        boolean morena = false;

        double peso = 58.5;
        double altura = 1.61;

        String nomeCompleto = nome + parte3 + parte4 + sobrenome;
        String nomeCompleto2 = String.format("Meu nome é %s %s",nome,sobrenome);

        List<Integer> idadesFilhos = new ArrayList<>();
        idadesFilhos.add(10);
        idadesFilhos.add(5);
        idadesFilhos.add(3);

        List<String> nomesFilhos = new ArrayList<>();
        nomesFilhos.add("Heitor");
        nomesFilhos.add("Bernardo");
        nomesFilhos.add("Sofia");

        System.out.println("Nome completo: " + nomeCompleto);
        System.out.println(nomeCompleto2);

        System.out.println("Idade: " + idade + " anos");
        System.out.println("Número de Filhos: " + numeroFilhos);
        System.out.println("Ano de Nascimento: " + anoNascimento);

        System.out.println("É alta: " + alta);
        System.out.println("Tem cabelo comprido: " + cabeloComprido);
        System.out.println("É morena: " + morena);

        System.out.println("Peso: " + peso + " kg");
        System.out.println("Altura: " + altura + "m");

        System.out.println("Idade dos filhos: " + idadesFilhos);
        System.out.println("Nasci em" + " " + anoNascimento + " " + "em" + " " + cidade + " " + " e sou mãe de" + " " + nomesFilhos);

        //for (int i = 0; i < nomesFilhos.size(); i++)
          //  System.out.println("Filho(a) " + (i + 1) + ": " + nomesFilhos.get(i));{
        for(String trio : nomesFilhos) {
        System.out.println(trio);
        }




        }



    }
