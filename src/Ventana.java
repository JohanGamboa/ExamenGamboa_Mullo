import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Ventana {
    private JTextField txtID;
    private JTextField txtNombre;
    private JComboBox cboCategoria;
    private JTextField txtPresupuesto;
    private JComboBox cboPrioridad;
    private JButton btnRecal;
    private JTextArea txtListar;
    private JButton btnAgregar;
    private JPanel Principal;
    private JLabel lblPres;
    private JLabel lblAjus;
    private ColaTareas cola = new ColaTareas();


    public Ventana() {
        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    int id = Integer.parseInt(txtID.getText());
                    String nombre = txtNombre.getText();
                    String categoria = cboCategoria.getSelectedItem().toString();
                    float presupuesto = Float.parseFloat(txtPresupuesto.getText());
                    int prioridad = Integer.parseInt(cboPrioridad.getSelectedItem().toString());

                    if (nombre.isEmpty()){
                        JOptionPane.showMessageDialog(null, "El nombre no puede estar vacio");
                        return ;
                    }

                    Tarea nueva = new Tarea(id, nombre, categoria, presupuesto, prioridad);
                    cola.agregarTarea(nueva);

                    JOptionPane.showMessageDialog(null, "Tarea agregada correctamente");

                    actualizarLista();
                    limpiarCampos();
                    lblAjus.setText(String.valueOf(cola.SumaAjustado()));
                    lblPres.setText(String.valueOf(cola.SumaNe()));
                }catch (NumberFormatException ex){
                    JOptionPane.showMessageDialog(null, "Error ingrese datos validos numericos en Identificacion y presupuesto");
                }

            }
        });
        btnRecal.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtListar.setText(cola.mostrarTareasPresupuestoAjustado());
            }
        });
    }

    private void limpiarCampos(){
        txtID.setText("");
        txtNombre.setText("");
        txtPresupuesto.setText("");
        cboCategoria.setSelectedIndex(0);
        cboPrioridad.setSelectedIndex(0);

    }

    private void actualizarLista(){
        List<Tarea> lista = new ArrayList<>(cola.getCola());
        Collections.sort(lista);
        txtListar.setText("");
        for(Tarea t: cola.getCola()){
            txtListar.setText(cola.mostrarTareas());
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().Principal);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }


}
