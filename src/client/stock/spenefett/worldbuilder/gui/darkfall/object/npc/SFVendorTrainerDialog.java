// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.worldbuilder.gui.darkfall.object.npc;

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
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class SFVendorTrainerDialog
extends nzy {
    private final Dimension cakz = new Dimension(700, 500);
    public nvt bwdk = null;
    private Document abh;
    protected static final String cala = SFDarkfallConfig.bprh + "/xml-files/server/vendor/";
    public static final String calb = SFDarkfallConfig.bprh + "/xml-files/server/resourcecontainers/shop inventory/";
    public static final String calc = SFDarkfallConfig.bprh + "/xml-files/server/quests/complex/";
    protected static final String cald = SFDarkfallConfig.bprh + "/xml-files/server/vendor/vendors/";
    protected static final String cale = SFDarkfallConfig.bprh + "/xml-files/server/resource/";
    public static final String calf = SFDarkfallConfig.bprh + "/xml-files/server/vendor/vendorbehaviortemplates/";
    private JMenuBar calg = new JMenuBar();
    private JMenu cahp = new JMenu("Vendor");
    private JMenuItem calh = new JMenuItem("Load Vendor File");
    private JMenuItem cali = new JMenuItem("Save Vendor File");
    private JPanel bwwq = new JPanel(new FlowLayout());
    private JButton bxfs = new JButton("Save");
    private JButton bwcv = new JButton("Load");
    private JPanel calj = new JPanel(new GridLayout());
    private JPanel calk = new JPanel(new GridLayout(0, 1));
    private JScrollPane call = new JScrollPane();
    private JTaskPane calm = new JTaskPane();
    private JTaskPaneGroup caln = new JTaskPaneGroup();
    private JPanel calo = new JPanel(new GridLayout());
    private JPanel bzsp = new JPanel(new BorderLayout());
    private JLabel bzsq = new JLabel("Vendor Name ");
    private JTextField bojd = new JTextField("");
    private JComboBox calp = null;
    private JPanel byon = new JPanel(new BorderLayout());
    private JLabel bzva = new JLabel("Type ");
    public JTextField boig = new JTextField();
    private JButton calq = new JButton("Select");
    private JPanel calr = new JPanel(new BorderLayout());
    private JScrollPane cals = new JScrollPane();
    private JList calt = new JList();
    private JPanel calu = new JPanel(new FlowLayout());
    private JButton calv = new JButton("Select");
    private JButton calw = new JButton("Remove");
    private Vector calx = new Vector();
    private JPanel caly = new JPanel(new BorderLayout());
    private JLabel calz = new JLabel("Buy at (%) ");
    private JTextField cama = new JTextField("100");
    private JPanel camb = new JPanel(new BorderLayout());
    private JLabel camc = new JLabel("Sell at (%) ");
    private JTextField camd = new JTextField("100");
    private pkj came = null;
    private JPanel camf = new JPanel(new BorderLayout());
    private JPanel cahb = new JPanel(new GridLayout(2, 2));
    private List cajz = ner.rzj();
    private JPanel cahf = new JPanel(new FlowLayout());
    private Vector camg = new Vector();
    private JComboBox camh = null;
    private JButton cami = new JButton("Add Template");
    private JButton camj = new JButton("Create Template");
    private JPanel camk = null;
    private JScrollPane caml = new JScrollPane();
    private JTaskPane camm = new JTaskPane();
    public JTaskPaneGroup camn = new JTaskPaneGroup();
    public List cajy = ner.rzj();
    private JPanel camo = new JPanel(new FlowLayout());
    private JButton camp = new JButton("Add Inventory");
    private JButton camq = new JButton("Create Inventory");
    public puw camr;
    private JScrollPane cams = new JScrollPane();
    private JTaskPane camt = new JTaskPane();
    private JTaskPaneGroup camu = new JTaskPaneGroup();
    private JList camv = new JList();
    private List camw = ner.rzj();
    lux camx = new lux();
    public JPanel camy = new JPanel(new BorderLayout());
    private JPanel bzmf = new JPanel(new FlowLayout());
    private JButton camz = new JButton("Add Quest");
    private JScrollPane cana = new JScrollPane();
    private JTaskPane canb = new JTaskPane();
    public JTaskPaneGroup canc = new JTaskPaneGroup();
    public List nwo = ner.rzj();
    private String Title = "Vendor/Trainer Dialog ";
    pln cand = new pln();
    pki bwmi = new pki();
    public Map cane = ner.rzk();
    public JTree bysa;
    private DefaultMutableTreeNode bysg;
    private lqo canf = null;
    private JCheckBox cang;

    public SFVendorTrainerDialog(nvt nvt2) {
        super(false);
        this.bwdk = nvt2;
        this.tes();
    }

    public SFVendorTrainerDialog(String object) {
        super(false);
        this.tes();
        object = ((String)object).toLowerCase();
        if (!((String)object).endsWith(".xml")) {
            object = (String)object + ".xml";
        }
        this.acb(new lqo(cald + (String)object));
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    private void tes() {
        this.tza();
        this.setJMenuBar(this.calg);
        this.setTitle(this.Title);
        this.setSize(this.cakz);
        this.setClosable(true);
        this.tzv();
        this.tzz();
        this.tzy();
        this.tzx();
        this.bwwq.add(this.bxfs);
        this.bxfs.addActionListener(new pku(this));
        this.bwwq.add(this.bwcv);
        this.bwcv.addActionListener(new pld(this));
        this.bwhv.add((Component)this.bwwq, "South");
    }

    private void tzv() {
        this.caln.setTitle("General Vendor Informations");
        this.calm.add(this.caln);
        this.call.getViewport().add((Component)this.calm);
        this.calk.setOpaque(false);
        this.calj.setOpaque(false);
        this.bzsp.setBorder(BorderFactory.createTitledBorder("Name"));
        this.bzsp.setOpaque(false);
        this.bzsq.setOpaque(false);
        this.bzsp.add((Component)this.bzsq, "West");
        this.bzsp.add((Component)this.bojd, "Center");
        this.calo.setBorder(BorderFactory.createTitledBorder("NPC Type"));
        this.calo.setOpaque(false);
        this.calp = new JComboBox();
        this.calo.add(this.calp);
        this.byon.setOpaque(false);
        this.byon.setBorder(BorderFactory.createTitledBorder("Vendor Resource"));
        this.byon.add((Component)this.bzva, "West");
        this.byon.add((Component)this.boig, "Center");
        this.boig.setEditable(false);
        this.byon.add((Component)this.calq, "East");
        this.calq.addActionListener(new ple(this));
        this.calr.setOpaque(false);
        this.calr.setBorder(BorderFactory.createTitledBorder("Vendor Behavior Templates"));
        this.cals.getViewport().add(this.calt);
        this.calr.add((Component)this.cals, "Center");
        this.calr.add((Component)this.calu, "South");
        this.calu.add(this.calv);
        this.calu.setOpaque(false);
        this.calu.add(this.calw);
        this.calv.addActionListener(new plf(this));
        this.calw.addActionListener(new plg(this));
        this.caly.setOpaque(false);
        this.caly.setBorder(BorderFactory.createTitledBorder("Buy Adjustment"));
        this.caly.add((Component)this.calz, "West");
        this.calz.setOpaque(false);
        this.caly.add((Component)this.cama, "Center");
        this.cama.addKeyListener(new plm(this, this.cama));
        this.cama.setEditable(false);
        JPanel jPanel = new JPanel(new BorderLayout());
        jPanel.setOpaque(false);
        jPanel.setBorder(BorderFactory.createTitledBorder("Buy from Player"));
        this.cang = new JCheckBox("Buy From Player");
        jPanel.add((Component)this.cang, "Center");
        this.camb.setOpaque(false);
        this.camb.setBorder(BorderFactory.createTitledBorder("Sell Adjustment"));
        this.camb.add((Component)this.camc, "West");
        this.camc.setOpaque(false);
        this.camb.add((Component)this.camd, "Center");
        this.camd.addKeyListener(new plm(this, this.camd));
        this.camd.setEditable(false);
        this.calk.add(this.bzsp);
        this.calk.add(this.calo);
        this.calk.add(this.caly);
        this.calk.add(jPanel);
        this.calk.add(this.camb);
        this.calk.add(this.byon);
        this.caln.setLayout((LayoutManager)new BorderLayout());
        this.calk.setPreferredSize(new Dimension(220, 300));
        this.caln.add((Component)this.calk, (Object)"West");
        this.caln.add((Component)this.calr, (Object)"Center");
        this.calj.add((Component)this.call, "Center");
        this.aaa("General", this.calj);
        this.calk.validate();
        this.calk.doLayout();
    }

    public void tww() {
        JDialog jDialog = new JDialog();
        jDialog.setTitle("Vendor Type");
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout());
        JButton jButton = new JButton("Select Resource");
        JButton jButton2 = new JButton("Close");
        jButton2.addActionListener(new plh(this, jDialog));
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        JScrollPane jScrollPane = new JScrollPane();
        this.trq();
        jScrollPane.getViewport().add(this.bysa);
        jButton.addActionListener(new pli(this));
        jPanel.add((Component)jScrollPane, "Center");
        jPanel.add((Component)jPanel2, "South");
        jDialog.add(jPanel);
        jDialog.setModal(true);
        jDialog.setSize(250, 500);
        jDialog.setLocation((int)this.cakz.getWidth() / 2, (int)this.cakz.getHeight() / 2);
        jDialog.setVisible(true);
    }

    private void trq() {
        this.bysg = new DefaultMutableTreeNode("Vendor Type");
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        ngx ngx2 = sFListItemTree.sgl();
        ngx ngx3 = sFListItemTree.aag(ngx2);
        while (ngx3 != null) {
            this.aac(this.bysg, sFListItemTree, ngx3);
            ngx3 = sFListItemTree.aah(ngx3);
        }
    }

    private void aac(DefaultMutableTreeNode defaultMutableTreeNode, SFListItemTree sFListItemTree, ngx ngx2) {
        int n = SFResourceConstants.ufd;
        ngx ngx3 = sFListItemTree.aag(ngx2);
        while (ngx3 != null) {
            boolean bl = sFListItemTree.adz(ngx3.getType(), n);
            if (bl) {
                nhv.aav(2, "SFVendorTrainerDialog", "parseItemsTree() Type :" + ngx3.getType());
                if (sFListItemTree.aag(ngx3) == null) {
                    var4_6 = new DefaultMutableTreeNode(ngx3.getName());
                    defaultMutableTreeNode.add(var4_6);
                } else {
                    var4_6 = new DefaultMutableTreeNode(ngx3.getName());
                    defaultMutableTreeNode.add(var4_6);
                    this.aac(var4_6, sFListItemTree, ngx3);
                }
            }
            ngx3 = sFListItemTree.aah(ngx3);
        }
        this.bysa = new JTree(defaultMutableTreeNode);
        this.bysa.getSelectionModel().setSelectionMode(1);
    }

    public void abw(lqo lqo2) {
        try {
            this.abh = lrq.aan(lqo2);
            Node node = lrq.aaa("VendorBehaviorFile", (Node)this.abh);
            if (node != null) {
                String string = lqo2.getName();
                if (!this.calx.contains(string = string.replaceAll(".xml", ""))) {
                    this.calx.add(string);
                    this.calt.setListData(this.calx);
                    this.calt.revalidate();
                }
            }
        }
        catch (Exception exception) {
            nhv.brk(exception.getMessage());
        }
    }

    public void tzw() {
        if (this.calt.getSelectedIndex() != -1) {
            Object[] objectArray = this.calt.getSelectedValues();
            for (int i = 0; i < objectArray.length; ++i) {
                String string = (String)objectArray[i];
                this.calx.remove(string);
            }
            this.calt.setListData(this.calx);
            this.calt.revalidate();
        }
    }

    private void tzx() {
        this.canc.setTitle("Available Quests");
        this.canb.add(this.canc);
        this.cana.getViewport().add((Component)this.canb);
        this.camy.add((Component)this.cana, "Center");
        this.aaa("Quest Options", this.camy);
        this.bzmf = new JPanel(new FlowLayout());
        JButton jButton = new JButton("Clear All");
        jButton.addActionListener(new plj(this));
        this.camz = new JButton("Add Quest");
        this.camz.addActionListener(new plk(this));
        this.bzmf.add(this.camz);
        this.bzmf.add(jButton);
        this.camy.setEnabled(false);
        this.camy.add((Component)this.bzmf, "South");
    }

    public void abx(lqo lqo2) {
        String string = lqo2.getName();
        String string2 = lqo2.getAbsolutePath();
        if (string != null && this.aby(lqo2) && !this.nwo.contains(string)) {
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
            this.cane.put(jButton, jPanel);
            jButton.setName(string);
            jButton.addActionListener(new pll(this));
            jPanel5.add(jButton);
            jPanel.add((Component)jPanel2, "Center");
            jPanel.add((Component)jPanel5, "East");
            this.canc.add((Component)jPanel);
            this.canc.revalidate();
            this.nwo.add(string);
        }
    }

    private boolean aby(lqo lqo2) {
        try {
            this.abh = lrq.aan(lqo2);
            Node node = lrq.aaa("SFComplexQuest", (Node)this.abh);
            if (node != null) {
                return true;
            }
        }
        catch (Exception exception) {
            nhv.aav(5, "SFVendorTrainerDialog", "checkQuestFile() *** Parsing [" + lqo2.getAbsolutePath() + "] Failed");
        }
        JOptionPane.showMessageDialog(this, "File [" + lqo2.getName() + "] is not a ComplexQuest!", "Quest Add Error", 0);
        return false;
    }

    private void tzy() {
        this.came = new pkj();
        this.came.agp(this.cajz);
        this.came.aaa(this.bwdk);
        this.aaa("Service Options", this.came);
    }

    private void tzz() {
        this.camn.setTitle("Shop Inventories");
        this.camm.add(this.camn);
        this.caml.getViewport().add((Component)this.camm);
        this.camu.setTitle("Selling Items");
        this.camt.add(this.camu);
        this.cams.getViewport().add((Component)this.camt);
        this.camu.add((Component)this.camv);
        this.camo.add(this.camp);
        this.camp.addActionListener(new pkv(this));
        this.camo.add(this.camq);
        this.camq.addActionListener(new pkw(this));
        JPanel jPanel = new JPanel(new BorderLayout());
        this.camk = new JPanel(new GridLayout(2, 1));
        this.aaa("Sell Options", jPanel);
        this.camk.add(this.caml);
        this.camk.add(this.cams);
        jPanel.add((Component)this.camk, "Center");
        jPanel.add((Component)this.camo, "South");
    }

    public void abz(lqo lqo2) {
        String string = lqo2.getName();
        if (this.aca(lqo2) && !this.cajy.contains(string)) {
            JPanel jPanel = new JPanel(new BorderLayout());
            jPanel.setOpaque(false);
            JTextField jTextField = new JTextField();
            jTextField.setEditable(false);
            jTextField.setText(string);
            JPanel jPanel2 = new JPanel(new GridLayout());
            JButton jButton = new JButton("Remove");
            jButton.addActionListener(new pkx(this, jPanel, string));
            JButton jButton2 = new JButton("Edit");
            jButton2.addActionListener(new pky(this, string));
            JButton jButton3 = new JButton("Show Items");
            jButton3.addActionListener(new pkz(this, string));
            JButton jButton4 = new JButton("Refresh List");
            jButton4.addActionListener(new pla(this));
            jPanel2.add(jButton2);
            jPanel2.add(jButton);
            jPanel2.add(jButton3);
            jPanel2.add(jButton4);
            jPanel.add((Component)jTextField, "Center");
            jPanel.add((Component)jPanel2, "East");
            jPanel.setPreferredSize(new Dimension(300, 30));
            this.camn.add((Component)jPanel);
            this.camn.revalidate();
            this.cajy.add(string);
            this.uaa();
        }
    }

    private boolean aca(lqo lqo2) {
        try {
            this.abh = lrq.aan(lqo2);
            Node node = lrq.aaa("SFInteractionInventory", (Node)this.abh);
            if (node != null) {
                return true;
            }
        }
        catch (Exception exception) {
            nhv.brk(exception.getMessage());
        }
        return false;
    }

    public void uaa() {
        this.camw.clear();
        this.camv.setListData(this.camw.toArray());
        for (int i = 0; i < this.cajy.size(); ++i) {
            Object object = this.cajy.get(i).toString();
            object = calb + (String)object;
            this.camw.addAll(this.camx.bip((String)object));
        }
        Collections.sort(this.camw);
        this.camv.setListData(this.camw.toArray());
        this.camv.revalidate();
    }

    public void bxg(String string) {
        int n = this.cajy.indexOf(string);
        Object object = this.cajy.get(n).toString();
        object = calb + (String)object;
        List list = this.camx.bip((String)object);
        int n2 = 0;
        int[] nArray = new int[list.size()];
        block0: for (int i = 0; i < list.size(); ++i) {
            String string2 = (String)list.get(i);
            System.out.println("*** item InInventory List:" + string2);
            for (int j = 0; j < this.camv.getModel().getSize(); ++j) {
                String string3 = this.camv.getModel().getElementAt(j).toString();
                System.out.println("*** item In JList:" + string3);
                if (!string3.equals(string2)) continue;
                System.out.println(string3 + " equals " + string2);
                nArray[n2] = j;
                ++n2;
                continue block0;
            }
        }
        this.camv.setSelectedIndices(nArray);
    }

    public void uab() {
        JInternalFrame[] jInternalFrameArray = this.bwdk.tdt().getAllFrames();
        for (int i = 0; i < jInternalFrameArray.length; ++i) {
            if (!(jInternalFrameArray[i] instanceof puw) || !SFWorldbuilderGlobals.bvxd) continue;
            jInternalFrameArray[i].moveToFront();
            nhv.aav(5, "SFVendorTrainerDialog", "createShopInventoryDialog() Only one instance of SFShopInventory allowed");
            return;
        }
        this.camr = new puw();
        this.camr.aaa(this.bwdk);
        this.bwdk.tdt().add(this.camr);
        this.camr.setVisible(true);
    }

    private void tza() {
        this.calg.add(this.cahp);
        this.cahp.add(this.calh);
        this.calh.addActionListener(new plb(this));
        this.cahp.add(this.cali);
        this.cali.addActionListener(new plc(this));
    }

    public void uac() {
        nwx nwx2 = new nwx();
        nwx2.setCurrentDirectory(new lqo(cald));
        int n = nwx2.showOpenDialog(this.bwdk);
        if (n == 0 && nwx2.tfa() != null) {
            this.tpf();
            this.acb(nwx2.tfa());
        }
    }

    public void tpf() {
        this.bojd.setText("");
        this.cama.setText("100");
        this.camd.setText("100");
        this.calt.removeAll();
        this.calt.revalidate();
        this.camu.removeAll();
        this.camu.revalidate();
        this.camw.clear();
        this.camn.removeAll();
        this.camn.revalidate();
        this.cajy.clear();
        this.canc.removeAll();
        this.canc.revalidate();
        this.nwo.clear();
        this.cajz.clear();
    }

    private void acb(lqo lqo2) {
        lqo lqo3;
        int n;
        this.bwmi.abv(lqo2);
        this.bojd.setText(this.bwmi.fge());
        this.boig.setText(this.bwmi.tzm());
        String string = this.bwmi.tzt();
        int n2 = SFInventoryConstants.alu(string);
        if (n2 == -1) {
            nhv.aav(5, this.getClass().getName(), "loadVendorFile() : Error with NPCType!");
            JOptionPane.showInternalMessageDialog(this.bwhv, "NPC Type [" + string + "] is invalid. Set new type!");
            n2 = 0;
        }
        this.bxh(this.boig.getText());
        this.calp.setSelectedItem(string);
        float f = Float.parseFloat(this.bwmi.tzn()) * 100.0f;
        float f2 = Float.parseFloat(this.bwmi.tzo()) * 100.0f;
        this.camd.setText(Float.toString(f));
        this.cama.setText(Float.toString(f2));
        this.calx.addAll(this.bwmi.tzq());
        this.calt.setListData(this.calx);
        this.calt.revalidate();
        List list = this.bwmi.tzp();
        if (list != null) {
            for (n = 0; n < list.size(); ++n) {
                lqo3 = new lqo(SFDarkfallConfig.bprh + "xml-files/server/resourcecontainers/shop inventory/" + list.get(n).toString());
                this.abz(lqo3);
            }
        } else {
            nhv.aav(5, "SFVendorTrainerDialog", "loadVendorAttributes() Vendor's Sell List Doesn't Exist");
        }
        list = this.bwmi.tzr();
        if (list != null) {
            for (n = 0; n < list.size(); ++n) {
                lqo3 = new lqo(SFDarkfallConfig.bprh + "xml-files/server/resourcecontainers/shop inventory/" + list.get(n).toString());
                this.cajz.add(lqo3.getName());
            }
        } else {
            nhv.aav(5, "SFVendorTrainerDialog", "loadVendorAttributes() Vendor's Training List Doesn't Exist");
        }
        list = this.bwmi.tzs();
        if (list != null) {
            for (n = 0; n < list.size(); ++n) {
                lqo3 = new lqo(SFDarkfallConfig.bprh + "xml-files/server/quests/complex/" + list.get(n).toString());
                this.abx(lqo3);
            }
        } else {
            nhv.aav(5, "SFVendorTrainerDialog", "loadVendorAttributes() Vendor's Quest List Doesn't Exist");
        }
        if ((this.bwmi.tzu() & 1) != 0) {
            this.cang.setSelected(true);
        } else {
            this.cang.setSelected(false);
        }
        this.setTitle(this.Title + "[" + lqo2.getName() + "]");
        this.canf = lqo2;
        this.came.agp(this.cajz);
    }

    public void uad() {
        String string;
        int n = this.calp.getSelectedIndex();
        if (n == -1) {
            JOptionPane.showInternalMessageDialog(this, "You need to select and NPCType!");
            return;
        }
        String string2 = (String)this.calp.getSelectedItem();
        nwx nwx2 = new nwx();
        nwx2.setCurrentDirectory(new lqo(cald));
        nwx2.setSelectedFile(this.canf);
        int n2 = nwx2.showSaveDialog(this.bwdk);
        if (n2 == 0 && (string = nwx2.tfa().getName().toLowerCase()) != null && !string.equals("")) {
            String string3 = this.boig.getText();
            String string4 = this.bojd.getText();
            if (!string4.equals("") && !string3.equals("")) {
                if (!this.adm(string4, string)) {
                    return;
                }
                float f = Float.parseFloat(this.camd.getText()) / 100.0f;
                float f2 = Float.parseFloat(this.cama.getText()) / 100.0f;
                String string5 = Float.toString(f);
                String string6 = Float.toString(f2);
                boolean bl = this.cang.isSelected();
                this.cand.aaa(string3, string4, string5, string6, this.cajy, this.cajz, this.nwo, this.calx, string, string2, bl);
                this.canf = nwx2.tfa();
            } else {
                JOptionPane.showInternalMessageDialog(this, "You have to specify Vendor's Name and a Resource");
            }
        }
    }

    private boolean adm(String string, String string2) {
        File[] fileArray;
        boolean bl = true;
        String string3 = SFDarkfallConfig.bprh + "/xml-files/server/vendor/vendors/";
        File file = new File(string3);
        for (File file2 : fileArray = file.listFiles()) {
            if (file2.isFile() && !file2.getName().equals(string2)) {
                nhv.aav(0, this.getClass().getSimpleName(), "isNameUnique() : Checking File [" + file2.getName() + "]");
                try {
                    String string4 = lqq.bez(file2.getAbsolutePath());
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
            nhv.aav(0, this.getClass().getSimpleName(), "isNameUnique() : Skipping -> " + String.valueOf(file2));
        }
        return bl;
    }

    public void bxh(String string) {
        this.calp.removeAllItems();
        String[] stringArray = SFPaperdollConstants.aoa(string);
        if (stringArray != null) {
            for (int i = 0; i < stringArray.length; ++i) {
                this.calp.addItem(stringArray[i]);
            }
        }
    }
}

