package View;

import Usuarios.Usuario;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Formulario extends JFrame {
    private JPanel CV;
    private JTextField txtNombres;
    private JTextField txtApellidos;
    private JTextField txtEmail;
    private JTextField txtTelefono;
    private JRadioButton masculinoRadioButton;
    private JRadioButton femeninoRadioButton;
    private JRadioButton otrosRadioButton;
    private JComboBox cmbEstudios;
    private JTextArea perfilProfesionalTextArea;
    private JButton guardarButton;
    private JButton limpiarButton;
    private JButton salirButton;
    private JTextArea txtAProfe;
    private JCheckBox leerCheckBox;
    private JCheckBox viajarCheckBox;
    private JCheckBox deportesCheckBox;

    public Formulario() throws HeadlessException {
        setContentPane(CV);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600,400);
        setLocationRelativeTo(null);

        // ===== ButtonGroup =====
        ButtonGroup grupoGenero = new ButtonGroup();
        grupoGenero.add(masculinoRadioButton);
        grupoGenero.add(femeninoRadioButton);
        grupoGenero.add(otrosRadioButton);

        guardarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                StringBuilder hobbies = new StringBuilder();
                String estudio = cmbEstudios.getSelectedItem().toString();

                String nombres = txtNombres.getText();
                String apellidos = txtApellidos.getText();
                String email = txtEmail.getText();
                String telefono = txtTelefono.getText();
                String perfil = txtAProfe.getText();

                if (leerCheckBox.isSelected()){
                    hobbies.append(" - leer");
                }
                if (viajarCheckBox.isSelected()){
                    hobbies.append(" - viajar");
                }
                if (deportesCheckBox.isSelected()){
                    hobbies.append(" - deportes");
                }
                if (hobbies.toString().equals("")) {
                    hobbies.append("Ninguno");
                }

                leerCheckBox.setSelected(false);
                viajarCheckBox.setSelected(false);
                deportesCheckBox.setSelected(false);

                String cosas = hobbies.toString();

                String genero = "";
                if (masculinoRadioButton.isSelected()) {
                    genero = "Masculino";
                } else if (femeninoRadioButton.isSelected()) {
                    genero = "Femenino";
                } else if (otrosRadioButton.isSelected()) {
                    genero = "Otros";
                } else {
                    genero = "No seleccionado";
                }

                try {
                    BufferedWriter bw = new BufferedWriter(new FileWriter("usuarios.txt", true));
                    Usuario persona = new Usuario(nombres, apellidos, email, telefono, cosas, genero, estudio, perfil);
                    bw.write(persona.toString());
                    bw.newLine();
                    bw.close();
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });

        limpiarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtNombres.setText("");
                txtApellidos.setText("");
                txtEmail.setText("");
                txtTelefono.setText("");
                txtAProfe.setText("");
                leerCheckBox.setText("");
            }
        });
        salirButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
    }
}
