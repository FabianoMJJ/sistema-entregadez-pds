package transportadora.view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

import transportadora.controller.EntregaController;

import java.awt.Font;
import javax.swing.ImageIcon;
import java.awt.Color;
import java.awt.Panel;
import java.awt.Canvas;

public class MainView extends JFrame {

	private static final long serialVersionUID = 1L;

	private JPanel contentPane;
	private JTextField txtCpf;
	private JTextField txtNome;
	private JTextField txtLocal;
	private JRadioButton rdbPadrao;
	private JRadioButton rdbExpresso;
	private JRadioButton rdbEconomico;
	private JCheckBox chkSeguro;
	private JCheckBox chkPrioritaria;
	private final ButtonGroup buttonGroupFrete = new ButtonGroup();

	private EntregaController controller = new EntregaController();
	private JLabel fundoImagem;
	private JPanel panel;
	private JPanel panel_1;
	private JPanel panel_2;
	private JPanel panel_3;
	private JPanel panel_4;

	public MainView() {
		setTitle("Transportadora e Entregas");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 520, 450);
		contentPane = new JPanel();
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		panel_4 = new JPanel();
		panel_4.setBackground(new Color(0, 128, 192));
		panel_4.setBounds(20, 249, 185, 25);
		contentPane.add(panel_4);
		
				JLabel lblOpcoes = new JLabel("Opções Adicionais de Envio:");
				panel_4.add(lblOpcoes);
				lblOpcoes.setFont(new Font("Tahoma", Font.BOLD, 12));
				lblOpcoes.setBackground(new Color(255, 255, 255));
				lblOpcoes.setForeground(new Color(255, 255, 255));
		
		panel_3 = new JPanel();
		panel_3.setBackground(new Color(0, 128, 192));
		panel_3.setBounds(20, 189, 140, 20);
		contentPane.add(panel_3);
		
				JLabel lblFrete = new JLabel("Modalidade de Frete:");
				panel_3.add(lblFrete);
				lblFrete.setForeground(new Color(255, 255, 255));
				lblFrete.setFont(new Font("Tahoma", Font.BOLD, 12));
		
		panel_2 = new JPanel();
		panel_2.setBackground(new Color(0, 128, 192));
		panel_2.setBounds(20, 129, 250, 24);
		contentPane.add(panel_2);
		
				JLabel lblLocal = new JLabel("Local de Entrega (endereço completo):");
				panel_2.add(lblLocal);
				lblLocal.setForeground(new Color(255, 255, 255));
				lblLocal.setFont(new Font("Tahoma", Font.BOLD, 12));
		
		panel_1 = new JPanel();
		panel_1.setBackground(new Color(0, 135, 192));
		panel_1.setBounds(20, 73, 110, 24);
		contentPane.add(panel_1);
		
				JLabel lblNome = new JLabel("Nome do Cliente:");
				panel_1.add(lblNome);
				lblNome.setForeground(new Color(255, 255, 255));
				lblNome.setBackground(new Color(255, 255, 255));
				lblNome.setFont(new Font("Tahoma", Font.BOLD, 12));
		
		panel = new JPanel();
		panel.setBackground(new Color(0, 128, 192));
		panel.setBounds(20, 11, 46, 24);
		contentPane.add(panel);
		
				JLabel lblCpf = new JLabel("CPF:");
				panel.add(lblCpf);
				lblCpf.setFont(new Font("Tahoma", Font.BOLD, 12));
				lblCpf.setForeground(new Color(255, 255, 255));

		txtCpf = new JTextField();
		txtCpf.setBackground(new Color(255, 255, 255));
		txtCpf.setBounds(20, 42, 460, 24);
		contentPane.add(txtCpf);
		txtCpf.setColumns(10);

		txtNome = new JTextField();
		txtNome.setBounds(20, 98, 460, 24);
		contentPane.add(txtNome);
		txtNome.setColumns(10);

		txtLocal = new JTextField();
		txtLocal.setBounds(20, 154, 460, 24);
		contentPane.add(txtLocal);
		txtLocal.setColumns(10);

