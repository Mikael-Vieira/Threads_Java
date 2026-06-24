import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JComboBox;

public class Principal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField_2;
	private JTextField textField_3;
	private Persistencia P1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Principal frame = new Principal();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Principal() {
		this.P1 = new Persistencia();
		
		this.P1.Conecta("localhost", "3306", "prog4_ativ3", "root", "Dragoncity07#");
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 557, 398);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		textField_2 = new JTextField();
		textField_2.setBounds(10, 132, 111, 20);
		contentPane.add(textField_2);
		textField_2.setColumns(10);
		
		textField_3 = new JTextField();
		textField_3.setBounds(195, 132, 118, 20);
		contentPane.add(textField_3);
		textField_3.setColumns(10);
		
		JLabel lblCargo = new JLabel("Cargo:");
		lblCargo.setBounds(10, 26, 68, 17);
		contentPane.add(lblCargo);
		
		JLabel lblNome = new JLabel("Nome:");
		lblNome.setBounds(10, 61, 68, 14);
		contentPane.add(lblNome);
		
		JLabel lblDataInicial = new JLabel("DataInicial:");
		lblDataInicial.setBounds(10, 107, 86, 14);
		contentPane.add(lblDataInicial);
		
		JComboBox comboBoxCargo = new JComboBox();
		comboBoxCargo.setBounds(88, 23, 147, 22);
		contentPane.add(comboBoxCargo);
		
		ThreadBuscarCargo tCargo = new ThreadBuscarCargo(P1, comboBoxCargo);
		
		JComboBox comboBoxNome = new JComboBox();
		comboBoxNome.setBounds(88, 57, 147, 22);
		contentPane.add(comboBoxNome);
		
		ThreadBuscarNome tPessoa = new ThreadBuscarNome(P1, comboBoxNome);

		
		JLabel lblDatafinal = new JLabel("DataFinal:");
		lblDatafinal.setBounds(195, 107, 86, 14);
		contentPane.add(lblDatafinal);
		
		JLabel lblNewLabel = new JLabel("e");
		lblNewLabel.setBounds(153, 134, 46, 14);
		contentPane.add(lblNewLabel);
		
		JLabel lblResultado = new JLabel("");
		lblResultado.setBounds(10, 200, 300, 20);
		contentPane.add(lblResultado);
		
		comboBoxCargo.addActionListener(e -> {

		    Cargo cargoSelecionado =
		            (Cargo) comboBoxCargo.getSelectedItem();

		    if(cargoSelecionado != null) {

		        ThreadAtividadeCargo tAtividadeCargo =
		                new ThreadAtividadeCargo(
		                        P1,
		                        cargoSelecionado.getIdCargo(),
		                        lblResultado);

		        tAtividadeCargo.start();
		    }
		});
		
		tCargo.start();
		tPessoa.start();
	}
}
