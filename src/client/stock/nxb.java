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
import spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFThumbnailGenerator;
import spenefett.util.SFDarkfallConfig;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class nxb
extends JComponent
implements PropertyChangeListener {
    private nxa bwea = null;
    private JLabel bweb = null;
    private final String bwec = "No Preview";
    public final Dimension bwed = new Dimension(256, 128);
    public final Dimension bwee = new Dimension(128, 128);
    private String bwef = ".jpg";
    private String bweg = ".bmp";
    Map bweh = ner.rzk();
    JList bwei = null;
    final /* synthetic */ nwx bwej;

    public nxb(nwx nwx2, nwx nwx3, int n) {
        JComboBox<String> jComboBox;
        this.bwej = nwx2;
        nwx3.addPropertyChangeListener(this);
        this.setLayout(new BorderLayout());
        this.setPreferredSize(this.bwed);
        this.setSize(this.bwed);
        this.setMaximumSize(this.bwed);
        this.setMinimumSize(this.bwed);
        JPanel jPanel = new JPanel(new BorderLayout());
        this.setBackground(Color.white);
        this.setForeground(Color.BLACK);
        this.setBorder(new EtchedBorder(1));
        this.bwea = new nxa(nwx2, this.bwee);
        this.bwea.setMinimumSize(new Dimension(128, 128));
        this.bweb = new JLabel("No Preview");
        this.add((Component)this.bweb, "North");
        String[] stringArray = new String[]{"32x32", "64x64", "96x96", "128x128", "256x256", "Classic"};
        nwx2.bwdq = jComboBox = new JComboBox<String>(stringArray);
        jComboBox.setSelectedIndex(n);
        jComboBox.addActionListener(new nxc(this, nwx2));
        jPanel.add((Component)this.bwea, "North");
        jPanel.add((Component)this.tfe(), "Center");
        this.add(jComboBox, "North");
        this.add((Component)jPanel, "Center");
    }

    public void tew() {
        this.bwei.updateUI();
    }

    private JPanel tfe() {
        JPanel jPanel = new JPanel(new BorderLayout());
        jPanel.setBorder(BorderFactory.createTitledBorder("Favorites..."));
        this.bwei = new JList();
        this.bwei.setModel(new nxg(this));
        this.bwei.setCellRenderer(new nxh(this));
        this.bwei.addListSelectionListener(new nxi(this));
        this.bwei.addMouseListener(new nxj(this));
        JScrollPane jScrollPane = new JScrollPane(this.bwei);
        JPanel jPanel2 = new JPanel(new GridLayout(3, 2));
        JButton jButton = new JButton("Add");
        JButton jButton2 = new JButton("Del");
        jPanel2.add(jButton);
        jButton.addActionListener(new nxk(this));
        jPanel2.add(jButton2);
        jButton2.addActionListener(new nxl(this));
        JButton jButton3 = new JButton("Up");
        JButton jButton4 = new JButton("Down");
        jPanel2.add(jButton3);
        jButton3.addActionListener(new nxm(this));
        jPanel2.add(jButton4);
        jButton4.addActionListener(new nxn(this));
        JCheckBox jCheckBox = new JCheckBox("Multi");
        jPanel2.add(jCheckBox);
        jCheckBox.addActionListener(new nxd(this, jCheckBox));
        JButton jButton5 = new JButton("Thumbs");
        jButton5.addActionListener(new nxe(this));
        jPanel2.add(jButton5);
        jPanel.add((Component)jScrollPane, "Center");
        jPanel.add((Component)jPanel2, "South");
        return jPanel;
    }

    void tff() {
        lqo[] lqoArray = this.bwej.tfc();
        dxg dxg2 = (dxg)this.bwej.bwdk.aby().get(SFWorldbuilderGlobals.bvwm);
        if (dxg2 == null || dxg2.kca() != 0) {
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
        jButton.addActionListener(new nxf(this, jDialog));
        jDialog.add(jButton);
        jDialog.setModal(true);
        jDialog.setVisible(true);
        int n = 35;
        try {
            n = Integer.valueOf(jTextField.getText());
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        int n2 = 20;
        try {
            n2 = Integer.valueOf(jTextField2.getText());
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        float f = 1.5f;
        try {
            f = Float.valueOf(jTextField3.getText()).floatValue();
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        SFThumbnailGenerator sFThumbnailGenerator = new SFThumbnailGenerator();
        sFThumbnailGenerator.setGUID(dxg2.kbu());
        sFThumbnailGenerator.acm(n);
        sFThumbnailGenerator.acn(n2);
        sFThumbnailGenerator.aae(f);
        for (lqo lqo2 : lqoArray) {
            sFThumbnailGenerator.aaa(lqo2);
        }
        if (lqoArray.length == 0 && this.bwej.tfa() != null) {
            sFThumbnailGenerator.aaa(this.bwej.tfa());
        }
        dxg2.aaa(sFThumbnailGenerator);
    }

    @Override
    public void propertyChange(PropertyChangeEvent propertyChangeEvent) {
        Object object;
        Object object2 = null;
        if ("SelectedFilesChangedProperty".equals(propertyChangeEvent.getPropertyName()) && SFWorldbuilderGlobals.bvws && (object = (File[])propertyChangeEvent.getNewValue()) != null && ((File[])object).length > 0) {
            object2 = object[((File[])object).length - 1];
        }
        if ("SelectedFileChangedProperty".equals(propertyChangeEvent.getPropertyName()) && SFWorldbuilderGlobals.bvws && (object = (File)propertyChangeEvent.getNewValue()) != null) {
            object2 = new lqo(((File)object).getAbsolutePath());
        }
        if (object2 == null) {
            return;
        }
        if (!((File)object2).isDirectory() && ((File)object2).exists()) {
            String string;
            this.bwej.bwdj = new lqo(((File)object2).getAbsolutePath());
            object = new lqo(((File)object2).getAbsolutePath());
            if (((File)object).getName().toLowerCase().endsWith(".xml")) {
                string = lqq.bfg(((File)object).getAbsolutePath());
                this.bweb.setText(this.bwej.belq.bgb(string));
            } else {
                this.bweb.setText("Not XML file");
            }
            string = ((File)object2).getName();
            int n = string.lastIndexOf(".");
            if (n > 0) {
                String string2 = SFDarkfallConfig.bprh + "worldbuilder/thumbnails/" + string.substring(0, n);
                if (!string.substring(n).equalsIgnoreCase(this.bwef)) {
                    object2 = new lqo(string2 + this.bwef);
                }
                if (((File)object2).exists()) {
                    Image image = Toolkit.getDefaultToolkit().getImage(((File)object2).getAbsolutePath());
                    if (image != null) {
                        image = image.getScaledInstance(this.bwee.width, this.bwee.height, 2);
                    }
                    this.bwea.aaa(image);
                } else {
                    object2 = object;
                    if (!string.substring(n).equalsIgnoreCase(this.bweg)) {
                        object2 = new lqo(string2 + this.bweg);
                    }
                    if (((File)object2).exists()) {
                        FileInputStream fileInputStream = null;
                        try {
                            fileInputStream = new FileInputStream((File)object2);
                            this.bwej.bwdi.aaa(fileInputStream);
                        }
                        catch (Exception exception) {
                            nhv.aav(5, this.getClass().getName(), "File [" + String.valueOf(object2) + "] not found!");
                            exception.printStackTrace();
                        }
                        MemoryImageSource memoryImageSource = this.bwej.bwdi.qlp();
                        if (memoryImageSource != null) {
                            Image image = Toolkit.getDefaultToolkit().createImage(memoryImageSource);
                            if (image != null) {
                                image = image.getScaledInstance(this.bwee.width, this.bwee.height, 2);
                            }
                            this.bwea.aaa(image);
                        } else {
                            nhv.aav(5, this.getClass().getName(), "Invalid BMP Format: " + ((File)object2).toString());
                            this.bwea.aaa(null);
                        }
                    } else {
                        this.bwea.aaa(null);
                    }
                }
            }
        } else {
            this.bwej.bwdj = null;
            this.bwea.aaa(null);
        }
        this.repaint();
    }
}

