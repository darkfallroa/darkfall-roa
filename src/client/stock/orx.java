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
import spenefett.util.SFDarkfallConfig;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class orx
extends nzd
implements ActionListener,
KeyListener,
MouseListener,
ListSelectionListener {
    private JTextField bwkk;
    private JTable byoa;
    private orz byob;
    static Vector byoc = new Vector();
    private ory byod = new ory(this);
    private static int byoe = 136;
    private static int byof = 136;
    private nvt bwdk = null;
    private static lqm bwdi = new lqm();
    String bvks = SFDarkfallConfig.bprh;
    private Vector byog = new Vector();
    JCheckBox byoh = null;

    public orx(nvt nvt2) {
        super(false);
        this.bwdk = nvt2;
        this.setClosable(true);
        this.setTitle("Prop QuickFind");
        this.byog.add("xml\\special");
        this.byog.add("xml\\trading_routes");
        this.byog.add("xml\\temp");
        this.byog.add("xml\\_newxmlfiles");
        this.byog.add("xml\\audio");
        this.byog.add("xml\\creature");
        this.byog.add("xml\\detailtexture");
        this.byog.add("xml\\dropitems");
        this.byog.add("xml\\gizmos");
        this.byog.add("xml\\item");
        this.byog.add("xml\\other");
        this.byog.add("xml\\planets");
        this.byog.add("xml\\shader");
        JPanel jPanel = new JPanel();
        jPanel.setLayout(new BorderLayout());
        this.byoh = new JCheckBox("Also Use Path");
        this.byoh.setSelected(true);
        this.bwkk = new JTextField("");
        jPanel.add((Component)this.bwkk, "Center");
        jPanel.add((Component)this.byoh, "East");
        this.bwhv.add((Component)jPanel, "First");
        this.bwkk.addActionListener(this);
        this.bwkk.requestFocus();
        this.byoa = new JTable(this.byod);
        JScrollPane jScrollPane = new JScrollPane(this.byoa);
        this.bwhv.add((Component)jScrollPane, "Center");
        this.byoa.setSelectionMode(0);
        this.byoa.getSelectionModel().addListSelectionListener(this);
        this.byoa.getColumnModel().getSelectionModel().addListSelectionListener(this);
        this.byob = new orz(this, new Dimension(byoe, byof));
        this.byob.setBorder(BorderFactory.createBevelBorder(1));
        this.bwhv.add((Component)this.byob, "Last");
        this.setSize(new Dimension(400, 800));
        this.tqw();
        this.byod.bwm("");
        this.byoa.addMouseListener(this);
        this.byoa.getColumnModel().getColumn(0).setHeaderValue("Resource");
        this.byoa.getColumnModel().getColumn(1).setHeaderValue("Relative Path");
        this.addKeyListener(this);
        this.bwkk.addKeyListener(this);
        this.byoa.addKeyListener(this);
    }

    public void tqf() {
        this.bwkk.requestFocus();
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        int n = this.byoa.getSelectedRow();
        if (n == -1 || n >= this.byod.byfv.size()) {
            this.byob.aaa(null);
            this.byob.repaint();
            return;
        }
        int n2 = this.byod.eda(n);
        File file = (File)byoc.get(n2);
        String string = file.getName();
        int n3 = string.lastIndexOf(".");
        if (n3 <= 0) {
            return;
        }
        String string2 = SFDarkfallConfig.bprh + "worldbuilder/thumbnails/" + string.substring(0, n3);
        lqo lqo2 = new lqo(string2 + ".jpg");
        Image image = null;
        if (lqo2.exists()) {
            image = Toolkit.getDefaultToolkit().getImage(lqo2.getAbsolutePath());
        } else {
            lqo2 = new lqo(string2 + ".bmp");
            if (lqo2.exists()) {
                FileInputStream fileInputStream = null;
                try {
                    fileInputStream = new FileInputStream(lqo2);
                    bwdi.aaa(fileInputStream);
                }
                catch (Exception exception) {
                    nhv.aav(5, this.getClass().getName(), "File [" + String.valueOf(lqo2) + "] not found!");
                    exception.printStackTrace();
                }
                MemoryImageSource memoryImageSource = bwdi.qlp();
                if (memoryImageSource != null) {
                    image = Toolkit.getDefaultToolkit().createImage(memoryImageSource);
                } else {
                    nhv.aav(5, this.getClass().getName(), "Invalid BMP Format: " + lqo2.toString());
                }
            }
        }
        if (image != null) {
            image = image.getScaledInstance(byoe, byof, 2);
        }
        this.byob.aaa(image);
        this.byob.repaint();
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.byod.bwm(actionEvent.getActionCommand());
        this.byoa.updateUI();
        this.valueChanged(null);
    }

    private void tqw() {
        if (byoc.size() > 0) {
            return;
        }
        File file = new File(this.bvks + "xml/");
        this.aah(file);
        file = new File(this.bvks + "xml-files/object/collection/");
        this.aah(file);
        file = new File(this.bvks + "xml-files/object/elevator/");
        this.aah(file);
        file = new File(this.bvks + "xml-files/object/animation/");
        this.aah(file);
    }

    private void aah(File file) {
        if (file.isDirectory()) {
            File[] fileArray;
            for (int i = 0; i < this.byog.size(); ++i) {
                if (!file.getAbsolutePath().toLowerCase().endsWith((String)this.byog.get(i))) continue;
                return;
            }
            for (File file2 : fileArray = file.listFiles()) {
                this.aah(file2);
            }
        } else if (file.getName().toLowerCase().endsWith(".xml")) {
            byoc.add(file);
        }
    }

    private void createObject() {
        int n;
        int n2 = this.byoa.getSelectedRow();
        if (n2 == -1 || n2 >= this.byod.tqx()) {
            return;
        }
        File file = (File)byoc.get(this.byod.eda(n2));
        lqo lqo2 = new lqo(file.getAbsolutePath());
        if (pxi.acn(lqo2) && (n = JOptionPane.showConfirmDialog(this.bwdk, "Are you sure you want to load this blacklisted file (" + lqo2.getName() + ")", "Blacklisted file", 0)) == 1) {
            return;
        }
        hge hge2 = (hge)this.bwdk.aac(4097);
        hge2.bfa(net.boyu);
        hge2.aal(net.bowf);
        hge2.cvj(1);
        hge2.setFileName(lqo2.getAbsolutePath().toLowerCase());
        this.bwdk.aaa(hge2);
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
        if (keyEvent.getKeyCode() == 32 && keyEvent.getSource() != this.bwkk) {
            this.createObject();
            SFWorldbuilderGlobals.bvvr.aaq();
        }
        if (keyEvent.getKeyCode() == 27) {
            this.setVisible(false);
        }
        if (keyEvent.getKeyCode() == 70 && keyEvent.isControlDown()) {
            this.bwkk.requestFocus();
        }
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
    }

    @Override
    public void keyTyped(KeyEvent keyEvent) {
    }
}

