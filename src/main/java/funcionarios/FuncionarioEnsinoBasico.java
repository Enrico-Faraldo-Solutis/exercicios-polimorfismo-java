package funcionarios;

public class FuncionarioEnsinoBasico extends FuncionarioEnsinoObrigatorio{
    public FuncionarioEnsinoBasico() {
    }

    public FuncionarioEnsinoBasico(String nome, String codigoFuncional, String nomeEscola) {
        super(nome, codigoFuncional, nomeEscola);
    }

    public static Double calcularRenda() {
        return Funcionario.calcularRenda() * 1.1;
    }

    @Override
    public Double calcularRendaComissao() {
        return super.calcularRendaComissao() * 1.1;
    }
}
