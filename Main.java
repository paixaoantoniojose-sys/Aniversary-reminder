import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Digite o seu ano de nascimento: ");
        int anoNascimento = scanner.nextInt();

        System.out.print("Digite o seu mês de nascimento: ");
        int mesNascimento = scanner.nextInt();

        System.out.print("Digite o seu dia de nascimento: ");
        int diaNascimento = scanner.nextInt();


        LocalDate dataNascimento = LocalDate.of(anoNascimento, mesNascimento, diaNascimento);


        LocalDate hoje = LocalDate.now();


        LocalDate proximoAniversario = dataNascimento.withYear(hoje.getYear());


        if (hoje.isAfter(proximoAniversario)) {
            proximoAniversario = proximoAniversario.plusYears(1);
        }

        long diasFaltando = ChronoUnit.DAYS.between(hoje, proximoAniversario);

        System.out.println("Faltam " + diasFaltando + " dias para o seu próximo aniversário.");


        if (hoje.isAfter(dataNascimento.withYear(hoje.getYear()))) {
            System.out.println("Seu aniversário já foi celebrado este ano.Obrigado!");
        } else {
            System.out.println("Seu aniversário será celebrado este ano. Hold on!");
        }

        scanner.close();
    }
}
