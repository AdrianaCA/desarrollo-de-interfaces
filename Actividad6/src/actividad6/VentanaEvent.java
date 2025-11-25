package actividad6;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JOptionPane;

public class VentanaEvent extends WindowAdapter {
	
	@Override
	public void windowClosing(WindowEvent e) {
		int opcion = JOptionPane.showConfirmDialog(e.getComponent(), "¿Deseas salir del programa?", "Confirmar", JOptionPane.YES_NO_OPTION);
		
		if(opcion == JOptionPane.YES_OPTION) {
			System.exit(0);
		}
	}

}
