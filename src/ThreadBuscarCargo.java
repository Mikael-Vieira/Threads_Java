import java.awt.EventQueue;
import java.util.List;

import javax.swing.JComboBox;

public class ThreadBuscarCargo extends Thread {
	private Persistencia P1;
	private JComboBox<Cargo> cargos;
	
	public ThreadBuscarCargo(Persistencia P1, JComboBox<Cargo> cargos){
		this.P1 = P1;
		this.cargos = cargos;
	}
	
	@Override
	public void run() {
		List<Cargo> cargoResult = P1.BuscarCargo();
		EventQueue.invokeLater(()->{
			cargos.removeAllItems();
			for(Cargo c : cargoResult){
				cargos.addItem(c);
			}
			cargos.setSelectedIndex(-1);
		});
	}
}
