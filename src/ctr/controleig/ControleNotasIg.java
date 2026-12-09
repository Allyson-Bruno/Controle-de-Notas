package ctr.controleig;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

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

public class ControleNotasIg extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel paneGeral;
	private JTextField textNomeDisci;
	private JTextArea textAvaliacoes;


	/**
	 * Janela principal.
	 */
	public ControleNotasIg() {
		setTitle("Controle de Notas");
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(507, 338);
		setLocationRelativeTo(null);
		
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
		
		//Associando o Label ao JTextArea
		lblNome.setLabelFor(textNomeDisci);
		
		panelNorte.add(lblNome);
		
		textNomeDisci = new JTextField();
		panelNorte.add(textNomeDisci);
		textNomeDisci.setColumns(25);
		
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
		
		//O \n funciona aqui
		textAvaliacoes.setText("Avaliação 1 = 6.0"
				+ "\nAvaliação 2 = 7.5"
				+ "\nAvaliação 3 = 10.0");
		
		scrollPaneNotas.setViewportView(textAvaliacoes);
		
		
		//Ação dos botões.
		btnSalvar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				//Referente ao textField que será usado para pesquisa posteriormente.
				String nomeDisci = textNomeDisci.getText().trim();
				
				String texto = textAvaliacoes.getText().trim();
 
				//Será quebrado em múltiplas linhas.
				String[] linhas = texto.split("\\R");
				
				Double[] notas = new Double[3];
				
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
						return;
					}
					
				}//Fim do for principal.
				
				System.out.println("Disciplinas: " + nomeDisci);
				
				for (int i = 0; i < notas.length; i++) {
					
					System.out.println("Nota na posição: " + i + " = " + notas[i]);
					
				}
				
				//Como solicitado.
				limpaCampos();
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
	
	
}//class ControleNotasIg
