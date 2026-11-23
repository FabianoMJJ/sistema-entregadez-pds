package transportadora.controller;

import java.awt.Component;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import transportadora.model.PedidoEntrega;

public class EntregaController {

	// Armazenamento simulado em memória
	private final List<PedidoEntrega> pedidos = new ArrayList<PedidoEntrega>();

	/**
	 * Valida os dados, grava o pedido em memória e mostra o resumo.
	 * @return true se o pedido foi gravado, false se houve erro de validação.
	 */
	public boolean cadastrarPedido(Component parent, String cpf, String nome, String local,
			String tipoFrete, List<String> opcoesAdicionais) {

		String erro = validar(cpf, nome, local);
		if (erro != null) {
			JOptionPane.showMessageDialog(parent, erro, "Dados inválidos", JOptionPane.WARNING_MESSAGE);
			return false;
		}

		PedidoEntrega pedido = new PedidoEntrega(cpf.trim(), nome.trim(), local.trim(), tipoFrete,
				opcoesAdicionais);
		pedidos.add(pedido);

		JOptionPane.showMessageDialog(parent, pedido.getResumo(),
				"Pedido nº " + pedidos.size() + " cadastrado", JOptionPane.INFORMATION_MESSAGE);
		return true;
	}

	private String validar(String cpf, String nome, String local) {
		StringBuilder sb = new StringBuilder();
		if (cpf == null || cpf.replaceAll("\\D", "").isEmpty()) {
			sb.append("- Informe o CPF.\n");
		}
		if (nome == null || nome.trim().isEmpty()) {
			sb.append("- Informe o nome do cliente.\n");
		}
		if (local == null || local.trim().isEmpty()) {
			sb.append("- Informe o local de entrega.\n");
		}
		return sb.length() == 0 ? null : "Corrija os campos obrigatórios:\n" + sb;
	}

	public List<PedidoEntrega> getPedidos() {
		return pedidos;
	}
}
