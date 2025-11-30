package tareados;

import javax.swing.table.DefaultTableModel;
import java.awt.Toolkit;
import java.awt.Image;
import javax.swing.ImageIcon;
import java.util.ArrayList;
import javax.swing.JOptionPane;


public class Pantalla extends javax.swing.JFrame {
    
private double acumuladoSubtotal = 0.0;
private double acumuladoDescuento = 0.0;
private double acumuladoTotal = 0.0;
private ArrayList<Cliente> listaClientes = new ArrayList<>();


    public Pantalla() {
        initComponents();
        Image imagen = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/img/TOYSCARs.jpg"));
        autoimg.setIcon(new ImageIcon(imagen.getScaledInstance(autoimg.getWidth(), autoimg.getHeight(), Image.SCALE_SMOOTH)));
        this.setLocationRelativeTo(null);
        
        
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        buttonGroup2 = new javax.swing.ButtonGroup();
        JLnombre = new javax.swing.JLabel();
        JLrut = new javax.swing.JLabel();
        TFrut = new javax.swing.JTextField();
        TFnombre = new javax.swing.JTextField();
        RBvehiculo = new javax.swing.JRadioButton();
        RBaccesorio = new javax.swing.JRadioButton();
        JLvehiculos = new javax.swing.JLabel();
        JLaccesorios = new javax.swing.JLabel();
        JLmarca = new javax.swing.JLabel();
        CBvehiculos = new javax.swing.JComboBox<>();
        CBaccesorios = new javax.swing.JComboBox<>();
        CBmarca = new javax.swing.JComboBox<>();
        JLcantidad = new javax.swing.JLabel();
        JLaño = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        JTcantidad = new javax.swing.JTextField();
        JLreportes = new javax.swing.JLabel();
        JBmarca = new javax.swing.JButton();
        JBauto = new javax.swing.JButton();
        JBaño = new javax.swing.JButton();
        JBmoto = new javax.swing.JButton();
        JBcremoto = new javax.swing.JButton();
        JBcamion = new javax.swing.JButton();
        Jlvtd = new javax.swing.JLabel();
        JLcremoto = new javax.swing.JLabel();
        JTaño = new javax.swing.JTextField();
        JTvtd = new javax.swing.JTextField();
        JTcvd = new javax.swing.JTextField();
        JLsubt = new javax.swing.JLabel();
        JLdescuento = new javax.swing.JLabel();
        JLtotal = new javax.swing.JLabel();
        JTsubt = new javax.swing.JTextField();
        JTdescuento = new javax.swing.JTextField();
        JTtotal = new javax.swing.JTextField();
        JRBsi = new javax.swing.JRadioButton();
        JRBno = new javax.swing.JRadioButton();
        JBagregar = new javax.swing.JButton();
        JBguardar = new javax.swing.JButton();
        JLcvd = new javax.swing.JLabel();
        autoimg = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(204, 255, 255));

        JLnombre.setBackground(new java.awt.Color(204, 204, 255));
        JLnombre.setText("Nombre");

        JLrut.setBackground(new java.awt.Color(204, 204, 255));
        JLrut.setText("Rut");

        TFrut.setBackground(new java.awt.Color(204, 204, 255));

