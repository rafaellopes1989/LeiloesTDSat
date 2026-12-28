import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class ProdutosDAO {

    private Connection conn;
    private PreparedStatement prep;
    private ResultSet resultset;

    public void cadastrarProduto(ProdutosDTO produto) {
        String sql = "INSERT INTO produtos (nome, valor, status) VALUES (?, ?, ?)";
        try {
            conn = new conectaDAO().connectDB();
            prep = conn.prepareStatement(sql);
            prep.setString(1, produto.getNome());
            prep.setInt(2, produto.getValor());
            prep.setString(3, produto.getStatus() == null ? "A Venda" : produto.getStatus());
            prep.executeUpdate();
            JOptionPane.showMessageDialog(null, "Produto cadastrado com sucesso!");
        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar: " + erro.getMessage());
        } finally {
            fecharRecursos();
        }
    }

    public ArrayList<ProdutosDTO> listarProdutos() {
        ArrayList<ProdutosDTO> listagem = new ArrayList<>();
        String sql = "SELECT id, nome, valor, status FROM produtos ORDER BY id";
        try {
            conn = new conectaDAO().connectDB();
            prep = conn.prepareStatement(sql);
            resultset = prep.executeQuery();
            while (resultset.next()) {
                ProdutosDTO dto = new ProdutosDTO();
                dto.setId(resultset.getInt("id"));
                dto.setNome(resultset.getString("nome"));
                dto.setValor(resultset.getInt("valor"));
                dto.setStatus(resultset.getString("status"));
                listagem.add(dto);
            }
        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "Erro ao listar: " + erro.getMessage());
        } finally {
            fecharRecursos();
        }
        return listagem;
    }

    public void venderProduto(int id) {
        String sql = "UPDATE produtos SET status = 'Vendido' WHERE id = ?";
        try {
            conn = new conectaDAO().connectDB();
            prep = conn.prepareStatement(sql);
            prep.setInt(1, id);
            int linhas = prep.executeUpdate();
            if (linhas > 0) {
                JOptionPane.showMessageDialog(null, "Produto atualizado para Vendido!");
            } else {
                JOptionPane.showMessageDialog(null, "ID não encontrado.");
            }
        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "Erro ao vender produto: " + erro.getMessage());
        } finally {
            fecharRecursos();
        }
    }

    public ArrayList<ProdutosDTO> listarProdutosVendidos() {
        ArrayList<ProdutosDTO> vendidos = new ArrayList<>();
        String sql = "SELECT id, nome, valor, status FROM produtos WHERE status = 'Vendido' ORDER BY id";
        try {
            conn = new conectaDAO().connectDB();
            prep = conn.prepareStatement(sql);
            resultset = prep.executeQuery();
            while (resultset.next()) {
                ProdutosDTO dto = new ProdutosDTO();
                dto.setId(resultset.getInt("id"));
                dto.setNome(resultset.getString("nome"));
                dto.setValor(resultset.getInt("valor"));
                dto.setStatus(resultset.getString("status"));
                vendidos.add(dto);
            }
        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "Erro ao consultar vendas: " + erro.getMessage());
        } finally {
            fecharRecursos();
        }
        return vendidos;
    }

    private void fecharRecursos() {
        try { if (resultset != null) resultset.close(); } catch (SQLException ignored) {}
        try { if (prep != null) prep.close(); } catch (SQLException ignored) {}
        try { if (conn != null) conn.close(); } catch (SQLException ignored) {}
    }
}