public class Comentario {
    private int id;
    private Integer idReceita;
    private Integer idUsuario;
    private String conteudo;

    public Comentario() {}

    public Comentario(Integer idReceita, Integer idUsuario, String conteudo) {
        this.idReceita = idReceita; this.idUsuario = idUsuario; this.conteudo = conteudo;
    }

    public Comentario(int id, Integer idReceita, Integer idUsuario, String conteudo) {
        this.id = id; this.idReceita = idReceita; this.idUsuario = idUsuario; this.conteudo = conteudo;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Integer getIdReceita() { return idReceita; }
    public void setIdReceita(Integer idReceita) { this.idReceita = idReceita; }
    public Integer getIdUsuario() { return idUsuario; }
    public void setIdUsuario(Integer idUsuario) { this.idUsuario = idUsuario; }
    public String getConteudo() { return conteudo; }
    public void setConteudo(String conteudo) { this.conteudo = conteudo; }

    @Override
    public String toString() {
        return "Comentario{id=" + id + ", idReceita=" + idReceita + ", idUsuario=" + idUsuario + ", conteudo='" + conteudo + "'}";
    }
}
