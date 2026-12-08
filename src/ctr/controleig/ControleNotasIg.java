package ctr.controleig;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.event.KeyEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class ControleNotasIg extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel paneGeral;
	private JTextField textNome;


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
		
		JButton btnGravar = new JButton("Gráfico...");
		btnGravar.setMnemonic(KeyEvent.VK_G);
		panelSul.add(btnGravar);
		
		JPanel panelNorte = new JPanel();
		FlowLayout flowLayout = (FlowLayout) panelNorte.getLayout();
		
		panelNorte.setBorder(BorderFactory.createTitledBorder(
				BorderFactory.createLineBorder(Color.LIGHT_GRAY), "Disciplina"));
		
		paneGeral.add(panelNorte, BorderLayout.NORTH);
		
		JLabel lblNome = new JLabel("Nome:");
		lblNome.setDisplayedMnemonic('N');
		panelNorte.add(lblNome);
		
		textNome = new JTextField();
		panelNorte.add(textNome);
		textNome.setColumns(25);
		
		JPanel panelCentro = new JPanel();
		panelCentro.setBorder(new EmptyBorder(0, 0, 15, 0));
		paneGeral.add(panelCentro, BorderLayout.CENTER);
		panelCentro.setLayout(new BorderLayout(0, 0));
		
		JScrollPane scrollPaneNotas = new JScrollPane();
		panelCentro.add(scrollPaneNotas);
		
		scrollPaneNotas.setBorder(BorderFactory.createTitledBorder("Avaliações"));
		
		JList listNotas = new JList();
		scrollPaneNotas.setViewportView(listNotas);
		
		setVisible(true);

	}//Fim do construtor principal.

}//class ControleNotasIg
