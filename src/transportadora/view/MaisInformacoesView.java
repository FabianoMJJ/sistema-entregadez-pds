package transportadora.view;

import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class MaisInformacoesView extends JDialog {

	private static final long serialVersionUID = 1L;

	private final JPanel contentPanel = new JPanel();

	public MaisInformacoesView(Frame owner) {
		super(owner, "Mais Informações", true);
		setBounds(100, 100, 460, 380);
		getContentPane().setLayout(null);
		contentPanel.setBounds(0, 0, 444, 341);
		getContentPane().add(contentPanel);
		contentPanel.setLayout(null);

		JTextArea txtInfo = new JTextArea();
		txtInfo.setEditable(false);
		txtInfo.setLineWrap(true);
		txtInfo.setWrapStyleWord(true);
		txtInfo.setText(
				"REGRAS DE FRETE\n"
				+ "- Padrão: entrega em até 7 dias úteis.\n"
				+ "- Expresso: entrega em até 3 dias úteis, com valor maior.\n"
				+ "- Econômico: entrega em até 12 dias úteis, com menor valor.\n\n"
				+ "PRAZOS\n"
				+ "Os prazos contam a partir da confirmação do pedido e podem variar conforme a região.\n\n"
				+ "SUPORTE\n"
				+ "Atendimento de segunda a sexta, das 8h às 18h.\n"
				+ "Telefone: (47) 99662-2322\n"
				+ "E-mail: entregadez@gmail.com");

		JScrollPane scrollPane = new JScrollPane(txtInfo);
		scrollPane.setBounds(20, 20, 404, 250);
		contentPanel.add(scrollPane);

		JButton btnFechar = new JButton("Fechar");
		btnFechar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btnFechar.setBounds(172, 285, 100, 30);
		contentPanel.add(btnFechar);
	}
}
