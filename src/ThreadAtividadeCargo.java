import java.awt.EventQueue;

import javax.swing.JLabel;

public class ThreadAtividadeCargo extends Thread {
	 private Persistencia P1;
	    private int idCargo;
	    private JLabel lblResultado;

	    public ThreadAtividadeCargo( Persistencia P1, int idCargo, JLabel lblResultado) {
	        this.P1 = P1;
	        this.idCargo = idCargo;
	        this.lblResultado = lblResultado;
	    }

	    @Override
	    public void run() {

	        int quantidade =
	                P1.QuantidadeAtividadesPorCargo(idCargo);

	        EventQueue.invokeLater(() -> {
	            lblResultado.setText(
	                "Quantidade de atividades por cargo: " + quantidade
	            );
	        });
	    }
}
