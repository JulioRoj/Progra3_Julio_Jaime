/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Menu;

import Entidades.*;
import Persistencia.IPersistenciaFachada;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Scanner;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

/**
 *
 * @author Julio
 */

public class MenuGrafico extends JFrame{
private IPersistenciaFachada persistencia;
    public MenuGrafico(IPersistenciaFachada persistencia){
        this.persistencia = persistencia;
        
        setTitle("Menú Principal");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centrar en la pantalla
        setLayout(new GridLayout());

        // Botón que abrirá otra ventana
        JButton btnAbrir = new JButton("Agregar Paciente");
        add(btnAbrir);

        // ActionListener para abrir la nueva ventana
        btnAbrir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                AgregarPacienteVentana nueva = new AgregarPacienteVentana();
                nueva.setVisible(true);
            }
        });
        setVisible(true);
    }

    // Agregar Paciente
    public static class AgregarPacienteVentana extends JFrame {
        public AgregarPacienteVentana() {
            setTitle("Agregar Paciente");
            setSize(720, 150);
            setLocationRelativeTo(null);
            setLayout(new FlowLayout());

            JLabel lbl = new JLabel("¡Hola! Ahora vamos a agregar a alguen como paciente, porfavor llene la informacion con lo que se le indica a la izquierda.");
            add(lbl);
            
            add(new JLabel());
            JLabel lblId = new JLabel("ID:");
             JTextField txtId = new JTextField(5);
             
             JLabel lblDireccion = new JLabel("Direccion:");
             JTextField txtDireccion = new JTextField(20);
             
            JLabel lblNombre = new JLabel("Nombre:");
             JTextField txtNombre = new JTextField(20);
             
             JLabel lblEdad = new JLabel("Edad:");
             JTextField txtEdad = new JTextField(5);
            
             txtEdad.setSize(50, 30);
             
            add(lblId);
            add(txtId);
            
            add(new JLabel());
            
            add(lblNombre);
            add(txtNombre);
           
            add(new JLabel());
            
            add(lblEdad);
            add(txtEdad);
            
            add(new JLabel());
            
            add(lblDireccion);
            add(txtDireccion);
            
            add(new JLabel());
            
            JButton btnAgregar = new JButton("Termine de llenar todos los campos de manera correcta");
            add(btnAgregar);
            
            JButton btnCerrar = new JButton("Salir");
            add(btnCerrar);
            
            // Cierra solo esta ventana, no toda la app
            btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            
            }
        });
            
            btnCerrar.addActionListener(e -> dispose());
        }
    }
    
    }
    
    
    

