package ctr.controleig;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.util.Optional;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import ctr.modelo.Disciplina;
import ctr.modelo.DisciplinaList;

public class ControleNotasIg extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel paneGeral;
	private JTextField textNomeDisci;
	private JTextArea textAvaliacoes;

	private DisciplinaList disciplinaList;

	/**
	 * Janela principal.
	 */
	public ControleNotasIg() {
		
		setTitle("Controle de Notas");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(507, 338);
		setLocationRelativeTo(null);
		setResizable(false);

		//Inicialização da lista.
		//Esse objeto é responsável por manipular a lista.
		disciplinaList = new DisciplinaList();
		
		paneGeral = new JPanel();
		paneGeral.setBorder(new EmptyBorder(15, 15, 5, 15));
		setContentPane(paneGeral);
		paneGeral.setLayout(new BorderLayout(0, 0));
		
		JPanel panelSul = new JPanel();
		FlowLayout fl_panelSul = (FlowLayout) panelSul.getLayout();
		fl_panelSul.setAlignment(FlowLayout.RIGHT);
		paneGeral.add(panelSul, BorderLayout.SOUTH);
		
		JButton btnSalvar = new JButton("Salvar");
		btnSalvar.setMnemonic(KeyEvent.VK_S);
		panelSul.add(btnSalvar);
		
		JButton btnPesquisar = new JButton("Pesquisar");
		btnPesquisar.setMnemonic(KeyEvent.VK_P);
		panelSul.add(btnPesquisar);
		
		JButton btnGrafico = new JButton("Gráfico...");
		btnGrafico.setMnemonic(KeyEvent.VK_G);
		panelSul.add(btnGrafico);
		
		JPanel panelNorte = new JPanel();
		
		panelNorte.setBorder(BorderFactory.createTitledBorder(
				BorderFactory.createLineBorder(Color.LIGHT_GRAY), "Disciplina"));
		
		paneGeral.add(panelNorte, BorderLayout.NORTH);
		
		JLabel lblNome = new JLabel("Nome:");
		lblNome.setDisplayedMnemonic('N');
		panelNorte.add(lblNome);
		
		textNomeDisci = new JTextField();
		panelNorte.add(textNomeDisci);
		textNomeDisci.setColumns(25);

		//Associando o Label ao JTextArea
		//Após a criação do textNomeDisci para não iniciar com null.
		lblNome.setLabelFor(textNomeDisci);
		
		JPanel panelCentro = new JPanel();
		panelCentro.setBorder(new EmptyBorder(0, 0, 15, 0));
		paneGeral.add(panelCentro, BorderLayout.CENTER);
		panelCentro.setLayout(new BorderLayout(0, 0));
		
		JScrollPane scrollPaneNotas = new JScrollPane();
		panelCentro.add(scrollPaneNotas);
		
		scrollPaneNotas.setBorder(BorderFactory.createTitledBorder("Avaliações"));
		
		textAvaliacoes = new JTextArea();
		
		//Desativado para facilitar a formatação exigida.
		textAvaliacoes.setLineWrap(false);
		
		scrollPaneNotas.setViewportView(textAvaliacoes);
		
		//Área de Ação dos botões.
		btnSalvar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				//Os dados agora serão enviados para o gráfico.
				Disciplina disciplina = recuperarDisciplina();
				
				if (disciplina != null) {
					
					if (disciplinaList.adicionar(disciplina)) {
						limpaCampos();
					}
				}
			}
		});
		
		//Botão de pesquisar: Recupera um objeto Disciplina da coleção.
		//E transforma as notas em texto para preencher o JTextArea.
		btnPesquisar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				//Recupera o nome através do campo de texto.
				String nomeDisci = textNomeDisci.getText().trim();
				
				Optional<Disciplina> resultado = disciplinaList.pesquisar(nomeDisci);
				
				//Verifica se está presente.
				if (resultado.isPresent()) {

					//Busca o objeto e exibe as notas.
					Disciplina disciplina = resultado.get();
					
					exibirNotas(disciplina);
					
				} else {
					
					JOptionPane.showMessageDialog(
							ControleNotasIg.this, 
							"Disciplina não cadastrada", 
							"Pesquisa por disciplina", 
							JOptionPane.WARNING_MESSAGE);
				}
			}
			
		});
		
		//Botão do gráfico.
		btnGrafico.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Disciplina disciplina = recuperarDisciplina();
				
				if (disciplina != null) {
					
					new GraficoIg(disciplina);
				}
			}
		});
		
		setVisible(true);

	}//Fim do construtor principal.

	private void limpaCampos() {
		
		textNomeDisci.setText("");
		textAvaliacoes.setText("");
		
		//Define o foco para o campo com o nome da disciplina.
		textNomeDisci.requestFocusInWindow();
	}
	
	private void exibirNotas(Disciplina disciplina) {

		double[] notas = disciplina.getNotas();
			
		textAvaliacoes.setText(
			String.format("Avaliação 1 = %.1f\n"
			+ "Avaliação 2 = %.1f\n"
			+ "Trabalho = %.1f", notas[0], notas[1], notas[2]));
	}
	
	private Disciplina recuperarDisciplina() {
 		
		//Referente ao textField que será usado para pesquisa posteriormente.
		String nomeDisci = textNomeDisci.getText().trim();
		
		String texto = textAvaliacoes.getText().trim();

		//Será quebrado em múltiplas linhas.
		String[] linhas = texto.split("\\R");
		
		double[] notas = new double[3];
		
		//Caso não tenha as três linhas tamanho do array evita:
		//Que disciplinas ausentes sejam armazenadas com zero ou avaliações excedentes apareçam.
		if (linhas.length != notas.length) {
			
			JOptionPane.showMessageDialog(
					ControleNotasIg.this, 
					"Informe as três avaliações.", 
					"Quantidade inválida de disciplinas", 
					JOptionPane.WARNING_MESSAGE);
			
			return null;
		}
		
		
		for (int i = 0; i < linhas.length; i++) {
			
			//Agora feito a separação do conteúdo das linhas.
			//Na casa [0] ficará as avaliações e na [1] as notas.
			
			String[] partes = linhas[i].split("=");
			
			String nota = partes[1].trim();
			
			double valor = Double.valueOf(nota.replace(',', '.'));
			
			if (valor >= 0 && valor <= 10) {
				
				notas[i] = valor;
			
			} else {
				
				JOptionPane.showMessageDialog(
						ControleNotasIg.this, 
						"Nota fora do intervalo permitido 0 a 10", 
						"Nota inválida", 
						JOptionPane.WARNING_MESSAGE);
				
				return null;
			}
			
		}//Fim do for principal.
		
		Disciplina disciplina = new Disciplina();
		
		disciplina.setNome(nomeDisci);
		
		//Os arrays apontam para a mesma referência.
		disciplina.setNotas(notas);

		return disciplina;
	}
	
}//class ControleNotasIg
