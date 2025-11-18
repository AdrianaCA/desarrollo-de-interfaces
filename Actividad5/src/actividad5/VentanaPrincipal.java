package actividad5;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class VentanaPrincipal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblDatosAlumno;
	private JLabel lblNombre;
	private JLabel lblApellidos;
	private JLabel lblEmail;
	private JLabel lblEdad;
	private JLabel lblTelefono;
	private JTextField txtNombre;
	private JTextField txtApellidos;
	private JTextField txtEmail;
	private JTextField txtEdad;
	private JTextField txtTelefono;
	private JButton btnAniadir;
	private JLabel lblError;

	/**
	 * Launch the application.
	 */
	

	/**
	 * Create the frame.
	 */
	public VentanaPrincipal() {
		setTitle("Formulario Alumno");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 534, 357);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		contentPane.add(getLabel_1());
		contentPane.add(getLblNombre());
		contentPane.add(getLblApellidos());
		contentPane.add(getLblEmail());
		contentPane.add(getLblEdad());
		contentPane.add(getLblTelefono());
		contentPane.add(getTxtNombre());
		contentPane.add(getTxtApellidos());
		contentPane.add(getTxtEmail());
		contentPane.add(getTxtEdad());
		contentPane.add(getTxtTelefono());
		contentPane.add(getBtnAniadir());
		contentPane.add(getLblError());
		setLocationRelativeTo(null);

	}
	private JLabel getLabel_1() {
		if (lblDatosAlumno == null) {
			lblDatosAlumno = new JLabel("Datos del alumno");
			lblDatosAlumno.setHorizontalAlignment(SwingConstants.CENTER);
			lblDatosAlumno.setFont(new Font("Tahoma", Font.BOLD, 20));
			lblDatosAlumno.setBounds(143, 11, 219, 32);
		}
		return lblDatosAlumno;
	}
	private JLabel getLblNombre() {
		if (lblNombre == null) {
			lblNombre = new JLabel("Nombre:");
			lblNombre.setBounds(102, 84, 63, 14);
		}
		return lblNombre;
	}
	private JLabel getLblApellidos() {
		if (lblApellidos == null) {
			lblApellidos = new JLabel("Apellidos:");
			lblApellidos.setBounds(102, 109, 63, 14);
		}
		return lblApellidos;
	}
	private JLabel getLblEmail() {
		if (lblEmail == null) {
			lblEmail = new JLabel("Email:");
			lblEmail.setBounds(102, 134, 63, 14);
		}
		return lblEmail;
	}
	private JLabel getLblEdad() {
		if (lblEdad == null) {
			lblEdad = new JLabel("Edad:");
			lblEdad.setBounds(102, 159, 63, 14);
		}
		return lblEdad;
	}
	private JLabel getLblTelefono() {
		if (lblTelefono == null) {
			lblTelefono = new JLabel("Teléfono:");
			lblTelefono.setBounds(102, 184, 63, 14);
		}
		return lblTelefono;
	}
	private JTextField getTxtNombre() {
		if (txtNombre == null) {
			txtNombre = new JTextField();
			txtNombre.setBounds(175, 81, 219, 20);
			txtNombre.setColumns(10);
		}
		return txtNombre;
	}
	private JTextField getTxtApellidos() {
		if (txtApellidos == null) {
			txtApellidos = new JTextField();
			txtApellidos.setBounds(175, 106, 219, 20);
			txtApellidos.setColumns(10);
		}
		return txtApellidos;
	}
	private JTextField getTxtEmail() {
		if (txtEmail == null) {
			txtEmail = new JTextField();
			txtEmail.setBounds(175, 131, 219, 20);
			txtEmail.setColumns(10);
		}
		return txtEmail;
	}
	private JTextField getTxtEdad() {
		if (txtEdad == null) {
			txtEdad = new JTextField();
			txtEdad.setBounds(175, 156, 219, 20);
			txtEdad.setColumns(10);
		}
		return txtEdad;
	}
	private JTextField getTxtTelefono() {
		if (txtTelefono == null) {
			txtTelefono = new JTextField();
			txtTelefono.setBounds(175, 181, 219, 20);
			txtTelefono.setColumns(10);
		}
		return txtTelefono;
	}
	private JButton getBtnAniadir() {
		if (btnAniadir == null) {
			btnAniadir = new JButton("Añadir");
			btnAniadir.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					aniadirAlumno();
				}
			});
			btnAniadir.setBounds(419, 284, 89, 23);
		}
		return btnAniadir;
	}
	private JLabel getLblError() {
		if (lblError == null) {
			lblError = new JLabel("No se pueden añadir mas de 5 alumnos");
			lblError.setForeground(new Color(255, 0, 0));
			lblError.setBounds(153, 225, 275, 14);
			lblError.setVisible(false);
		}
		return lblError;
	}
	
	//métodos
	private void aniadirAlumno() {
		if(Principal.contador >= 5) {
			getLblError().setVisible(true);
			return;
		}
		
		if(!(getTxtNombre().getText().isBlank() &&
				getTxtApellidos().getText().isBlank() &&
				getTxtEdad().getText().isBlank() &&
				getTxtEmail().getText().isBlank() &&
				getTxtTelefono().getText().isBlank())) {
			
			String nombre = getTxtNombre().getText();
			String apellidos = getTxtApellidos().getText();
			String email = getTxtEmail().getText();
			int edad = Integer.valueOf(getTxtEdad().getText());
			String telefono = getTxtTelefono().getText();
			
			Alumno alumno = new Alumno(nombre, apellidos, email, edad, telefono);
			
			Principal.alumnos[Principal.contador] = alumno;
			Principal.contador++;
			
			getTxtNombre().setText("");
			getTxtApellidos().setText("");
			getTxtEmail().setText("");
			getTxtEdad().setText("");
			getTxtTelefono().setText("");
			
			JOptionPane.showMessageDialog(this, "El alumno ha sido añadido correctamente.");
		} else {
			JOptionPane.showMessageDialog(this, "Los campos no pueden estar vacíos.", "Error", JOptionPane.ERROR_MESSAGE);
		}
		
		
	}
}
