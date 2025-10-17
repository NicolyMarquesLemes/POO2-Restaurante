
package DAO;

import DTO.clienteDTO;
import VIEW.telaCliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class clienteDAO {
    
    Connection conexao = null;
    PreparedStatement pst = null;
    ResultSet rs = null;
    
      public void inserirCliente (clienteDTO objclienteDTO) {
        String sql = "insert into clientes (id_cliente, nome, telefone, email)"
                + " values (?, ?, ?, ?)";
        conexao = conexaoDAO.conector();

        try {
            pst = conexao.prepareStatement(sql);
            pst.setInt(1, objclienteDTO.getID());
            pst.setString(2, objclienteDTO.getNome());
            pst.setString(3, objclienteDTO.getTelefone());
            pst.setString(4, objclienteDTO.getEmail());
            int add  = pst.executeUpdate();
            if (add > 0) {
                pesquisaAuto();
                pst.close();
                limparCampos();
                JOptionPane.showMessageDialog(null, "Cliente inserido com sucesso! ");
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(null, " Método Inserir " + e);
        }
        
      }
      
      public void pesquisar(clienteDTO objclienteDTO) {
        String sql = "select * from clientes where id_cliente = ?";
        conexao = conexaoDAO.conector();

        try {
            pst = conexao.prepareStatement(sql);
            pst.setInt(1, objclienteDTO.getID());
            rs = pst.executeQuery();
            if (rs.next()) {
                telaCliente.txtemail.setText(rs.getString(2));
                telaCliente.txtnome.setText(rs.getString(3));
                telaCliente.txttelefone.setText(rs.getString(4));
                conexao.close();
            } else {
                JOptionPane.showMessageDialog(null, "Cliente não cadastrado!");
                limparCampos();
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, " Método Pesquisar" + e);
        }
      }
      
      public void pesquisaAuto() {
        String sql = "select * from clientes";
        conexao = conexaoDAO.conector();

        try {
            pst = conexao.prepareStatement(sql);
            rs = pst.executeQuery();
            DefaultTableModel model = (DefaultTableModel) telaCliente.tbClientes.getModel();
            model.setNumRows(0);

            while (rs.next()) {
                int id = rs.getInt("id_cliente");
                String nome = rs.getString("nome");
                String telefone = rs.getString("telefone");
                String email = rs.getString("email");
                model.addRow(new Object[]{id, nome, telefone, email});
            }
            conexao.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, " Método Pesquisar Automático " + e);
        }
    }
        
        public void editar(clienteDTO objclienteDTO) {
        String sql = "update clientes set  nome = ?, telefone = ?, email = ? where id_cliente = ?";
        conexao = conexaoDAO.conector();
        try {
            pst = conexao.prepareStatement(sql);
            pst.setInt(4, objclienteDTO.getID());
            pst.setString(1, objclienteDTO.getNome());
            pst.setString(2, objclienteDTO.getTelefone());
            pst.setString(3, objclienteDTO.getEmail());
            int add = pst.executeUpdate();
            if (add > 0) {
                JOptionPane.showMessageDialog(null, "Cliente editado com sucesso!");
                pesquisaAuto();
                conexao.close();
                limparCampos();
            }
        }
        
        catch (Exception e) {    JOptionPane.showMessageDialog(null, " Método editar " + e); 
    }
    }
        public void deletar(clienteDTO objclienteDTO) {
        String sql = "delete from clientes where id_cliente = ?";
        conexao = conexaoDAO.conector();

        try {
            pst = conexao.prepareStatement(sql);
            pst.setInt(1, objclienteDTO.getID());
            int del = pst.executeUpdate();
            if (del > 0) {
                JOptionPane.showMessageDialog(null, " Cliente deletado com sucesso!");
                pesquisaAuto();
                conexao.close();
                limparCampos();
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, " Método deletar " + e);
        }
    }

    public void limparCampos() {
        telaCliente.txtid.setText(null);
        telaCliente.txtnome.setText(null);
        telaCliente.txttelefone.setText(null);
        telaCliente.txtemail.setText(null);
    }

}


