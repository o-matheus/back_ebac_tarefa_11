import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class Back11 {
    private String nome;
    private char sexo;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Character getSexo() {
        return sexo;
    }

    public void setSexo(Character sexo) {
        this.sexo = sexo;
    }

    @Override
    public String toString() {
        return "nome= " + nome + ", sexo=" + sexo;
    }

    public static void main(String[] args) {
        String nome;
        char sexo;

        List<Back11> masculino = new ArrayList<>();
        List<Back11> feminino = new ArrayList<>();

        Scanner s = new Scanner(System.in);
        System.out.print("Digite o seu nome ou 0 para encerrar o programa: ");
        nome = s.nextLine();

        while (!nome.equals("0")) {
            Back11 temp = new Back11();
            System.out.print("Digite o seu sexo: \nm - masculino\nf - feminino\n");
            sexo = s.nextLine().charAt(0);
            temp.setNome(nome);
            if (sexo == 'm' || sexo == 'M') {
                temp.setSexo('m');
                masculino.add(temp);
                System.out.println("Registro adicionado a lista masculina");
            } else if (sexo == 'f' || sexo == 'F') {
                temp.setSexo('f');
                feminino.add(temp);
                System.out.println("Registro adicionado a lista feminina");
            } else {
                System.out.println("Verifique se as informações foram preenhcidas corretamente");
            }

            System.out.print("Digite o seu nome ou 0 para encerrar o programa: ");
            nome = s.nextLine();
        }
        System.out.println("Encerrando o cadastro...\n--------RESULTADOS--------");

        System.out.println("----LISTA_MASCULINA----");
        for(Back11 p : masculino) System.out.printf("Nome: %s\n", p.getNome());
        System.out.println("----LISTA_FEMININA----");
        for(Back11 p : feminino) System.out.printf("Nome: %s\n", p.getNome());

        s.close();
    }
}
