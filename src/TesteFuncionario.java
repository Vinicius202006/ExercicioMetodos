public class TesteFuncionario {
    static void main(String[] args) {
Funcionario f1 = new Funcionario();
    f1.nome = "José";
    f1.salario = 2500d;

    Funcionario f2 = new Funcionario();
    f2.nome = "Fabricio";
    f2.salario = 1900d;

    System.out.println("Nome: " + f1.nome + " Salário: " + f1.salario);
    System.out.println("Nome: " + f2.nome + " Salário: " + f2.salario);

    f1.aumentaSalario(1000d);
    f2.aumentaSalario(200d);

    f1.consultaDados();
    f2.consultaDados();

    }
}