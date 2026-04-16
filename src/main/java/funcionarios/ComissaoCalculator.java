package funcionarios;

public abstract class ComissaoCalculator {
    public static Double calcularComissaoGerente(){
        return 1500.0;
    }

    public static Double calcularComissaoSupervisor(){
        return 600.0;
    }

    public static Double calcularComissaoVendedor(){
        return 250.0;
    }

}
