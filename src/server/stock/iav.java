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
import spenefett.util.SFVector3;

public class iav
extends dqj {
    public static iav iIh = null;
    private frh fx = null;
    private JList iIi = null;
    private kzr iIj = null;
    private JTextField iIk = null;
    private JTextField iIl = null;
    private JCheckBox iIm = null;
    private String iIn = null;

    public iav(frh frh2, kzr kzr2) {
        super(false);
        this.fx = frh2;
        this.setTitle("Road Tool...");
        this.setClosable(true);
        this.setSize(new Dimension(400, 600));
        this.iIj = kzr2;
        JPanel jPanel = new JPanel();
        jPanel.setLayout(new BoxLayout(jPanel, 1));
        jPanel.add(this.bAC());
        jPanel.add(this.bAB());
        this.ezQ.add((Component)jPanel, "Center");
        iIh = this;
    }

    public JPanel a(String string, frt frt2) {
        JPanel jPanel = new JPanel(new FlowLayout(0));
        jPanel.add(new JLabel(string));
        JTextField jTextField = new JTextField();
        jTextField.setPreferredSize(new Dimension(200, 20));
        jTextField.setEnabled(false);
        jTextField.setText(frt2.getTextureName());
        jPanel.add(jTextField);
        frt frt3 = frt2;
        JButton jButton = new JButton("...");
        jButton.addActionListener(new edi(this, frt3, jTextField));
        jPanel.add(jButton);
        return jPanel;
    }

    public JPanel bAB() {
        JPanel jPanel = new JPanel();
        jPanel.setLayout(new BoxLayout(jPanel, 1));
        JPanel jPanel2 = new JPanel(new FlowLayout(0));
        jPanel2.add(new JLabel("Road Name:"));
        JTextField jTextField = new JTextField();
        jTextField.addActionListener(new edl(this));
        jTextField.setText(this.iIj.cjc());
        jTextField.setPreferredSize(new Dimension(150, 20));
        jPanel2.add(jTextField);
        jPanel.add(jPanel2);
        jPanel.add(this.a("Road Texture", new edn(this)));
        jPanel.add(this.a("Road Side Texture", new edo(this)));
        jPanel.add(this.a("Road Start Texture", new edd(this)));
        jPanel.add(this.a("Road End Texture", new edf(this)));
        this.iIm = new JCheckBox("Snap To Terrain");
        this.iIm.setSelected(this.iIj.cjd());
        jPanel.add(this.iIm);
        this.iIm.addActionListener(new edg(this));
        JPanel jPanel3 = new JPanel(new FlowLayout(0));
        jPanel3.add(new JLabel("Start Width:"));
        this.iIk = new JTextField();
        this.iIk.setText(String.valueOf(this.iIj.ciX()));
        this.iIk.setPreferredSize(new Dimension(100, 20));
        this.iIk.addActionListener(new edh(this));
        jPanel3.add(this.iIk);
        JPanel jPanel4 = new JPanel(new FlowLayout(0));
        jPanel4.add(new JLabel("End Width:"));
        this.iIl = new JTextField();
        this.iIl.setText(String.valueOf(this.iIj.ciY()));
        this.iIl.setPreferredSize(new Dimension(100, 20));
        this.iIl.addActionListener(new edb(this));
        jPanel4.add(this.iIl);
        jPanel.add(jPanel3);
        jPanel.add(jPanel4);
        JCheckBox jCheckBox = new JCheckBox("Create Sides");
        jCheckBox.addActionListener(new axy(this));
        jCheckBox.setSelected(this.iIj.cjb());
        jPanel.add(jCheckBox);
        jCheckBox = new JCheckBox("Create Start");
        jCheckBox.addActionListener(new axv(this));
        jCheckBox.setSelected(this.iIj.ciZ());
        jPanel.add(jCheckBox);
        jCheckBox = new JCheckBox("Create End");
        jCheckBox.addActionListener(new axu(this));
        jCheckBox.setSelected(this.iIj.cja());
        jPanel.add(jCheckBox);
        return jPanel;
    }

    public JPanel bAC() {
        JPanel jPanel = new JPanel(new BorderLayout());
        this.iIi = new JList();
        this.iIi.setModel(new axt(this));
        this.iIi.addListSelectionListener(new axr(this));
        JPanel jPanel2 = new JPanel(new FlowLayout(0));
        JButton jButton = new JButton("Add");
        jButton.addActionListener(new axq(this));
        JButton jButton2 = new JButton("Insert");
        jButton2.addActionListener(new axp(this));
        JButton jButton3 = new JButton("Delete");
        jButton3.addActionListener(new axo(this));
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        jPanel2.add(jButton3);
        jPanel.add((Component)new JScrollPane(this.iIi), "Center");
        jPanel.add((Component)jPanel2, "South");
        return jPanel;
    }

    public void a(boolean bl2, SFVector3 sFVector3) {
        SFVector3 sFVector32;
        int n2 = -1;
        if (bl2) {
            int n3 = this.iIi.getSelectedIndex();
            if (n3 < 0 || n3 >= this.iIj.cjg().size()) {
                JOptionPane.showMessageDialog(this, "You need to select a point to insert the new control point before it");
                return;
            }
            n2 = n3;
        }
        if (sFVector3 == null) {
            if (n2 > 0) {
                sFVector32 = ((fir)this.iIj.cjg().get(n2 - 1)).getPosition().createCopy();
                sFVector32.add(((fir)this.iIj.cjg().get(n2)).getPosition());
                sFVector32.multiply(0.5f);
            } else {
                sFVector32 = act.agL.createCopy();
            }
        } else {
            sFVector32 = sFVector3;
        }
        this.iIj.c(sFVector32, n2);
        this.iIi.updateUI();
        this.bAG();
    }

    private void bAD() {
        int n2 = this.iIi.getSelectedIndex();
        if (n2 >= 0 && n2 < this.iIj.cjg().size()) {
            this.iIj.IA(n2);
        }
        this.iIi.updateUI();
        this.bAG();
    }

    private String bAE() {
        String string = hip.igT + "Texture/dds";
        File file = new File(string);
        File[] fileArray = file.listFiles();
        frh frh2 = this.fx;
        JDialog jDialog = new JDialog((Frame)frh2, true);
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
        jButton.addActionListener(new axn(this, jList, jDialog));
        JButton jButton2 = new JButton("Cancel");
        jButton2.addActionListener(new axk(this, jDialog));
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        jPanel.add((Component)jScrollPane, "Center");
        jPanel.add((Component)jPanel2, "South");
        jDialog.add(jPanel);
        this.iIn = null;
        jDialog.setVisible(true);
        return this.iIn;
    }

    public kzr bAF() {
        return this.iIj;
    }

    private void bAG() {
        this.iIj.ciS();
    }

    static /* synthetic */ String a(iav iav2) {
        return iav2.bAE();
    }

    static /* synthetic */ void b(iav iav2) {
        iav2.bAG();
    }

    static /* synthetic */ kzr c(iav iav2) {
        return iav2.iIj;
    }

    static /* synthetic */ JCheckBox d(iav iav2) {
        return iav2.iIm;
    }

    static /* synthetic */ JTextField e(iav iav2) {
        return iav2.iIk;
    }

    static /* synthetic */ JTextField f(iav iav2) {
        return iav2.iIl;
    }

    static /* synthetic */ JList g(iav iav2) {
        return iav2.iIi;
    }

    static /* synthetic */ frh h(iav iav2) {
        return iav2.fx;
    }

    static /* synthetic */ void i(iav iav2) {
        iav2.bAD();
    }

    static /* synthetic */ String a(iav iav2, String string) {
        iav2.iIn = string;
        return iav2.iIn;
    }
}

