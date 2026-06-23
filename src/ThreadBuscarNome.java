import java.awt.EventQueue;
import java.util.List;

import javax.swing.JComboBox;

public class ThreadBuscarNome extends Thread {
	private Persistencia P1;
	private JComboBox<Pessoa> nomes;
	
	public ThreadBuscarNome(Persistencia P1, JComboBox<Pessoa> nomes){
		this.P1 = P1;
		this.nomes = nomes;
	}
	
	@Override
	public void run() {
		List<Pessoa> nomeResult = P1.BuscaNome();
		EventQueue.invokeLater(()->{
			nomes.removeAllItems();
			for(Pessoa p : nomeResult){
				nomes.addItem(p);
			}
			nomes.setSelectedIndex(-1);
		});
	}
}
