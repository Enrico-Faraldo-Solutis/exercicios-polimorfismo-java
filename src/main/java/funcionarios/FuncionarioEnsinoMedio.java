package funcionarios;

public class FuncionarioEnsinoMedio extends FuncionarioEnsinoObrigatorio{
    public FuncionarioEnsinoMedio() {
    }

    public FuncionarioEnsinoMedio(String nome, String codigoFuncional, String nomeEscola) {
        super(nome, codigoFuncional, nomeEscola);
    }

    public static Double calcularRenda() {
        return FuncionarioEnsinoBasico.calcularRenda() * 1.5;
    }

    @Override
    public Double calcularRendaComissao() {
        return super.calcularRendaComissao() * 1.1 * 1.5;
    }
}
