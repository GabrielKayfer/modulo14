/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package cadastrocliente;

import cadastrocliente.domain.Cliente;
import cadastrocliente.service.ClienteService;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class TelaPrincipal extends javax.swing.JFrame {
    
    private boolean modoEdicao = false;
    
    private String cpfOriginalEdicao = null;
    
    private final ClienteService clienteService;
    
    public TelaPrincipal(ClienteService clienteService) {
        this.clienteService = clienteService;
        initComponents();
        initCustomComponents();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblName = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        btnSave = new javax.swing.JButton();
        lblCPF = new javax.swing.JLabel();
        txtCPF = new javax.swing.JTextField();
        lblTel = new javax.swing.JLabel();
        lblEnd = new javax.swing.JLabel();
        lblNumber = new javax.swing.JLabel();
        lblCity = new javax.swing.JLabel();
        lblState = new javax.swing.JLabel();
        txtTel = new javax.swing.JTextField();
        txtEnd = new javax.swing.JTextField();
        txtNumber = new javax.swing.JTextField();
        txtCity = new javax.swing.JTextField();
        txtState = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelaClientes = new javax.swing.JTable();
        btnExcluir = new javax.swing.JButton();
        btnAtualizar = new javax.swing.JButton();
        btnLimpar = new javax.swing.JButton();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        menuItemSair = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblName.setText("Nome:");

        txtName.addActionListener(this::txtNameActionPerformed);

        btnSave.setText("Salvar");
        btnSave.addActionListener(this::btnSaveActionPerformed);

        lblCPF.setText("CPF:");

        txtCPF.addActionListener(this::txtCPFActionPerformed);

        lblTel.setText("Telefone:");

        lblEnd.setText("Endereço:");

        lblNumber.setText("Número:");

        lblCity.setText("Cidade:");

        lblState.setText("Estado:");

        txtTel.addActionListener(this::txtTelActionPerformed);

        txtEnd.addActionListener(this::txtEndActionPerformed);

        txtNumber.addActionListener(this::txtNumberActionPerformed);

        txtCity.addActionListener(this::txtCityActionPerformed);

        txtState.addActionListener(this::txtStateActionPerformed);

        tabelaClientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Nome", "CPF", "Telefone", "Endereço"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tabelaClientes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabelaClientesMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tabelaClientes);
        if (tabelaClientes.getColumnModel().getColumnCount() > 0) {
            tabelaClientes.getColumnModel().getColumn(0).setResizable(false);
            tabelaClientes.getColumnModel().getColumn(1).setResizable(false);
            tabelaClientes.getColumnModel().getColumn(2).setResizable(false);
            tabelaClientes.getColumnModel().getColumn(3).setResizable(false);
        }

        btnExcluir.setText("Excluir");
        btnExcluir.addActionListener(this::btnExcluirActionPerformed);

        btnAtualizar.setText("Atualizar");
        btnAtualizar.addActionListener(this::btnAtualizarActionPerformed);

        btnLimpar.setText("Limpar");
        btnLimpar.addActionListener(this::btnLimparActionPerformed);

        jMenu1.setText("Opções:");
        jMenu1.addActionListener(this::jMenu1ActionPerformed);

        menuItemSair.setText("Sair");
        menuItemSair.addActionListener(this::menuItemSairActionPerformed);
        jMenu1.add(menuItemSair);

        jMenuBar1.add(jMenu1);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 555, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTel)
                            .addComponent(lblName))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtName, javax.swing.GroupLayout.DEFAULT_SIZE, 196, Short.MAX_VALUE)
                            .addComponent(txtTel))
                        .addGap(18, 18, 18)
                        .addComponent(lblCPF, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtCPF, javax.swing.GroupLayout.PREFERRED_SIZE, 184, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblEnd)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtEnd, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lblNumber)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtNumber, javax.swing.GroupLayout.PREFERRED_SIZE, 1, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addComponent(lblCity)
                                .addGap(18, 18, 18)
                                .addComponent(txtCity, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(lblState)
                                .addGap(7, 7, 7)
                                .addComponent(txtState, javax.swing.GroupLayout.PREFERRED_SIZE, 1, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnSave)
                                .addGap(47, 47, 47)
                                .addComponent(btnExcluir)
                                .addGap(64, 64, 64)))
                        .addGap(97, 97, 97)
                        .addComponent(btnAtualizar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnLimpar)))
                .addContainerGap(317, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblName)
                    .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCPF)
                    .addComponent(txtCPF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTel)
                    .addComponent(txtTel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblEnd)
                    .addComponent(txtEnd, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNumber)
                    .addComponent(txtNumber, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCity)
                    .addComponent(txtCity, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblState)
                    .addComponent(txtState, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnExcluir)
                    .addComponent(btnSave)
                    .addComponent(btnAtualizar)
                    .addComponent(btnLimpar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 7, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(86, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jMenu1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenu1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jMenu1ActionPerformed

    private void menuItemSairActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuItemSairActionPerformed
        int result = JOptionPane.showConfirmDialog(this, "Deseja sair da aplicação?", "Sair", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
                if(result == JOptionPane.YES_OPTION) {
        System.exit(0);
                }
                
    }//GEN-LAST:event_menuItemSairActionPerformed

    private void txtNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNameActionPerformed

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
    if (modoEdicao) {
    JOptionPane.showMessageDialog(this,
            "Você está em modo edição. Use o botão Atualizar.",
            "Aviso",
            JOptionPane.WARNING_MESSAGE);
    return;
}
        
    String nome = txtName.getText();
    String cpf = txtCPF.getText();
    String tel = txtTel.getText();
    String end = txtEnd.getText();
    String numero = txtNumber.getText();
    String cidade = txtCity.getText();
    String estado = txtState.getText();
    
    if (modoEdicao) {
   JOptionPane.showMessageDialog(this, "Use o botão Atualizar.");
   return;
        }
    
    if (!isCamposValidos(nome, cpf, tel, end, numero, cidade, estado)) {
        JOptionPane.showMessageDialog(this,
                "Todos os campos devem ser preenchidos.",
                "Erro",
                JOptionPane.ERROR_MESSAGE);
        return;
    }

    String mensagem = clienteService.cadastrar(
            nome, cpf, tel, end, numero, cidade, estado
    );

    JOptionPane.showMessageDialog(this, mensagem);

    if (mensagem.toLowerCase().contains("sucesso")) {
    limparCampos();
    carregarTabela();
    }
    }//GEN-LAST:event_btnSaveActionPerformed

    private void txtCPFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCPFActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCPFActionPerformed

    private void txtNumberActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNumberActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNumberActionPerformed

    private void txtCityActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCityActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCityActionPerformed

    private void txtStateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtStateActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtStateActionPerformed

    private void txtTelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTelActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTelActionPerformed

    private void txtEndActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtEndActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEndActionPerformed

    private void tabelaClientesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabelaClientesMouseClicked
        int linhaSelecionada = tabelaClientes.getSelectedRow();
               
            if (linhaSelecionada == -1) {
                JOptionPane.showMessageDialog(this,
                        "Selecione um cliente na tabela.",
                        "Aviso",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            String cpf = String.valueOf(tabelaClientes.getValueAt(linhaSelecionada, 1));

            Cliente cliente = clienteService.consultarCliente(cpf);

            if (cliente == null) {
                JOptionPane.showMessageDialog(this,
                        "Cliente não encontrado.",
                        "Erro",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            txtName.setText(cliente.getNome());
            txtCPF.setText(cliente.getCpf());
            txtTel.setText(cliente.getTel());
            txtEnd.setText(cliente.getEnd());
            txtNumber.setText(String.valueOf(cliente.getNumero()));
            txtCity.setText(cliente.getCidade());
            txtState.setText(cliente.getEstado());
            
            modoEdicao = true;
            txtCPF.setEnabled(false);
    }//GEN-LAST:event_tabelaClientesMouseClicked

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed
        int linhaSelecionada = tabelaClientes.getSelectedRow();

if (linhaSelecionada == -1) {
    JOptionPane.showMessageDialog(this,
            "Selecione um cliente na tabela.",
            "Aviso",
            JOptionPane.WARNING_MESSAGE);
    return;
}

String cpf = String.valueOf(tabelaClientes.getValueAt(linhaSelecionada, 1));

int confirmacao = JOptionPane.showConfirmDialog(
        this,
        "Deseja realmente remover este cliente?",
        "Confirmação",
        JOptionPane.YES_NO_OPTION
);

if (confirmacao != JOptionPane.YES_OPTION) {
    return;
}

boolean removido = clienteService.remover(cpf);

if (removido) {
    JOptionPane.showMessageDialog(this,
            "Cliente removido com sucesso!");
    carregarTabela();
    limparCampos();
} else {
    JOptionPane.showMessageDialog(this,
            "Cliente não encontrado.",
            "Erro",
            JOptionPane.ERROR_MESSAGE);
}

    }//GEN-LAST:event_btnExcluirActionPerformed

    private void btnAtualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAtualizarActionPerformed


    if (!modoEdicao) {
        JOptionPane.showMessageDialog(this,
                "Selecione um cliente na tabela antes de atualizar.",
                "Aviso",
                JOptionPane.WARNING_MESSAGE);
        return;
    }

    String nome = txtName.getText();
    String cpf = txtCPF.getText();    
    String tel = txtTel.getText();
    String end = txtEnd.getText();
    String numero = txtNumber.getText();
    String cidade = txtCity.getText();
    String estado = txtState.getText();

    if (!isCamposValidos(nome, cpf, tel, end, numero, cidade, estado)) {
        JOptionPane.showMessageDialog(this,
                "Todos os campos devem ser preenchidos.",
                "Erro",
                JOptionPane.ERROR_MESSAGE);
        return;
    }

    String mensagem = clienteService.atualizar(
            nome, cpf, tel, end, numero, cidade, estado
    );

    JOptionPane.showMessageDialog(this, mensagem);

    if (mensagem.toLowerCase().contains("sucesso")) {
        carregarTabela();
        limparCampos();
        modoEdicao = false;
    }

    }//GEN-LAST:event_btnAtualizarActionPerformed

    private void btnLimparActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimparActionPerformed


    limparCampos();

    modoEdicao = false;

    JOptionPane.showMessageDialog(this,
            "Campos limpos. Modo cadastro ativado.",
            "Info",
            JOptionPane.INFORMATION_MESSAGE);

    }//GEN-LAST:event_btnLimparActionPerformed
    


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAtualizar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnLimpar;
    private javax.swing.JButton btnSave;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCPF;
    private javax.swing.JLabel lblCity;
    private javax.swing.JLabel lblEnd;
    private javax.swing.JLabel lblName;
    private javax.swing.JLabel lblNumber;
    private javax.swing.JLabel lblState;
    private javax.swing.JLabel lblTel;
    private javax.swing.JMenuItem menuItemSair;
    private javax.swing.JTable tabelaClientes;
    private javax.swing.JTextField txtCPF;
    private javax.swing.JTextField txtCity;
    private javax.swing.JTextField txtEnd;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtNumber;
    private javax.swing.JTextField txtState;
    private javax.swing.JTextField txtTel;
    // End of variables declaration//GEN-END:variables

    private boolean isCamposValidos(String... campos) {
    for (String campo : campos) {
        if (campo == null || campo.trim().isEmpty()) {
            return false;
        }
    }
    return true;
}
    
    private void limparCampos() {
    txtName.setText("");
    txtCPF.setText("");
    txtTel.setText("");
    txtEnd.setText("");
    txtNumber.setText("");
    txtCity.setText("");
    txtState.setText("");
    txtCPF.setEnabled(true);

    txtName.requestFocus();
}
    
    private void carregarTabela() {

    DefaultTableModel model = (DefaultTableModel) tabelaClientes.getModel();
    model.setRowCount(0); // limpa tabela antes de carregar

    List<Cliente> clientes = clienteService.buscarTodos();

    for (Cliente cliente : clientes) {
        model.addRow(new Object[]{
            cliente.getNome(),
            cliente.getCpf(),
            cliente.getTel(),
            cliente.getEnd()
        });
    }
}

    private void initCustomComponents() {

    setLocationRelativeTo(null);

    DefaultTableModel model = new DefaultTableModel();
    model.addColumn("Nome");
    model.addColumn("CPF");
    model.addColumn("Telefone");
    model.addColumn("Endereço");

    tabelaClientes.setModel(model);

    carregarTabela();
}
    
}
