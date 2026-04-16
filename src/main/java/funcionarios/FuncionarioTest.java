package funcionarios;

public class FuncionarioTest {
    public static void main(String[] args) {

        FuncionarioEnsinoBasico funcionarioEnsinoBasico =
                new FuncionarioEnsinoBasico("Jorge", "a",
                        "colégio das rosas");
        FuncionarioEnsinoBasico funcionarioEnsinoBasico1 =
                new FuncionarioEnsinoBasico("Carlos", "b",
                        "colégio das rosas");
        FuncionarioEnsinoBasico funcionarioEnsinoBasico2 =
                new FuncionarioEnsinoBasico("Wellington", "c",
                        "colégio das rosas");
        FuncionarioEnsinoBasico funcionarioEnsinoBasico3 =
                new FuncionarioEnsinoBasico("Wesley", "d",
                        "colégio das rosas");
        FuncionarioEnsinoMedio funcionarioEnsinoMedio =
                new FuncionarioEnsinoMedio("Roseli", "e",
                        "colégio das tulipas");
        FuncionarioEnsinoMedio funcionarioEnsinoMedio1 =
                new FuncionarioEnsinoMedio("Márcio", "f",
                        "colégio das tulipas");
        FuncionarioEnsinoMedio funcionarioEnsinoMedio2 =
                new FuncionarioEnsinoMedio("Cláudio", "g",
                        "colégio das tulipas");
        FuncionarioEnsinoMedio funcionarioEnsinoMedio3 =
                new FuncionarioEnsinoMedio("Harry", "h",
                        "colégio das tulipas");
        FuncionarioEnsinoSuperior funcionarioEnsinoSuperior =
                new FuncionarioEnsinoSuperior("Marcos", "i",
                        "faculdade das margaridas");
        FuncionarioEnsinoSuperior funcionarioEnsinoSuperior1 =
                new FuncionarioEnsinoSuperior("Vanessa", "j",
                        "faculdade das margaridas");

        Funcionario[] funcionarios = new Funcionario[]{funcionarioEnsinoBasico,
        funcionarioEnsinoBasico1, funcionarioEnsinoBasico2, funcionarioEnsinoBasico3,
        funcionarioEnsinoMedio, funcionarioEnsinoMedio1, funcionarioEnsinoMedio2,
        funcionarioEnsinoMedio3, funcionarioEnsinoSuperior, funcionarioEnsinoSuperior1};

        double custos = 0.0;
        for (Funcionario funcionario : funcionarios) {
            if (funcionario instanceof FuncionarioEnsinoBasico) {
                custos += FuncionarioEnsinoBasico.calcularRenda();
            } else if (funcionario instanceof FuncionarioEnsinoMedio) {
                custos += FuncionarioEnsinoMedio.calcularRenda();
            } else if (funcionario instanceof FuncionarioEnsinoSuperior) {
                custos += FuncionarioEnsinoSuperior.calcularRenda();
            }
            System.out.println(funcionario);
        }
        System.out.println("Gastos: " + custos);

    }
}
