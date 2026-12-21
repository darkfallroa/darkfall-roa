// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.image.MemoryImageSource;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.File;
import java.io.FileInputStream;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.border.EtchedBorder;

public class apt
extends JComponent
implements PropertyChangeListener {
    private kma aNX = null;
    private JLabel aNY = null;
    private final String aNZ = "No Preview";
    public final Dimension aOa = new Dimension(134, 128);
    public final Dimension aOb = new Dimension(128, 128);
    private String aOc = ".jpg";
    private String aOd = ".bmp";
    Map aOe = kvs.cgz();
    private JList aOf = null;
    final /* synthetic */ krn aOg;

    public apt(krn krn2, krn krn3, int n2) {
        this.aOg = krn2;
        krn3.addPropertyChangeListener(this);
        this.setLayout(new BorderLayout());
        this.setPreferredSize(this.aOa);
        this.setSize(this.aOa);
        this.setMaximumSize(this.aOa);
        this.setMinimumSize(this.aOa);
        JPanel jPanel = new JPanel(new BorderLayout());
        this.setBackground(Color.white);
        this.setForeground(Color.BLACK);
        this.setBorder(new EtchedBorder(1));
        this.aNX = new kma(krn2, this.aOb);
        this.aNX.setMinimumSize(new Dimension(128, 128));
        this.aNY = new JLabel("No Preview");
        this.add((Component)this.aNY, "North");
        String[] stringArray = new String[]{"32x32", "64x64", "96x96", "128x128", "256x256", "Classic"};
        JComboBox<String> jComboBox = new JComboBox<String>(stringArray);
        krn.a(krn2, jComboBox);
        jComboBox.setSelectedIndex(n2);
        jComboBox.addActionListener(new dih(this, krn2));
        jPanel.add((Component)this.aNX, "North");
        jPanel.add((Component)this.Bn(), "Center");
        this.add(jComboBox, "North");
        this.add((Component)jPanel, "Center");
    }

    public void Bm() {
        this.aOf.updateUI();
    }

    private JPanel Bn() {
        JPanel jPanel = new JPanel(new BorderLayout());
        jPanel.setBorder(BorderFactory.createTitledBorder("Favorites..."));
        this.aOf = new JList();
        this.aOf.setModel(new dic(this));
        this.aOf.setCellRenderer(new dio(this));
        this.aOf.addListSelectionListener(new dik(this));
        this.aOf.addMouseListener(new dis(this));
        JScrollPane jScrollPane = new JScrollPane(this.aOf);
        JPanel jPanel2 = new JPanel(new GridLayout(3, 2));
        JButton jButton = new JButton("Add");
        JButton jButton2 = new JButton("Del");
        jPanel2.add(jButton);
        jButton.addActionListener(new diq(this));
        jPanel2.add(jButton2);
        jButton2.addActionListener(new dht(this));
        JButton jButton3 = new JButton("Up");
        JButton jButton4 = new JButton("Down");
        jPanel2.add(jButton3);
        jButton3.addActionListener(new dhs(this));
        jPanel2.add(jButton4);
        jButton4.addActionListener(new dhw(this));
        JCheckBox jCheckBox = new JCheckBox("Multi");
        jPanel2.add(jCheckBox);
        jCheckBox.addActionListener(new klf(this, jCheckBox));
        JButton jButton5 = new JButton("Thumbs");
        jButton5.addActionListener(new klg(this));
        jPanel2.add(jButton5);
        jPanel.add((Component)jScrollPane, "Center");
        jPanel.add((Component)jPanel2, "South");
        return jPanel;
    }

    private void Bo() {
        jtz[] jtzArray = this.aOg.cft();
        guv guv2 = (guv)krn.b(this.aOg).yw().get(act.ags);
        if (guv2 == null || guv2.bkB() != 0) {
            JOptionPane.showConfirmDialog(this, "no valid object space selected...");
            return;
        }
        JDialog jDialog = new JDialog();
        jDialog.setTitle("Thumb Params...");
        Dimension dimension = new Dimension(150, 100);
        jDialog.setPreferredSize(dimension);
        jDialog.setMinimumSize(dimension);
        jDialog.setMaximumSize(dimension);
        jDialog.setLayout(new GridLayout(4, 2));
        jDialog.add(new JLabel("Angle Horz"));
        JTextField jTextField = new JTextField();
        jTextField.setText("35");
        jDialog.add(jTextField);
        jDialog.add(new JLabel("Angle Vert"));
        JTextField jTextField2 = new JTextField();
        jDialog.add(jTextField2);
        jTextField2.setText("20");
        jDialog.add(new JLabel("DistFactor"));
        JTextField jTextField3 = new JTextField();
        jTextField3.setText("1.5");
        jDialog.add(jTextField3);
        JButton jButton = new JButton("Ok");
        jButton.addActionListener(new kly(this, jDialog));
        jDialog.add(jButton);
        jDialog.setModal(true);
        jDialog.setVisible(true);
        int n2 = 35;
        try {
            n2 = Integer.valueOf(jTextField.getText());
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        int n3 = 20;
        try {
            n3 = Integer.valueOf(jTextField2.getText());
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        float f2 = 1.5f;
        try {
            f2 = Float.valueOf(jTextField3.getText()).floatValue();
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        gox gox2 = new gox();
        gox2.setGUID(guv2.DT());
        gox2.wT(n2);
        gox2.wU(n3);
        gox2.gL(f2);
        for (jtz jtz2 : jtzArray) {
            gox2.addFile(jtz2);
        }
        if (jtzArray.length == 0 && this.aOg.lR() != null) {
            gox2.addFile(this.aOg.lR());
        }
        guv2.a(gox2);
    }

    @Override
    public void propertyChange(PropertyChangeEvent propertyChangeEvent) {
        Object object;
        Object object2 = null;
        if ("SelectedFilesChangedProperty".equals(propertyChangeEvent.getPropertyName()) && act.agy && (object = (File[])propertyChangeEvent.getNewValue()) != null && ((File[])object).length > 0) {
            object2 = object[((File[])object).length - 1];
        }
        if ("SelectedFileChangedProperty".equals(propertyChangeEvent.getPropertyName()) && act.agy && (object = (File)propertyChangeEvent.getNewValue()) != null) {
            object2 = new jtz(((File)object).getAbsolutePath());
        }
        if (object2 == null) {
            return;
        }
        if (!((File)object2).isDirectory() && ((File)object2).exists()) {
            String string;
            this.aOg.cAm = new jtz(((File)object2).getAbsolutePath());
            object = new jtz(((File)object2).getAbsolutePath());
            if (((File)object).getName().toLowerCase().endsWith(".xml")) {
                string = kqo.qO(((File)object).getAbsolutePath());
                this.aNY.setText(krn.h(this.aOg).az(string));
            } else {
                this.aNY.setText("Not XML file");
            }
            string = ((File)object2).getName();
            int n2 = string.lastIndexOf(".");
            if (n2 > 0) {
                String string2 = hip.igT + "worldbuilder/thumbnails/" + string.substring(0, n2);
                if (!string.substring(n2).equalsIgnoreCase(this.aOc)) {
                    object2 = new jtz(string2 + this.aOc);
                }
                if (((File)object2).exists()) {
                    Image image = Toolkit.getDefaultToolkit().getImage(((File)object2).getAbsolutePath());
                    if (image != null) {
                        image = image.getScaledInstance(this.aOb.width, this.aOb.height, 2);
                    }
                    this.aNX.a(image);
                } else {
                    object2 = object;
                    if (!string.substring(n2).equalsIgnoreCase(this.aOd)) {
                        object2 = new jtz(string2 + this.aOd);
                    }
                    if (((File)object2).exists()) {
                        FileInputStream fileInputStream = null;
                        try {
                            fileInputStream = new FileInputStream((File)object2);
                            this.aOg.kIJ.read(fileInputStream);
                        }
                        catch (Exception exception) {
                            dkh.c(5, this.getClass().getName(), "File [" + object2 + "] not found!");
                            exception.printStackTrace();
                        }
                        MemoryImageSource memoryImageSource = this.aOg.kIJ.btW();
                        if (memoryImageSource != null) {
                            Image image = Toolkit.getDefaultToolkit().createImage(memoryImageSource);
                            if (image != null) {
                                image = image.getScaledInstance(this.aOb.width, this.aOb.height, 2);
                            }
                            this.aNX.a(image);
                        } else {
                            dkh.c(5, this.getClass().getName(), "Invalid BMP Format: " + ((File)object2).toString());
                            this.aNX.a(null);
                        }
                    } else {
                        this.aNX.a(null);
                    }
                }
            }
        } else {
            this.aOg.cAm = null;
            this.aNX.a(null);
        }
        this.repaint();
    }

    static /* synthetic */ JList a(apt apt2) {
        return apt2.aOf;
    }

    static /* synthetic */ void b(apt apt2) {
        apt2.Bo();
    }
}

