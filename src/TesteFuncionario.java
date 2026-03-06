public class TesteFuncionario {
    static void main(String[] args) {
Funcionario jose = new Funcionario();
    jose.nome = "José";
    jose.salario = 2500d;

    Funcionario fabricio = new Funcionario();
    fabricio.nome = "Fabricio";
    fabricio.salario = 1900d;

    System.out.println("Nome: " + jose.nome + " Salário: " + jose.salario);
    System.out.println("Nome: " + fabricio.nome + " Salário: " + fabricio.salario);

    fabricio.aumentaSalario(1000d);
    jose.aumentaSalario(200d);

    fabricio.consultaDados();
    jose.consultaDados();

    }
}