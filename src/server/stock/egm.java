// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.l2fprod.common.swing.JTaskPane;
import com.l2fprod.common.swing.JTaskPaneGroup;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.LayoutManager;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class egm
extends kxu {
    private final Dimension aks = new Dimension(700, 500);
    private frh fx = null;
    private Document pf;
    protected static final String azz = hip.igT + "/" + "xml-files/server/vendor/";
    protected static final String fkg = hip.igT + "/" + "xml-files/server/resourcecontainers/shop inventory/";
    private static final String fkh = hip.igT + "/" + "xml-files/server/quests/complex/";
    protected static final String fki = hip.igT + "/" + "xml-files/server/vendor/" + "vendors/";
    protected static final String fkj = hip.igT + "/" + "xml-files/server/resource/";
    protected static final String fkk = hip.igT + "/" + "xml-files/server/vendor/vendorbehaviortemplates/";
    private JMenuBar fkl = new JMenuBar();
    private JMenu fkm = new JMenu("Vendor");
    private JMenuItem fkn = new JMenuItem("Load Vendor File");
    private JMenuItem fko = new JMenuItem("Save Vendor File");
    private JPanel cHz = new JPanel(new FlowLayout());
    private JButton alM = new JButton("Save");
    private JButton avr = new JButton("Load");
    private JPanel fkp = new JPanel(new GridLayout());
    private JPanel fkq = new JPanel(new GridLayout(0, 1));
    private JScrollPane fkr = new JScrollPane();
    private JTaskPane fks = new JTaskPane();
    private JTaskPaneGroup fkt = new JTaskPaneGroup();
    private JPanel fku = new JPanel(new GridLayout());
    private JPanel fkv = new JPanel(new BorderLayout());
    private JLabel fkw = new JLabel("Vendor Name ");
    private JTextField eCK = new JTextField("");
    private JComboBox fkx = null;
    private JPanel fky = new JPanel(new BorderLayout());
    private JLabel fkz = new JLabel("Type ");
    private JTextField fkA = new JTextField();
    private JButton fkB = new JButton("Select");
    private JPanel fkC = new JPanel(new BorderLayout());
    private JScrollPane fkD = new JScrollPane();
    private JList fkE = new JList();
    private JPanel fkF = new JPanel(new FlowLayout());
    private JButton fkG = new JButton("Select");
    private JButton fkH = new JButton("Remove");
    private Vector fkI = new Vector();
    private JPanel fkJ = new JPanel(new BorderLayout());
    private JLabel fkK = new JLabel("Buy at (%) ");
    private JTextField fkL = new JTextField("100");
    private JPanel fkM = new JPanel(new BorderLayout());
    private JLabel fkN = new JLabel("Sell at (%) ");
    private JTextField fkO = new JTextField("100");
    private erv fkP = null;
    private JPanel fkQ = new JPanel(new BorderLayout());
    private JPanel fkR = new JPanel(new GridLayout(2, 2));
    private List pm = kvs.cgy();
    private JPanel fkS = new JPanel(new FlowLayout());
    private Vector fkT = new Vector();
    private JComboBox fkU = null;
    private JButton fkV = new JButton("Add Template");
    private JButton fkW = new JButton("Create Template");
    private JPanel fkX = null;
    private JScrollPane fkY = new JScrollPane();
    private JTaskPane fkZ = new JTaskPane();
    private JTaskPaneGroup fla = new JTaskPaneGroup();
    private List pl = kvs.cgy();
    private JPanel flb = new JPanel(new FlowLayout());
    private JButton flc = new JButton("Add Inventory");
    private JButton fld = new JButton("Create Inventory");
    private dee fle;
    private JScrollPane flf = new JScrollPane();
    private JTaskPane flg = new JTaskPane();
    private JTaskPaneGroup flh = new JTaskPaneGroup();
    private JList fli = new JList();
    private List flj = kvs.cgy();
    dgd flk = new dgd();
    private JPanel fll = new JPanel(new BorderLayout());
    private JPanel aky = new JPanel(new FlowLayout());
    private JButton flm = new JButton("Add Quest");
    private JScrollPane fln = new JScrollPane();
    private JTaskPane flo = new JTaskPane();
    private JTaskPaneGroup flp = new JTaskPaneGroup();
    private List pn = kvs.cgy();
    private String Title = "Vendor/Trainer Dialog ";
    beh flq = new beh();
    jq tz = new jq();
    private Map flr = kvs.cgz();
    private JTree alN;
    private DefaultMutableTreeNode alO;
    private jtz fls = null;
    private JCheckBox flt;

    public egm(frh frh2) {
        super(false);
        this.fx = frh2;
        this.it();
    }

    public egm(String string) {
        super(false);
        this.it();
        string = string.toLowerCase();
        if (!string.endsWith(".xml")) {
            string = string + ".xml";
        }
        this.R(new jtz(fki + string));
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    private void it() {
        this.aCw();
        this.setJMenuBar(this.fkl);
        this.setTitle(this.Title);
        this.setSize(this.aks);
        this.setClosable(true);
        this.aCp();
        this.aCt();
        this.aCs();
        this.aCr();
        this.cHz.add(this.alM);
        this.alM.addActionListener(new dtp(this));
        this.cHz.add(this.avr);
        this.avr.addActionListener(new dtq(this));
        this.ezQ.add((Component)this.cHz, "South");
    }

    private void aCp() {
        this.fkt.setTitle("General Vendor Informations");
        this.fks.add(this.fkt);
        this.fkr.getViewport().add((Component)this.fks);
        this.fkq.setOpaque(false);
        this.fkp.setOpaque(false);
        this.fkv.setBorder(BorderFactory.createTitledBorder("Name"));
        this.fkv.setOpaque(false);
        this.fkw.setOpaque(false);
        this.fkv.add((Component)this.fkw, "West");
        this.fkv.add((Component)this.eCK, "Center");
        this.fku.setBorder(BorderFactory.createTitledBorder("NPC Type"));
        this.fku.setOpaque(false);
        this.fkx = new JComboBox();
        this.fku.add(this.fkx);
        this.fky.setOpaque(false);
        this.fky.setBorder(BorderFactory.createTitledBorder("Vendor Resource"));
        this.fky.add((Component)this.fkz, "West");
        this.fky.add((Component)this.fkA, "Center");
        this.fkA.setEditable(false);
        this.fky.add((Component)this.fkB, "East");
        this.fkB.addActionListener(new dte(this));
        this.fkC.setOpaque(false);
        this.fkC.setBorder(BorderFactory.createTitledBorder("Vendor Behavior Templates"));
        this.fkD.getViewport().add(this.fkE);
        this.fkC.add((Component)this.fkD, "Center");
        this.fkC.add((Component)this.fkF, "South");
        this.fkF.add(this.fkG);
        this.fkF.setOpaque(false);
        this.fkF.add(this.fkH);
        this.fkG.addActionListener(new dtf(this));
        this.fkH.addActionListener(new dtb(this));
        this.fkJ.setOpaque(false);
        this.fkJ.setBorder(BorderFactory.createTitledBorder("Buy Adjustment"));
        this.fkJ.add((Component)this.fkK, "West");
        this.fkK.setOpaque(false);
        this.fkJ.add((Component)this.fkL, "Center");
        this.fkL.addKeyListener(new dda(this, this.fkL));
        this.fkL.setEditable(false);
        JPanel jPanel = new JPanel(new BorderLayout());
        jPanel.setOpaque(false);
        jPanel.setBorder(BorderFactory.createTitledBorder("Buy from Player"));
        this.flt = new JCheckBox("Buy From Player");
        jPanel.add((Component)this.flt, "Center");
        this.fkM.setOpaque(false);
        this.fkM.setBorder(BorderFactory.createTitledBorder("Sell Adjustment"));
        this.fkM.add((Component)this.fkN, "West");
        this.fkN.setOpaque(false);
        this.fkM.add((Component)this.fkO, "Center");
        this.fkO.addKeyListener(new dda(this, this.fkO));
        this.fkO.setEditable(false);
        this.fkq.add(this.fkv);
        this.fkq.add(this.fku);
        this.fkq.add(this.fkJ);
        this.fkq.add(jPanel);
        this.fkq.add(this.fkM);
        this.fkq.add(this.fky);
        this.fkt.setLayout((LayoutManager)new BorderLayout());
        this.fkq.setPreferredSize(new Dimension(220, 300));
        this.fkt.add((Component)this.fkq, (Object)"West");
        this.fkt.add((Component)this.fkC, (Object)"Center");
        this.fkp.add((Component)this.fkr, "Center");
        this.addTab("General", this.fkp);
        this.fkq.validate();
        this.fkq.doLayout();
    }

    private void ud() {
        JDialog jDialog = new JDialog();
        jDialog.setTitle("Vendor Type");
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout());
        JButton jButton = new JButton("Select Resource");
        JButton jButton2 = new JButton("Close");
        jButton2.addActionListener(new dtc(this, jDialog));
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        JScrollPane jScrollPane = new JScrollPane();
        this.ue();
        jScrollPane.getViewport().add(this.alN);
        jButton.addActionListener(new dti(this));
        jPanel.add((Component)jScrollPane, "Center");
        jPanel.add((Component)jPanel2, "South");
        jDialog.add(jPanel);
        jDialog.setModal(true);
        jDialog.setSize(250, 500);
        jDialog.setLocation((int)this.aks.getWidth() / 2, (int)this.aks.getHeight() / 2);
        jDialog.setVisible(true);
    }

    private void ue() {
        this.alO = new DefaultMutableTreeNode("Vendor Type");
        dux dux2 = hsj.bvJ();
        fcv fcv2 = dux2.awh();
        fcv fcv3 = dux2.d(fcv2);
        while (fcv3 != null) {
            this.b(this.alO, dux2, fcv3);
            fcv3 = dux2.e(fcv3);
        }
    }

    private void b(DefaultMutableTreeNode defaultMutableTreeNode, dux dux2, fcv fcv2) {
        int n2 = lft.kYX;
        fcv fcv3 = dux2.d(fcv2);
        while (fcv3 != null) {
            boolean bl2 = dux2.isDescendant(fcv3.getType(), n2);
            if (bl2) {
                DefaultMutableTreeNode defaultMutableTreeNode2;
                dkh.c(2, "SFVendorTrainerDialog", "parseItemsTree() Type :" + fcv3.getType());
                if (dux2.d(fcv3) == null) {
                    defaultMutableTreeNode2 = new DefaultMutableTreeNode(fcv3.getName());
                    defaultMutableTreeNode.add(defaultMutableTreeNode2);
                } else {
                    defaultMutableTreeNode2 = new DefaultMutableTreeNode(fcv3.getName());
                    defaultMutableTreeNode.add(defaultMutableTreeNode2);
                    this.b(defaultMutableTreeNode2, dux2, fcv3);
                }
            }
            fcv3 = dux2.e(fcv3);
        }
        this.alN = new JTree(defaultMutableTreeNode);
        this.alN.getSelectionModel().setSelectionMode(1);
    }

    private void M(jtz jtz2) {
        try {
            this.pf = jqv.al(jtz2);
            Node node = jqv.f("VendorBehaviorFile", this.pf);
            if (node != null) {
                String string = jtz2.getName();
                if (!this.fkI.contains(string = string.replaceAll(".xml", ""))) {
                    this.fkI.add(string);
                    this.fkE.setListData(this.fkI);
                    this.fkE.revalidate();
                }
            }
        }
        catch (Exception exception) {
            dkh.print(exception.getMessage());
        }
    }

    private void aCq() {
        if (this.fkE.getSelectedIndex() != -1) {
            Object[] objectArray = this.fkE.getSelectedValues();
            for (int i2 = 0; i2 < objectArray.length; ++i2) {
                String string = (String)objectArray[i2];
                this.fkI.remove(string);
            }
            this.fkE.setListData(this.fkI);
            this.fkE.revalidate();
        }
    }

    private void aCr() {
        this.flp.setTitle("Available Quests");
        this.flo.add(this.flp);
        this.fln.getViewport().add((Component)this.flo);
        this.fll.add((Component)this.fln, "Center");
        this.addTab("Quest Options", this.fll);
        this.aky = new JPanel(new FlowLayout());
        JButton jButton = new JButton("Clear All");
        jButton.addActionListener(new dtl(this));
        this.flm = new JButton("Add Quest");
        this.flm.addActionListener(new dth(this));
        this.aky.add(this.flm);
        this.aky.add(jButton);
        this.fll.setEnabled(false);
        this.fll.add((Component)this.aky, "South");
    }

    private void N(jtz jtz2) {
        String string = jtz2.getName();
        String string2 = jtz2.getAbsolutePath();
        if (string != null && this.O(jtz2) && !this.pn.contains(string)) {
            JPanel jPanel = new JPanel(new BorderLayout());
            jPanel.setOpaque(false);
            JPanel jPanel2 = new JPanel(new BorderLayout());
            jPanel2.setOpaque(false);
            JPanel jPanel3 = new JPanel(new BorderLayout());
            jPanel3.setOpaque(false);
            JLabel jLabel = new JLabel("Resource ");
            jLabel.setOpaque(false);
            JTextField jTextField = new JTextField(string);
            jTextField.setEditable(false);
            jTextField.setPreferredSize(new Dimension(200, 30));
            jPanel3.add((Component)jLabel, "West");
            jPanel3.add((Component)jTextField, "Center");
            JPanel jPanel4 = new JPanel(new BorderLayout());
            jPanel4.setOpaque(false);
            JLabel jLabel2 = new JLabel(" Path ");
            jLabel2.setOpaque(false);
            JTextField jTextField2 = new JTextField(string2);
            jTextField2.setEditable(false);
            jPanel4.add((Component)jLabel2, "West");
            jPanel4.add((Component)jTextField2, "Center");
            jPanel2.add((Component)jPanel3, "West");
            jPanel2.add((Component)jPanel4, "Center");
            JPanel jPanel5 = new JPanel(new GridLayout());
            jPanel5.setOpaque(false);
            JButton jButton = new JButton("Remove");
            this.flr.put(jButton, jPanel);
            jButton.setName(string);
            jButton.addActionListener(new dgw(this));
            jPanel5.add(jButton);
            jPanel.add((Component)jPanel2, "Center");
            jPanel.add((Component)jPanel5, "East");
            this.flp.add((Component)jPanel);
            this.flp.revalidate();
            this.pn.add(string);
        }
    }

    private boolean O(jtz jtz2) {
        try {
            this.pf = jqv.al(jtz2);
            Node node = jqv.f("SFComplexQuest", this.pf);
            if (node != null) {
                return true;
            }
        }
        catch (Exception exception) {
            dkh.c(5, "SFVendorTrainerDialog", "checkQuestFile() *** Parsing [" + jtz2.getAbsolutePath() + "] Failed");
        }
        JOptionPane.showMessageDialog(this, "File [" + jtz2.getName() + "] is not a ComplexQuest!", "Quest Add Error", 0);
        return false;
    }

    private void aCs() {
        this.fkP = new erv();
        this.fkP.ag(this.pm);
        this.fkP.a(this.fx);
        this.addTab("Service Options", this.fkP);
    }

    private void aCt() {
        this.fla.setTitle("Shop Inventories");
        this.fkZ.add(this.fla);
        this.fkY.getViewport().add((Component)this.fkZ);
        this.flh.setTitle("Selling Items");
        this.flg.add(this.flh);
        this.flf.getViewport().add((Component)this.flg);
        this.flh.add((Component)this.fli);
        this.flb.add(this.flc);
        this.flc.addActionListener(new jzw(this));
        this.flb.add(this.fld);
        this.fld.addActionListener(new jzv(this));
        JPanel jPanel = new JPanel(new BorderLayout());
        this.fkX = new JPanel(new GridLayout(2, 1));
        this.addTab("Sell Options", jPanel);
        this.fkX.add(this.fkY);
        this.fkX.add(this.flf);
        jPanel.add((Component)this.fkX, "Center");
        jPanel.add((Component)this.flb, "South");
    }

    private void P(jtz jtz2) {
        String string = jtz2.getName();
        if (this.Q(jtz2) && !this.pl.contains(string)) {
            JPanel jPanel = new JPanel(new BorderLayout());
            jPanel.setOpaque(false);
            JTextField jTextField = new JTextField();
            jTextField.setEditable(false);
            jTextField.setText(string);
            JPanel jPanel2 = new JPanel(new GridLayout());
            JButton jButton = new JButton("Remove");
            jButton.addActionListener(new jzo(this, jPanel, string));
            JButton jButton2 = new JButton("Edit");
            jButton2.addActionListener(new jzn(this, string));
            JButton jButton3 = new JButton("Show Items");
            jButton3.addActionListener(new jzs(this, string));
            JButton jButton4 = new JButton("Refresh List");
            jButton4.addActionListener(new jzq(this));
            jPanel2.add(jButton2);
            jPanel2.add(jButton);
            jPanel2.add(jButton3);
            jPanel2.add(jButton4);
            jPanel.add((Component)jTextField, "Center");
            jPanel.add((Component)jPanel2, "East");
            jPanel.setPreferredSize(new Dimension(300, 30));
            this.fla.add((Component)jPanel);
            this.fla.revalidate();
            this.pl.add(string);
            this.aCu();
        }
    }

    private boolean Q(jtz jtz2) {
        try {
            this.pf = jqv.al(jtz2);
            Node node = jqv.f("SFInteractionInventory", this.pf);
            if (node != null) {
                return true;
            }
        }
        catch (Exception exception) {
            dkh.print(exception.getMessage());
        }
        return false;
    }

    private void aCu() {
        this.flj.clear();
        this.fli.setListData(this.flj.toArray());
        for (int i2 = 0; i2 < this.pl.size(); ++i2) {
            String string = this.pl.get(i2).toString();
            string = fkg + string;
            this.flj.addAll(this.flk.gx(string));
        }
        Collections.sort(this.flj);
        this.fli.setListData(this.flj.toArray());
        this.fli.revalidate();
    }

    private void hV(String string) {
        int n2 = this.pl.indexOf(string);
        String string2 = this.pl.get(n2).toString();
        string2 = fkg + string2;
        List list = this.flk.gx(string2);
        int n3 = 0;
        int[] nArray = new int[list.size()];
        block0: for (int i2 = 0; i2 < list.size(); ++i2) {
            String string3 = (String)list.get(i2);
            System.out.println("*** item InInventory List:" + string3);
            for (int i3 = 0; i3 < this.fli.getModel().getSize(); ++i3) {
                String string4 = this.fli.getModel().getElementAt(i3).toString();
                System.out.println("*** item In JList:" + string4);
                if (!string4.equals(string3)) continue;
                System.out.println(string4 + " equals " + string3);
                nArray[n3] = i3;
                ++n3;
                continue block0;
            }
        }
        this.fli.setSelectedIndices(nArray);
    }

    private void aCv() {
        JInternalFrame[] jInternalFrameArray = this.fx.aVC().getAllFrames();
        for (int i2 = 0; i2 < jInternalFrameArray.length; ++i2) {
            if (!(jInternalFrameArray[i2] instanceof dee) || !act.agJ) continue;
            jInternalFrameArray[i2].moveToFront();
            dkh.c(5, "SFVendorTrainerDialog", "createShopInventoryDialog() Only one instance of SFShopInventory allowed");
            return;
        }
        this.fle = new dee();
        this.fle.a(this.fx);
        this.fx.aVC().add(this.fle);
        this.fle.setVisible(true);
    }

    private void aCw() {
        this.fkl.add(this.fkm);
        this.fkm.add(this.fkn);
        this.fkn.addActionListener(new kaf(this));
        this.fkm.add(this.fko);
        this.fko.addActionListener(new kag(this));
    }

    private void aCx() {
        krn krn2 = new krn();
        krn2.setCurrentDirectory(new jtz(fki));
        int n2 = krn2.showOpenDialog(this.fx);
        if (n2 == 0 && krn2.lR() != null) {
            this.aCy();
            this.R(krn2.lR());
        }
    }

    private void aCy() {
        this.eCK.setText("");
        this.fkL.setText("100");
        this.fkO.setText("100");
        this.fkE.removeAll();
        this.fkE.revalidate();
        this.flh.removeAll();
        this.flh.revalidate();
        this.flj.clear();
        this.fla.removeAll();
        this.fla.revalidate();
        this.pl.clear();
        this.flp.removeAll();
        this.flp.revalidate();
        this.pn.clear();
        this.pm.clear();
    }

    private void R(jtz jtz2) {
        jtz jtz3;
        int n2;
        this.tz.j(jtz2);
        this.eCK.setText(this.tz.getVendorName());
        this.fkA.setText(this.tz.gy());
        String string = this.tz.gG();
        int n3 = gsr.kN(string);
        if (n3 == -1) {
            dkh.c(5, this.getClass().getName(), "loadVendorFile() : Error with NPCType!");
            JOptionPane.showInternalMessageDialog(this.ezQ, "NPC Type [" + string + "] is invalid. Set new type!");
            n3 = 0;
        }
        this.hW(this.fkA.getText());
        this.fkx.setSelectedItem(string);
        float f2 = Float.parseFloat(this.tz.gA()) * 100.0f;
        float f3 = Float.parseFloat(this.tz.gB()) * 100.0f;
        this.fkO.setText(Float.toString(f2));
        this.fkL.setText(Float.toString(f3));
        this.fkI.addAll(this.tz.gD());
        this.fkE.setListData(this.fkI);
        this.fkE.revalidate();
        List list = this.tz.gC();
        if (list != null) {
            for (n2 = 0; n2 < list.size(); ++n2) {
                jtz3 = new jtz(hip.igT + "xml-files/server/resourcecontainers/shop inventory/" + list.get(n2).toString());
                this.P(jtz3);
            }
        } else {
            dkh.c(5, "SFVendorTrainerDialog", "loadVendorAttributes() Vendor's Sell List Doesn't Exist");
        }
        list = this.tz.gE();
        if (list != null) {
            for (n2 = 0; n2 < list.size(); ++n2) {
                jtz3 = new jtz(hip.igT + "xml-files/server/resourcecontainers/shop inventory/" + list.get(n2).toString());
                this.pm.add(jtz3.getName());
            }
        } else {
            dkh.c(5, "SFVendorTrainerDialog", "loadVendorAttributes() Vendor's Training List Doesn't Exist");
        }
        list = this.tz.gF();
        if (list != null) {
            for (n2 = 0; n2 < list.size(); ++n2) {
                jtz3 = new jtz(hip.igT + "xml-files/server/quests/complex/" + list.get(n2).toString());
                this.N(jtz3);
            }
        } else {
            dkh.c(5, "SFVendorTrainerDialog", "loadVendorAttributes() Vendor's Quest List Doesn't Exist");
        }
        if ((this.tz.gH() & 1) != 0) {
            this.flt.setSelected(true);
        } else {
            this.flt.setSelected(false);
        }
        this.setTitle(this.Title + "[" + jtz2.getName() + "]");
        this.fls = jtz2;
        this.fkP.ag(this.pm);
    }

    private void aCz() {
        String string;
        int n2 = this.fkx.getSelectedIndex();
        if (n2 == -1) {
            JOptionPane.showInternalMessageDialog(this, "You need to select and NPCType!");
            return;
        }
        String string2 = (String)this.fkx.getSelectedItem();
        krn krn2 = new krn();
        krn2.setCurrentDirectory(new jtz(fki));
        krn2.setSelectedFile(this.fls);
        int n3 = krn2.showSaveDialog(this.fx);
        if (n3 == 0 && (string = krn2.lR().getName().toLowerCase()) != null && !string.equals("")) {
            String string3 = this.fkA.getText();
            String string4 = this.eCK.getText();
            if (!string4.equals("") && !string3.equals("")) {
                if (!this.r(string4, string)) {
                    return;
                }
                float f2 = Float.parseFloat(this.fkO.getText()) / 100.0f;
                float f3 = Float.parseFloat(this.fkL.getText()) / 100.0f;
                String string5 = Float.toString(f2);
                String string6 = Float.toString(f3);
                boolean bl2 = this.flt.isSelected();
                this.flq.a(string3, string4, string5, string6, this.pl, this.pm, this.pn, this.fkI, string, string2, bl2);
                this.fls = krn2.lR();
            } else {
                JOptionPane.showInternalMessageDialog(this, "You have to specify Vendor's Name and a Resource");
            }
        }
    }

    private boolean r(String string, String string2) {
        File[] fileArray;
        boolean bl2 = true;
        String string3 = hip.igT + "/" + "xml-files/server/vendor/" + "vendors/";
        File file = new File(string3);
        for (File file2 : fileArray = file.listFiles()) {
            if (file2.isFile() && !file2.getName().equals(string2)) {
                dkh.c(0, this.getClass().getSimpleName(), "isNameUnique() : Checking File [" + file2.getName() + "]");
                try {
                    String string4 = kqo.qH(file2.getAbsolutePath());
                    if (string4.contains(string)) {
                        JOptionPane.showInternalMessageDialog(this, "Vendor name [" + string + "] already exists in File [" + file2.getName() + "] !", "Error saving", 0);
                        return false;
                    }
                }
                catch (FileNotFoundException fileNotFoundException) {
                    fileNotFoundException.printStackTrace();
                }
                catch (IOException iOException) {
                    iOException.printStackTrace();
                }
                continue;
            }
            dkh.c(0, this.getClass().getSimpleName(), "isNameUnique() : Skipping -> " + file2);
        }
        return bl2;
    }

    private void hW(String string) {
        this.fkx.removeAllItems();
        String[] stringArray = ctf.fI(string);
        if (stringArray != null) {
            for (int i2 = 0; i2 < stringArray.length; ++i2) {
                this.fkx.addItem(stringArray[i2]);
            }
        }
    }

    static /* synthetic */ void a(egm egm2) {
        egm2.aCz();
    }

    static /* synthetic */ void b(egm egm2) {
        egm2.aCx();
    }

    static /* synthetic */ void c(egm egm2) {
        egm2.ud();
    }

    static /* synthetic */ frh d(egm egm2) {
        return egm2.fx;
    }

    static /* synthetic */ void a(egm egm2, jtz jtz2) {
        egm2.M(jtz2);
    }

    static /* synthetic */ void e(egm egm2) {
        egm2.aCq();
    }

    static /* synthetic */ JTree f(egm egm2) {
        return egm2.alN;
    }

    static /* synthetic */ JTextField g(egm egm2) {
        return egm2.fkA;
    }

    static /* synthetic */ void a(egm egm2, String string) {
        egm2.hW(string);
    }

    static /* synthetic */ JPanel h(egm egm2) {
        return egm2.fll;
    }

    static /* synthetic */ void i(egm egm2) {
        egm2.aCy();
    }

    static /* synthetic */ String aCA() {
        return fkh;
    }

    static /* synthetic */ void b(egm egm2, jtz jtz2) {
        egm2.N(jtz2);
    }

    static /* synthetic */ Map j(egm egm2) {
        return egm2.flr;
    }

    static /* synthetic */ JTaskPaneGroup k(egm egm2) {
        return egm2.flp;
    }

    static /* synthetic */ List l(egm egm2) {
        return egm2.pn;
    }

    static /* synthetic */ void c(egm egm2, jtz jtz2) {
        egm2.P(jtz2);
    }

    static /* synthetic */ void m(egm egm2) {
        egm2.aCv();
    }

    static /* synthetic */ JTaskPaneGroup n(egm egm2) {
        return egm2.fla;
    }

    static /* synthetic */ List o(egm egm2) {
        return egm2.pl;
    }

    static /* synthetic */ void p(egm egm2) {
        egm2.aCu();
    }

    static /* synthetic */ dee q(egm egm2) {
        return egm2.fle;
    }

    static /* synthetic */ void b(egm egm2, String string) {
        egm2.hV(string);
    }
}

