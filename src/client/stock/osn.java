// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.io.File;
import java.util.Collections;
import java.util.Vector;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class osn
extends nzd {
    public static osn bypo = null;
    nvt bwdk = null;
    JList bypp = null;
    dwt bypq = null;
    JTextField bypr = null;
    JTextField byps = null;
    JCheckBox bypt = null;
    String bypu = null;

    public osn(nvt nvt2, dwt dwt2) {
        super(false);
        this.bwdk = nvt2;
        this.setTitle("Road Tool...");
        this.setClosable(true);
        this.setSize(new Dimension(400, 600));
        this.bypq = dwt2;
        JPanel jPanel = new JPanel();
        jPanel.setLayout(new BoxLayout(jPanel, 1));
        jPanel.add(this.tre());
        jPanel.add(this.trd());
        this.bwhv.add((Component)jPanel, "Center");
        bypo = this;
    }

    public JPanel aaa(String string, oth oth2) {
        JPanel jPanel = new JPanel(new FlowLayout(0));
        jPanel.add(new JLabel(string));
        JTextField jTextField = new JTextField();
        jTextField.setPreferredSize(new Dimension(200, 20));
        jTextField.setEnabled(false);
        jTextField.setText(oth2.getTextureName());
        jPanel.add(jTextField);
        oth oth3 = oth2;
        JButton jButton = new JButton("...");
        jButton.addActionListener(new oso(this, oth3, jTextField));
        jPanel.add(jButton);
        return jPanel;
    }

    public JPanel trd() {
        JPanel jPanel = new JPanel();
        jPanel.setLayout(new BoxLayout(jPanel, 1));
        JPanel jPanel2 = new JPanel(new FlowLayout(0));
        jPanel2.add(new JLabel("Road Name:"));
        JTextField jTextField = new JTextField();
        jTextField.addActionListener(new osz(this));
        jTextField.setText(this.bypq.jyy());
        jTextField.setPreferredSize(new Dimension(150, 20));
        jPanel2.add(jTextField);
        jPanel.add(jPanel2);
        jPanel.add(this.aaa("Road Texture", new ota(this)));
        jPanel.add(this.aaa("Road Side Texture", new otb(this)));
        jPanel.add(this.aaa("Road Start Texture", new otc(this)));
        jPanel.add(this.aaa("Road End Texture", new otd(this)));
        this.bypt = new JCheckBox("Snap To Terrain");
        this.bypt.setSelected(this.bypq.jyz());
        jPanel.add(this.bypt);
        this.bypt.addActionListener(new ote(this));
        JPanel jPanel3 = new JPanel(new FlowLayout(0));
        jPanel3.add(new JLabel("Start Width:"));
        this.bypr = new JTextField();
        this.bypr.setText(String.valueOf(this.bypq.jyt()));
        this.bypr.setPreferredSize(new Dimension(100, 20));
        this.bypr.addActionListener(new otf(this));
        jPanel3.add(this.bypr);
        JPanel jPanel4 = new JPanel(new FlowLayout(0));
        jPanel4.add(new JLabel("End Width:"));
        this.byps = new JTextField();
        this.byps.setText(String.valueOf(this.bypq.jyu()));
        this.byps.setPreferredSize(new Dimension(100, 20));
        this.byps.addActionListener(new otg(this));
        jPanel4.add(this.byps);
        jPanel.add(jPanel3);
        jPanel.add(jPanel4);
        JCheckBox jCheckBox = new JCheckBox("Create Sides");
        jCheckBox.addActionListener(new osp(this));
        jCheckBox.setSelected(this.bypq.jyx());
        jPanel.add(jCheckBox);
        jCheckBox = new JCheckBox("Create Start");
        jCheckBox.addActionListener(new osq(this));
        jCheckBox.setSelected(this.bypq.jyv());
        jPanel.add(jCheckBox);
        jCheckBox = new JCheckBox("Create End");
        jCheckBox.addActionListener(new osr(this));
        jCheckBox.setSelected(this.bypq.jyw());
        jPanel.add(jCheckBox);
        return jPanel;
    }

    public JPanel tre() {
        JPanel jPanel = new JPanel(new BorderLayout());
        this.bypp = new JList();
        this.bypp.setModel(new oss(this));
        this.bypp.addListSelectionListener(new ost(this));
        JPanel jPanel2 = new JPanel(new FlowLayout(0));
        JButton jButton = new JButton("Add");
        jButton.addActionListener(new osu(this));
        JButton jButton2 = new JButton("Insert");
        jButton2.addActionListener(new osv(this));
        JButton jButton3 = new JButton("Delete");
        jButton3.addActionListener(new osw(this));
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        jPanel2.add(jButton3);
        jPanel.add((Component)new JScrollPane(this.bypp), "Center");
        jPanel.add((Component)jPanel2, "South");
        return jPanel;
    }

    public void aaa(boolean bl, SFVector3 sFVector3) {
        SFVector3 sFVector32;
        int n = -1;
        if (bl) {
            int n2 = this.bypp.getSelectedIndex();
            if (n2 < 0 || n2 >= this.bypq.jzc().size()) {
                JOptionPane.showMessageDialog(this, "You need to select a point to insert the new control point before it");
                return;
            }
            n = n2;
        }
        if (sFVector3 == null) {
            if (n > 0) {
                sFVector32 = ((dws)this.bypq.jzc().get(n - 1)).getPosition().createCopy();
                sFVector32.add(((dws)this.bypq.jzc().get(n)).getPosition());
                sFVector32.multiply(0.5f);
            } else {
                sFVector32 = SFWorldbuilderGlobals.bvxf.createCopy();
            }
        } else {
            sFVector32 = sFVector3;
        }
        this.bypq.aac(sFVector32, n);
        this.bypp.updateUI();
        this.tri();
    }

    void trf() {
        int n = this.bypp.getSelectedIndex();
        if (n >= 0 && n < this.bypq.jzc().size()) {
            this.bypq.cfn(n);
        }
        this.bypp.updateUI();
        this.tri();
    }

    String trg() {
        String string = SFDarkfallConfig.bprh + "Texture/dds";
        File file = new File(string);
        File[] fileArray = file.listFiles();
        nvt nvt2 = this.bwdk;
        JDialog jDialog = new JDialog((Frame)nvt2, true);
        jDialog.setTitle("Please Pick a texture");
        jDialog.setSize(new Dimension(300, 700));
        JPanel jPanel = new JPanel(new BorderLayout());
        Vector<String> vector = new Vector<String>();
        for (File file2 : fileArray) {
            vector.add(file2.getName());
        }
        Collections.sort(vector);
        JList jList = new JList(vector);
        JScrollPane jScrollPane = new JScrollPane(jList);
        JPanel jPanel2 = new JPanel(new FlowLayout(1));
        JButton jButton = new JButton("Ok");
        jButton.addActionListener(new osx(this, jList, jDialog));
        JButton jButton2 = new JButton("Cancel");
        jButton2.addActionListener(new osy(this, jDialog));
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        jPanel.add((Component)jScrollPane, "Center");
        jPanel.add((Component)jPanel2, "South");
        jDialog.add(jPanel);
        this.bypu = null;
        jDialog.setVisible(true);
        return this.bypu;
    }

    public dwt trh() {
        return this.bypq;
    }

    void tri() {
        this.bypq.jyo();
    }
}

