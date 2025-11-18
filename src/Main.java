public class Main {
    public static void main(String[] args) {
        try {
               testarUsuario(); // descomentar as linhas abaixo uma a uma, de cada vez.
            // testarCategoria();
            // testarIngrediente();
            // testarReceita();
            // testarComentario();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Usuario
    private static void testarUsuario() throws Exception {
        UsuarioDAO dao = new UsuarioDAO();

        System.out.println("-- Inserir Usuario --");
        Usuario u = new Usuario("Aluno Teste", "aluno@exemplo.com");
        dao.inserir(u);
        System.out.println("Inserido com id: " + u.getId());

        System.out.println("-- Listar Usuarios --");
        for (Usuario x : dao.listar()) {
            System.out.println(x);
        }

        System.out.println("-- Atualizar Usuario (ex: id do primeiro) --");
        if (!dao.listar().isEmpty()) {
            Usuario primeiro = dao.listar().get(0);
            primeiro.setNome(primeiro.getNome() + " (Atualizado)");
            dao.atualizar(primeiro);
            System.out.println("Atualizado: " + primeiro);
        }

        System.out.println("-- Deletar Usuario (ex: id do primeiro) --");
        if (!dao.listar().isEmpty()) {
            int id = dao.listar().get(0).getId();
            dao.deletar(id);
            System.out.println("Deletado id: " + id);
        }
    }

    // Categoria
    private static void testarCategoria() throws Exception {
        CategoriaDAO dao = new CategoriaDAO();
        Categoria c = new Categoria("Bolos", "Doces e tortas");
        dao.inserir(c);
        System.out.println("Inserido: " + c.getId());
        for (Categoria x : dao.listar()) System.out.println(x);
        c.setNome(c.getNome() + " (U)"); dao.atualizar(c);
        dao.deletar(c.getId());
    }

    // Ingrediente
    private static void testarIngrediente() throws Exception {
        IngredienteDAO dao = new IngredienteDAO();
        Ingrediente i = new Ingrediente("Farinha"); dao.inserir(i);
        System.out.println("Inserido: " + i.getId());
        for (Ingrediente x : dao.listar()) System.out.println(x);
        i.setNome(i.getNome() + " (U)"); dao.atualizar(i);
        dao.deletar(i.getId());
    }

    // Receita
    private static void testarReceita() throws Exception {
        ReceitaDAO dao = new ReceitaDAO();
        Receita r = new Receita("Bolo Simples", "Modo de preparo...", null, null);
        dao.inserir(r);
        System.out.println("Inserido: " + r.getId());
        for (Receita x : dao.listar()) System.out.println(x);
        r.setTitulo(r.getTitulo() + " (U)"); dao.atualizar(r);
        dao.deletar(r.getId());
    }

    // Comentario
    private static void testarComentario() throws Exception {
        ComentarioDAO dao = new ComentarioDAO();
        Comentario c = new Comentario(null, null, "Ótima receita!"); dao.inserir(c);
        System.out.println("Inserido: " + c.getId());
        for (Comentario x : dao.listar()) System.out.println(x);
        c.setConteudo(c.getConteudo() + " (U)"); dao.atualizar(c);
        dao.deletar(c.getId());
    }
}
