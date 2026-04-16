package funcionarios;

public class ComissaoTest {
    public static void main(String[] args) {

        Funcionario gerente = new Funcionario("nome", "xpto",
                CargoComissoes.GERENTE);

        Funcionario supervisor = new Funcionario("nome", "xpto",
                CargoComissoes.SUPERVISOR);

        Funcionario supervisor1 = new Funcionario("nome", "xpto",
                CargoComissoes.SUPERVISOR);

        Funcionario vendedor = new Funcionario("nome", "xpto",
                CargoComissoes.VENDEDOR);

        Funcionario vendedor1 = new Funcionario("nome", "xpto",
                CargoComissoes.VENDEDOR);

        Funcionario vendedor2 = new Funcionario("nome", "xpto",
                CargoComissoes.VENDEDOR);

        Funcionario vendedor3 = new Funcionario("nome", "xpto",
                CargoComissoes.VENDEDOR);

        Funcionario vendedor4 = new Funcionario("nome", "xpto",
                CargoComissoes.VENDEDOR);

        Funcionario vendedor5 = new Funcionario("nome", "xpto",
                CargoComissoes.VENDEDOR);

        Funcionario vendedor6 = new Funcionario("nome", "xpto",
                CargoComissoes.VENDEDOR);

        Funcionario[] funcionarios = new Funcionario[]{gerente, supervisor, supervisor1,
        vendedor, vendedor1, vendedor2, vendedor3, vendedor4, vendedor5, vendedor6};

        double custos = 0;
        for (Funcionario funcionario : funcionarios){
            custos += funcionario.calcularRendaComissao();
        }
        System.out.println("Custos: " + custos);
    }
}
