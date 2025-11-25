package actividad6;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.ListSelectionModel;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class VentanaPrincipal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JMenuBar menuBar;
	private JMenu mnArchivo;
	private JMenuItem mntmSalir;
	private JTextField txtTarea;
	private JButton btnAgregar;
	private JList<String> listTareas;
	private DefaultListModel<String> modelListTareas = new DefaultListModel<String>();
	private JButton btnEliminar;
	private JLabel lblInfo;
	
	private VentanaEvent ventanaEvent = new VentanaEvent();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaPrincipal frame = new VentanaPrincipal();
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
	public VentanaPrincipal() {
		addWindowListener(ventanaEvent);
		setTitle("Gestor de tareas");
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		setBounds(100, 100, 394, 350);
		setJMenuBar(getMenuBar_1());
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		contentPane.add(getTxtTarea());
		contentPane.add(getBtnAgregar());
		contentPane.add(getListTareas());
		contentPane.add(getBtnEliminar());
		contentPane.add(getLblInfo());
		setLocationRelativeTo(null);
	}
	private JMenuBar getMenuBar_1() {
		if (menuBar == null) {
			menuBar = new JMenuBar();
			menuBar.add(getMnArchivo());
		}
		return menuBar;
	}
	private JMenu getMnArchivo() {
		if (mnArchivo == null) {
			mnArchivo = new JMenu("Archivo");
			mnArchivo.add(getMntmSalir());
		}
		return mnArchivo;
	}
	private JMenuItem getMntmSalir() {
		if (mntmSalir == null) {
			mntmSalir = new JMenuItem("Salir");
			mntmSalir.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					int opcion = JOptionPane.showConfirmDialog(contentPane, "¿Deseas salir del programa?", "Confirmar", JOptionPane.YES_NO_OPTION);
					
					if(opcion == JOptionPane.YES_OPTION) {
						System.exit(0);
					}
				}
			});
		}
		return mntmSalir;
	}
	private JTextField getTxtTarea() {
		if (txtTarea == null) {
			txtTarea = new JTextField();
			txtTarea.setBounds(10, 11, 259, 20);
			txtTarea.setColumns(10);
			txtTarea.addActionListener(e -> agregarTarea());
		}
		return txtTarea;
	}
	private JButton getBtnAgregar() {
		if (btnAgregar == null) {
			btnAgregar = new JButton("Agregar");
			btnAgregar.setBounds(279, 10, 89, 23);
			btnAgregar.addActionListener(e -> agregarTarea());
		}
		return btnAgregar;
	}
	private JList<String> getListTareas() {
		if (listTareas == null) {
			listTareas = new JList<String>(modelListTareas);
			listTareas.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(MouseEvent e) {
					if(e.getClickCount() == 2) {
						int indice = getListTareas().getSelectedIndex();
						
						if(indice != -1) {
							String nombreTarea = modelListTareas.getElementAt(indice);
							
							JOptionPane.showMessageDialog(contentPane, "Has hecho doble clic sobre la tarea: " + nombreTarea);
						}
					}
				}
			});
			listTareas.addKeyListener(new KeyAdapter() {
				@Override
				public void keyReleased(KeyEvent e) {
					if(e.getKeyCode() == KeyEvent.VK_DELETE) {
						eliminarTarea();
					}
				}
			});
			listTareas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			listTareas.setBounds(10, 42, 259, 209);
		}
		return listTareas;
	}
	private JButton getBtnEliminar() {
		if (btnEliminar == null) {
			btnEliminar = new JButton("Eliminar");
			btnEliminar.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					eliminarTarea();
				}
			});
			btnEliminar.setBounds(279, 44, 89, 23);
		}
		return btnEliminar;
	}
	private JLabel getLblInfo() {
		if (lblInfo == null) {
			lblInfo = new JLabel("");
			lblInfo.setHorizontalAlignment(SwingConstants.CENTER);
			lblInfo.setBounds(10, 262, 259, 14);
		}
		return lblInfo;
	}
	
	// métodos
	private void agregarTarea() {
		String tarea = getTxtTarea().getText();
		
		if(!tarea.isBlank() && !tarea.isEmpty()) {
			modelListTareas.addElement(tarea);
			getTxtTarea().setText("");
			getLblInfo().setText("Tarea añadida");
		}
	}
	
	private void eliminarTarea() {
		int indice = getListTareas().getSelectedIndex();
		
		if(indice != -1) {
			modelListTareas.removeElementAt(indice);
			getLblInfo().setText("Tarea eliminada");
		}
	}
}
