// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.bigpicturegames.loader.NativeClassLoader;
import com.l2fprod.common.swing.JTaskPane;
import com.l2fprod.common.swing.JTaskPaneGroup;
import com.thoughtworks.xstream.XStream;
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
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorServiceSkillItem;
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorTrainerDialog$ServiceTypes;

public class pix
extends nzd {
    private nvt bwdk = null;
    protected static final String caha = SFDarkfallConfig.bprh + "/xml-files/server/vendor/";
    JPanel bwhb = new JPanel(new BorderLayout());
    private JPanel cahb = new JPanel(new GridLayout());
    private JScrollPane cahc = new JScrollPane();
    private JTaskPane cahd = new JTaskPane();
    JTaskPaneGroup cahe = new JTaskPaneGroup();
    private JPanel cahf = new JPanel(new FlowLayout());
    private JButton cahg = new JButton("Save Template");
    private JButton bzvc = new JButton("Add Resource");
    private JButton bojf = new JButton("Cancel");
    private JScrollPane cahh = new JScrollPane();
    JTree cahi;
    private DefaultTreeModel cahj;
    private DefaultMutableTreeNode bzfp;
    private SFListItemTree kps = SFGamelogicInfo.sbz();
    private ngx bods = this.kps.sgl();
    SFVendorTrainerDialog$ServiceTypes cahk;
    private String cahl = "";
    List abzz = ner.rzj();
    pjv cahm = new pjv();
    pju cahn = new pju();
    private JMenuBar caho = new JMenuBar();
    private JMenu cahp = new JMenu("SFFile");
    JMenuItem cahq = new JMenuItem("Load Template");
    private ActionListener cahr;
    String cahs = "";

    public pix(String string, SFVendorTrainerDialog$ServiceTypes serviceTypes) {
        super(false);
        this.setClosable(true);
        this.setMaximizable(false);
        this.setResizable(false);
        this.setTitle(string);
        this.setSize(500, 300);
        this.setVisible(true);
        this.cahl = string;
        this.cahk = serviceTypes;
        this.alq();
        this.tge();
    }

    public pix(String string, SFVendorTrainerDialog$ServiceTypes serviceTypes, lqo lqo2) {
        super(false);
        this.setClosable(true);
        this.setMaximizable(false);
        this.setResizable(false);
        this.setTitle(string);
        this.setSize(500, 300);
        this.setVisible(true);
        this.cahl = string;
        this.cahk = serviceTypes;
        this.alq();
        this.tge();
        this.abt(lqo2);
        this.cahs = lqo2.getName();
    }

    private void alq() {
        this.cahe.setTitle("Template Details");
        this.cahc.getViewport().add((Component)this.cahd);
        this.cahd.add(this.cahe);
    }

    void bxb(String string) {
        if (!this.bxc(string)) {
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
            jTextField2.addKeyListener(new piy(this, jTextField2));
            JCheckBox jCheckBox = new JCheckBox();
            jCheckBox.setOpaque(false);
            jCheckBox.addChangeListener(new pjc(this, jCheckBox, jTextField2));
            jPanel6.add((Component)jLabel3, "West");
            jPanel6.add((Component)jTextField2, "Center");
            jPanel6.add((Component)jCheckBox, "East");
            JButton jButton = new JButton("Remove");
            jButton.addActionListener(new pjd(this, jTextField, jPanel));
            jPanel3.add(jPanel5);
            jPanel3.add(jPanel6);
            jPanel4.add((Component)jPanel3, "Center");
            jPanel4.add((Component)jButton, "East");
            jPanel.add((Component)jPanel2, "Center");
            jPanel.add((Component)jPanel4, "East");
            this.cahe.add((Component)jPanel);
            this.cahe.revalidate();
            plo plo2 = new plo();
            plo2.caog = jTextField;
            plo2.caoh = jComboBox;
            plo2.caoi = jTextField2;
            this.abzz.add(plo2);
        }
    }

    void aaa(String string, JTextField jTextField) {
        block2: {
            try {
                int n = Integer.parseInt(string);
            }
            catch (NumberFormatException numberFormatException) {
                if (string.length() <= 0) break block2;
                string = string.substring(0, string.length() - 1);
                jTextField.setText(string);
                this.aaa(string, jTextField);
            }
        }
    }

    private boolean bxc(String string) {
        for (int i = 0; i < this.abzz.size(); ++i) {
            plo plo2 = (plo)this.abzz.get(i);
            if (!plo2.caog.getText().equals(string)) continue;
            return true;
        }
        return false;
    }

    private void tza() {
        this.cahp.add(this.cahq);
        this.cahq.addActionListener(new pjk(this));
        this.caho.add(this.cahp);
    }

    void abt(lqo lqo2) {
        this.cahe.removeAll();
        this.abzz.clear();
        List list = ner.rzj();
        list = this.cahn.abu(lqo2);
        for (int i = 0; i < list.size(); ++i) {
            String string = "";
            List list2 = (List)list.get(i);
            String string2 = list2.get(0).toString();
            String string3 = list2.get(1).toString();
            if (list2.size() > 2) {
                string = list2.get(2).toString();
            }
            this.aag(string2, string3, string);
        }
    }

    private void aag(String string, String string2, String string3) {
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
        jTextField2.addKeyListener(new pje(this, jTextField2));
        JCheckBox jCheckBox = new JCheckBox();
        jCheckBox.setOpaque(false);
        jCheckBox.addChangeListener(new pjf(this, jCheckBox, jTextField2));
        jPanel6.add((Component)jLabel3, "West");
        jPanel6.add((Component)jTextField2, "Center");
        jPanel6.add((Component)jCheckBox, "East");
        JButton jButton = new JButton("Remove");
        jButton.addActionListener(new pjg(this, jTextField, jPanel));
        jPanel3.add(jPanel5);
        jPanel3.add(jPanel6);
        jPanel4.add((Component)jPanel3, "Center");
        jPanel4.add((Component)jButton, "East");
        jPanel.add((Component)jPanel2, "Center");
        jPanel.add((Component)jPanel4, "East");
        this.cahe.add((Component)jPanel);
        this.cahe.revalidate();
        plo plo2 = new plo();
        plo2.caog = jTextField;
        plo2.caoh = jComboBox;
        plo2.caoi = jTextField2;
        this.abzz.add(plo2);
    }

    private void tge() {
        this.tza();
        this.setJMenuBar(this.caho);
        this.bwhb.add((Component)this.cahb, "Center");
        this.bwhb.add((Component)this.cahf, "South");
        this.cahb.add(this.cahc);
        this.cahf.add(this.cahg);
        this.cahg.addActionListener(new pjh(this));
        this.cahf.add(this.bzvc);
        this.bzvc.addActionListener(new pji(this));
        this.cahf.add(this.bojf);
        this.bojf.addActionListener(new pjj(this));
        this.bwhv.add(this.bwhb);
    }

    void tgm() {
        this.dispose();
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    void aaa(SFVendorTrainerDialog$ServiceTypes sFVendorTrainerDialog$ServiceTypes) {
        String string = JOptionPane.showInputDialog(this, "Template Name", this.cahs);
        if (string != null && !string.equals("")) {
            Object object;
            Object object22;
            XStream xStream = new XStream(new DomDriver());
            xStream.setClassLoader(NativeClassLoader.Instance);
            xStream.allowTypes(new Class[]{SFVendorServiceSkillItem.class});
            xStream.processAnnotations(SFVendorServiceSkillItem.class);
            SFVendorServiceSkillItem[] sFVendorServiceSkillItemArray = new SFVendorServiceSkillItem[this.abzz.size()];
            int n = 0;
            for (Object object22 : this.abzz) {
                object = new SFVendorServiceSkillItem();
                ((SFVendorServiceSkillItem)object).SkillName = ((plo)object22).caog.getText();
                sFVendorServiceSkillItemArray[n] = object;
                ++n;
            }
            String string2 = SFDarkfallConfig.bprh + "/xml-files/server/vendor/";
            object22 = xStream.toXML(sFVendorServiceSkillItemArray);
            object = lrq.bfy((String)object22);
            switch (sFVendorTrainerDialog$ServiceTypes) {
                case TRAINING: {
                    lrr.aaa((Document)object, new lqo((String)string2 + "trainingtemplates/" + string));
                }
            }
        }
    }

    void tzb() {
        JDialog jDialog = new JDialog();
        jDialog.setTitle(this.title);
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout());
        JButton jButton = new JButton("Add Resource");
        JButton jButton2 = new JButton("Close");
        jButton2.addActionListener(new piz(this, jDialog));
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        JScrollPane jScrollPane = new JScrollPane();
        this.tzc();
        jScrollPane.getViewport().add(this.cahi);
        jButton.addActionListener(new pja(this));
        jPanel.add((Component)jScrollPane, "Center");
        jPanel.add((Component)jPanel2, "South");
        jDialog.add(jPanel);
        jDialog.setModal(true);
        jDialog.setSize(250, 500);
        jDialog.setLocation(this.bwdk.tdt().getWidth() / 2 - jDialog.getWidth() / 2, this.bwdk.tdt().getHeight() / 2 - jDialog.getHeight() / 2);
        jDialog.setVisible(true);
        this.cahi.revalidate();
    }

    private void tzc() {
        this.bzfp = new DefaultMutableTreeNode(this.cahl);
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        ngx ngx2 = sFListItemTree.sgl();
        switch (this.cahk) {
            case TRAINING: {
                this.aaa(this.bzfp, this.bods, this.kps);
            }
        }
    }

    private void aaa(DefaultMutableTreeNode defaultMutableTreeNode, SFListItemTree sFListItemTree, ngx ngx2, int n) {
        ngx ngx3 = sFListItemTree.aag(ngx2);
        while (ngx3 != null) {
            boolean bl = sFListItemTree.adz(ngx3.getType(), n);
            if (bl) {
                if (sFListItemTree.aag(ngx3) == null) {
                    var5_6 = new DefaultMutableTreeNode(ngx3.getName());
                    defaultMutableTreeNode.add(var5_6);
                } else {
                    var5_6 = new DefaultMutableTreeNode(ngx3.getName());
                    defaultMutableTreeNode.add(var5_6);
                    this.aaa(var5_6, sFListItemTree, ngx3, n);
                }
            }
            ngx3 = sFListItemTree.aah(ngx3);
        }
        this.cahi = new JTree(defaultMutableTreeNode);
        this.cahi.getSelectionModel().setSelectionMode(1);
    }

    private void aaa(DefaultMutableTreeNode defaultMutableTreeNode, ngx ngx2, SFListItemTree sFListItemTree) {
        ngx ngx3 = sFListItemTree.aag(ngx2);
        while (ngx3 != null) {
            if (sFListItemTree.aag(ngx3) == null) {
                var4_5 = new DefaultMutableTreeNode(ngx3.getName());
                defaultMutableTreeNode.add(var4_5);
            } else {
                var4_5 = new DefaultMutableTreeNode(ngx3.getName());
                defaultMutableTreeNode.add(var4_5);
                this.aaa(var4_5, ngx3, sFListItemTree);
            }
            ngx3 = sFListItemTree.aah(ngx3);
        }
        this.cahi = new JTree(defaultMutableTreeNode);
        this.cahi.getSelectionModel().setSelectionMode(1);
    }
}

