package funcionarios;

public class Funcionario {
    protected String nome;
    protected String codigoFuncional;
    protected CargoComissoes cargoComissoes;

    public Funcionario(String nome, String codigoFuncional) {
        this.nome = nome;
        this.codigoFuncional = codigoFuncional;
    }

    public Funcionario(String nome, String codigoFuncional, CargoComissoes cargoComissoes) {
        this.nome = nome;
        this.codigoFuncional = codigoFuncional;
        this.cargoComissoes = cargoComissoes;
    }

    public Funcionario() {
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCodigoFuncional() {
        return codigoFuncional;
    }

    public void setCodigoFuncional(String codigoFuncional) {
        this.codigoFuncional = codigoFuncional;
    }

    public static Double calcularRenda(){
        return 1000.0;
    }

    public Double calcularRendaComissao(){
        if (cargoComissoes == CargoComissoes.GERENTE){
            return 1000.0 + ComissaoCalculator.calcularComissaoGerente();
        }
        else if (cargoComissoes == CargoComissoes.SUPERVISOR){
            return 1000.0 + ComissaoCalculator.calcularComissaoSupervisor();
        }
        else if (cargoComissoes == CargoComissoes.VENDEDOR){
            return 1000.0 + ComissaoCalculator.calcularComissaoVendedor();
        }
        return 0.0;
    }

    public CargoComissoes getCargoComissoes() {
        return cargoComissoes;
    }

    public void setCargoComissoes(CargoComissoes cargoComissoes) {
        this.cargoComissoes = cargoComissoes;
    }

    @Override
    public String toString() {
        return "Funcionario{" +
                "codigoFuncional='" + codigoFuncional + '\'' +
                ", nome='" + nome + '\'' +
                '}';
    }
}
