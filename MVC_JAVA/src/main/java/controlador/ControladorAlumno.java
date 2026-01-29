package controlador;

import dao.AlumnoDao;
import dao.EmpresaDao;
import modelo.Alumno;
import modelo.Empresa;
import modelo.Conexion;
import vista.VistaAlumno;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;

public class ControladorAlumno implements ActionListener {

    private VistaAlumno vista;
    private AlumnoDao dao;
    private Alumno al = new Alumno();

    public ControladorAlumno(VistaAlumno v, AlumnoDao d) {
        this.vista = v;
        this.dao = d;
        this.vista.btnGuardar.addActionListener(this);
        this.vista.btnBuscar.addActionListener(this);
        this.vista.btnLimpiar.addActionListener(this);
        this.vista.btnConectar.addActionListener(this);
        this.vista.btnEliminar.addActionListener(this);
        this.vista.btnModificar.addActionListener(this);
        llenarCombo();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnConectar) {
            probarConexion();
        } else if (e.getSource() == vista.btnGuardar) {
            guardar();
        } else if (e.getSource() == vista.btnBuscar) {
            buscar();
        } else if (e.getSource() == vista.btnModificar) {
            modificar();
        } else if (e.getSource() == vista.btnEliminar) {
            eliminar();
        } else if (e.getSource() == vista.btnLimpiar) {
            limpiar();
        }
    }


    private void llenarCombo() {
        EmpresaDao eDao = new EmpresaDao();
        List<Empresa> lista = eDao.listar();
        vista.combNombreEmpresa.removeAllItems();
        for (Empresa emp : lista) {
            vista.combNombreEmpresa.addItem(emp); 
        }
    }

    private void probarConexion() {
        if (Conexion.getConexion() != null) {
            JOptionPane.showMessageDialog(vista, "Conexión establecida con éxito en ModeloDual");
        } else {
            JOptionPane.showMessageDialog(vista, "ERROR: No se pudo conectar a la base de datos", "Error de Conexión", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void buscar() {
        String matricula = vista.txtMatricula.getText();
        boolean encontrado = false;
        

        for (Alumno a : dao.listar()) {
            if (a.getMatricula().equals(matricula)) {
                vista.txtNombre.setText(a.getNombre());
                vista.txtEdad.setText(String.valueOf(a.getEdad()));
                vista.txtEspecialidad.setText(a.getEspecialidad());
               
                for (int i = 0; i < vista.combNombreEmpresa.getItemCount(); i++) {
                    Empresa item = vista.combNombreEmpresa.getItemAt(i);
                    if (item.getId() == a.getIdEmpresa()) {
                        vista.combNombreEmpresa.setSelectedIndex(i);
                        break;
                    }
                }
                
                vista.lblEstadoBusqueda.setVisible(true); 
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            JOptionPane.showMessageDialog(vista, "Alumno no encontrado");
            vista.lblEstadoBusqueda.setVisible(false);
        }
    }

    private void guardar() {
        try {
            al.setMatricula(vista.txtMatricula.getText());
            al.setNombre(vista.txtNombre.getText());
            al.setEdad(Integer.parseInt(vista.txtEdad.getText()));
            al.setEspecialidad(vista.txtEspecialidad.getText());
            Empresa empSeleccionada = (Empresa) vista.combNombreEmpresa.getSelectedItem();
            al.setIdEmpresa(empSeleccionada.getId()); 

            if (dao.agregar(al) > 0) {
                JOptionPane.showMessageDialog(vista, "Alumno guardado correctamente");
                limpiar();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista, "La edad debe ser un número");
        }
    }

    private void modificar() {
        al.setMatricula(vista.txtMatricula.getText());
        al.setNombre(vista.txtNombre.getText());
        al.setEdad(Integer.parseInt(vista.txtEdad.getText()));
        al.setEspecialidad(vista.txtEspecialidad.getText());
        
        Empresa emp = (Empresa) vista.combNombreEmpresa.getSelectedItem();
        al.setIdEmpresa(emp.getId());

        if (dao.actualizar(al) > 0) {
            JOptionPane.showMessageDialog(vista, "Alumno modificado correctamente");
            limpiar();
        }
    }

    private void eliminar() {
        String matricula = vista.txtMatricula.getText();
        int confirmar = JOptionPane.showConfirmDialog(vista, "¿Seguro que deseas eliminar al alumno?");
        if (confirmar == JOptionPane.YES_OPTION) {
            dao.eliminar(matricula);
            JOptionPane.showMessageDialog(vista, "Alumno eliminado");
            limpiar();
        }
    }

    private void limpiar() {
        vista.txtMatricula.setText("");
        vista.txtNombre.setText("");
        vista.txtEdad.setText("");
        vista.txtEspecialidad.setText("");
        vista.lblEstadoBusqueda.setVisible(false);
        if (vista.combNombreEmpresa.getItemCount() > 0) {
            vista.combNombreEmpresa.setSelectedIndex(0);
        }
    }
}