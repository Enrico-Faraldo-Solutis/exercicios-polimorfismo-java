package funcionarios;

public class FuncionarioEnsinoSuperior extends Funcionario{
    protected String nomeUniversidade;

    public FuncionarioEnsinoSuperior() {
    }

    public FuncionarioEnsinoSuperior(String nome, String codigoFuncional, String nomeUniversidade) {
        super(nome, codigoFuncional);
        this.nomeUniversidade = nomeUniversidade;
    }

    public String getNomeUniversidade() {
        return nomeUniversidade;
    }

    public void setNomeUniversidade(String nomeUniversidade) {
        this.nomeUniversidade = nomeUniversidade;
    }

    public static Double calcularRenda(){
        return FuncionarioEnsinoMedio.calcularRenda() * 2.0;
    }

    @Override
    public Double calcularRendaComissao() {
        return super.calcularRendaComissao() * 1.1 * 1.5 * 2.0;
    }
}
