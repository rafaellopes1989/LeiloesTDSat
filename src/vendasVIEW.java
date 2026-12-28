import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class vendasVIEW extends JFrame {

    public vendasVIEW() {
        setTitle("Produtos Vendidos");
        setSize(580, 380);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        JLabel titulo = new JLabel("Lista de Produtos Vendidos");
        titulo.setBounds(200, 15, 220, 25);
        add(titulo);

        DefaultTableModel modelo = new DefaultTableModel(
            new Object[]{"ID", "Nome", "Valor", "Status"}, 0
        );
        JTable tabela = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBounds(25, 55, 520, 220);
        add(scroll);

        ProdutosDAO dao = new ProdutosDAO();
        ArrayList<ProdutosDTO> lista = dao.listarProdutosVendidos();
        for (ProdutosDTO p : lista) {
            modelo.addRow(new Object[]{p.getId(), p.getNome(), p.getValor(), p.getStatus()});
        }

        JButton btnFechar = new JButton("Fechar");
        btnFechar.setBounds(235, 295, 100, 30);
        btnFechar.addActionListener(e -> dispose());
        add(btnFechar);
    }
}