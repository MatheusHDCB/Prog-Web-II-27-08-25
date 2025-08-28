public class Main {
    public static void main(String[] args) {
        Filho filho = new Filho();
        filho.setNome("Lucas");
        filho.setPeso(60);

        Pai pai = new Pai();
        pai.setNome("Carlos");
        pai.setProfissao("Engenheiro");

        Avo avo = new Avo();
        avo.setNome("João");
        avo.setIdade(70);

        Reflexao reflexao = new Reflexao();

        reflexao.listarAtributos(filho);
        reflexao.listarMetodos(filho);

        reflexao.listarAtributos(pai);
        reflexao.listarMetodos(pai);

        reflexao.listarAtributos(avo);
        reflexao.listarMetodos(avo);
    }
}