		rdbPadrao = new JRadioButton("Padrão");
		rdbPadrao.setFont(new Font("Tahoma", Font.BOLD, 11));
		rdbPadrao.setSelected(true);
		buttonGroupFrete.add(rdbPadrao);
		rdbPadrao.setBounds(20, 218, 140, 24);
		contentPane.add(rdbPadrao);

		rdbExpresso = new JRadioButton("Expresso");
		rdbExpresso.setFont(new Font("Tahoma", Font.BOLD, 11));
		buttonGroupFrete.add(rdbExpresso);
		rdbExpresso.setBounds(165, 218, 140, 24);
		contentPane.add(rdbExpresso);

		rdbEconomico = new JRadioButton("Econômico");
		rdbEconomico.setFont(new Font("Tahoma", Font.BOLD, 11));
		buttonGroupFrete.add(rdbEconomico);
		rdbEconomico.setBounds(310, 218, 140, 24);
		contentPane.add(rdbEconomico);

		chkSeguro = new JCheckBox("Seguro de Carga");
		chkSeguro.setFont(new Font("Tahoma", Font.BOLD, 11));
		chkSeguro.setBounds(20, 281, 150, 24);
		contentPane.add(chkSeguro);

		chkPrioritaria = new JCheckBox("Entrega Prioritária");
		chkPrioritaria.setFont(new Font("Tahoma", Font.BOLD, 11));
		chkPrioritaria.setBounds(175, 281, 160, 24);
		contentPane.add(chkPrioritaria);

		JButton btnCadastrar = new JButton("Cadastrar pedido");
		btnCadastrar.setFont(new Font("Tahoma", Font.BOLD, 11));
		btnCadastrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cadastrar();
			}
		});
		btnCadastrar.setBounds(20, 349, 130, 30);
		contentPane.add(btnCadastrar);

		JButton btnLimpar = new JButton("Limpar Formulário");
		btnLimpar.setFont(new Font("Tahoma", Font.BOLD, 11));
		btnLimpar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				limparFormulario();
			}
		});
		btnLimpar.setBounds(175, 349, 145, 30);
		contentPane.add(btnLimpar);

		JButton btnMaisInfo = new JButton("Mais Informações");
		btnMaisInfo.setFont(new Font("Tahoma", Font.BOLD, 11));
		btnMaisInfo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				abrirMaisInformacoes();
			}
		});
		btnMaisInfo.setBounds(344, 349, 140, 30);
		contentPane.add(btnMaisInfo);
		
		fundoImagem = new JLabel("New label");
		fundoImagem.setIcon(new ImageIcon("C:\\Users\\aluno\\Downloads\\inagem.jpg"));
		fundoImagem.setBounds(0, 0, 504, 411);
		contentPane.add(fundoImagem);
	}

	private String getTipoFrete() {
		if (rdbExpresso.isSelected()) {
			return "Expresso";
		} else if (rdbEconomico.isSelected()) {
			return "Econômico";
		}
		return "Padrão";
	}

	private List<String> getOpcoesSelecionadas() {
		List<String> opcoes = new ArrayList<String>();
		if (chkSeguro.isSelected()) {
			opcoes.add("Seguro de Carga");
		}
		if (chkPrioritaria.isSelected()) {
			opcoes.add("Entrega Prioritária");
		}
		
		
		return opcoes;
	}

	private void cadastrar() {
		boolean ok = controller.cadastrarPedido(this, txtCpf.getText(), txtNome.getText(),
				txtLocal.getText(), getTipoFrete(), getOpcoesSelecionadas());
		if (ok) {
			limparFormulario();
		}
	}

	private void limparFormulario() {
		txtCpf.setText("");
		txtNome.setText("");
		txtLocal.setText("");
		rdbPadrao.setSelected(true);
		chkSeguro.setSelected(false);
		chkPrioritaria.setSelected(false);
		txtCpf.requestFocus();
	}

	private void abrirMaisInformacoes() {
		MaisInformacoesView dialog = new MaisInformacoesView(this);
		dialog.setLocationRelativeTo(this);
		dialog.setVisible(true);
	}
}
