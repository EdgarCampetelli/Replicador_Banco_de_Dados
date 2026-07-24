package database.model;

public class TB_REPLICACAO_DIRECAO {

    private long id;
    private String direcao_origin;
    private String direcao_destino;
    private String user_origin;
    private String user_destino;
    private String password_origin;
    private String password_destino;
    private boolean habilitado;
    private long processo_id;

    public TB_REPLICACAO_DIRECAO() {
    }

    public TB_REPLICACAO_DIRECAO(long id, String direcao_origin, String direcao_destino, String user_origin, String user_destino, String password_origin, String password_destino, boolean habilitado, long processo_id) {
        this.id = id;
        this.direcao_origin = direcao_origin;
        this.direcao_destino = direcao_destino;
        this.user_origin = user_origin;
        this.user_destino = user_destino;
        this.password_origin = password_origin;
        this.password_destino = password_destino;
        this.habilitado = habilitado;
        this.processo_id = processo_id;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getDirecao_origin() {
        return direcao_origin;
    }

    public void setDirecao_origin(String direcao_origin) {
        this.direcao_origin = direcao_origin;
    }

    public String getDirecao_destino() {
        return direcao_destino;
    }

    public void setDirecao_destino(String direcao_destino) {
        this.direcao_destino = direcao_destino;
    }

    public String getUser_origin() {
        return user_origin;
    }

    public void setUser_origin(String user_origin) {
        this.user_origin = user_origin;
    }

    public String getUser_destino() {
        return user_destino;
    }

    public void setUser_destino(String user_destino) {
        this.user_destino = user_destino;
    }

    public String getPassword_origin() {
        return password_origin;
    }

    public void setPassword_origin(String password_origin) {
        this.password_origin = password_origin;
    }

    public String getPassword_destino() {
        return password_destino;
    }

    public void setPassword_destino(String password_destino) {
        this.password_destino = password_destino;
    }

    public boolean isHabilitado() {
        return habilitado;
    }

    public void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
    }

    public long getProcesso_id() {
        return processo_id;
    }

    public void setProcesso_id(long processo_id) {
        this.processo_id = processo_id;
    }
}
