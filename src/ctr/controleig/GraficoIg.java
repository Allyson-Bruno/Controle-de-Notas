package ctr.controleig;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;

import ctr.modelo.Disciplina;

public class GraficoIg extends JDialog {

	private static final long serialVersionUID = 1L;
	
	//Serão utilizados em vários métodos.
	private int xInicial; 
	private int xFinal; 
	
	private int yInicial; 
	private int yFinal;
	
	private double escala;
	
	private Disciplina disciplina;
	private JPanel panelGrafico;
	
	public GraficoIg(Disciplina disciplina) {

		this.disciplina = disciplina;
		
		setTitle("Gráfico - " + disciplina.getNome());
		setSize(500, 400);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setResizable(false);
		
		panelGrafico = new GraficoPanel();

		getContentPane().add(panelGrafico, BorderLayout.CENTER);
		
		JPanel panelSul = new JPanel();
		FlowLayout flowLayout = (FlowLayout) panelSul.getLayout();
		flowLayout.setAlignment(FlowLayout.RIGHT);
		
		add(panelSul, BorderLayout.SOUTH);
		
		JButton btnFechar = new JButton("Fechar");
		panelSul.add(btnFechar);

		
		btnFechar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		
		//Importante para não esquecer:
		setVisible(true);
	}

	private class GraficoPanel extends JPanel {
	
		private static final long serialVersionUID = 1L;

		@Override
		protected void paintComponent(Graphics g) {
			super.paintComponent(g);
			
			//Inicializando os atributos.
			xInicial = 60;
			xFinal = getWidth() - 30;
			
			yInicial = getHeight() - 50;
			yFinal = 30;
			
			escala = (yInicial - yFinal) / 10.0;
			
			desenharEixos(g);
			desenharEscalaY(g);
			desenharColunas(g);
			desenharLegendas(g);
		}

		private void desenharEixos(Graphics g) {
			
			g.setColor(Color.BLACK);
			
			//Linha da Vertical: Mantém o x.
			g.drawLine(xInicial, yInicial, xInicial, yFinal);
			
			//Linha horizontal: Mantém o Y.
			g.drawLine(xInicial, yInicial, xFinal, yInicial);
		}
		
		private void desenharEscalaY(Graphics g) {
			
			g.setColor(Color.BLACK);
			
			for (int i = 0; i <= 10; i++) {
				
				int y = yInicial - (int) (i * escala);
				
				g.drawString(String.valueOf(i), xInicial - 25, y + 5);
				
			}
		}
		
		private void desenharColunas(Graphics g) {
			
			double[] notas = disciplina.getNotas();
			
			Color[] coresGrafico = {Color.RED, Color.GREEN, Color.BLUE};
			
			int inicio = 100;

			int espaco = 120;
			
			for (int i = 0; i < notas.length; i++) {
				
				//Deslocamento horizontal.
				int x = inicio + i * espaco;
				
				//Altura proporcional.
				int altura = (int) (notas[i] * escala);
				
				//Crescimento de baixo para cima.
				int y = yInicial - altura;
				
				//Cor respectiva de cada disciplina.
				g.setColor(coresGrafico[i]);
				
				g.fillRect(x, y, 50, altura);
			}
		}
		
		private void desenharLegendas(Graphics g) {
			
			g.setColor(Color.BLACK);
			
			String[] avaliacoes = {
				
				"Avaliação 1",
				"Avaliação 2",
				"Trabalho"
			};
			
			int primeiraGrade = 95;
			int distanciaLegendas = 120;
			
			for (int i = 0; i < avaliacoes.length; i++) {
			
				int x = primeiraGrade + i * distanciaLegendas;

				int y = yInicial + 20;
				
				g.drawString(avaliacoes[i], x, y);
			}
		}
		
	}//class GraficoPanel.	
	
}//class GraficoIg.
