package funcionarios;

public abstract class FuncionarioEnsinoObrigatorio extends Funcionario{
    protected String nomeEscola;

    public FuncionarioEnsinoObrigatorio() {
    }

    public FuncionarioEnsinoObrigatorio(String nome, String codigoFuncional, String nomeEscola) {
        super(nome, codigoFuncional);
        this.nomeEscola = nomeEscola;
    }

    public String getNomeEscola() {
        return nomeEscola;
    }

    public void setNomeEscola(String nomeEscola) {
        this.nomeEscola = nomeEscola;
    }
}
