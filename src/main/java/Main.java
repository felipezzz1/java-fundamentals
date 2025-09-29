import model.Funcionario;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.Month;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Adicionando os funcionarios
        Funcionario funcionario = new Funcionario("Maria", LocalDate.of(2000,10,18), new BigDecimal("2009.44"), "Operador");
        Funcionario funcionario1 = new Funcionario("João", LocalDate.of(1990,5,12), new BigDecimal("2284.38"), "Operador");
        Funcionario funcionario2 = new Funcionario("Caio", LocalDate.of(1961,5,2), new BigDecimal("9836.14"), "Coordenador");
        Funcionario funcionario3 = new Funcionario("Miguel", LocalDate.of(1988,10,14), new BigDecimal("19119.88"), "Diretor");
        Funcionario funcionario4 = new Funcionario("Alice", LocalDate.of(1995,1,5), new BigDecimal("2234.68"), "Recepcionista");
        Funcionario funcionario5 = new Funcionario("Heitor", LocalDate.of(1999,11,19), new BigDecimal("1582.72"), "Operador");
        Funcionario funcionario6 = new Funcionario("Arthur", LocalDate.of(1993,3,31), new BigDecimal("4071.84"), "Contador");
        Funcionario funcionario7 = new Funcionario("Laura", LocalDate.of(1994,7,8), new BigDecimal("3017.45"), "Gerente");
        Funcionario funcionario8 = new Funcionario("Heloísa", LocalDate.of(2003,5,24), new BigDecimal("1606.85"), "Eletricista");
        Funcionario funcionario9 = new Funcionario("Helena", LocalDate.of(1996,9,2), new BigDecimal("2799.93"), "Gerente");

        List<Funcionario> funcionarios = new ArrayList<>();

        funcionarios.add(funcionario);
        funcionarios.add(funcionario1);
        funcionarios.add(funcionario2);
        funcionarios.add(funcionario3);
        funcionarios.add(funcionario4);
        funcionarios.add(funcionario5);
        funcionarios.add(funcionario6);
        funcionarios.add(funcionario7);
        funcionarios.add(funcionario8);
        funcionarios.add(funcionario9);

        // Removendo o funcionario com nome "joao"
        funcionarios.removeIf(f -> f.getName().equals("João"));

        // printando os funcionarios
        funcionarios.forEach(System.out::println);

        // aumento salarial de 10% para todos os funcionarios
        funcionarios.forEach((f) -> {
                    f.salaryIncrease(0.1);
        });

        // agrupando por chave função e valor lista de funcionarios com aquela função
        HashMap<String, List<Funcionario>> map = new HashMap<>();

        funcionarios.forEach( funcionarioSelecionado -> {
            List<Funcionario> funcionariosMap = map.getOrDefault(
                    funcionarioSelecionado.getFunction(),
                    new ArrayList<>()
            );
            funcionariosMap.add(funcionarioSelecionado);
            map.put(funcionarioSelecionado.getFunction(), funcionariosMap);
        });

        // imprimindo por função
        map.forEach((key, value) -> {
            System.out.println("\n" + key + ": ");
            value.forEach(System.out::println);
        });

        //imprimindo quem faz aniversario em outubro e dezembro
        funcionarios.forEach(funcionarioSelecionado -> {
            if(funcionarioSelecionado.getBirthDate().getMonth().equals(Month.OCTOBER) ||
                    funcionarioSelecionado.getBirthDate().getMonth().equals(Month.DECEMBER)){
                System.out.println(funcionarioSelecionado);
            }
        });

        // funcionario com a maior idade
        Funcionario funcionarioMaisVelho = null;

        for (Funcionario funcionarioSelecionado : funcionarios){
            if(funcionarioMaisVelho == null) funcionarioMaisVelho = funcionarioSelecionado;
            if( funcionarioSelecionado.calculateAge() > funcionarioMaisVelho.calculateAge())
                funcionarioMaisVelho = funcionarioSelecionado;
        }

        if(funcionarioMaisVelho != null)
            System.out.println("Nome: " + funcionarioMaisVelho.getName() +
                    "\nIdade: " + funcionarioMaisVelho.calculateAge());

        // imprimindo os funcionario em ordem alfabetica
        Collections.sort(funcionarios);
        funcionarios.forEach(System.out::println);

        // imprimir o total dos salarios -> soma de todos
        BigDecimal soma = BigDecimal.ZERO;
        for (Funcionario funcionarioSelecionado : funcionarios){
            soma = soma.add(funcionarioSelecionado.getSalary());
        }
        NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        System.out.println("total Salarios: " + format.format(soma));


        // imprimindo quantos salarios cda funcionario ganha, considerando 1212 como salario minimo
        funcionarios.forEach(funcionarioSelecionado -> System.out.println("Funcionario: " +
                funcionarioSelecionado.getName() + " recebe : " +
                funcionarioSelecionado.quantosSalariosMinimos() + " salarios minimos"));
    }
}
