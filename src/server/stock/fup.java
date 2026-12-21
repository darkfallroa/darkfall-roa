// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.util.ArrayList;
import java.util.Map;
import java.util.Vector;
import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.JTextField;
import javax.swing.JToolBar;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.util.SFGUID;
import spenefett.worldbuilder.SFWorldbuilderGlobals$WorldbuilderModes;

public class fup
extends JInternalFrame {
    private static fup gUz = null;
    private SFGUID[] cGJ = null;
    private frh fx = null;
    private JSlider gUA = null;
    private JSlider gUB = null;
    private kmp gUC = new kmp();
    private Vector gUD = null;
    private int gUE = 0;
    private JTextField gUF = null;
    private JCheckBox gUG = null;
    private agr gUH = null;
    private JCheckBox gUI = null;
    private JCheckBox gUJ = null;
    private JCheckBox gUK = null;
    private JList gUL = null;
    private int[] aHq = null;
    private Map cGI = kvs.cgz();
    private JCheckBox gUM = null;
    int cGQ = -1;

    public static fup aWE() {
        return gUz;
    }

    public fup(frh frh2) {
        this.fx = frh2;
        act.agq = SFWorldbuilderGlobals$WorldbuilderModes.TERRAIN_EDIT_MESH;
        this.Tz();
        this.aWF();
        gUz = this;
    }

    public float getRadius() {
        return (float)this.gUA.getValue() / 100.0f;
    }

    public void setRadius(float f2) {
        this.gUA.setValue((int)(f2 * 100.0f));
    }

    public float oL() {
        return (float)this.gUB.getValue() / 100.0f;
    }

    public void an(float f2) {
        this.gUB.setValue((int)(f2 * 100.0f));
    }

    public void bT(float f2) {
        this.gUF.setText(String.valueOf(f2));
        this.Ty();
    }

    public void iF(int n2) {
        if (n2 == -1) {
            return;
        }
        this.gUL.setSelectedIndex(n2);
        this.Ty();
    }

    public void TB() {
        this.gUK.setSelected(!this.gUK.isSelected());
        this.Ty();
    }

    public void iG(int n2) {
        JButton jButton = (JButton)this.gUD.get(n2);
        for (int i2 = 0; i2 < this.gUD.size(); ++i2) {
            JButton jButton2 = (JButton)this.gUD.get(i2);
            jButton2.setSelected(false);
            if (jButton2 != jButton) continue;
            this.gUE = i2;
        }
        jButton.setSelected(true);
        gUz.Ty();
    }

    private void aWF() {
        JComponent jComponent2;
        this.setClosable(true);
        this.setSize(new Dimension(670, 500));
        JToolBar jToolBar = new JToolBar("Terrain Tools...");
        this.gUD = new Vector();
        this.gUD.add(new JButton("Add(A)"));
        this.gUD.add(new JButton("Flatten(F)"));
        this.gUD.add(new JButton("Smooth(S)"));
        this.gUD.add(new JButton("Move(M)"));
        this.gUD.add(new JButton("Set(D)"));
        this.gUD.add(new JButton("Select(U)"));
        for (JComponent jComponent2 : this.gUD) {
            ((AbstractButton)jComponent2).addActionListener(new pe(this));
            jToolBar.add(jComponent2);
        }
        ((JButton)this.gUD.get(0)).setSelected(true);
        this.gUE = 0;
        this.gUA = new JSlider();
        this.gUA.setMinimum(1);
        this.gUA.setMaximum(50000);
        this.gUA.setValue(5000);
        this.gUA.addChangeListener(new or(this));
        JPanel jPanel = new JPanel(new FlowLayout(0));
        jPanel.add(new JLabel("Brush Radius(R):"));
        jPanel.add(this.gUA);
        this.gUB = new JSlider();
        this.gUB.setMinimum(1);
        this.gUB.setMaximum(50);
        this.gUB.setValue(10);
        this.gUB.addChangeListener(new op(this));
        jComponent2 = new JPanel(new FlowLayout(0));
        jComponent2.add(new JLabel("Brush Strength(T):"));
        jComponent2.add(this.gUB);
        this.gUF = new JTextField("0");
        this.gUF.setPreferredSize(new Dimension(50, 18));
        JPanel jPanel2 = new JPanel(new FlowLayout(0));
        jPanel2.add(new JLabel("Height(ALT):"));
        jPanel2.add(this.gUF);
        this.gUF.addActionListener(new ou(this));
        this.gUF.addFocusListener(new os(this));
        this.gUG = new JCheckBox("Absolute Height");
        this.gUG.addActionListener(new oy(this));
        jPanel2.add(this.gUG);
        this.gUI = new JCheckBox("Use Surface Normal");
        this.gUI.addActionListener(new ow(this));
        jPanel2.add(this.gUI);
        this.gUJ = new JCheckBox("Show Light");
        this.gUJ.setSelected(false);
        this.gUJ.addActionListener(new pa(this));
        jPanel2.add(this.gUJ);
        this.gUK = new JCheckBox("Wireframe(W)");
        this.gUK.setSelected(false);
        this.gUK.addActionListener(new oz(this));
        jPanel2.add(this.gUK);
        JButton jButton = new JButton("Save");
        jButton.addActionListener(new eqa(this));
        jPanel2.add(jButton);
        Vector<String> vector = new Vector<String>();
        vector.add("Linear");
        vector.add("Squared");
        vector.add("InvSquared");
        vector.add("Constant");
        this.gUH = new agr(this, null);
        this.gUH.setMaximumSize(new Dimension(100, 100));
        this.gUH.setPreferredSize(new Dimension(100, 100));
        this.gUH.setSize(new Dimension(100, 100));
        JComboBox jComboBox = new JComboBox(vector);
        jComboBox.setMaximumSize(new Dimension(100, 18));
        jComboBox.addActionListener(new eqc(this, jComboBox));
        jComboBox.setSelectedIndex(2);
        JPanel jPanel3 = new JPanel();
        jPanel3.setLayout(new BoxLayout(jPanel3, 3));
        this.add(jPanel3);
        jPanel3.add(jToolBar);
        jPanel3.add(jPanel2);
        jPanel3.add(jPanel);
        jPanel3.add(jComponent2);
        jPanel3.add(this.gUH);
        jPanel3.add(jComboBox);
        JButton jButton2 = new JButton("RecreatePhysics");
        jPanel3.add(jButton2);
        jButton2.addActionListener(new eqb(this));
        JButton jButton3 = new JButton("Fit To Road");
        jPanel3.add(jButton3);
        jButton3.addActionListener(new epw(this));
        jPanel3.add(this.aWG());
        this.addInternalFrameListener(new epv(this));
    }

    private void Tz() {
        String string = "xml/terrain/TerrainMaterials.xml";
        Document document = null;
        try {
            document = jqv.pK(string);
        }
        catch (Exception exception) {
            dkh.c(5, this.getClass().getName(), "parseGlobalMaterials() : error parsing global materials" + exception);
            return;
        }
        NodeList nodeList = document.getElementsByTagName("SFMaterial");
        if (nodeList.getLength() == 0) {
            dkh.c(5, this.getClass().getName(), "parseGlobalMaterials() : no SFMaterial node found ");
            return;
        }
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            Node node;
            Node node2 = nodeList.item(i2);
            Node node3 = node2.getAttributes().getNamedItem("ID");
            Integer n2 = 0;
            if (node3 != null && node3.getNodeValue() != null) {
                n2 = Integer.parseInt(node3.getNodeValue());
            }
            if ((node = jqv.j("Far", node2)) == null) continue;
            Node node4 = node.getAttributes().getNamedItem("Texture");
            if (node4 == null) {
                return;
            }
            String string2 = node4.getNodeValue();
            this.cGI.put(n2, new aoz(string2));
        }
        document.getChildNodes();
    }

    private JPanel aWG() {
        JPanel jPanel = new JPanel();
        jPanel.setLayout(new BoxLayout(jPanel, 1));
        jPanel.setBorder(BorderFactory.createTitledBorder("Material painting..."));
        this.gUL = new JList();
        this.gUL.setModel(new epz(this));
        this.gUL.addListSelectionListener(new epy(this));
        this.gUM = new JCheckBox("Paint Textures Mode ");
        jPanel.add(this.gUM);
        JScrollPane jScrollPane = new JScrollPane(this.gUL);
        jScrollPane.setPreferredSize(new Dimension(400, 570));
        jPanel.add(jScrollPane);
        this.gUM.addActionListener(new eqd(this));
        JButton jButton = new JButton("Change Material");
        jButton.addActionListener(new eqe(this));
        jPanel.add(jButton);
        return jPanel;
    }

    public boolean TD() {
        Vector<String> vector = new Vector<String>();
        Vector<kof> vector2 = new Vector<kof>();
        for (guv guv2 : this.fx.yw().values()) {
            for (kof kof2 : guv2.bky()) {
                String string = kof2.getObjectDescriptionFilename();
                if (!string.contains("terrain/ter") || string.contains("surf") || string.contains("water")) continue;
                vector.add(string);
                vector2.add(kof2);
            }
        }
        if (vector.size() == 0) {
            return false;
        }
        if (vector.size() == 1) {
            this.h((kof)vector2.get(0));
            return true;
        }
        String string = (String)JOptionPane.showInternalInputDialog(this, "Please pick mesh whose palette will be editable.", "Pick pallette mesh", 1, null, vector.toArray(), vector.get(0));
        if (string != null) {
            int n2;
            for (n2 = 0; n2 < vector.size() && !((String)vector.get(n2)).equals(string); ++n2) {
            }
            this.h((kof)vector2.get(n2));
            return true;
        }
        return false;
    }

    public void close() {
        gUz = null;
        this.dispose();
    }

    private void TC() {
        Object object;
        frh frh2 = this.fx;
        JDialog jDialog = new JDialog((Frame)frh2, true);
        jDialog.setTitle("Global Materials");
        jDialog.setSize(new Dimension(300, 700));
        JPanel jPanel = new JPanel(new BorderLayout());
        Vector<String> vector = new Vector<String>();
        for (int i2 = 0; i2 < this.cGI.size(); ++i2) {
            object = (aoz)this.cGI.get(i2);
            if (object != null) {
                vector.add(((aoz)object).DisplayName);
                continue;
            }
            vector.add("error not found");
        }
        JList jList = new JList(vector);
        object = new JScrollPane(jList);
        JPanel jPanel2 = new JPanel(new FlowLayout(1));
        JButton jButton = new JButton("Ok");
        jButton.addActionListener(new eqg(this, jList, jDialog));
        JButton jButton2 = new JButton("Cancel");
        jButton2.addActionListener(new epm(this, jDialog));
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        jPanel.add((Component)object, "Center");
        jPanel.add((Component)jPanel2, "South");
        jDialog.add(jPanel);
        this.cGQ = -1;
        jDialog.setVisible(true);
    }

    public void h(kof kof2) {
        Object object2;
        if (!(kof2 instanceof izh)) {
            dkh.c(5, this.getClass().getName(), "setEditedMesh() : object not a woldmesh object");
        }
        izh izh2 = (izh)kof2;
        ArrayList arrayList = kvs.cgy();
        arrayList.add(izh2.Jr());
        for (Object object2 : this.fx.yw().values()) {
            for (kof kof3 : ((guv)object2).bky()) {
                String string = kof3.getObjectDescriptionFilename();
                if (!string.contains("terrain/ter") || string.contains("surf") || string.contains("water") || SFGUID.equal(izh2.getGUID(), kof3.getGUID())) continue;
                arrayList.add(kof3.getGUID());
            }
        }
        this.cGJ = new SFGUID[arrayList.size()];
        arrayList.toArray(this.cGJ);
        this.setTitle("Terrain Mesh Editor...Currently editing:" + izh2.getObjectDescriptionFilename());
        this.Ty();
        vj vj2 = (vj)this.fx.uk(4103);
        object2 = new epj(this);
        this.fx.a(vj2, (jlq)object2, null);
    }

    private void Ty() {
        if (this.cGJ == null || this.cGJ.length == 0 || this.cGJ[0] == null) {
            dkh.c(5, this.getClass().getName(), "setBrushPropertiesInEngine() : Engine guid is invalid or null. can not send set brush properties request");
            return;
        }
        izi izi2 = (izi)this.fx.uk(4097);
        izi2.Radius = this.getRadius();
        izi2.UR = (float)this.gUB.getValue() / 10.0f;
        izi2.jqi = this.cGJ;
        izi2.jqj = this.gUE;
        Float f2 = Float.valueOf(this.gUF.getText());
        izi2.bqB = f2 == null ? 0.0f : f2.floatValue();
        izi2.jqk = this.gUG.isSelected();
        izi2.avk = this.gUH.vO();
        izi2.jql = this.gUI.isSelected();
        izi2.jqm = this.gUJ.isSelected();
        izi2.sd = this.gUK.isSelected();
        izi2.jqn = this.gUL.getSelectedIndex();
        if (izi2.jqn < 0 || izi2.jqn > 7) {
            izi2.jqn = 0;
        }
        this.fx.a(izi2, null, null);
    }

    static /* synthetic */ Vector a(fup fup2) {
        return fup2.gUD;
    }

    static /* synthetic */ void b(fup fup2) {
        fup2.Ty();
    }

    static /* synthetic */ fup aWH() {
        return gUz;
    }

    static /* synthetic */ frh c(fup fup2) {
        return fup2.fx;
    }

    static /* synthetic */ agr d(fup fup2) {
        return fup2.gUH;
    }

    static /* synthetic */ fup e(fup fup2) {
        gUz = fup2;
        return gUz;
    }

    static /* synthetic */ JSlider f(fup fup2) {
        return fup2.gUA;
    }

    static /* synthetic */ int[] g(fup fup2) {
        return fup2.aHq;
    }

    static /* synthetic */ Map h(fup fup2) {
        return fup2.cGI;
    }

    static /* synthetic */ JCheckBox i(fup fup2) {
        return fup2.gUM;
    }

    static /* synthetic */ int a(fup fup2, int n2) {
        fup2.gUE = n2;
        return fup2.gUE;
    }

    static /* synthetic */ JList j(fup fup2) {
        return fup2.gUL;
    }

    static /* synthetic */ void k(fup fup2) {
        fup2.TC();
    }

    static /* synthetic */ int[] a(fup fup2, int[] nArray) {
        fup2.aHq = nArray;
        return nArray;
    }
}

