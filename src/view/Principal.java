package view;

import controller.RedesController;
import javax.swing.*;

public class Principal {
	
	public static void main(String[] args) {
		RedesController pCont = new RedesController();
		int opc = 0;
		
		while (opc != 9) {
			opc = Integer.parseInt(JOptionPane.showInputDialog("Menu principal\n"
					+ "1 - Verificar ip\n"
					+ "2 - Verificar ping\n"
					+ "9 - Fim"));
			switch (opc) {
			case 1:
				pCont.ip();
				break;
			case 2:
				pCont.ping();
				break;
			case 9:
//				JOptionPane.showMessageDialog(null, "Encerrando aplicação...");
				System.exit(0);
			default:
				JOptionPane.showMessageDialog(null, "Opçõa inválida.");
			}
		}
	}
}
