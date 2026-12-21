// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.MemoryImageSource;
import java.io.File;
import java.io.FileInputStream;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.JCheckBox;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

public class lsg
extends dqj
implements ActionListener,
KeyListener,
MouseListener,
ListSelectionListener {
    private JTextField bmC;
    private JTable lsX;
    private ipw lsY;
    private static Vector lsZ = new Vector();
    private xm lta = new xm(this, null);
    private static int ltb = 136;
    private static int ltc = 136;
    private frh fx = null;
    private static hpg kIJ = new hpg();
    private String lsa = hip.igT;
    private Vector ltd = new Vector();
    private JCheckBox lte = null;

    public lsg(frh frh2) {
        super(false);
        this.fx = frh2;
        this.setClosable(true);
        this.setTitle("Prop QuickFind");
        this.ltd.add("xml\\special");
        this.ltd.add("xml\\trading_routes");
        this.ltd.add("xml\\temp");
        this.ltd.add("xml\\_newxmlfiles");
        this.ltd.add("xml\\audio");
        this.ltd.add("xml\\creature");
        this.ltd.add("xml\\detailtexture");
        this.ltd.add("xml\\dropitems");
        this.ltd.add("xml\\gizmos");
        this.ltd.add("xml\\item");
        this.ltd.add("xml\\other");
        this.ltd.add("xml\\planets");
        this.ltd.add("xml\\shader");
        JPanel jPanel = new JPanel();
        jPanel.setLayout(new BorderLayout());
        this.lte = new JCheckBox("Also Use Path");
        this.lte.setSelected(true);
        this.bmC = new JTextField("");
        jPanel.add((Component)this.bmC, "Center");
        jPanel.add((Component)this.lte, "East");
        this.ezQ.add((Component)jPanel, "First");
        this.bmC.addActionListener(this);
        this.bmC.requestFocus();
        this.lsX = new JTable(this.lta);
        JScrollPane jScrollPane = new JScrollPane(this.lsX);
        this.ezQ.add((Component)jScrollPane, "Center");
        this.lsX.setSelectionMode(0);
        this.lsX.getSelectionModel().addListSelectionListener(this);
        this.lsX.getColumnModel().getSelectionModel().addListSelectionListener(this);
        this.lsY = new ipw(this, new Dimension(ltb, ltc));
        this.lsY.setBorder(BorderFactory.createBevelBorder(1));
        this.ezQ.add((Component)this.lsY, "Last");
        this.setSize(new Dimension(400, 800));
        this.cqE();
        this.lta.bq("");
        this.lsX.addMouseListener(this);
        this.lsX.getColumnModel().getColumn(0).setHeaderValue("Resource");
        this.lsX.getColumnModel().getColumn(1).setHeaderValue("Relative Path");
        this.addKeyListener(this);
        this.bmC.addKeyListener(this);
        this.lsX.addKeyListener(this);
    }

    public void focus() {
        this.bmC.requestFocus();
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        int n2 = this.lsX.getSelectedRow();
        if (n2 == -1 || n2 >= xm.a(this.lta).size()) {
            this.lsY.a(null);
            this.lsY.repaint();
            return;
        }
        int n3 = this.lta.cv(n2);
        File file = (File)lsZ.get(n3);
        String string = file.getName();
        int n4 = string.lastIndexOf(".");
        if (n4 <= 0) {
            return;
        }
        String string2 = hip.igT + "worldbuilder/thumbnails/" + string.substring(0, n4);
        jtz jtz2 = new jtz(string2 + ".jpg");
        Image image = null;
        if (jtz2.exists()) {
            image = Toolkit.getDefaultToolkit().getImage(jtz2.getAbsolutePath());
        } else {
            jtz2 = new jtz(string2 + ".bmp");
            if (jtz2.exists()) {
                FileInputStream fileInputStream = null;
                try {
                    fileInputStream = new FileInputStream(jtz2);
                    kIJ.read(fileInputStream);
                }
                catch (Exception exception) {
                    dkh.c(5, this.getClass().getName(), "File [" + jtz2 + "] not found!");
                    exception.printStackTrace();
                }
                MemoryImageSource memoryImageSource = kIJ.btW();
                if (memoryImageSource != null) {
                    image = Toolkit.getDefaultToolkit().createImage(memoryImageSource);
                } else {
                    dkh.c(5, this.getClass().getName(), "Invalid BMP Format: " + jtz2.toString());
                }
            }
        }
        if (image != null) {
            image = image.getScaledInstance(ltb, ltc, 2);
        }
        this.lsY.a(image);
        this.lsY.repaint();
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.lta.bq(actionEvent.getActionCommand());
        this.lsX.updateUI();
        this.valueChanged(null);
    }

    private void cqE() {
        if (lsZ.size() > 0) {
            return;
        }
        File file = new File(this.lsa + "xml/");
        this.h(file);
        file = new File(this.lsa + "xml-files/object/collection/");
        this.h(file);
        file = new File(this.lsa + "xml-files/object/elevator/");
        this.h(file);
        file = new File(this.lsa + "xml-files/object/animation/");
        this.h(file);
    }

    private void h(File file) {
        if (file.isDirectory()) {
            File[] fileArray;
            for (int i2 = 0; i2 < this.ltd.size(); ++i2) {
                if (!file.getAbsolutePath().toLowerCase().endsWith((String)this.ltd.get(i2))) continue;
                return;
            }
            for (File file2 : fileArray = file.listFiles()) {
                this.h(file2);
            }
        } else if (file.getName().toLowerCase().endsWith(".xml")) {
            lsZ.add(file);
        }
    }

    private void createObject() {
        int n2;
        int n3 = this.lsX.getSelectedRow();
        if (n3 == -1 || n3 >= this.lta.pl()) {
            return;
        }
        File file = (File)lsZ.get(this.lta.cv(n3));
        jtz jtz2 = new jtz(file.getAbsolutePath());
        if (dvi.I(jtz2) && (n2 = JOptionPane.showConfirmDialog(this.fx, "Are you sure you want to load this blacklisted file (" + jtz2.getName() + ")", "Blacklisted file", 0)) == 1) {
            return;
        }
        gky gky2 = (gky)this.fx.g(4097);
        gky2.hD(bvd.cVT);
        gky2.l(bvd.cUO);
        gky2.wu(1);
        gky2.setFileName(jtz2.getAbsolutePath().toLowerCase());
        this.fx.a(gky2);
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getClickCount() == 2) {
            this.createObject();
        }
    }

    @Override
    public void mouseEntered(MouseEvent mouseEvent) {
    }

    @Override
    public void mouseExited(MouseEvent mouseEvent) {
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
    }

    @Override
    public void mouseReleased(MouseEvent mouseEvent) {
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 32 && keyEvent.getSource() != this.bmC) {
            this.createObject();
            act.afX.ok();
        }
        if (keyEvent.getKeyCode() == 27) {
            this.setVisible(false);
        }
        if (keyEvent.getKeyCode() == 70 && keyEvent.isControlDown()) {
            this.bmC.requestFocus();
        }
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
    }

    @Override
    public void keyTyped(KeyEvent keyEvent) {
    }

    static /* synthetic */ Vector cqF() {
        return lsZ;
    }

    static /* synthetic */ JCheckBox a(lsg lsg2) {
        return lsg2.lte;
    }

    static /* synthetic */ String b(lsg lsg2) {
        return lsg2.lsa;
    }
}

