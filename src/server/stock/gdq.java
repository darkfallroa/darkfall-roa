// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.l2fprod.common.swing.JTaskPane;
import com.l2fprod.common.swing.JTaskPaneGroup;
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.annotations.Annotations;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Vector;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import org.w3c.dom.Document;
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorServiceSkillItem;
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorTrainerDialog$ServiceTypes;

public class gdq
extends dqj {
    private frh fx = null;
    protected static final String azz = hip.igT + "/" + "xml-files/server/vendor/";
    private JPanel hfO = new JPanel(new BorderLayout());
    private JPanel fkR = new JPanel(new GridLayout());
    private JScrollPane hfP = new JScrollPane();
    private JTaskPane hfQ = new JTaskPane();
    private JTaskPaneGroup hfR = new JTaskPaneGroup();
    private JPanel fkS = new JPanel(new FlowLayout());
    private JButton hfS = new JButton("Save Template");
    private JButton hfT = new JButton("Add Resource");
    private JButton Ns = new JButton("Cancel");
    private JScrollPane dHX = new JScrollPane();
    private JTree dHY;
    private DefaultTreeModel dHZ;
    private DefaultMutableTreeNode dIa;
    private dux Xl = hsj.bvK();
    private fcv dIb = this.Xl.awh();
    private SFVendorTrainerDialog$ServiceTypes hfU;
    private String hfV = "";
    List fH = kvs.cgy();
    bvc hfW = new bvc();
    hxo hfX = new hxo();
    private JMenuBar hfY = new JMenuBar();
    private JMenu fkm = new JMenu("SFFile");
    private JMenuItem hfZ = new JMenuItem("Load Template");
    private ActionListener hga;
    private String dHV = "";

    public gdq(String string, SFVendorTrainerDialog$ServiceTypes sFVendorTrainerDialog$ServiceTypes) {
        super(false);
        this.setClosable(true);
        this.setMaximizable(false);
        this.setResizable(false);
        this.setTitle(string);
        this.setSize(500, 300);
        this.setVisible(true);
        this.hfV = string;
        this.hfU = sFVendorTrainerDialog$ServiceTypes;
        this.Qi();
        this.bX();
    }

    public gdq(String string, SFVendorTrainerDialog$ServiceTypes sFVendorTrainerDialog$ServiceTypes, jtz jtz2) {
        super(false);
        this.setClosable(true);
        this.setMaximizable(false);
        this.setResizable(false);
        this.setTitle(string);
        this.setSize(500, 300);
        this.setVisible(true);
        this.hfV = string;
        this.hfU = sFVendorTrainerDialog$ServiceTypes;
        this.Qi();
        this.bX();
        this.W(jtz2);
        this.dHV = jtz2.getName();
    }

    private void Qi() {
        this.hfR.setTitle("Template Details");
        this.hfP.getViewport().add((Component)this.hfQ);
        this.hfQ.add(this.hfR);
    }

    private void kk(String string) {
        if (!this.kl(string)) {
            JPanel jPanel = new JPanel(new BorderLayout());
            jPanel.setOpaque(false);
            JPanel jPanel2 = new JPanel(new BorderLayout());
            jPanel2.setOpaque(false);
            JLabel jLabel = new JLabel("Resource ");
            jLabel.setOpaque(false);
            JTextField jTextField = new JTextField(string);
            jTextField.setEditable(false);
            jPanel2.add((Component)jLabel, "West");
            jPanel2.add((Component)jTextField, "Center");
            JPanel jPanel3 = new JPanel(new GridLayout());
            jPanel3.setOpaque(false);
            Vector<String> vector = new Vector<String>();
            JPanel jPanel4 = new JPanel(new BorderLayout());
            jPanel4.setOpaque(false);
            JPanel jPanel5 = new JPanel(new BorderLayout());
            jPanel5.setOpaque(false);
            JLabel jLabel2 = new JLabel(" Target ");
            jLabel2.setOpaque(false);
            vector.add("Player");
            vector.add("Item");
            JComboBox jComboBox = new JComboBox(vector);
            jComboBox.setSelectedIndex(0);
            jComboBox.setEditable(false);
            jPanel5.add((Component)jLabel2, "West");
            jPanel5.add(jComboBox, "Center");
            JPanel jPanel6 = new JPanel(new BorderLayout());
            jPanel6.setOpaque(false);
            JLabel jLabel3 = new JLabel(" Cost ");
            jLabel3.setOpaque(false);
            JTextField jTextField2 = new JTextField();
            jTextField2.setEditable(false);
            jTextField2.addKeyListener(new gld(this, jTextField2));
            JCheckBox jCheckBox = new JCheckBox();
            jCheckBox.setOpaque(false);
            jCheckBox.addChangeListener(new gln(this, jCheckBox, jTextField2));
            jPanel6.add((Component)jLabel3, "West");
            jPanel6.add((Component)jTextField2, "Center");
            jPanel6.add((Component)jCheckBox, "East");
            JButton jButton = new JButton("Remove");
            jButton.addActionListener(new glp(this, jTextField, jPanel));
            jPanel3.add(jPanel5);
            jPanel3.add(jPanel6);
            jPanel4.add((Component)jPanel3, "Center");
            jPanel4.add((Component)jButton, "East");
            jPanel.add((Component)jPanel2, "Center");
            jPanel.add((Component)jPanel4, "East");
            this.hfR.add((Component)jPanel);
            this.hfR.revalidate();
            dxn dxn2 = new dxn();
            dxn2.eJE = jTextField;
            dxn2.eJF = jComboBox;
            dxn2.eJG = jTextField2;
            this.fH.add(dxn2);
        }
    }

    void b(String string, JTextField jTextField) {
        block2: {
            try {
                int n2 = Integer.parseInt(string);
            }
            catch (NumberFormatException numberFormatException) {
                if (string.length() <= 0) break block2;
                string = string.substring(0, string.length() - 1);
                jTextField.setText(string);
                this.b(string, jTextField);
            }
        }
    }

    private boolean kl(String string) {
        for (int i2 = 0; i2 < this.fH.size(); ++i2) {
            dxn dxn2 = (dxn)this.fH.get(i2);
            if (!dxn2.eJE.getText().equals(string)) continue;
            return true;
        }
        return false;
    }

    private void aCw() {
        this.fkm.add(this.hfZ);
        this.hfZ.addActionListener(new fco(this));
        this.hfY.add(this.fkm);
    }

    private void W(jtz jtz2) {
        this.hfR.removeAll();
        this.fH.clear();
        List list = kvs.cgy();
        list = this.hfX.ae(jtz2);
        for (int i2 = 0; i2 < list.size(); ++i2) {
            String string = "";
            List list2 = (List)list.get(i2);
            String string2 = list2.get(0).toString();
            String string3 = list2.get(1).toString();
            if (list2.size() > 2) {
                string = list2.get(2).toString();
            }
            this.e(string2, string3, string);
        }
    }

    private void e(String string, String string2, String string3) {
        JPanel jPanel = new JPanel(new BorderLayout());
        jPanel.setOpaque(false);
        JPanel jPanel2 = new JPanel(new BorderLayout());
        jPanel2.setOpaque(false);
        JLabel jLabel = new JLabel("Resource ");
        jLabel.setOpaque(false);
        JTextField jTextField = new JTextField(string);
        jTextField.setEditable(false);
        jPanel2.add((Component)jLabel, "West");
        jPanel2.add((Component)jTextField, "Center");
        JPanel jPanel3 = new JPanel(new GridLayout());
        jPanel3.setOpaque(false);
        Vector<String> vector = new Vector<String>();
        JPanel jPanel4 = new JPanel(new BorderLayout());
        jPanel4.setOpaque(false);
        JPanel jPanel5 = new JPanel(new BorderLayout());
        jPanel5.setOpaque(false);
        JLabel jLabel2 = new JLabel(" Target ");
        jLabel2.setOpaque(false);
        vector.add("Player");
        vector.add("Item");
        JComboBox jComboBox = new JComboBox(vector);
        jComboBox.setSelectedItem(string2);
        jComboBox.setEditable(false);
        jPanel5.add((Component)jLabel2, "West");
        jPanel5.add(jComboBox, "Center");
        JPanel jPanel6 = new JPanel(new BorderLayout());
        jPanel6.setOpaque(false);
        JLabel jLabel3 = new JLabel(" Cost ");
        jLabel3.setOpaque(false);
        JTextField jTextField2 = new JTextField(string3);
        jTextField2.setEditable(false);
        jTextField2.addKeyListener(new glr(this, jTextField2));
        JCheckBox jCheckBox = new JCheckBox();
        jCheckBox.setOpaque(false);
        jCheckBox.addChangeListener(new gls(this, jCheckBox, jTextField2));
        jPanel6.add((Component)jLabel3, "West");
        jPanel6.add((Component)jTextField2, "Center");
        jPanel6.add((Component)jCheckBox, "East");
        JButton jButton = new JButton("Remove");
        jButton.addActionListener(new gli(this, jTextField, jPanel));
        jPanel3.add(jPanel5);
        jPanel3.add(jPanel6);
        jPanel4.add((Component)jPanel3, "Center");
        jPanel4.add((Component)jButton, "East");
        jPanel.add((Component)jPanel2, "Center");
        jPanel.add((Component)jPanel4, "East");
        this.hfR.add((Component)jPanel);
        this.hfR.revalidate();
        dxn dxn2 = new dxn();
        dxn2.eJE = jTextField;
        dxn2.eJF = jComboBox;
        dxn2.eJG = jTextField2;
        this.fH.add(dxn2);
    }

    private void bX() {
        this.aCw();
        this.setJMenuBar(this.hfY);
        this.hfO.add((Component)this.fkR, "Center");
        this.hfO.add((Component)this.fkS, "South");
        this.fkR.add(this.hfP);
        this.fkS.add(this.hfS);
        this.hfS.addActionListener(new glj(this));
        this.fkS.add(this.hfT);
        this.hfT.addActionListener(new gll(this));
        this.fkS.add(this.Ns);
        this.Ns.addActionListener(new glm(this));
        this.ezQ.add(this.hfO);
    }

    private void bcg() {
        this.dispose();
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    private void e(SFVendorTrainerDialog$ServiceTypes sFVendorTrainerDialog$ServiceTypes) {
        String string = JOptionPane.showInputDialog(this, "Template Name", this.dHV);
        if (string != null && !string.equals("")) {
            Object object;
            Object object22;
            XStream xStream = new XStream(new DomDriver());
            xStream.setClassLoader(igi.iQm);
            Annotations.configureAliases(xStream, SFVendorServiceSkillItem.class);
            SFVendorServiceSkillItem[] sFVendorServiceSkillItemArray = new SFVendorServiceSkillItem[this.fH.size()];
            int n2 = 0;
            for (Object object22 : this.fH) {
                object = new SFVendorServiceSkillItem();
                ((SFVendorServiceSkillItem)object).SkillName = ((dxn)object22).eJE.getText();
                sFVendorServiceSkillItemArray[n2] = object;
                ++n2;
            }
            String string2 = hip.igT + "/" + "xml-files/server/vendor/";
            object22 = xStream.toXML(sFVendorServiceSkillItemArray);
            object = jqv.pM((String)object22);
            switch (sFVendorTrainerDialog$ServiceTypes) {
                case TRAINING: {
                    gbw.b((Document)object, new jtz((String)string2 + "trainingtemplates/" + string));
                }
            }
        }
    }

    private void afT() {
        JDialog jDialog = new JDialog();
        jDialog.setTitle(this.title);
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout());
        JButton jButton = new JButton("Add Resource");
        JButton jButton2 = new JButton("Close");
        jButton2.addActionListener(new lsb(this, jDialog));
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        JScrollPane jScrollPane = new JScrollPane();
        this.afU();
        jScrollPane.getViewport().add(this.dHY);
        jButton.addActionListener(new lsc(this));
        jPanel.add((Component)jScrollPane, "Center");
        jPanel.add((Component)jPanel2, "South");
        jDialog.add(jPanel);
        jDialog.setModal(true);
        jDialog.setSize(250, 500);
        jDialog.setLocation(this.fx.aVC().getWidth() / 2 - jDialog.getWidth() / 2, this.fx.aVC().getHeight() / 2 - jDialog.getHeight() / 2);
        jDialog.setVisible(true);
        this.dHY.revalidate();
    }

    private void afU() {
        this.dIa = new DefaultMutableTreeNode(this.hfV);
        dux dux2 = hsj.bvJ();
        fcv fcv2 = dux2.awh();
        switch (this.hfU) {
            case TRAINING: {
                this.a(this.dIa, this.dIb, this.Xl);
            }
        }
    }

    private void a(DefaultMutableTreeNode defaultMutableTreeNode, dux dux2, fcv fcv2, int n2) {
        fcv fcv3 = dux2.d(fcv2);
        while (fcv3 != null) {
            boolean bl2 = dux2.isDescendant(fcv3.getType(), n2);
            if (bl2) {
                DefaultMutableTreeNode defaultMutableTreeNode2;
                if (dux2.d(fcv3) == null) {
                    defaultMutableTreeNode2 = new DefaultMutableTreeNode(fcv3.getName());
                    defaultMutableTreeNode.add(defaultMutableTreeNode2);
                } else {
                    defaultMutableTreeNode2 = new DefaultMutableTreeNode(fcv3.getName());
                    defaultMutableTreeNode.add(defaultMutableTreeNode2);
                    this.a(defaultMutableTreeNode2, dux2, fcv3, n2);
                }
            }
            fcv3 = dux2.e(fcv3);
        }
        this.dHY = new JTree(defaultMutableTreeNode);
        this.dHY.getSelectionModel().setSelectionMode(1);
    }

    private void a(DefaultMutableTreeNode defaultMutableTreeNode, fcv fcv2, dux dux2) {
        fcv fcv3 = dux2.d(fcv2);
        while (fcv3 != null) {
            DefaultMutableTreeNode defaultMutableTreeNode2;
            if (dux2.d(fcv3) == null) {
                defaultMutableTreeNode2 = new DefaultMutableTreeNode(fcv3.getName());
                defaultMutableTreeNode.add(defaultMutableTreeNode2);
            } else {
                defaultMutableTreeNode2 = new DefaultMutableTreeNode(fcv3.getName());
                defaultMutableTreeNode.add(defaultMutableTreeNode2);
                this.a(defaultMutableTreeNode2, fcv3, dux2);
            }
            fcv3 = dux2.e(fcv3);
        }
        this.dHY = new JTree(defaultMutableTreeNode);
        this.dHY.getSelectionModel().setSelectionMode(1);
    }

    static /* synthetic */ JTaskPaneGroup a(gdq gdq2) {
        return gdq2.hfR;
    }

    static /* synthetic */ JMenuItem b(gdq gdq2) {
        return gdq2.hfZ;
    }

    static /* synthetic */ SFVendorTrainerDialog$ServiceTypes c(gdq gdq2) {
        return gdq2.hfU;
    }

    static /* synthetic */ JPanel d(gdq gdq2) {
        return gdq2.hfO;
    }

    static /* synthetic */ String a(gdq gdq2, String string) {
        gdq2.dHV = string;
        return gdq2.dHV;
    }

    static /* synthetic */ void a(gdq gdq2, jtz jtz2) {
        gdq2.W(jtz2);
    }

    static /* synthetic */ void a(gdq gdq2, SFVendorTrainerDialog$ServiceTypes sFVendorTrainerDialog$ServiceTypes) {
        gdq2.e(sFVendorTrainerDialog$ServiceTypes);
    }

    static /* synthetic */ void e(gdq gdq2) {
        gdq2.afT();
    }

    static /* synthetic */ void f(gdq gdq2) {
        gdq2.bcg();
    }

    static /* synthetic */ JTree g(gdq gdq2) {
        return gdq2.dHY;
    }

    static /* synthetic */ void b(gdq gdq2, String string) {
        gdq2.kk(string);
    }
}

