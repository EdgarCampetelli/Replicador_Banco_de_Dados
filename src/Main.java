import database.model.TB_REPLICACAO_PROCESSO;

public class Main {
    public static void main(String[] args) {

        TB_REPLICACAO_PROCESSO processo = new TB_REPLICACAO_PROCESSO(1L,"teste","teste",true);
        System.out.println(processo);
    }
}
