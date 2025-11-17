import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;
import javax.swing.tree.*;

public class EjSwing3 extends JFrame {
    DefaultTreeModel modelo;
    JTree arbol = new JTree();
    JButton btn = new JButton("Insertar");
    JButton btnsel = new JButton("Seleccionado");
    JButton btneli = new JButton("Eliminar");
    JButton btnmod = new JButton("Modificar");
    JLabel lbl = new JLabel();
    JTextField txt = new JTextField();
    Container cont;
    JScrollPane scroll;
    DefaultMutableTreeNode raiz;
    DefaultMutableTreeNode nnodo;
    DefaultMutableTreeNode equipo;
    DefaultMutableTreeNode jugador;

    public EjSwing3() {
        cont = getContentPane();
        cont.setLayout(null); // CAMBIO: null layout para usar setBounds
        
        raiz = new DefaultMutableTreeNode("Clientes");
        modelo = new DefaultTreeModel(raiz);
        crearNodos();
        arbol.setModel(modelo);
        
        // Configurar scroll
        scroll = new JScrollPane(arbol);
        scroll.setBounds(10, 20, 150, 200);
        
        // Configurar componentes
        lbl.setBounds(10, 230, 300, 30);
        lbl.setOpaque(true); // CAMBIO: necesario para ver el color de fondo
        lbl.setBackground(Color.green);
        
        btn.setBounds(180, 20, 100, 30);
        txt.setBounds(180, 70, 100, 30);
        btnsel.setBounds(180, 110, 120, 30);
        btneli.setBounds(180, 150, 120, 30);
        btnmod.setBounds(180, 190, 120, 30);
        
        // Agregar componentes
        cont.add(scroll);
        cont.add(btn);
        cont.add(txt);
        cont.add(lbl);
        cont.add(btnsel);
        cont.add(btneli);
        cont.add(btnmod);
        
        // Listeners
        arbol.addTreeSelectionListener(new TreeSelectionListener() {
            public void valueChanged(TreeSelectionEvent e) {
                // Puedes agregar funcionalidad aquí si necesitas
            }
        });
        
        btn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (!txt.getText().isEmpty()) { // CAMBIO: validar texto
                    nnodo = new DefaultMutableTreeNode(txt.getText());
                    raiz.add(nnodo);
                    modelo.reload();
                    txt.setText(""); // CAMBIO: limpiar campo
                }
            }
        });
        
        btneli.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try { // CAMBIO: agregar try-catch para evitar errores
                    DefaultMutableTreeNode nodo;
                    nodo = (DefaultMutableTreeNode)(arbol.getSelectionPath().getLastPathComponent());
                    
                    if (nodo != raiz) { // CAMBIO: evitar eliminar la raíz
                        nodo.removeFromParent();
                        modelo.reload();
                    } else {
                        lbl.setText("No se puede eliminar la raíz");
                    }
                } catch (NullPointerException ex) {
                    lbl.setText("Selecciona un nodo primero");
                }
            }
        });
        
        btnmod.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try { // CAMBIO: agregar try-catch
                    if (!txt.getText().isEmpty()) {
                        DefaultMutableTreeNode nodo;
                        nodo = (DefaultMutableTreeNode)(arbol.getSelectionPath().getLastPathComponent());
                        nodo.setUserObject((Object)(txt.getText()));
                        modelo.reload();
                        txt.setText(""); // CAMBIO: limpiar campo
                    }
                } catch (NullPointerException ex) {
                    lbl.setText("Selecciona un nodo primero");
                }
            }
        });
        
        btnsel.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try { // CAMBIO: agregar try-catch
                    lbl.setText("NODO: " + arbol.getSelectionPath().getLastPathComponent());
                } catch (NullPointerException ex) {
                    lbl.setText("No hay nodo seleccionado");
                }
            }
        });
        
        // Configuración de la ventana
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // CAMBIO: cerrar aplicación correctamente
        setSize(320, 300);
        setLocationRelativeTo(null); // CAMBIO: centrar ventana
        setTitle("Ejemplo JTree");
        setVisible(true);
    }

    public static void main(String args[]) {
        SwingUtilities.invokeLater(new Runnable() { // CAMBIO: ejecutar en Event Dispatch Thread
            public void run() {
                new EjSwing3();
            }
        });
    }

    public void crearNodos() {
        equipo = new DefaultMutableTreeNode("Madrid");
        raiz.add(equipo);
        jugador = new DefaultMutableTreeNode("Pepe");
        equipo.add(jugador);
        jugador = new DefaultMutableTreeNode("Yumio");
        equipo.add(jugador);
        jugador = new DefaultMutableTreeNode("Tiner s.l");
        equipo.add(jugador);
        
        equipo = new DefaultMutableTreeNode("Sevilla");
        raiz.add(equipo);
        jugador = new DefaultMutableTreeNode("FGT s.a");
        equipo.add(jugador);
        jugador = new DefaultMutableTreeNode("Polos s.l");
        equipo.add(jugador);
        jugador = new DefaultMutableTreeNode("Yahiza");
        equipo.add(jugador);
    }
}