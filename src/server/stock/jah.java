// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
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
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants$EAtomParameterFloat;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants$EAtomParameterVector;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants$EInterpolationType;
import spenefett.gamelogic.framework.object.specialeffect.components.SFSpecialEffectComponent;
import spenefett.gamelogic.framework.object.specialeffect.components.SFSpecialEffectComponentFactory;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectFactory;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class jah
extends dqj {
    private frh fx = null;
    private Dimension dP = new Dimension(1000, 950);
    private JTable jsm = null;
    private JButton jsn = new JButton("Place Effect");
    private JButton jso = new JButton("Set StartPoint");
    private JButton jsp = new JButton("Set EndPoint");
    private JButton jsq = new JButton("Set TargetGUID");
    private asa[] fcU;
    private SFGUID aaC = null;
    private SFGUID jsr = null;
    private Vector jss = new Vector();
    private JTree jst = null;
    private DefaultMutableTreeNode dIa = new DefaultMutableTreeNode();
    private JPanel jsu = null;
    private cl jsv = null;
    private Map jsw = kvs.cgz();
    private String jsx = null;
    private JTextField jsy = null;
    private JTextField jsz = null;
    private Object jsA = null;
    private boolean jsB = false;
    private avq eBu = new avq(false);
    private Vector jsC = new Vector();
    private JTextField jsD = null;
    private dab jsE = null;
    private dab jsF = null;
    private dab jsG = null;
    private List jsH = new ArrayList();
    private JList jsI = null;
    private JButton alM = null;
    private static String jsJ = "";
    private JLabel jsK = null;
    private ImageIcon jsL = null;
    String jsM = "";
    final String jsN = hip.igT + "xml-files/" + "worldbuilder" + "/" + "value_ranges.xml";

    public jah() {
        super(false);
        this.setClosable(true);
        this.setTitle("Special Effects Editor");
        this.bNw();
        this.bNb();
        this.bX();
        this.setPreferredSize(this.dP);
        this.setMinimumSize(this.dP);
        this.setSize(this.dP);
        this.pack();
        this.bq("");
    }

    private void bq(String string) {
        this.jss.clear();
        String string2 = string.toLowerCase();
        for (int i2 = 0; i2 < this.fcU.length; ++i2) {
            if (!this.fcU[i2].getName().toLowerCase().contains(string2)) continue;
            this.jss.add(i2);
        }
        this.jsm.updateUI();
        if (this.jsK != null) {
            this.jsK.setText("Effect Count:" + this.jss.size());
        }
    }

    private void bNb() {
        ArrayList arrayList = kvs.cgy();
        for (Object v2 : hsj.bvM().values()) {
            if (!(v2 instanceof String)) continue;
            arrayList.add(new asa((String)v2, false));
        }
        Collections.sort(arrayList);
        this.fcU = new asa[arrayList.size()];
        arrayList.toArray(this.fcU);
    }

    private void oW(String string) {
        if (JOptionPane.showConfirmDialog(this, "Are you sure you want to rename " + this.jsx + " to " + string, "Question", 0) == 1) {
            return;
        }
        if (lut.Q(string) != -1) {
            JOptionPane.showMessageDialog(this, "There already exists an Effect named " + string);
            return;
        }
        int n2 = lut.Q(this.jsx);
        if (n2 == -1) {
            dkh.c(5, this.getClass().getName(), "updateSpecialEffectName() : Old Special effect name " + this.jsx + " does not seem to exist. proceeding with rename however");
        }
        lut.I(this.jsx, n2);
        int n3 = lut.sl(string);
        SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)hsj.bvN().get(n2);
        sFSpecialEffect.setSpecialEffectType(n3);
        hsj.bvN().remove(n2);
        hsj.bvN().put(n3, sFSpecialEffect);
        this.jsx = string;
        this.bNb();
        this.bq(this.jsz.getText());
    }

    private JPanel bNc() {
        JTextField jTextField;
        JPanel jPanel = new JPanel(new BorderLayout());
        jPanel.setMinimumSize(new Dimension(200, 150));
        jPanel.setBorder(BorderFactory.createTitledBorder("Special Effect Editor..."));
        this.jsy = jTextField = new JTextField();
        jTextField.setPreferredSize(new Dimension(250, 20));
        JButton jButton = new JButton("Rename");
        jButton.addActionListener(new ibp(this));
        JPanel jPanel2 = new JPanel(new FlowLayout(0));
        jPanel2.add(jTextField);
        jPanel2.add(jButton);
        JTree jTree = new JTree(this.dIa);
        ibm ibm2 = new ibm(this);
        jTree.setCellRenderer(ibm2);
        this.jst = jTree;
        JScrollPane jScrollPane = new JScrollPane(jTree);
        jTree.getSelectionModel().addTreeSelectionListener(new ibn(this));
        JPanel jPanel3 = new JPanel(new FlowLayout(0));
        JButton jButton2 = new JButton("Add Class");
        jButton2.addActionListener(new ibj(this));
        JButton jButton3 = new JButton("Add Component");
        jButton3.addActionListener(new ibl(this));
        JButton jButton4 = new JButton("Remove");
        jButton4.addActionListener(new iee(this));
        JButton jButton5 = new JButton("Copy");
        jButton5.addActionListener(new ied(this));
        JButton jButton6 = new JButton("Paste");
        jButton6.addActionListener(new ieh(this));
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

    private void bNd() {
        if (this.jst.getSelectionPath() == null) {
            JOptionPane.showMessageDialog(this, "no node selected to be copied ");
            return;
        }
        DefaultMutableTreeNode defaultMutableTreeNode = (DefaultMutableTreeNode)this.jst.getSelectionPath().getLastPathComponent();
        cl cl2 = (cl)defaultMutableTreeNode.getUserObject();
        if (cl2 != null) {
            this.jsA = cl2.aY() != null ? cl2.aY().createCopy() : cl2.aZ().createCopy();
        }
    }

    private void bNe() {
        if (this.jsA != null) {
            if (this.jst.getSelectionPath() == null) {
                return;
            }
            Object object = this.jst.getSelectionPath().getLastPathComponent();
            if (object == null) {
                JOptionPane.showMessageDialog(this, "no parent node selected.");
                return;
            }
            DefaultMutableTreeNode defaultMutableTreeNode = (DefaultMutableTreeNode)object;
            cl cl2 = (cl)defaultMutableTreeNode.getUserObject();
            if (cl2 == null) {
                return;
            }
            SFSpecialEffect sFSpecialEffect = cl2.aY();
            if (sFSpecialEffect == null) {
                return;
            }
            if (this.jsA instanceof SFSpecialEffect) {
                if (sFSpecialEffect.getContainerManager() == null) {
                    sFSpecialEffect.setContainerManager(new jsp());
                }
                SFSpecialEffect sFSpecialEffect2 = (SFSpecialEffect)this.jsA;
                SFSpecialEffect sFSpecialEffect3 = sFSpecialEffect2.createCopy();
                sFSpecialEffect3.setEffectInstanceID(sFSpecialEffect.getContainerManager().bUj());
                sFSpecialEffect.getContainerManager().e(sFSpecialEffect3);
            } else if (this.jsA instanceof SFSpecialEffectComponent) {
                SFSpecialEffectComponent sFSpecialEffectComponent = (SFSpecialEffectComponent)this.jsA;
                sFSpecialEffect.addComponent(sFSpecialEffectComponent.createCopy());
            }
            defaultMutableTreeNode.removeAllChildren();
            this.a(sFSpecialEffect, defaultMutableTreeNode);
            this.jst.updateUI();
            this.bNl();
        } else {
            JOptionPane.showMessageDialog(this, "Clipboard is empty");
        }
    }

    private void bNf() {
        TreePath treePath = this.jst.getSelectionPath();
        if (treePath == null) {
            JOptionPane.showInternalMessageDialog(this, "no class selected to be removed");
            return;
        }
        DefaultMutableTreeNode defaultMutableTreeNode = (DefaultMutableTreeNode)treePath.getLastPathComponent();
        if (defaultMutableTreeNode == this.dIa) {
            JOptionPane.showInternalMessageDialog(this, "Hey. You cannot remove root effect class. Delete the effect if you want or wait for the ChangeClass feature!!");
            return;
        }
        DefaultMutableTreeNode defaultMutableTreeNode2 = (DefaultMutableTreeNode)defaultMutableTreeNode.getParent();
        defaultMutableTreeNode2.remove(defaultMutableTreeNode);
        cl cl2 = (cl)defaultMutableTreeNode.getUserObject();
        SFSpecialEffect sFSpecialEffect = ((cl)defaultMutableTreeNode2.getUserObject()).aY();
        if (cl2.aY() != null) {
            SFSpecialEffect sFSpecialEffect2 = cl2.aY();
            sFSpecialEffect.getContainerManager().f(sFSpecialEffect2);
        } else {
            SFSpecialEffectComponent sFSpecialEffectComponent = cl2.aZ();
            sFSpecialEffect.removeComponent(sFSpecialEffectComponent);
        }
        this.jst.updateUI();
        this.bNl();
        this.jst.setSelectionRow(0);
    }

    private void bNg() {
        String string = this.mQ(true);
        if (string == null) {
            return;
        }
        short s2 = lut.sj(string);
        if (s2 == -1) {
            dkh.c(5, this.getClass().getName(), "createEffectClass() : failed to find class" + string);
            return;
        }
        DefaultMutableTreeNode defaultMutableTreeNode = this.bNh();
        if (defaultMutableTreeNode.getUserObject() == null) {
            return;
        }
        cl cl2 = (cl)defaultMutableTreeNode.getUserObject();
        if (cl2.aY() == null) {
            return;
        }
        SFSpecialEffectComponent sFSpecialEffectComponent = SFSpecialEffectComponentFactory.createSpecialEffectComponent(s2);
        cl2.aY().addComponent(sFSpecialEffectComponent);
        DefaultMutableTreeNode defaultMutableTreeNode2 = new DefaultMutableTreeNode(new cl(this, sFSpecialEffectComponent));
        defaultMutableTreeNode.add(defaultMutableTreeNode2);
        this.jst.updateUI();
        this.bNl();
    }

    DefaultMutableTreeNode bNh() {
        TreePath treePath = this.jst.getSelectionPath();
        DefaultMutableTreeNode defaultMutableTreeNode = null;
        if (treePath == null) {
            defaultMutableTreeNode = this.dIa;
        } else {
            defaultMutableTreeNode = (DefaultMutableTreeNode)treePath.getLastPathComponent();
            if (defaultMutableTreeNode == null) {
                defaultMutableTreeNode = this.dIa;
            }
        }
        return defaultMutableTreeNode;
    }

    private void bNi() {
        String string = this.mQ(false);
        string = this.jsM;
        if (string == null || string.length() == 0) {
            return;
        }
        SFSpecialEffectFactory sFSpecialEffectFactory = new SFSpecialEffectFactory();
        int n2 = lut.getEffectClassType(string);
        DefaultMutableTreeNode defaultMutableTreeNode = this.bNh();
        cl cl2 = (cl)defaultMutableTreeNode.getUserObject();
        if (cl2 == null) {
            return;
        }
        SFSpecialEffect sFSpecialEffect = cl2.aY();
        if (sFSpecialEffect == null) {
            return;
        }
        SFSpecialEffect sFSpecialEffect2 = sFSpecialEffectFactory.createSpecialEffect(n2);
        sFSpecialEffect2.setSubEffect(true);
        sFSpecialEffect2.setDefaultValues();
        if (sFSpecialEffect.getContainerManager() == null) {
            sFSpecialEffect.setContainerManager(new jsp());
        }
        sFSpecialEffect2.setEffectInstanceID(sFSpecialEffect.getContainerManager().bUj());
        sFSpecialEffect.getContainerManager().e(sFSpecialEffect2);
        defaultMutableTreeNode.add(new DefaultMutableTreeNode(new cl(this, sFSpecialEffect2)));
        this.jst.updateUI();
        this.bNl();
    }

    private JPanel bNj() {
        JPanel jPanel = new JPanel(new FlowLayout(0));
        JButton jButton = new JButton("Load");
        jButton.addActionListener(new ief(this));
        jPanel.add(jButton);
        this.alM = new JButton("Save");
        this.alM.addActionListener(new fte(this));
        if (jsJ == "") {
            this.alM.setEnabled(false);
        } else {
            this.setTitle("Effects Dialog Editing : " + jsJ);
        }
        jPanel.add(this.alM);
        JButton jButton2 = new JButton("Split");
        jButton2.addActionListener(new ftc(this));
        return jPanel;
    }

    private JPanel bNk() {
        JTextField jTextField;
        JTable jTable;
        JPanel jPanel = new JPanel(new BorderLayout());
        jPanel.setBorder(BorderFactory.createTitledBorder("Special Effects..."));
        jPanel.setLayout(new BoxLayout(jPanel, 3));
        this.jsm = jTable = new JTable(new evn(this, null));
        JScrollPane jScrollPane = new JScrollPane(jTable);
        jTable.setSelectionMode(0);
        jTable.getSelectionModel().addListSelectionListener(new ftb(this, jTable));
        jTable.getColumnModel().getColumn(0).setHeaderValue("Special Effects");
        this.jsz = jTextField = new JTextField();
        jTextField.addActionListener(new fsz(this));
        JPanel jPanel2 = new JPanel(new FlowLayout(0));
        JButton jButton = new JButton("Create Effect");
        jButton.addActionListener(new fsy(this));
        JButton jButton2 = new JButton("Delete Effect");
        jButton2.addActionListener(new fsx(this));
        JButton jButton3 = new JButton("Clone");
        jButton3.addActionListener(new fst(this));
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        jPanel2.add(jButton3);
        this.jsK = new JLabel("");
        jPanel2.add(this.jsK);
        fsr fsr2 = new fsr(this);
        this.jsI = new JList(fsr2);
        JScrollPane jScrollPane2 = new JScrollPane(this.jsI);
        this.jsI.addListSelectionListener(new fsq(this));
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

    private void bNl() {
        int n2 = lut.Q(this.jsx);
        if (!this.jsH.contains(n2)) {
            this.jsH.add(n2);
            this.jsI.updateUI();
        }
    }

    private void bNm() {
        if (this.jsv == null) {
            return;
        }
        String string = JOptionPane.showInputDialog(this, "Please enter the name for the cloned effect", this.jsx);
        if (string == null) {
            return;
        }
        if (lut.Q(string) != -1) {
            JOptionPane.showMessageDialog(this, "There already exists an effect named " + string);
            return;
        }
        SFSpecialEffect sFSpecialEffect = this.jsv.aY().createCopy();
        int n2 = lut.sl(string);
        sFSpecialEffect.setSpecialEffectType(n2);
        hsj.bvN().put(n2, sFSpecialEffect);
        this.bNb();
        this.bq(this.jsz.getText());
    }

    private void bNn() {
        String string = JOptionPane.showInputDialog(this, (Object)"Please specify the special effect's name");
        if (string == null || string.trim() == "") {
            return;
        }
        if (lut.sm(string)) {
            dkh.c(5, "SFXMLSpecialEffectTreeView.AddNode", "actionPerformed() There already exists a specialeffect with the name='" + string + "'");
            JOptionPane.showMessageDialog(this, "There already exists a special effect with the name " + string);
            return;
        }
        String string2 = this.mQ(false);
        if (string2 == null) {
            return;
        }
        if (!hsj.bvZ().containsKey(string2)) {
            dkh.c(5, "SFXMLSpecialEffectTreeView.AddNode", "actionPerformed() EffectClass '" + string2 + "' has not been reflected.");
            JOptionPane.showMessageDialog(this, "There already exists a special effect with the name " + this.jsx);
            return;
        }
        int n2 = lut.sl(string);
        SFSpecialEffectFactory sFSpecialEffectFactory = new SFSpecialEffectFactory();
        int n3 = lut.getEffectClassType(string2);
        SFSpecialEffect sFSpecialEffect = sFSpecialEffectFactory.createSpecialEffect(n3);
        sFSpecialEffect.setDefaultValues();
        sFSpecialEffect.setSpecialEffectType(n2);
        hsj.bvN().put(sFSpecialEffect.getSpecialEffectType(), sFSpecialEffect);
        this.bNb();
        this.bq(this.jsz.getText());
        this.j(sFSpecialEffect.getSpecialEffectType());
        this.bNl();
    }

    private void a(SFSpecialEffect sFSpecialEffect, DefaultMutableTreeNode defaultMutableTreeNode) {
        defaultMutableTreeNode.setUserObject(new cl(this, sFSpecialEffect));
        jsp jsp2 = sFSpecialEffect.getContainerManager();
        if (jsp2 != null) {
            for (SFSpecialEffect sFSpecialEffect2 : jsp2.bUg()) {
                DefaultMutableTreeNode defaultMutableTreeNode2 = new DefaultMutableTreeNode();
                defaultMutableTreeNode.add(defaultMutableTreeNode2);
                this.a(sFSpecialEffect2, defaultMutableTreeNode2);
            }
        }
        if (sFSpecialEffect.getComponents() != null) {
            for (SFSpecialEffectComponent sFSpecialEffectComponent : sFSpecialEffect.getComponents()) {
                DefaultMutableTreeNode defaultMutableTreeNode3 = new DefaultMutableTreeNode(new cl(this, sFSpecialEffectComponent));
                defaultMutableTreeNode.add(defaultMutableTreeNode3);
            }
        }
    }

    private void bNo() {
        if (JOptionPane.showConfirmDialog(this, "Are you sure you want to delete " + this.jsx) == 0) {
            Integer n2 = (Integer)hsj.bvM().get(this.jsx);
            if (n2 == null) {
                JOptionPane.showMessageDialog(this, "Failed to find special effect in the type map");
                return;
            }
            this.jsH.remove(n2);
            this.jsI.updateUI();
            SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)hsj.bvN().get(n2);
            hsj.bvN().remove(n2);
            lut.I(this.jsx, n2);
            this.bNb();
            this.bq(this.jsz.getText());
            this.j(-1);
            this.jsu.removeAll();
            this.jsu.updateUI();
        }
    }

    int EG(int n2) {
        if (n2 < 0 || n2 >= this.jss.size()) {
            return -1;
        }
        return (Integer)this.jss.get(n2);
    }

    private void j(Integer n2) {
        this.jst.clearSelection();
        this.dIa.removeAllChildren();
        this.jsx = "";
        this.jsy.setText(this.jsx);
        this.dIa.setUserObject(null);
        if (n2 == -1) {
            this.jst.updateUI();
            return;
        }
        this.jsx = lut.N(n2);
        if (this.jsx == null) {
            return;
        }
        this.jsy.setText(this.jsx);
        SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)hsj.bvN().get(n2);
        if (sFSpecialEffect == null) {
            dkh.c(5, this.getClass().getName(), "displayEffect() :Failed to get special effect object " + this.jsx + " with type " + n2);
            JOptionPane.showMessageDialog(this, "Failed to get special effect object " + this.jsx + " with type " + n2);
            return;
        }
        this.a(sFSpecialEffect, this.dIa);
        this.jst.updateUI();
        this.jst.setSelectionRow(0);
    }

    private JPanel bNp() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("Effect placement..."));
        jPanel.setLayout(new BoxLayout(jPanel, 3));
        JPanel jPanel2 = new JPanel(new FlowLayout(0));
        this.jsF = new dab(this, act.agL);
        this.jsG = new dab(this, act.agL);
        this.jsE = new dab(this, new SFVector3(0.1, 0.0, 0.0));
        JButton jButton = new JButton("SetSourcePos");
        jButton.addActionListener(new fso(this));
        JButton jButton2 = new JButton("SetTargetPos");
        jButton2.addActionListener(new fry(this));
        jPanel2.add(jButton);
        jPanel2.add(this.jsF);
        jPanel2.add(jButton2);
        jPanel2.add(this.jsG);
        JCheckBox jCheckBox = new JCheckBox("Create Trajectory");
        jCheckBox.addActionListener(new frx(this, jCheckBox));
        this.jsD = new JTextField("15.00");
        this.jsD.setPreferredSize(new Dimension(50, 18));
        JPanel jPanel3 = new JPanel(new FlowLayout(0));
        jPanel3.add(jCheckBox);
        jPanel3.add(new JLabel("Velocity:"));
        jPanel3.add(this.jsD);
        jPanel3.add(new JLabel("SourceRotation"));
        jPanel3.add(this.jsE);
        JPanel jPanel4 = new JPanel(new FlowLayout(0));
        this.jsn.addActionListener(new fsa(this));
        this.jsq.addActionListener(new frz(this));
        JButton jButton3 = new JButton("Play(F12)");
        jButton3.addActionListener(new frr(this));
        JButton jButton4 = new JButton("Place Target");
        jButton4.addActionListener(new frq(this));
        JButton jButton5 = new JButton("Set Source");
        jButton5.addActionListener(new frv(this));
        jPanel4.add(jButton4);
        jPanel4.add(this.jsq);
        jPanel4.add(jButton5);
        jPanel4.add(this.jsn);
        jPanel4.add(jButton3);
        jPanel.add(jPanel2);
        jPanel.add(jPanel3);
        jPanel.add(jPanel4);
        return jPanel;
    }

    void bNq() {
        igg igg2 = (igg)this.eBu.a("npc_mahirim_m_guard_01.xml", SFMeshObjectConstants$MeshTypes.GENERIC_ANIMATED_MESH);
        if (igg2 == null) {
            return;
        }
        igg2.setGUID(this.fx.DT());
        SFVector3 sFVector3 = act.agL.createCopy();
        sFVector3.add(new SFVector3(0.0, -1.6, 5.0));
        igg2.setPosition(sFVector3);
        igg2.setRotation(new jei(0.0f, 0.0f, 0.0f));
        jlp jlp2 = (jlp)this.fx.g(4124);
        jlp2.hD(bvd.cVT);
        jlp2.jKb = igg2;
        this.fx.a(jlp2);
        this.aaC = igg2.getGUID();
    }

    private void bX() {
        this.jsu = new JPanel();
        BoxLayout boxLayout = new BoxLayout(this.jsu, 1);
        this.jsu.setLayout(boxLayout);
        this.jsu.setBorder(BorderFactory.createTitledBorder("Special Effect Class Parameters..."));
        JScrollPane jScrollPane = new JScrollPane(this.jsu);
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = this.bNj();
        JPanel jPanel3 = this.bNk();
        JPanel jPanel4 = new JPanel(new BorderLayout());
        jPanel4.add((Component)jPanel2, "North");
        jPanel4.add((Component)jPanel3, "Center");
        jPanel.add((Component)jPanel4, "North");
        jPanel.add((Component)this.bNc(), "Center");
        JPanel jPanel5 = new JPanel(new FlowLayout(0));
        jPanel5.add(this.bNv());
        jPanel5.add(this.bNp());
        this.ezQ.add((Component)jPanel5, "South");
        this.ezQ.add((Component)jPanel, "West");
        this.ezQ.add((Component)jScrollPane, "Center");
    }

    private void bNr() {
        this.bNt();
    }

    public final void a(frh frh2) {
        this.fx = frh2;
    }

    private String mQ(boolean bl2) {
        frh frh2 = this.fx;
        JDialog jDialog = new JDialog((Frame)frh2, true);
        if (!bl2) {
            jDialog.setTitle("Please Choose Special Effect Class");
        } else {
            jDialog.setTitle("Please Choose Component Class");
        }
        jDialog.setSize(new Dimension(300, 700));
        JPanel jPanel = new JPanel(new BorderLayout());
        Vector<String> vector = new Vector<String>();
        if (bl2) {
            for (String string : lut.cqZ()) {
                vector.add(string);
            }
        } else {
            for (String string : lut.cra()) {
                vector.add(string);
            }
        }
        Collections.sort(vector);
        JList jList = new JList(vector);
        JScrollPane jScrollPane = new JScrollPane(jList);
        JPanel jPanel2 = new JPanel(new FlowLayout(1));
        JButton jButton = new JButton("Ok");
        jButton.addActionListener(new fru(this, jList, jDialog));
        JButton jButton2 = new JButton("Cancel");
        jButton2.addActionListener(new frn(this, jDialog));
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        jPanel.add((Component)jScrollPane, "Center");
        jPanel.add((Component)jPanel2, "South");
        jDialog.add(jPanel);
        this.jsM = "";
        jDialog.setVisible(true);
        return (String)jList.getSelectedValue();
    }

    void a(cl cl2) {
        String string = this.jsx + " : " + cl2.toString();
        this.jsu.setBorder(BorderFactory.createTitledBorder(string));
        bqk bqk2 = (bqk)hsj.bvZ().get(cl2.getClassName());
        this.jsv = cl2;
        this.jsu.removeAll();
        this.jsw.clear();
        int n2 = 0;
        for (gor gor2 : bqk2.Vh()) {
            JComponent jComponent;
            String string2 = gor2.getName();
            JLabel jLabel = new JLabel(string2);
            JPanel jPanel = new JPanel(new FlowLayout(0));
            jPanel.add(jLabel);
            Object object = cl2.aY();
            if (object == null) {
                object = cl2.aZ();
            }
            if ((jComponent = this.b(gor2, object)) != null) {
                jPanel.add(jComponent);
            }
            this.jsw.put(jComponent, n2);
            ++n2;
            this.jsu.add(jPanel);
        }
        this.jsu.updateUI();
    }

    private JComponent b(gor gor2, Object object) {
        Object object2 = hcr.a(gor2, object);
        if (gor2.vp() == 10) {
            JTextField jTextField = new JTextField();
            if (object2 != null) {
                jTextField.setText(object2.toString());
            }
            jTextField.setPreferredSize(new Dimension(300, 20));
            jTextField.addActionListener(new frm(this));
            jTextField.addFocusListener(new fut(this));
            return jTextField;
        }
        if (gor2.vp() == 6 || gor2.vp() == 5 || gor2.vp() == 3 || gor2.vp() == 7) {
            dlg dlg2 = null;
            if (gor2.getName().startsWith("AtomParameterFloat")) {
                dlg2 = new dlg(this, (Object[])SFSpecialEffectConstants$EAtomParameterFloat.values(), gor2);
                dlg2.setMaximumRowCount(SFSpecialEffectConstants$EAtomParameterFloat.values().length);
            } else if (gor2.getName().startsWith("AtomParameterVector")) {
                dlg2 = new dlg(this, (Object[])SFSpecialEffectConstants$EAtomParameterVector.values(), gor2);
                dlg2.setMaximumRowCount(SFSpecialEffectConstants$EAtomParameterVector.values().length);
            } else if (gor2.getName().startsWith("InterpolationType")) {
                dlg2 = new dlg(this, (Object[])SFSpecialEffectConstants$EInterpolationType.values(), gor2);
                dlg2.setMaximumRowCount(SFSpecialEffectConstants$EInterpolationType.values().length);
            }
            if (dlg2 != null) {
                dlg2.setSelectedIndex((Integer)object2);
                dlg2.addActionListener(new fuw(this));
                return dlg2;
            }
            Double d2 = -15.0;
            Double d3 = 15.0;
            for (bnc bnc2 : this.jsC) {
                if (!bnc2.cFj.equalsIgnoreCase(gor2.getName())) continue;
                d2 = bnc2.cFk;
                d3 = bnc2.cFl;
                break;
            }
            brj brj2 = new brj(this, object2, d2, d3);
            brj2.addActionListener(new fuz(this));
            return brj2;
        }
        if (gor2.vp() == 2) {
            JCheckBox jCheckBox = new JCheckBox();
            Boolean bl2 = (Boolean)object2;
            jCheckBox.setSelected(bl2);
            jCheckBox.addActionListener(new fuu(this));
            return jCheckBox;
        }
        if (gor2.vp() == 8) {
            SFColorRGBA sFColorRGBA = (SFColorRGBA)object2;
            if (sFColorRGBA == null) {
                sFColorRGBA = new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f);
            }
            atz atz2 = new atz(this, sFColorRGBA);
            atz2.addActionListener(new fuv(this));
            return atz2;
        }
        if (gor2.vp() == 9) {
            if (!(object2 instanceof SFVector3)) {
                dkh.c(5, this.getClass().getName(), "createControlForField() : value is no vector3 !!");
                return null;
            }
            SFVector3 sFVector3 = (SFVector3)object2;
            dab dab2 = new dab(this, sFVector3);
            dab2.addActionListener(new fvc(this));
            return dab2;
        }
        dkh.c(5, this.getClass().getName(), "createControlForField() : unhandled field type " + gor2.getName());
        return null;
    }

    Object bNs() {
        if (this.jsv != null) {
            return this.jsv.aY() == null ? this.jsv.aZ() : this.jsv.aY();
        }
        return null;
    }

    private void an(Object object) {
        if (!(object instanceof atz)) {
            dkh.c(5, this.getClass().getName(), "updateFromColorControl() : source is not ana instance of ColorControl");
            return;
        }
        atz atz2 = (atz)object;
        gor gor2 = this.a(atz2);
        SFColorRGBA sFColorRGBA = atz2.Ej();
        hcr.a(gor2, this.bNs(), sFColorRGBA);
        this.bNl();
    }

    private void ao(Object object) {
        assert (object instanceof JCheckBox);
        JCheckBox jCheckBox = (JCheckBox)object;
        gor gor2 = this.a(jCheckBox);
        boolean bl2 = jCheckBox.isSelected();
        hcr.a(gor2, this.bNs(), bl2);
        this.bNl();
    }

    private void ap(Object object) {
        if (!(object instanceof brj)) {
            dkh.c(5, this.getClass().getName(), "updateFromNumberControl() : source is no a number control " + object);
            return;
        }
        brj brj2 = (brj)object;
        gor gor2 = this.a(brj2);
        if (gor2 == null) {
            dkh.c(5, this.getClass().getName(), "updateFromNumberControl() : field is null");
            return;
        }
        hcr.a(gor2, this.bNs(), brj2.getValue());
        this.bNl();
    }

    private void aq(Object object) {
        if (!(object instanceof dab)) {
            dkh.c(5, this.getClass().getName(), "updateFromVec3Control() : not a vec3 control ");
            return;
        }
        dab dab2 = (dab)object;
        gor gor2 = this.a(dab2);
        if (gor2 == null) {
            dkh.c(5, this.getClass().getName(), "updateFromVec3Control() : field wsa not found for control " + dab2);
            return;
        }
        SFVector3 sFVector3 = dab2.amJ();
        hcr.a(gor2, this.bNs(), sFVector3);
        this.bNl();
    }

    private void ar(Object object) {
        if (!(object instanceof JTextField)) {
            dkh.c(5, this.getClass().getName(), "updateFromTextField() : source is not instance of JTextField");
            return;
        }
        JTextField jTextField = (JTextField)object;
        gor gor2 = this.a(jTextField);
        if (gor2 == null) {
            dkh.c(5, this.getClass().getName(), "updateFromTextField() : Field is null for control " + jTextField);
            return;
        }
        String string = jTextField.getText();
        hcr.a(gor2, this.bNs(), string);
        this.bNl();
    }

    private gor a(JComponent jComponent) {
        bqk bqk2 = (bqk)hsj.bvZ().get(this.jsv.getClassName());
        if (bqk2 == null) {
            dkh.c(5, this.getClass().getName(), "getFieldFromControl() : class Info for special effect " + this.jsv + "is null");
            return null;
        }
        Integer n2 = (Integer)this.jsw.get(jComponent);
        if (n2 == null) {
            dkh.c(5, this.getClass().getName(), "getFieldFromControl() : field not found for control " + jComponent.toString());
            return null;
        }
        gor gor2 = bqk2.Vh()[n2];
        return gor2;
    }

    public void bNt() {
        if (this.jsx == null) {
            JOptionPane.showMessageDialog(this, "no special effect selected");
            return;
        }
        lip lip2 = (lip)this.fx.g(4117);
        lip2.hD(bvd.cVT);
        lip2.l(bvd.cVT);
        lip2.setDuration(-2.0);
        lip2.setTargetPosition(this.jsF.amJ());
        lip2.s(this.aaC);
        lip2.setSourcePosition(this.jsG.amJ());
        int n2 = lut.Q(this.jsx);
        lip2.ab(n2);
        this.fx.a(lip2);
    }

    public void bNu() {
        if (this.jsx == null) {
            JOptionPane.showMessageDialog(this, "no special effect selected");
            return;
        }
        lip lip2 = (lip)this.fx.g(4117);
        lip2.hD(bvd.cVT);
        lip2.l(bvd.cVT);
        int n2 = lut.Q(this.jsx);
        SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)hsj.bvN().get(n2);
        float f2 = 15.0f;
        if (sFSpecialEffect.getDuration() != -2.0) {
            f2 = (float)sFSpecialEffect.getDuration();
        }
        lip2.setDuration(f2);
        lip2.setTargetPosition(this.jsG.amJ());
        lip2.oN(true);
        lip2.oM(this.jsB);
        lip2.s(this.aaC);
        if (this.jsr == null) {
            lip2.mJ(this.aaC);
        } else {
            lip2.mJ(this.jsr);
        }
        lip2.setSourceRotation(new jei(this.jsE.amJ()));
        if (this.jsB) {
            Float f3 = null;
            try {
                f3 = Float.valueOf(this.jsD.getText());
            }
            catch (NumberFormatException numberFormatException) {
                f3 = Float.valueOf(15.0f);
                dkh.c(5, this.getClass().getName(), "playEffect() : Invalid velocity specified reverting to 15");
            }
            lip2.setVelocity(f3.floatValue());
        }
        lip2.setSourcePosition(this.jsF.amJ());
        lip2.ab(n2);
        this.fx.a(lip2);
    }

    private JPanel bNv() {
        JPanel jPanel = new JPanel(new BorderLayout());
        fvd fvd2 = new fvd(this);
        JList jList = new JList(fvd2);
        JScrollPane jScrollPane = new JScrollPane(jList);
        jPanel.add((Component)jScrollPane, "Center");
        JPanel jPanel2 = new JPanel(new FlowLayout());
        JButton jButton = new JButton("Add Bounds");
        jButton.addActionListener(new fva(this, jList));
        JButton jButton2 = new JButton("Remove Bounds");
        jButton2.addActionListener(new fvb(this, jList));
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        jPanel.add((Component)jPanel2, "South");
        jPanel.setBorder(BorderFactory.createTitledBorder("Slider Min/Max Values"));
        return jPanel;
    }

    private void bNw() {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(igi.iQm);
        xStream.omitField(bnc.class, "this$0");
        String string = "";
        try {
            string = kqo.qH(this.jsN);
        }
        catch (FileNotFoundException fileNotFoundException) {
            dkh.c(5, this.getClass().getName(), "loadValueRanges() : failed to load " + this.jsN + fileNotFoundException.getMessage());
            return;
        }
        catch (IOException iOException) {
            dkh.c(5, this.getClass().getName(), "loadValueRanges() : error loading " + this.jsN + iOException.getMessage());
            return;
        }
        Object object = xStream.fromXML(string);
        if (object == null || !(object instanceof Vector)) {
            dkh.c(5, this.getClass().getName(), "saveValueRanges() : failed to load value ranges from xml file ");
            return;
        }
        this.jsC = (Vector)object;
    }

    private void bNx() {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(igi.iQm);
        xStream.omitField(bnc.class, "this$0");
        String string = xStream.toXML(this.jsC);
        kqo.c(new jtz(this.jsN), string);
    }

    static /* synthetic */ Vector a(jah jah2) {
        return jah2.jss;
    }

    static /* synthetic */ asa[] b(jah jah2) {
        return jah2.fcU;
    }

    static /* synthetic */ JTextField c(jah jah2) {
        return jah2.jsy;
    }

    static /* synthetic */ void a(jah jah2, String string) {
        jah2.oW(string);
    }

    static /* synthetic */ ImageIcon d(jah jah2) {
        return jah2.jsL;
    }

    static /* synthetic */ ImageIcon a(jah jah2, ImageIcon imageIcon) {
        jah2.jsL = imageIcon;
        return jah2.jsL;
    }

    static /* synthetic */ void e(jah jah2) {
        jah2.bNi();
    }

    static /* synthetic */ void f(jah jah2) {
        jah2.bNg();
    }

    static /* synthetic */ void g(jah jah2) {
        jah2.bNf();
    }

    static /* synthetic */ void h(jah jah2) {
        jah2.bNd();
    }

    static /* synthetic */ void i(jah jah2) {
        jah2.bNe();
    }

    static /* synthetic */ List j(jah jah2) {
        return jah2.jsH;
    }

    static /* synthetic */ void k(jah jah2) {
        jah2.bNb();
    }

    static /* synthetic */ void b(jah jah2, String string) {
        jah2.bq(string);
    }

    static /* synthetic */ JButton l(jah jah2) {
        return jah2.alM;
    }

    static /* synthetic */ String oX(String string) {
        jsJ = string;
        return jsJ;
    }

    static /* synthetic */ String bNy() {
        return jsJ;
    }

    static /* synthetic */ JList m(jah jah2) {
        return jah2.jsI;
    }

    static /* synthetic */ void a(jah jah2, Integer n2) {
        jah2.j(n2);
    }

    static /* synthetic */ void n(jah jah2) {
        jah2.bNn();
    }

    static /* synthetic */ void o(jah jah2) {
        jah2.bNo();
    }

    static /* synthetic */ void p(jah jah2) {
        jah2.bNm();
    }

    static /* synthetic */ JTable q(jah jah2) {
        return jah2.jsm;
    }

    static /* synthetic */ dab r(jah jah2) {
        return jah2.jsF;
    }

    static /* synthetic */ dab s(jah jah2) {
        return jah2.jsG;
    }

    static /* synthetic */ boolean a(jah jah2, boolean bl2) {
        jah2.jsB = bl2;
        return jah2.jsB;
    }

    static /* synthetic */ void t(jah jah2) {
        jah2.bNr();
    }

    static /* synthetic */ SFGUID a(jah jah2, SFGUID sFGUID) {
        jah2.aaC = sFGUID;
        return jah2.aaC;
    }

    static /* synthetic */ SFGUID b(jah jah2, SFGUID sFGUID) {
        jah2.jsr = sFGUID;
        return jah2.jsr;
    }

    static /* synthetic */ void a(jah jah2, Object object) {
        jah2.ar(object);
    }

    static /* synthetic */ void u(jah jah2) {
        jah2.bNl();
    }

    static /* synthetic */ void b(jah jah2, Object object) {
        jah2.ap(object);
    }

    static /* synthetic */ void c(jah jah2, Object object) {
        jah2.ao(object);
    }

    static /* synthetic */ void d(jah jah2, Object object) {
        jah2.an(object);
    }

    static /* synthetic */ void e(jah jah2, Object object) {
        jah2.aq(object);
    }

    static /* synthetic */ Vector v(jah jah2) {
        return jah2.jsC;
    }

    static /* synthetic */ frh w(jah jah2) {
        return jah2.fx;
    }

    static /* synthetic */ void x(jah jah2) {
        jah2.bNx();
    }
}