        TFnombre.setBackground(new java.awt.Color(204, 204, 255));
        TFnombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TFnombreActionPerformed(evt);
            }
        });

        RBvehiculo.setBackground(new java.awt.Color(204, 204, 255));
        buttonGroup1.add(RBvehiculo);
        RBvehiculo.setText("Vehiculo");
        RBvehiculo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RBvehiculoActionPerformed(evt);
            }
        });

        RBaccesorio.setBackground(new java.awt.Color(204, 204, 255));
        buttonGroup1.add(RBaccesorio);
        RBaccesorio.setText("Accesorio");
        RBaccesorio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RBaccesorioActionPerformed(evt);
            }
        });

        JLvehiculos.setBackground(new java.awt.Color(204, 204, 255));
        JLvehiculos.setText("Vehiculos");

        JLaccesorios.setBackground(new java.awt.Color(204, 204, 255));
        JLaccesorios.setText("Accesorios");

        JLmarca.setBackground(new java.awt.Color(204, 204, 255));
        JLmarca.setText("Marca");

        CBvehiculos.setBackground(new java.awt.Color(204, 204, 255));
        CBvehiculos.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Auto", "Moto", "Camion" }));
        CBvehiculos.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                CBvehiculosItemStateChanged(evt);
            }
        });
        CBvehiculos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CBvehiculosActionPerformed(evt);
            }
        });

        CBaccesorios.setBackground(new java.awt.Color(204, 204, 255));
        CBaccesorios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CBaccesoriosActionPerformed(evt);
            }
        });

        CBmarca.setBackground(new java.awt.Color(204, 204, 255));
        CBmarca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CBmarcaActionPerformed(evt);
            }
        });

        JLcantidad.setBackground(new java.awt.Color(204, 204, 255));
        JLcantidad.setText("Cantidad");

        JLaño.setBackground(new java.awt.Color(204, 204, 255));
        JLaño.setText("Año");

        jTable1.setBackground(new java.awt.Color(255, 204, 255));
        jTable1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Vehiculo", "Marca", "Accesorios", "Control", "Año", "Precio", "Cantidad", "importe"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jTable1);
        jTable1.getAccessibleContext().setAccessibleName("");

        JTcantidad.setBackground(new java.awt.Color(204, 204, 255));

        JLreportes.setBackground(new java.awt.Color(204, 255, 204));
        JLreportes.setText("Reportes");

        JBmarca.setBackground(new java.awt.Color(204, 255, 204));
        JBmarca.setText("Marca");
        JBmarca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBmarcaActionPerformed(evt);
            }
        });

        JBauto.setBackground(new java.awt.Color(204, 255, 204));
        JBauto.setText("Auto");
        JBauto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBautoActionPerformed(evt);
            }
        });

        JBaño.setBackground(new java.awt.Color(204, 255, 204));
        JBaño.setText("Año");
        JBaño.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBañoActionPerformed(evt);
            }
        });

        JBmoto.setBackground(new java.awt.Color(204, 255, 204));
        JBmoto.setText("Moto");
        JBmoto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBmotoActionPerformed(evt);
            }
        });

        JBcremoto.setBackground(new java.awt.Color(204, 255, 204));
        JBcremoto.setText("Control remoto");
        JBcremoto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBcremotoActionPerformed(evt);
            }
        });

        JBcamion.setBackground(new java.awt.Color(204, 255, 204));
        JBcamion.setText("Camion");
        JBcamion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBcamionActionPerformed(evt);
            }
        });

        Jlvtd.setBackground(new java.awt.Color(204, 255, 204));
        Jlvtd.setText("Ventas totales diarias");

        JLcremoto.setBackground(new java.awt.Color(204, 204, 255));
        JLcremoto.setText("Control Remoto");

        JTaño.setBackground(new java.awt.Color(204, 204, 255));

        JTvtd.setBackground(new java.awt.Color(204, 255, 204));
        JTvtd.setText("0");
        JTvtd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JTvtdActionPerformed(evt);
            }
        });

        JTcvd.setBackground(new java.awt.Color(204, 255, 204));
        JTcvd.setText("0");
        JTcvd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JTcvdActionPerformed(evt);
            }
        });

        JLsubt.setBackground(new java.awt.Color(255, 204, 204));
        JLsubt.setText("Sub Total");

        JLdescuento.setBackground(new java.awt.Color(255, 204, 204));
        JLdescuento.setText("Descuento");

        JLtotal.setBackground(new java.awt.Color(255, 204, 204));
        JLtotal.setText("Total");

        JTsubt.setBackground(new java.awt.Color(255, 204, 204));
        JTsubt.setText("0");
        JTsubt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JTsubtActionPerformed(evt);
            }
        });

        JTdescuento.setBackground(new java.awt.Color(255, 204, 204));
        JTdescuento.setText("0");
        JTdescuento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JTdescuentoActionPerformed(evt);
            }
        });

        JTtotal.setBackground(new java.awt.Color(255, 204, 204));
        JTtotal.setText("0");
        JTtotal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JTtotalActionPerformed(evt);
            }
        });

        JRBsi.setBackground(new java.awt.Color(204, 204, 255));
        buttonGroup2.add(JRBsi);
        JRBsi.setText("Si");

        JRBno.setBackground(new java.awt.Color(204, 204, 255));
        buttonGroup2.add(JRBno);
        JRBno.setText("No");

        JBagregar.setBackground(new java.awt.Color(255, 255, 204));
        JBagregar.setText("Agregar");
        JBagregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBagregarActionPerformed(evt);
            }
        });

        JBguardar.setBackground(new java.awt.Color(255, 255, 204));
        JBguardar.setText("Guardar");
        JBguardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBguardarActionPerformed(evt);
            }
        });

        JLcvd.setBackground(new java.awt.Color(204, 255, 204));
        JLcvd.setText("Cantidad de vehiculos vendidos al dia");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(JLaccesorios, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(JLvehiculos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(JLmarca, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(JLaño, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(JLcantidad)))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(JTaño, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(82, 82, 82)
                                .addComponent(JRBsi, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(JRBno, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap())
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(CBaccesorios, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(CBvehiculos, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addComponent(CBmarca, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 307, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addComponent(JLcvd)
                                        .addGap(18, 18, 18)
                                        .addComponent(Jlvtd)
                                        .addGap(41, 41, 41))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(JBcremoto)
                                            .addComponent(JBaño, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(JBmarca, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(65, 65, 65)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(JBauto)
                                            .addComponent(JBmoto)
                                            .addComponent(JBcamion))
                                        .addGap(64, 64, 64))))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(JTcantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(90, 90, 90)
                                        .addComponent(JLcremoto))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(JTcvd, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(222, 222, 222))))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(438, 438, 438)
                        .addComponent(JBagregar)
                        .addGap(18, 18, 18)
                        .addComponent(JBguardar)
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(JLdescuento, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(JLsubt, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(JLtotal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(43, 43, 43)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(JTvtd, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(JTsubt, javax.swing.GroupLayout.DEFAULT_SIZE, 95, Short.MAX_VALUE)
                            .addComponent(JTdescuento)
                            .addComponent(JTtotal))
                        .addGap(41, 41, 41))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(RBvehiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 22, Short.MAX_VALUE)
                                .addComponent(RBaccesorio))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(JLnombre, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(JLrut, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(43, 43, 43)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(TFnombre, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(TFrut, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(35, 35, 35)
                        .addComponent(autoimg, javax.swing.GroupLayout.PREFERRED_SIZE, 257, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(JLreportes)
                        .addGap(149, 149, 149))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(16, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(JLnombre)
                                    .addComponent(TFnombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(JLreportes))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(JLrut)
                                    .addComponent(TFrut, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(JBmarca)
                                    .addComponent(JBauto))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(RBvehiculo)
                                    .addComponent(RBaccesorio)
                                    .addComponent(JBaño)
                                    .addComponent(JBmoto))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(JLvehiculos)
                                    .addComponent(CBvehiculos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(JBcremoto)
                                    .addComponent(JBcamion))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(CBaccesorios, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(JLaccesorios))
                                .addGap(9, 9, 9))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(autoimg, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(30, 30, 30)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(JLmarca)
                            .addComponent(CBmarca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(JLcantidad)
                                    .addComponent(JTcantidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(JLaño)
                                    .addComponent(JTaño, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(JBagregar)
                                    .addComponent(JBguardar)))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(JLcremoto)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(JRBno)
                                    .addComponent(JRBsi)))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(173, 173, 173)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(Jlvtd)
                            .addComponent(JLcvd))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(JTvtd, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(JTcvd, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(JTsubt, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(JLsubt))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(JLdescuento)
                            .addComponent(JTdescuento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(JLtotal)
                            .addComponent(JTtotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(15, 15, 15))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void CBaccesoriosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CBaccesoriosActionPerformed

    }//GEN-LAST:event_CBaccesoriosActionPerformed

    private void CBvehiculosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CBvehiculosActionPerformed

    CBmarca.removeAllItems();
    String vehiculo = CBvehiculos.getSelectedItem().toString();
    String tipoVehiculoImagePath = "";
    
    switch (vehiculo) {
        case "Auto":
            CBmarca.addItem("Toyota");
            CBmarca.addItem("Hyunday");
            CBmarca.addItem("Susuki");
            CBmarca.addItem("Ford");
            CBmarca.addItem("Chevrolet");
            CBmarca.addItem("Honda");
            tipoVehiculoImagePath = "/img/auto.jpg"; // Imagen genérica para Auto
            break;
        case "Moto":
            CBmarca.addItem("Yamaha");
            CBmarca.addItem("Susuki");
            CBmarca.addItem("Honda");
            CBmarca.addItem("KTM");
            CBmarca.addItem("BMW");
            CBmarca.addItem("Kawasaki");
            tipoVehiculoImagePath = "/img/moto.jpg"; // Imagen genérica para Moto
            break;
        case "Camion":
            CBmarca.addItem("Volvo");
            CBmarca.addItem("Iveco");
            CBmarca.addItem("Mercedes");
            CBmarca.addItem("Isuzu");
            CBmarca.addItem("MAN");
            CBmarca.addItem("Scania");
            tipoVehiculoImagePath = "/img/camion.jpg"; // Imagen genérica para Camion
            break;
    }

    // Actualizar accesorios
    CBaccesorios.removeAllItems();
    switch (vehiculo) {
        case "Auto":
            CBaccesorios.addItem("Puertas");
            CBaccesorios.addItem("Luces");
            break;
        case "Moto":
            CBaccesorios.addItem("Pedales");
            CBaccesorios.addItem("Espejos");
            CBaccesorios.addItem("Ruedas");
            break;
        case "Camion":
            CBaccesorios.addItem("Caja");
            CBaccesorios.addItem("Ejes");
            
            break;
    }

    // Actualizar imagen del tipo de vehículo
    Image imagenTipoVehiculo = Toolkit.getDefaultToolkit().getImage(getClass().getResource(tipoVehiculoImagePath));
    autoimg.setIcon(new ImageIcon(imagenTipoVehiculo.getScaledInstance(autoimg.getWidth(), autoimg.getHeight(), Image.SCALE_SMOOTH)));

    // Añadir ActionListener para actualizar la imagen al cambiar la marca
    CBmarca.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            actualizarImagen();
        }
    });


    }//GEN-LAST:event_CBvehiculosActionPerformed

    private void CBvehiculosItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_CBvehiculosItemStateChanged

    }//GEN-LAST:event_CBvehiculosItemStateChanged


    private void JBagregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBagregarActionPerformed
        // TODO add your handling code here:                                      
        String nombreCliente = TFnombre.getText();
        String rutCliente = TFrut.getText();
        // Vehículo o Accesorio según el botón de radio
        String vehiculo = RBvehiculo.isSelected() ? CBvehiculos.getSelectedItem().toString() : null;
        String accesorio = RBvehiculo.isSelected() ? null : CBaccesorios.getSelectedItem().toString();
        String marca = RBvehiculo.isSelected() ? CBmarca.getSelectedItem().toString() : "---";
        boolean controlRemoto = JRBsi.isSelected();
        int año = Integer.parseInt(JTaño.getText());
        int cantidad = Integer.parseInt(JTcantidad.getText());

        double precioBase = obtenerPrecioBase(RBvehiculo.isSelected() ? vehiculo : accesorio, marca);
        double subtotal = precioBase * cantidad;
        double descuento;
        // Suponiendo que RBaccesorio indica si se ha seleccionado un accesorio.
        if (RBaccesorio.isSelected()) {
            descuento = 0;  // No se aplica descuento a accesorios
        } else {
            descuento = calcularDescuento(cantidad, subtotal);  // Aplicar descuento solo a vehículos
        }

        double total = subtotal - descuento;

        // Acumular valores en las variables de clase
        acumuladoSubtotal += subtotal;
        acumuladoDescuento += descuento;
        acumuladoTotal += total;

        // Actualizar los JTextField con los valores acumulados
        JTsubt.setText(String.format("%.2f", acumuladoSubtotal));
        JTdescuento.setText(String.format("%.2f", acumuladoDescuento));
        JTtotal.setText(String.format("%.2f", acumuladoTotal));

        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        // Ajuste de la fila a añadir según si es vehículo o accesorio
        model.addRow(new Object[]{vehiculo, marca != null ? marca : "---", accesorio != null ? accesorio : "---", (controlRemoto ? "Sí" : "No"), año, precioBase, cantidad, total});

        // Limpiar campos después de agregar
        // limpiarCampos();
    }//GEN-LAST:event_JBagregarActionPerformed

    private void JTvtdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JTvtdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_JTvtdActionPerformed

    private void RBvehiculoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RBvehiculoActionPerformed
        CBvehiculos.setEnabled(true); // permite o no permite el acceso a CBvehiculos
        CBmarca.setEnabled(true);
        CBaccesorios.setEnabled(false);
        JRBsi.setEnabled(true);
        JRBno.setEnabled(true); 
    }//GEN-LAST:event_RBvehiculoActionPerformed

    private void RBaccesorioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RBaccesorioActionPerformed
        CBvehiculos.setEnabled(true);
        CBaccesorios.setEnabled(true);
        CBmarca.setEnabled(false);
        JRBsi.setEnabled(false);
        JRBno.setEnabled(false);
    }//GEN-LAST:event_RBaccesorioActionPerformed

    private void CBmarcaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CBmarcaActionPerformed

    }//GEN-LAST:event_CBmarcaActionPerformed

    private void JBguardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBguardarActionPerformed
    try {
        // Recoger los datos de los campos de texto y controles de la interfaz
        String nombre = TFnombre.getText();
        String rut = TFrut.getText();
        String tipoCompra = RBvehiculo.isSelected() ? "Vehiculo" : "Accesorio";
        String vehiculo = RBvehiculo.isSelected() ? CBvehiculos.getSelectedItem().toString() : "---";
        String accesorio = RBaccesorio.isSelected() ? CBaccesorios.getSelectedItem().toString() : "---";
        String marca = RBvehiculo.isSelected() ? CBmarca.getSelectedItem().toString() : "---";
        boolean controlRemoto = RBvehiculo.isSelected() && JRBsi.isSelected();

        if (JTaño.getText().isEmpty() || JTcantidad.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Los campos de año y cantidad no pueden estar vacíos.", "Datos Incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int año = Integer.parseInt(JTaño.getText());
        int cantidad = Integer.parseInt(JTcantidad.getText());

        double subtotal = obtenerPrecioBase(vehiculo, marca) * cantidad;
        double descuento = RBaccesorio.isSelected() ? 0 : calcularDescuento(cantidad, subtotal);
        double total = subtotal - descuento;

        Cliente nuevoCliente;
        if (tipoCompra.equals("Vehiculo")) {
            nuevoCliente = new Cliente(nombre, rut, tipoCompra, vehiculo, marca, controlRemoto, año, cantidad, total);
        } else {
            nuevoCliente = new Cliente(nombre, rut, tipoCompra, accesorio, cantidad, total);
        }
        
        listaClientes.add(nuevoCliente);

        // Limpiar la tabla creando un nuevo modelo
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0); // Limpiar el modelo actual
        model.fireTableDataChanged();
        // Limpiar los campos de la interfaz para nuevos datos
        limpiarCampos();



    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this, "Ingrese números válidos en los campos de año y cantidad.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_JBguardarActionPerformed

   
    private void JTcvdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JTcvdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_JTcvdActionPerformed

    private void JBautoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBautoActionPerformed
    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
    model.setRowCount(0); // Limpiar la tabla para nuevos datos

    int totalAutosVendidos = 0;
    double ventasTotalesDiarias = 0.0;

    for (Cliente cliente : listaClientes) {
        double precioUnitario = obtenerPrecioBase(cliente.getVehiculo(), cliente.getMarca());
        if (cliente.getTipoCompra().equals("Vehiculo") && cliente.getVehiculo().equals("Auto")) {
            model.addRow(new Object[]{
                cliente.getVehiculo(),
                cliente.getMarca(),
                cliente.getAccesorio(),
                cliente.isControlRemoto() ? "Sí" : "No",
                cliente.getAño(),
                String.format("%.2f", precioUnitario),
                cliente.getCantidad(),
                cliente.getImporte()

            });
            totalAutosVendidos += cliente.getCantidad();
            ventasTotalesDiarias += cliente.getTotal();
        }
    }

    JTcvd.setText(String.valueOf(totalAutosVendidos));
    JTvtd.setText(String.format("%.2f", ventasTotalesDiarias));
    }//GEN-LAST:event_JBautoActionPerformed

    private void JBmotoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBmotoActionPerformed
    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
    model.setRowCount(0); // Limpiar la tabla para nuevos datos

    int totalMotosVendidas = 0;
    double ventasTotalesDiarias = 0.0;

    for (Cliente cliente : listaClientes) {
        double precioUnitario = obtenerPrecioBase(cliente.getVehiculo(), cliente.getMarca());
        if (cliente.getTipoCompra().equals("Vehiculo") && cliente.getVehiculo().equals("Moto")) {
            model.addRow(new Object[]{
                cliente.getVehiculo(),
                cliente.getMarca(),
                cliente.getAccesorio(),
                cliente.isControlRemoto() ? "Sí" : "No",
                cliente.getAño(),
                String.format("%.2f", precioUnitario),
                cliente.getCantidad(),
                cliente.getImporte()

            });
            totalMotosVendidas += cliente.getCantidad();
            ventasTotalesDiarias += cliente.getTotal();
        }
    }

    JTcvd.setText(String.valueOf(totalMotosVendidas));
    JTvtd.setText(String.format("%.2f", ventasTotalesDiarias));
    }//GEN-LAST:event_JBmotoActionPerformed

    private void JBcamionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBcamionActionPerformed
    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
    model.setRowCount(0); // Limpiar la tabla para nuevos datos

    int totalCamionesVendidos = 0;
    double ventasTotalesDiarias = 0.0;

    for (Cliente cliente : listaClientes) {
        double precioUnitario = obtenerPrecioBase(cliente.getVehiculo(), cliente.getMarca());
        if (cliente.getTipoCompra().equals("Vehiculo") && cliente.getVehiculo().equals("Camion")) {
            model.addRow(new Object[]{
                cliente.getVehiculo(),
                cliente.getMarca(),
                cliente.getAccesorio(),
                cliente.isControlRemoto() ? "Sí" : "No",
                cliente.getAño(),
                String.format("%.2f", precioUnitario),
                cliente.getCantidad(),
                cliente.getImporte()
            });
            totalCamionesVendidos += cliente.getCantidad();
            ventasTotalesDiarias += cliente.getTotal();
        }
    }

    JTcvd.setText(String.valueOf(totalCamionesVendidos));
    JTvtd.setText(String.format("%.2f", ventasTotalesDiarias));
    }//GEN-LAST:event_JBcamionActionPerformed

    private void JBmarcaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBmarcaActionPerformed
    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
    model.setRowCount(0); // Limpiar la tabla para nuevos datos

    int totalVehiculosVendidos = 0;
    double ventasTotalesDiarias = 0.0;

    for (Cliente cliente : listaClientes) {
        if (cliente.getTipoCompra().equals("Vehiculo")) {
            model.addRow(new Object[]{
                cliente.getVehiculo(),
                cliente.getMarca(),
                "", // Dejar vacío para accesorios
                "", // Dejar vacío para control
                "",
                "", // Dejar vacío para precio
                "", // Dejar vacío para cantidad
                ""  // Dejar vacío para importe
            });
            totalVehiculosVendidos += cliente.getCantidad();
            ventasTotalesDiarias += cliente.getTotal();
        }
    }

    JTcvd.setText(String.valueOf(totalVehiculosVendidos));
    JTvtd.setText(String.format("%.2f", ventasTotalesDiarias));
    }//GEN-LAST:event_JBmarcaActionPerformed

    private void JBañoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBañoActionPerformed
    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
    model.setRowCount(0); // Limpiar la tabla para nuevos datos

    int totalVehiculosVendidos = 0;
    double ventasTotalesDiarias = 0.0;

    for (Cliente cliente : listaClientes) {
        if (cliente.getTipoCompra().equals("Vehiculo")) {
            model.addRow(new Object[]{
                cliente.getVehiculo(),
                cliente.getMarca(),
                "", // Dejar vacío para accesorios
                "", // Dejar vacío para control
                cliente.getAño(),
                "", // Dejar vacío para precio
                "", // Dejar vacío para cantidad
                ""  // Dejar vacío para importe
            });

            // Si necesitas acumular la cantidad y total, lo hacemos aquí
            totalVehiculosVendidos += cliente.getCantidad();
            ventasTotalesDiarias += cliente.getTotal();
        }
    }

    JTcvd.setText(String.valueOf(totalVehiculosVendidos));
    JTvtd.setText(String.format("%.2f", ventasTotalesDiarias));
    }//GEN-LAST:event_JBañoActionPerformed

    private void JBcremotoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBcremotoActionPerformed
    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
    model.setRowCount(0); // Limpiar la tabla para nuevos datos

    int totalVehiculosConControl = 0;
    double ventasTotalesConControl = 0.0;

    for (Cliente cliente : listaClientes) {
        double precioUnitario = obtenerPrecioBase(cliente.getVehiculo(), cliente.getMarca());
        if (cliente.getTipoCompra().equals("Vehiculo") && cliente.isControlRemoto()) {
            model.addRow(new Object[]{
                cliente.getVehiculo(),
                cliente.getMarca(),
                cliente.getAccesorio(),
                cliente.isControlRemoto()? "Si" : "No",
                cliente.getAño(),
                String.format("%.2f", precioUnitario),
                cliente.getCantidad(),
                cliente.getImporte()
                
            });
            totalVehiculosConControl += cliente.getCantidad();
            ventasTotalesConControl += cliente.getTotal();
        }
    }

    JTcvd.setText(String.valueOf(totalVehiculosConControl));
    JTvtd.setText(String.format("%.2f", ventasTotalesConControl));
    }//GEN-LAST:event_JBcremotoActionPerformed

    private void TFnombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TFnombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TFnombreActionPerformed

    private void JTtotalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JTtotalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_JTtotalActionPerformed

    private void JTdescuentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JTdescuentoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_JTdescuentoActionPerformed

    private void JTsubtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JTsubtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_JTsubtActionPerformed

    /**
     * initComponents
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Pantalla.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Pantalla.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Pantalla.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Pantalla.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Pantalla().setVisible(true);
            }
        });
    }
    
    private void actualizarImagen() {
    // Obtener el tipo de vehículo seleccionado
    String vehiculo = CBvehiculos.getSelectedItem().toString();
    // Obtener la marca seleccionada
    String marca = CBmarca.getSelectedItem().toString();
    
    // Generar la ruta de la imagen según el tipo de vehículo y la marca
    String imagePath = "";
    switch (vehiculo) {
        case "Auto":
            switch (marca) {
                case "Toyota":
                    imagePath = "/img/auto_toyota.jpg";
                    break;
                case "Hyunday":
                    imagePath = "/img/auto_hyunday.jpg";
                    break;
                case "Susuki":
                    imagePath = "/img/auto_susuki.jpg";
                    break;
                case "Ford":
                    imagePath = "/img/auto_ford.jpg";
                    break;
                case "Chevrolet":
                    imagePath = "/img/auto_chevrolet.jpg";
                    break;
                case "Honda":
                    imagePath = "/img/auto_honda.jpg";
                    break;
            }
            break;
        case "Moto":
            switch (marca) {
                case "Yamaha":
                    imagePath = "/img/moto_yamaha.jpeg";
                    break;
                case "Susuki":
                    imagePath = "/img/moto_susuki.jpg";
                    break;
                case "Honda":
                    imagePath = "/img/moto_honda.jpeg";
                    break;
                case "KTM":
                    imagePath = "/img/moto_ktm.jpg";
                    break;
                case "BMW":
                    imagePath = "/img/moto_bmw.jpg";
                    break;
                case "Kawasaki":
                    imagePath = "/img/moto_kawasaki.jpg";
                    break;
            }
            break;
        case "Camion":
            switch (marca) {
                case "Volvo":
                    imagePath = "/img/camion_volvo.jpeg";
                    break;
                case "Iveco":
                    imagePath = "/img/camion_iveco.jpg";
                    break;
                case "Mercedes":
                    imagePath = "/img/camion_mercedes.jpg";
                    break;
                case "Isuzu":
                    imagePath = "/img/camion_isuzu.jpg";
                    break;
                case "MAN":
                    imagePath = "/img/camion_man.jpg";
                    break;
                case "Scania":
                    imagePath = "/img/camion-scania.jpg";
                    break;
            }
            break;
    }
    
    // Actualizar la imagen en el JLabel
    Image imagen = Toolkit.getDefaultToolkit().getImage(getClass().getResource(imagePath));
    autoimg.setIcon(new ImageIcon(imagen.getScaledInstance(autoimg.getWidth(), autoimg.getHeight(), Image.SCALE_SMOOTH)));
}

private double obtenerPrecioBase(String tipo, String marca) {
    double precio = 0.0;
    // Precios por tipo y marca
    switch (tipo) {
        case "Auto":
            if (marca.equals("Toyota")) precio = 19000;
            else if (marca.equals("Hyunday")) precio = 16000;
            else if (marca.equals("Susuki")) precio = 12000;
            else if (marca.equals("Ford")) precio = 17000;
            else if (marca.equals("Chevrolet")) precio = 18000;
            else if (marca.equals("Honda")) precio = 21000;
            break;
        case "Moto":
            if (marca.equals("Yamaha")) precio = 14000;
            else if (marca.equals("Susuki")) precio = 8000;
            else if (marca.equals("Honda")) precio = 15000;
            else if (marca.equals("KTM")) precio = 5000;
            else if (marca.equals("BMW")) precio = 18000;
            else if (marca.equals("Kawasaki")) precio = 13000;
            break;
        case "Camion":
            if (marca.equals("Volvo")) precio = 100000;
            else if (marca.equals("Iveco")) precio = 85000;
            else if (marca.equals("Mercedes")) precio = 110000;
            else if (marca.equals("Isuzu")) precio = 70000;
            else if (marca.equals("MAN")) precio = 105000;
            else if (marca.equals("Scania")) precio = 95000;
            break;
        case "Puertas": precio = 1000;
            break;
        case "Luces": precio = 600;
            break;
        case "Pedales": precio = 1000;
            break;
        case "Espejos": precio = 8000;
            break;
        case "Ruedas": precio = 0;
            break;
        case "Caja": precio = 10000;
            break;
        case "Ejes": precio = 8000;
            break;
    }
    return precio;
}

//------------------------------------------------------------------------------

private double calcularDescuento(int cantidad, double subtotal) {
    if (cantidad > 10000) {
        return subtotal * 0.1;
    } else if (cantidad >= 5000 && cantidad<=10000 ) {
        return subtotal * 0.05;
    } else if (cantidad >= 1000 && cantidad <=4999 ) {
        return subtotal * 0.03;
    } else {
        return subtotal * 0.01;
    }
}

//------------------------------------------------------------------------------

private void limpiarCampos() {
   TFnombre.setText("");
    TFrut.setText("");
    JTaño.setText("");
    JTcantidad.setText("");
    CBvehiculos.setSelectedIndex(0);
    CBmarca.setSelectedIndex(0);
    CBaccesorios.setSelectedIndex(0);
    JRBsi.setSelected(false);
    JRBno.setSelected(false);
    RBvehiculo.setSelected(false);
    RBaccesorio.setSelected(false);
    JTsubt.setText("0.00");
    JTdescuento.setText("0.00");
    JTtotal.setText("0.00");

}


    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> CBaccesorios;
    private javax.swing.JComboBox<String> CBmarca;
    private javax.swing.JComboBox<String> CBvehiculos;
    private javax.swing.JButton JBagregar;
    private javax.swing.JButton JBauto;
    private javax.swing.JButton JBaño;
    private javax.swing.JButton JBcamion;
    private javax.swing.JButton JBcremoto;
    private javax.swing.JButton JBguardar;
    private javax.swing.JButton JBmarca;
    private javax.swing.JButton JBmoto;
    private javax.swing.JLabel JLaccesorios;
    private javax.swing.JLabel JLaño;
    private javax.swing.JLabel JLcantidad;
    private javax.swing.JLabel JLcremoto;
    private javax.swing.JLabel JLcvd;
    private javax.swing.JLabel JLdescuento;
    private javax.swing.JLabel JLmarca;
    private javax.swing.JLabel JLnombre;
    private javax.swing.JLabel JLreportes;
    private javax.swing.JLabel JLrut;
    private javax.swing.JLabel JLsubt;
    private javax.swing.JLabel JLtotal;
    private javax.swing.JLabel JLvehiculos;
    private javax.swing.JRadioButton JRBno;
    private javax.swing.JRadioButton JRBsi;
    private javax.swing.JTextField JTaño;
    private javax.swing.JTextField JTcantidad;
    private javax.swing.JTextField JTcvd;
    private javax.swing.JTextField JTdescuento;
    private javax.swing.JTextField JTsubt;
    private javax.swing.JTextField JTtotal;
    private javax.swing.JTextField JTvtd;
    private javax.swing.JLabel Jlvtd;
    private javax.swing.JRadioButton RBaccesorio;
    private javax.swing.JRadioButton RBvehiculo;
    private javax.swing.JTextField TFnombre;
    private javax.swing.JTextField TFrut;
    private javax.swing.JLabel autoimg;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables

} 
//------------------------------------------------------------------------------
