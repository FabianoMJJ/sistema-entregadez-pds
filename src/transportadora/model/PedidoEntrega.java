package transportadora.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class PedidoEntrega {

	private String cpf;
	private String nome;
	private String localEntrega;
	private String tipoFrete;
	private List<String> opcoesAdicionais;
	private LocalDateTime dataPedido;

	public PedidoEntrega() {
		this.opcoesAdicionais = new ArrayList<String>();
		this.dataPedido = LocalDateTime.now();
	}

	public PedidoEntrega(String cpf, String nome, String localEntrega, String tipoFrete,
			List<String> opcoesAdicionais) {
		this.cpf = cpf;
		this.nome = nome;
		this.localEntrega = localEntrega;
		this.tipoFrete = tipoFrete;
		this.opcoesAdicionais = (opcoesAdicionais != null) ? opcoesAdicionais : new ArrayList<String>();
		this.dataPedido = LocalDateTime.now();
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getLocalEntrega() {
		return localEntrega;
	}

	public void setLocalEntrega(String localEntrega) {
		this.localEntrega = localEntrega;
	}

	public String getTipoFrete() {
		return tipoFrete;
	}

	public void setTipoFrete(String tipoFrete) {
		this.tipoFrete = tipoFrete;
	}

	public List<String> getOpcoesAdicionais() {
		return opcoesAdicionais;
	}

	public void setOpcoesAdicionais(List<String> opcoesAdicionais) {
		this.opcoesAdicionais = opcoesAdicionais;
	}

	public LocalDateTime getDataPedido() {
		return dataPedido;
	}

	public void setDataPedido(LocalDateTime dataPedido) {
		this.dataPedido = dataPedido;
	}

	public String getResumo() {
		String opcoes = opcoesAdicionais.isEmpty() ? "Nenhuma" : String.join(", ", opcoesAdicionais);
		return "CPF: " + cpf + "\n"
				+ "Cliente: " + nome + "\n"
				+ "Local de entrega: " + localEntrega + "\n"
				+ "Modalidade de frete: " + tipoFrete + "\n"
				+ "Opções adicionais: " + opcoes + "\n"
				+ "Data do pedido: " + dataPedido.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
	}
}
