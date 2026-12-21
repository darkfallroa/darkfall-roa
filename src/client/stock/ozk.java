// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.bigpicturegames.loader.NativeClassLoader;
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.TreePath;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants$EAtomParameterFloat;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants$EAtomParameterVector;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants$EInterpolationType;
import spenefett.gamelogic.framework.object.specialeffect.components.SFSpecialEffectComponent;
import spenefett.gamelogic.framework.object.specialeffect.components.SFSpecialEffectComponentFactory;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectFactory;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class ozk
extends nzd {
    nvt bwdk = null;
    private Dimension bwny = new Dimension(1000, 950);
    JTable bzfh = null;
    private JButton bzfi = new JButton("Place Effect");
    private JButton bzfj = new JButton("Set StartPoint");
    private JButton bzfk = new JButton("Set EndPoint");
    private JButton bzfl = new JButton("Set TargetGUID");
    pbo[] bwwm;
    SFGUID acji = null;
    SFGUID bzfm = null;
    Vector bzfn = new Vector();
    private JTree bzfo = null;
    private DefaultMutableTreeNode bzfp = new DefaultMutableTreeNode();
    private JPanel bzfq = null;
    private pbj bzfr = null;
    private Map bzfs = ner.rzk();
    private String btwx = null;
    JTextField bzft = null;
    private JTextField bzfu = null;
    private Object bzfv = null;
    boolean akvd = false;
    private lvo vji = new lvo(false);
    Vector bzfw = new Vector();
    private JTextField bzfx = null;
    private pbl bzfy = null;
    pbl bzfz = null;
    pbl bzga = null;
    List bzgb = new ArrayList();
    JList bzgc = null;
    JButton bxfs = null;
    static String bzgd = "";
    private JLabel bzge = null;
    ImageIcon bzgf = null;
    String bzgg = "";
    final String bzgh = SFDarkfallConfig.bprh + "xml-files/worldbuilder/value_ranges.xml";

    public ozk() {
        super(false);
        this.setClosable(true);
        this.setTitle("Special Effects Editor");
        this.tvs();
        this.tux();
        this.tge();
        this.setPreferredSize(this.bwny);
        this.setMinimumSize(this.bwny);
        this.setSize(this.bwny);
        this.pack();
        this.bwm("");
    }

    void bwm(String string) {
        this.bzfn.clear();
        String string2 = string.toLowerCase();
        for (int i = 0; i < this.bwwm.length; ++i) {
            if (!this.bwwm[i].getName().toLowerCase().contains(string2)) continue;
            this.bzfn.add(i);
        }
        this.bzfh.updateUI();
        if (this.bzge != null) {
            this.bzge.setText("Effect Count:" + this.bzfn.size());
        }
    }

    void tux() {
        ArrayList arrayList = ner.rzj();
        for (Object v : SFGamelogicInfo.scb().values()) {
            if (!(v instanceof String)) continue;
            arrayList.add(new pbo((String)v, false));
        }
        Collections.sort(arrayList);
        this.bwwm = new pbo[arrayList.size()];
        arrayList.toArray(this.bwwm);
    }

    void bwv(String string) {
        if (JOptionPane.showConfirmDialog(this, "Are you sure you want to rename " + this.btwx + " to " + string, "Question", 0) == 1) {
            return;
        }
        if (SFSpecialEffectConstants.ago(string) != -1) {
            JOptionPane.showMessageDialog(this, "There already exists an Effect named " + string);
            return;
        }
        int n = SFSpecialEffectConstants.ago(this.btwx);
        if (n == -1) {
            nhv.aav(5, this.getClass().getName(), "updateSpecialEffectName() : Old Special effect name " + this.btwx + " does not seem to exist. proceeding with rename however");
        }
        SFSpecialEffectConstants.aan(this.btwx, n);
        int n2 = SFSpecialEffectConstants.ark(string);
        SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)SFGamelogicInfo.jde().get(n);
        sFSpecialEffect.setSpecialEffectType(n2);
        SFGamelogicInfo.jde().remove(n);
        SFGamelogicInfo.jde().put(n2, sFSpecialEffect);
        this.btwx = string;
        this.tux();
        this.bwm(this.bzfu.getText());
    }

    private JPanel tuy() {
        JTextField jTextField;
        JPanel jPanel = new JPanel(new BorderLayout());
        jPanel.setMinimumSize(new Dimension(200, 150));
        jPanel.setBorder(BorderFactory.createTitledBorder("Special Effect Editor..."));
        this.bzft = jTextField = new JTextField();
        jTextField.setPreferredSize(new Dimension(250, 20));
        JButton jButton = new JButton("Rename");
        jButton.addActionListener(new ozl(this));
        JPanel jPanel2 = new JPanel(new FlowLayout(0));
        jPanel2.add(jTextField);
        jPanel2.add(jButton);
        JTree jTree = new JTree(this.bzfp);
        ozw ozw2 = new ozw(this);
        jTree.setCellRenderer(ozw2);
        this.bzfo = jTree;
        JScrollPane jScrollPane = new JScrollPane(jTree);
        jTree.getSelectionModel().addTreeSelectionListener(new pah(this));
        JPanel jPanel3 = new JPanel(new FlowLayout(0));
        JButton jButton2 = new JButton("Add Class");
        jButton2.addActionListener(new pat(this));
        JButton jButton3 = new JButton("Add Component");
        jButton3.addActionListener(new pau(this));
        JButton jButton4 = new JButton("Remove");
        jButton4.addActionListener(new pav(this));
        JButton jButton5 = new JButton("Copy");
        jButton5.addActionListener(new paw(this));
        JButton jButton6 = new JButton("Paste");
        jButton6.addActionListener(new pax(this));
        jPanel3.add(jButton2);
        jPanel3.add(jButton3);
        jPanel3.add(jButton4);
        jPanel3.add(jButton5);
        jPanel3.add(jButton6);
        jPanel.add((Component)jPanel2, "North");
        jPanel.add((Component)jScrollPane, "Center");
        jPanel.add((Component)jPanel3, "South");
        return jPanel;
    }

    void tuz() {
        if (this.bzfo.getSelectionPath() == null) {
            JOptionPane.showMessageDialog(this, "no node selected to be copied ");
            return;
        }
        DefaultMutableTreeNode defaultMutableTreeNode = (DefaultMutableTreeNode)this.bzfo.getSelectionPath().getLastPathComponent();
        pbj pbj2 = (pbj)defaultMutableTreeNode.getUserObject();
        if (pbj2 != null) {
            this.bzfv = pbj2.tvy() != null ? pbj2.tvy().createCopy() : pbj2.tvz().createCopy();
        }
    }

    void tva() {
        if (this.bzfv != null) {
            if (this.bzfo.getSelectionPath() == null) {
                return;
            }
            Object object = this.bzfo.getSelectionPath().getLastPathComponent();
            if (object == null) {
                JOptionPane.showMessageDialog(this, "no parent node selected.");
                return;
            }
            DefaultMutableTreeNode defaultMutableTreeNode = (DefaultMutableTreeNode)object;
            pbj pbj2 = (pbj)defaultMutableTreeNode.getUserObject();
            if (pbj2 == null) {
                return;
            }
            SFSpecialEffect sFSpecialEffect = pbj2.tvy();
            if (sFSpecialEffect == null) {
                return;
            }
            if (this.bzfv instanceof SFSpecialEffect) {
                if (sFSpecialEffect.getContainerManager() == null) {
                    sFSpecialEffect.setContainerManager(new dpo());
                }
                SFSpecialEffect sFSpecialEffect2 = (SFSpecialEffect)this.bzfv;
                SFSpecialEffect sFSpecialEffect3 = sFSpecialEffect2.createCopy();
                sFSpecialEffect3.setEffectInstanceID(sFSpecialEffect.getContainerManager().jfo());
                sFSpecialEffect.getContainerManager().aac(sFSpecialEffect3);
            } else if (this.bzfv instanceof SFSpecialEffectComponent) {
                SFSpecialEffectComponent sFSpecialEffectComponent = (SFSpecialEffectComponent)this.bzfv;
                sFSpecialEffect.addComponent(sFSpecialEffectComponent.createCopy());
            }
            defaultMutableTreeNode.removeAllChildren();
            this.aaa(sFSpecialEffect, defaultMutableTreeNode);
            this.bzfo.updateUI();
            this.tvh();
        } else {
            JOptionPane.showMessageDialog(this, "Clipboard is empty");
        }
    }

    void tvb() {
        TreePath treePath = this.bzfo.getSelectionPath();
        if (treePath == null) {
            JOptionPane.showInternalMessageDialog(this, "no class selected to be removed");
            return;
        }
        DefaultMutableTreeNode defaultMutableTreeNode = (DefaultMutableTreeNode)treePath.getLastPathComponent();
        if (defaultMutableTreeNode == this.bzfp) {
            JOptionPane.showInternalMessageDialog(this, "Hey. You cannot remove root effect class. Delete the effect if you want or wait for the ChangeClass feature!!");
            return;
        }
        DefaultMutableTreeNode defaultMutableTreeNode2 = (DefaultMutableTreeNode)defaultMutableTreeNode.getParent();
        defaultMutableTreeNode2.remove(defaultMutableTreeNode);
        pbj pbj2 = (pbj)defaultMutableTreeNode.getUserObject();
        SFSpecialEffect sFSpecialEffect = ((pbj)defaultMutableTreeNode2.getUserObject()).tvy();
        if (pbj2.tvy() != null) {
            SFSpecialEffect sFSpecialEffect2 = pbj2.tvy();
            sFSpecialEffect.getContainerManager().aad(sFSpecialEffect2);
        } else {
            SFSpecialEffectComponent sFSpecialEffectComponent = pbj2.tvz();
            sFSpecialEffect.removeComponent(sFSpecialEffectComponent);
        }
        this.bzfo.updateUI();
        this.tvh();
        this.bzfo.setSelectionRow(0);
    }

    void tvc() {
        String string = this.brz(true);
        if (string == null) {
            return;
        }
        short s = SFSpecialEffectConstants.ari(string);
        if (s == -1) {
            nhv.aav(5, this.getClass().getName(), "createEffectClass() : failed to find class" + string);
            return;
        }
        DefaultMutableTreeNode defaultMutableTreeNode = this.tvd();
        if (defaultMutableTreeNode.getUserObject() == null) {
            return;
        }
        pbj pbj2 = (pbj)defaultMutableTreeNode.getUserObject();
        if (pbj2.tvy() == null) {
            return;
        }
        SFSpecialEffectComponent sFSpecialEffectComponent = SFSpecialEffectComponentFactory.createSpecialEffectComponent(s);
        pbj2.tvy().addComponent(sFSpecialEffectComponent);
        DefaultMutableTreeNode defaultMutableTreeNode2 = new DefaultMutableTreeNode(new pbj(this, sFSpecialEffectComponent));
        defaultMutableTreeNode.add(defaultMutableTreeNode2);
        this.bzfo.updateUI();
        this.tvh();
    }

    DefaultMutableTreeNode tvd() {
        TreePath treePath = this.bzfo.getSelectionPath();
        DefaultMutableTreeNode defaultMutableTreeNode = null;
        if (treePath == null) {
            defaultMutableTreeNode = this.bzfp;
        } else {
            defaultMutableTreeNode = (DefaultMutableTreeNode)treePath.getLastPathComponent();
            if (defaultMutableTreeNode == null) {
                defaultMutableTreeNode = this.bzfp;
            }
        }
        return defaultMutableTreeNode;
    }

    void tve() {
        String string = this.brz(false);
        string = this.bzgg;
        if (string == null || string.length() == 0) {
            return;
        }
        SFSpecialEffectFactory sFSpecialEffectFactory = new SFSpecialEffectFactory();
        int n = SFSpecialEffectConstants.getEffectClassType(string);
        DefaultMutableTreeNode defaultMutableTreeNode = this.tvd();
        pbj pbj2 = (pbj)defaultMutableTreeNode.getUserObject();
        if (pbj2 == null) {
            return;
        }
        SFSpecialEffect sFSpecialEffect = pbj2.tvy();
        if (sFSpecialEffect == null) {
            return;
        }
        SFSpecialEffect sFSpecialEffect2 = sFSpecialEffectFactory.createSpecialEffect(n);
        sFSpecialEffect2.setSubEffect(true);
        sFSpecialEffect2.setDefaultValues();
        if (sFSpecialEffect.getContainerManager() == null) {
            sFSpecialEffect.setContainerManager(new dpo());
        }
        sFSpecialEffect2.setEffectInstanceID(sFSpecialEffect.getContainerManager().jfo());
        sFSpecialEffect.getContainerManager().aac(sFSpecialEffect2);
        defaultMutableTreeNode.add(new DefaultMutableTreeNode(new pbj(this, sFSpecialEffect2)));
        this.bzfo.updateUI();
        this.tvh();
    }

    private JPanel tvf() {
        JPanel jPanel = new JPanel(new FlowLayout(0));
        JButton jButton = new JButton("Load");
        jButton.addActionListener(new pay(this));
        jPanel.add(jButton);
        this.bxfs = new JButton("Save");
        this.bxfs.addActionListener(new ozm(this));
        if (bzgd == "") {
            this.bxfs.setEnabled(false);
        } else {
            this.setTitle("Effects Dialog Editing : " + bzgd);
        }
        jPanel.add(this.bxfs);
        JButton jButton2 = new JButton("Split");
        jButton2.addActionListener(new ozn(this));
        return jPanel;
    }

    private JPanel tvg() {
        JTextField jTextField;
        JTable jTable;
        JPanel jPanel = new JPanel(new BorderLayout());
        jPanel.setBorder(BorderFactory.createTitledBorder("Special Effects..."));
        jPanel.setLayout(new BoxLayout(jPanel, 3));
        this.bzfh = jTable = new JTable(new pbe(this));
        JScrollPane jScrollPane = new JScrollPane(jTable);
        jTable.setSelectionMode(0);
        jTable.getSelectionModel().addListSelectionListener(new ozo(this, jTable));
        jTable.getColumnModel().getColumn(0).setHeaderValue("Special Effects");
        this.bzfu = jTextField = new JTextField();
        jTextField.addActionListener(new ozp(this));
        JPanel jPanel2 = new JPanel(new FlowLayout(0));
        JButton jButton = new JButton("Create Effect");
        jButton.addActionListener(new ozq(this));
        JButton jButton2 = new JButton("Delete Effect");
        jButton2.addActionListener(new ozr(this));
        JButton jButton3 = new JButton("Clone");
        jButton3.addActionListener(new ozs(this));
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        jPanel2.add(jButton3);
        this.bzge = new JLabel("");
        jPanel2.add(this.bzge);
        ozt ozt2 = new ozt(this);
        this.bzgc = new JList(ozt2);
        JScrollPane jScrollPane2 = new JScrollPane(this.bzgc);
        this.bzgc.addListSelectionListener(new ozu(this));
        jScrollPane2.setPreferredSize(new Dimension(300, 70));
        jScrollPane.setPreferredSize(new Dimension(300, 230));
        JPanel jPanel3 = new JPanel();
        jPanel3.setLayout(new BoxLayout(jPanel3, 3));
        jPanel3.add(jScrollPane);
        jPanel3.add(jScrollPane2);
        jPanel.add((Component)jTextField, "North");
        jPanel.add((Component)jPanel2, "Center");
        jPanel.add((Component)jPanel3, "South");
        return jPanel;
    }

    void tvh() {
        int n = SFSpecialEffectConstants.ago(this.btwx);
        if (!this.bzgb.contains(n)) {
            this.bzgb.add(n);
            this.bzgc.updateUI();
        }
    }

    void tvi() {
        if (this.bzfr == null) {
            return;
        }
        String string = JOptionPane.showInputDialog(this, "Please enter the name for the cloned effect", this.btwx);
        if (string == null) {
            return;
        }
        if (SFSpecialEffectConstants.ago(string) != -1) {
            JOptionPane.showMessageDialog(this, "There already exists an effect named " + string);
            return;
        }
        SFSpecialEffect sFSpecialEffect = this.bzfr.tvy().createCopy();
        int n = SFSpecialEffectConstants.ark(string);
        sFSpecialEffect.setSpecialEffectType(n);
        SFGamelogicInfo.jde().put(n, sFSpecialEffect);
        this.tux();
        this.bwm(this.bzfu.getText());
    }

    void tvj() {
        String string = JOptionPane.showInputDialog(this, (Object)"Please specify the special effect's name");
        if (string == null || string.trim() == "") {
            return;
        }
        if (SFSpecialEffectConstants.arl(string)) {
            nhv.aav(5, "SFXMLSpecialEffectTreeView.AddNode", "actionPerformed() There already exists a specialeffect with the name='" + string + "'");
            JOptionPane.showMessageDialog(this, "There already exists a special effect with the name " + string);
            return;
        }
        String string2 = this.brz(false);
        if (string2 == null) {
            return;
        }
        if (!SFGamelogicInfo.scn().containsKey(string2)) {
            nhv.aav(5, "SFXMLSpecialEffectTreeView.AddNode", "actionPerformed() EffectClass '" + string2 + "' has not been reflected.");
            JOptionPane.showMessageDialog(this, "There already exists a special effect with the name " + this.btwx);
            return;
        }
        int n = SFSpecialEffectConstants.ark(string);
        SFSpecialEffectFactory sFSpecialEffectFactory = new SFSpecialEffectFactory();
        int n2 = SFSpecialEffectConstants.getEffectClassType(string2);
        SFSpecialEffect sFSpecialEffect = sFSpecialEffectFactory.createSpecialEffect(n2);
        sFSpecialEffect.setDefaultValues();
        sFSpecialEffect.setSpecialEffectType(n);
        SFGamelogicInfo.jde().put(sFSpecialEffect.getSpecialEffectType(), sFSpecialEffect);
        this.tux();
        this.bwm(this.bzfu.getText());
        this.aba(sFSpecialEffect.getSpecialEffectType());
        this.tvh();
    }

    private void aaa(SFSpecialEffect sFSpecialEffect, DefaultMutableTreeNode defaultMutableTreeNode) {
        defaultMutableTreeNode.setUserObject(new pbj(this, sFSpecialEffect));
        dpo dpo2 = sFSpecialEffect.getContainerManager();
        if (dpo2 != null) {
            for (SFSpecialEffect sFSpecialEffect2 : dpo2.jfl()) {
                DefaultMutableTreeNode defaultMutableTreeNode2 = new DefaultMutableTreeNode();
                defaultMutableTreeNode.add(defaultMutableTreeNode2);
                this.aaa(sFSpecialEffect2, defaultMutableTreeNode2);
            }
        }
        if (sFSpecialEffect.getComponents() != null) {
            for (SFSpecialEffectComponent sFSpecialEffectComponent : sFSpecialEffect.getComponents()) {
                DefaultMutableTreeNode defaultMutableTreeNode3 = new DefaultMutableTreeNode(new pbj(this, sFSpecialEffectComponent));
                defaultMutableTreeNode.add(defaultMutableTreeNode3);
            }
        }
    }

    void tvk() {
        if (JOptionPane.showConfirmDialog(this, "Are you sure you want to delete " + this.btwx) == 0) {
            Integer n = (Integer)SFGamelogicInfo.scb().get(this.btwx);
            if (n == null) {
                JOptionPane.showMessageDialog(this, "Failed to find special effect in the type map");
                return;
            }
            this.bzgb.remove(n);
            this.bzgc.updateUI();
            SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)SFGamelogicInfo.jde().get(n);
            SFGamelogicInfo.jde().remove(n);
            SFSpecialEffectConstants.aan(this.btwx, n);
            this.tux();
            this.bwm(this.bzfu.getText());
            this.aba(-1);
            this.bzfq.removeAll();
            this.bzfq.updateUI();
        }
    }

    int edg(int n) {
        if (n < 0 || n >= this.bzfn.size()) {
            return -1;
        }
        return (Integer)this.bzfn.get(n);
    }

    void aba(Integer n) {
        this.bzfo.clearSelection();
        this.bzfp.removeAllChildren();
        this.btwx = "";
        this.bzft.setText(this.btwx);
        this.bzfp.setUserObject(null);
        if (n == -1) {
            this.bzfo.updateUI();
            return;
        }
        this.btwx = SFSpecialEffectConstants.cch(n);
        if (this.btwx == null) {
            return;
        }
        this.bzft.setText(this.btwx);
        SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)SFGamelogicInfo.jde().get(n);
        if (sFSpecialEffect == null) {
            nhv.aav(5, this.getClass().getName(), "displayEffect() :Failed to get special effect object " + this.btwx + " with type " + n);
            JOptionPane.showMessageDialog(this, "Failed to get special effect object " + this.btwx + " with type " + n);
            return;
        }
        this.aaa(sFSpecialEffect, this.bzfp);
        this.bzfo.updateUI();
        this.bzfo.setSelectionRow(0);
    }

    private JPanel tvl() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("Effect placement..."));
        jPanel.setLayout(new BoxLayout(jPanel, 3));
        JPanel jPanel2 = new JPanel(new FlowLayout(0));
        this.bzfz = new pbl(this, SFWorldbuilderGlobals.bvxf);
        this.bzga = new pbl(this, SFWorldbuilderGlobals.bvxf);
        this.bzfy = new pbl(this, new SFVector3(0.1, 0.0, 0.0));
        JButton jButton = new JButton("SetSourcePos");
        jButton.addActionListener(new ozv(this));
        JButton jButton2 = new JButton("SetTargetPos");
        jButton2.addActionListener(new ozx(this));
        jPanel2.add(jButton);
        jPanel2.add(this.bzfz);
        jPanel2.add(jButton2);
        jPanel2.add(this.bzga);
        JCheckBox jCheckBox = new JCheckBox("Create Trajectory");
        jCheckBox.addActionListener(new ozy(this, jCheckBox));
        this.bzfx = new JTextField("15.00");
        this.bzfx.setPreferredSize(new Dimension(50, 18));
        JPanel jPanel3 = new JPanel(new FlowLayout(0));
        jPanel3.add(jCheckBox);
        jPanel3.add(new JLabel("Velocity:"));
        jPanel3.add(this.bzfx);
        jPanel3.add(new JLabel("SourceRotation"));
        jPanel3.add(this.bzfy);
        JPanel jPanel4 = new JPanel(new FlowLayout(0));
        this.bzfi.addActionListener(new ozz(this));
        this.bzfl.addActionListener(new paa(this));
        JButton jButton3 = new JButton("Play(F12)");
        jButton3.addActionListener(new pab(this));
        JButton jButton4 = new JButton("Place Target");
        jButton4.addActionListener(new pac(this));
        JButton jButton5 = new JButton("Set Source");
        jButton5.addActionListener(new pad(this));
        jPanel4.add(jButton4);
        jPanel4.add(this.bzfl);
        jPanel4.add(jButton5);
        jPanel4.add(this.bzfi);
        jPanel4.add(jButton3);
        jPanel.add(jPanel2);
        jPanel.add(jPanel3);
        jPanel.add(jPanel4);
        return jPanel;
    }

    void tvm() {
        SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient = (SFAnimatedMeshObjectClient)this.vji.aad("npc_mahirim_m_guard_01.xml", SFMeshObjectConstants$MeshTypes.GENERIC_ANIMATED_MESH);
        if (sFAnimatedMeshObjectClient == null) {
            return;
        }
        sFAnimatedMeshObjectClient.setGUID(this.bwdk.kbu());
        SFVector3 sFVector3 = SFWorldbuilderGlobals.bvxf.createCopy();
        sFVector3.add(new SFVector3(0.0, -1.6, 5.0));
        sFAnimatedMeshObjectClient.ado(sFVector3);
        sFAnimatedMeshObjectClient.aag(new nir(0.0f, 0.0f, 0.0f));
        hfy hfy2 = (hfy)this.bwdk.aac(4124);
        hfy2.bfa(net.boyu);
        hfy2.aknb = sFAnimatedMeshObjectClient;
        this.bwdk.aaa(hfy2);
        this.acji = sFAnimatedMeshObjectClient.getGUID();
    }

    private void tge() {
        this.bzfq = new JPanel();
        BoxLayout boxLayout = new BoxLayout(this.bzfq, 1);
        this.bzfq.setLayout(boxLayout);
        this.bzfq.setBorder(BorderFactory.createTitledBorder("Special Effect Class Parameters..."));
        JScrollPane jScrollPane = new JScrollPane(this.bzfq);
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = this.tvf();
        JPanel jPanel3 = this.tvg();
        JPanel jPanel4 = new JPanel(new BorderLayout());
        jPanel4.add((Component)jPanel2, "North");
        jPanel4.add((Component)jPanel3, "Center");
        jPanel.add((Component)jPanel4, "North");
        jPanel.add((Component)this.tuy(), "Center");
        JPanel jPanel5 = new JPanel(new FlowLayout(0));
        jPanel5.add(this.tvr());
        jPanel5.add(this.tvl());
        this.bwhv.add((Component)jPanel5, "South");
        this.bwhv.add((Component)jPanel, "West");
        this.bwhv.add((Component)jScrollPane, "Center");
    }

    void tvn() {
        this.tvp();
    }

    public final void aaf(nvt nvt2) {
        this.bwdk = nvt2;
    }

    private String brz(boolean bl) {
        nvt nvt2 = this.bwdk;
        JDialog jDialog = new JDialog((Frame)nvt2, true);
        if (!bl) {
            jDialog.setTitle("Please Choose Special Effect Class");
        } else {
            jDialog.setTitle("Please Choose Component Class");
        }
        jDialog.setSize(new Dimension(300, 700));
        JPanel jPanel = new JPanel(new BorderLayout());
        Vector<String> vector = new Vector<String>();
        if (bl) {
            for (String string : SFSpecialEffectConstants.jct()) {
                vector.add(string);
            }
        } else {
            for (String string : SFSpecialEffectConstants.jcu()) {
                vector.add(string);
            }
        }
        Collections.sort(vector);
        JList jList = new JList(vector);
        JScrollPane jScrollPane = new JScrollPane(jList);
        JPanel jPanel2 = new JPanel(new FlowLayout(1));
        JButton jButton = new JButton("Ok");
        jButton.addActionListener(new pae(this, jList, jDialog));
        JButton jButton2 = new JButton("Cancel");
        jButton2.addActionListener(new paf(this, jDialog));
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        jPanel.add((Component)jScrollPane, "Center");
        jPanel.add((Component)jPanel2, "South");
        jDialog.add(jPanel);
        this.bzgg = "";
        jDialog.setVisible(true);
        return (String)jList.getSelectedValue();
    }

    void aaa(pbj pbj2) {
        String string = this.btwx + " : " + pbj2.toString();
        this.bzfq.setBorder(BorderFactory.createTitledBorder(string));
        dyl dyl2 = (dyl)SFGamelogicInfo.scn().get(pbj2.acj());
        this.bzfr = pbj2;
        this.bzfq.removeAll();
        this.bzfs.clear();
        int n = 0;
        for (dyp dyp2 : dyl2.kel()) {
            JComponent jComponent;
            String string2 = dyp2.getName();
            JLabel jLabel = new JLabel(string2);
            JPanel jPanel = new JPanel(new FlowLayout(0));
            jPanel.add(jLabel);
            Object object = pbj2.tvy();
            if (object == null) {
                object = pbj2.tvz();
            }
            if ((jComponent = this.aab(dyp2, object)) != null) {
                jPanel.add(jComponent);
            }
            this.bzfs.put(jComponent, n);
            ++n;
            this.bzfq.add(jPanel);
        }
        this.bzfq.updateUI();
    }

    private JComponent aab(dyp dyp2, Object object) {
        Object object2 = mxp.aaa(dyp2, object);
        if (dyp2.kem() == 10) {
            JTextField jTextField = new JTextField();
            if (object2 != null) {
                jTextField.setText(object2.toString());
            }
            jTextField.setPreferredSize(new Dimension(300, 20));
            jTextField.addActionListener(new pag(this));
            jTextField.addFocusListener(new pai(this));
            return jTextField;
        }
        if (dyp2.kem() == 6 || dyp2.kem() == 5 || dyp2.kem() == 3 || dyp2.kem() == 7) {
            pbd pbd2 = null;
            if (dyp2.getName().startsWith("AtomParameterFloat")) {
                pbd2 = new pbd(this, (Object[])SFSpecialEffectConstants$EAtomParameterFloat.values(), dyp2);
                pbd2.setMaximumRowCount(SFSpecialEffectConstants$EAtomParameterFloat.values().length);
            } else if (dyp2.getName().startsWith("AtomParameterVector")) {
                pbd2 = new pbd(this, (Object[])SFSpecialEffectConstants$EAtomParameterVector.values(), dyp2);
                pbd2.setMaximumRowCount(SFSpecialEffectConstants$EAtomParameterVector.values().length);
            } else if (dyp2.getName().startsWith("InterpolationType")) {
                pbd2 = new pbd(this, (Object[])SFSpecialEffectConstants$EInterpolationType.values(), dyp2);
                pbd2.setMaximumRowCount(SFSpecialEffectConstants$EInterpolationType.values().length);
            }
            if (pbd2 != null) {
                pbd2.setSelectedIndex((Integer)object2);
                pbd2.addActionListener(new paj(this));
                return pbd2;
            }
            Double d = -15.0;
            Double d2 = 15.0;
            for (pbk pbk2 : this.bzfw) {
                if (!pbk2.artb.equalsIgnoreCase(dyp2.getName())) continue;
                d = pbk2.bziv;
                d2 = pbk2.bziw;
                break;
            }
            pbf pbf2 = new pbf(this, object2, d, d2);
            pbf2.aah(new pak(this));
            return pbf2;
        }
        if (dyp2.kem() == 2) {
            JCheckBox jCheckBox = new JCheckBox();
            Boolean bl = (Boolean)object2;
            jCheckBox.setSelected(bl);
            jCheckBox.addActionListener(new pal(this));
            return jCheckBox;
        }
        if (dyp2.kem() == 8) {
            SFColorRGBA sFColorRGBA = (SFColorRGBA)object2;
            if (sFColorRGBA == null) {
                sFColorRGBA = new SFColorRGBA(1, 1, 1, 1);
            }
            pba pba2 = new pba(this, sFColorRGBA);
            pba2.aah(new pam(this));
            return pba2;
        }
        if (dyp2.kem() == 9) {
            if (!(object2 instanceof SFVector3)) {
                nhv.aav(5, this.getClass().getName(), "createControlForField() : value is no vector3 !!");
                return null;
            }
            SFVector3 sFVector3 = (SFVector3)object2;
            pbl pbl2 = new pbl(this, sFVector3);
            pbl2.aah(new pan(this));
            return pbl2;
        }
        nhv.aav(5, this.getClass().getName(), "createControlForField() : unhandled field type " + dyp2.getName());
        return null;
    }

    Object tvo() {
        if (this.bzfr != null) {
            return this.bzfr.tvy() == null ? this.bzfr.tvz() : this.bzfr.tvy();
        }
        return null;
    }

    void aen(Object object) {
        if (!(object instanceof pba)) {
            nhv.aav(5, this.getClass().getName(), "updateFromColorControl() : source is not ana instance of ColorControl");
            return;
        }
        pba pba2 = (pba)object;
        dyp dyp2 = this.aaa(pba2);
        SFColorRGBA sFColorRGBA = pba2.tvu();
        mxp.aaa(dyp2, this.tvo(), sFColorRGBA);
        this.tvh();
    }

    void aeo(Object object) {
        assert (object instanceof JCheckBox);
        JCheckBox jCheckBox = (JCheckBox)object;
        dyp dyp2 = this.aaa(jCheckBox);
        boolean bl = jCheckBox.isSelected();
        mxp.aaa(dyp2, this.tvo(), bl);
        this.tvh();
    }

    void aep(Object object) {
        if (!(object instanceof pbf)) {
            nhv.aav(5, this.getClass().getName(), "updateFromNumberControl() : source is no a number control " + String.valueOf(object));
            return;
        }
        pbf pbf2 = (pbf)object;
        dyp dyp2 = this.aaa(pbf2);
        if (dyp2 == null) {
            nhv.aav(5, this.getClass().getName(), "updateFromNumberControl() : field is null");
            return;
        }
        mxp.aaa(dyp2, this.tvo(), pbf2.anl());
        this.tvh();
    }

    void aeq(Object object) {
        if (!(object instanceof pbl)) {
            nhv.aav(5, this.getClass().getName(), "updateFromVec3Control() : not a vec3 control ");
            return;
        }
        pbl pbl2 = (pbl)object;
        dyp dyp2 = this.aaa(pbl2);
        if (dyp2 == null) {
            nhv.aav(5, this.getClass().getName(), "updateFromVec3Control() : field wsa not found for control " + String.valueOf(pbl2));
            return;
        }
        SFVector3 sFVector3 = pbl2.jel();
        mxp.aaa(dyp2, this.tvo(), sFVector3);
        this.tvh();
    }

    void aer(Object object) {
        if (!(object instanceof JTextField)) {
            nhv.aav(5, this.getClass().getName(), "updateFromTextField() : source is not instance of JTextField");
            return;
        }
        JTextField jTextField = (JTextField)object;
        dyp dyp2 = this.aaa(jTextField);
        if (dyp2 == null) {
            nhv.aav(5, this.getClass().getName(), "updateFromTextField() : Field is null for control " + String.valueOf(jTextField));
            return;
        }
        String string = jTextField.getText();
        mxp.aaa(dyp2, this.tvo(), string);
        this.tvh();
    }

    private dyp aaa(JComponent jComponent) {
        dyl dyl2 = (dyl)SFGamelogicInfo.scn().get(this.bzfr.acj());
        if (dyl2 == null) {
            nhv.aav(5, this.getClass().getName(), "getFieldFromControl() : class Info for special effect " + String.valueOf(this.bzfr) + "is null");
            return null;
        }
        Integer n = (Integer)this.bzfs.get(jComponent);
        if (n == null) {
            nhv.aav(5, this.getClass().getName(), "getFieldFromControl() : field not found for control " + jComponent.toString());
            return null;
        }
        dyp dyp2 = dyl2.kel()[n];
        return dyp2;
    }

    public void tvp() {
        if (this.btwx == null) {
            JOptionPane.showMessageDialog(this, "no special effect selected");
            return;
        }
        hhb hhb2 = (hhb)this.bwdk.aac(4117);
        hhb2.bfa(net.boyu);
        hhb2.aal(net.boyu);
        hhb2.ahc(-2.0);
        hhb2.ahr(this.bzfz.jel());
        hhb2.bea(this.acji);
        hhb2.ahq(this.bzga.jel());
        int n = SFSpecialEffectConstants.ago(this.btwx);
        hhb2.cwf(n);
        this.bwdk.aaa(hhb2);
    }

    public void tvq() {
        if (this.btwx == null) {
            JOptionPane.showMessageDialog(this, "no special effect selected");
            return;
        }
        hhb hhb2 = (hhb)this.bwdk.aac(4117);
        hhb2.bfa(net.boyu);
        hhb2.aal(net.boyu);
        int n = SFSpecialEffectConstants.ago(this.btwx);
        SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)SFGamelogicInfo.jde().get(n);
        float f = 15.0f;
        if (sFSpecialEffect.getDuration() != -2.0) {
            f = (float)sFSpecialEffect.getDuration();
        }
        hhb2.ahc(f);
        hhb2.ahr(this.bzga.jel());
        hhb2.baj(true);
        hhb2.bai(this.akvd);
        hhb2.bea(this.acji);
        if (this.bzfm == null) {
            hhb2.bjx(this.acji);
        } else {
            hhb2.bjx(this.bzfm);
        }
        hhb2.setSourceRotation(new nir(this.bzfy.jel()));
        if (this.akvd) {
            Float f2 = null;
            try {
                f2 = Float.valueOf(this.bzfx.getText());
            }
            catch (NumberFormatException numberFormatException) {
                f2 = Float.valueOf(15.0f);
                nhv.aav(5, this.getClass().getName(), "playEffect() : Invalid velocity specified reverting to 15");
            }
            hhb2.setVelocity(f2.floatValue());
        }
        hhb2.ahq(this.bzfz.jel());
        hhb2.cwf(n);
        this.bwdk.aaa(hhb2);
    }

    private JPanel tvr() {
        JPanel jPanel = new JPanel(new BorderLayout());
        pao pao2 = new pao(this);
        JList jList = new JList(pao2);
        JScrollPane jScrollPane = new JScrollPane(jList);
        jPanel.add((Component)jScrollPane, "Center");
        JPanel jPanel2 = new JPanel(new FlowLayout());
        JButton jButton = new JButton("Add Bounds");
        jButton.addActionListener(new pap(this, jList));
        JButton jButton2 = new JButton("Remove Bounds");
        jButton2.addActionListener(new pas(this, jList));
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        jPanel.add((Component)jPanel2, "South");
        jPanel.setBorder(BorderFactory.createTitledBorder("Slider Min/Max Values"));
        return jPanel;
    }

    private void tvs() {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(NativeClassLoader.Instance);
        xStream.omitField(pbk.class, "this$0");
        String string = "";
        try {
            string = lqq.bez(this.bzgh);
        }
        catch (FileNotFoundException fileNotFoundException) {
            nhv.aav(5, this.getClass().getName(), "loadValueRanges() : failed to load " + this.bzgh + fileNotFoundException.getMessage());
            return;
        }
        catch (IOException iOException) {
            nhv.aav(5, this.getClass().getName(), "loadValueRanges() : error loading " + this.bzgh + iOException.getMessage());
            return;
        }
        Object object = xStream.fromXML(string);
        if (object == null || !(object instanceof Vector)) {
            nhv.aav(5, this.getClass().getName(), "saveValueRanges() : failed to load value ranges from xml file ");
            return;
        }
        this.bzfw = (Vector)object;
    }

    void tvt() {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(NativeClassLoader.Instance);
        xStream.allowTypes(new Class[]{pbk.class});
        xStream.omitField(pbk.class, "this$0");
        String string = xStream.toXML(this.bzfw);
        lqq.aab(new lqo(this.bzgh), string);
    }
}

