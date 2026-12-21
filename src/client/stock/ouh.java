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
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.request.terraineditorrequest.SFTerrainEditorSetBrushRequest;
import spenefett.util.SFGUID;
import spenefett.worldbuilder.SFWorldbuilderGlobals;
import spenefett.worldbuilder.SFWorldbuilderGlobals$WorldbuilderModes;

public class ouh
extends JInternalFrame {
    static ouh bysu = null;
    private SFGUID[] bysv = null;
    nvt bwdk = null;
    JSlider byic = null;
    private JSlider bysw = null;
    private hgg bysx = new hgg();
    Vector bysy = null;
    int bysz = 0;
    private JTextField byta = null;
    private JCheckBox bytb = null;
    ovf bytc = null;
    private JCheckBox bytd = null;
    private JCheckBox bytf = null;
    private JCheckBox bytg = null;
    JList byth = null;
    int[] bmqc = null;
    Map byti = ner.rzk();
    JCheckBox bytj = null;
    int bytk = -1;

    public static ouh trx() {
        return bysu;
    }

    public ouh(nvt nvt2) {
        this.bwdk = nvt2;
        SFWorldbuilderGlobals.bvwl = SFWorldbuilderGlobals$WorldbuilderModes.TERRAIN_EDIT_MESH;
        this.tsa();
        this.tgq();
        bysu = this;
    }

    public float getRadius() {
        return (float)this.byic.getValue() / 100.0f;
    }

    public void setRadius(float f) {
        this.byic.setValue((int)(f * 100.0f));
    }

    public float jff() {
        return (float)this.bysw.getValue() / 100.0f;
    }

    public void anp(float f) {
        this.bysw.setValue((int)(f * 100.0f));
    }

    public void apl(float f) {
        this.byta.setText(String.valueOf(f));
        this.tse();
    }

    public void edb(int n) {
        if (n == -1) {
            return;
        }
        this.byth.setSelectedIndex(n);
        this.tse();
    }

    public void trz() {
        this.bytg.setSelected(!this.bytg.isSelected());
        this.tse();
    }

    public void edc(int n) {
        JButton jButton = (JButton)this.bysy.get(n);
        for (int i = 0; i < this.bysy.size(); ++i) {
            JButton jButton2 = (JButton)this.bysy.get(i);
            jButton2.setSelected(false);
            if (jButton2 != jButton) continue;
            this.bysz = i;
        }
        jButton.setSelected(true);
        bysu.tse();
    }

    private void tgq() {
        JComponent jComponent2;
        this.setClosable(true);
        this.setSize(new Dimension(670, 500));
        JToolBar jToolBar = new JToolBar("Terrain Tools...");
        this.bysy = new Vector();
        this.bysy.add(new JButton("Add(A)"));
        this.bysy.add(new JButton("Flatten(F)"));
        this.bysy.add(new JButton("Smooth(S)"));
        this.bysy.add(new JButton("Move(M)"));
        this.bysy.add(new JButton("Set(D)"));
        this.bysy.add(new JButton("Select(U)"));
        for (JComponent jComponent2 : this.bysy) {
            ((AbstractButton)jComponent2).addActionListener(new oui(this));
            jToolBar.add(jComponent2);
        }
        ((JButton)this.bysy.get(0)).setSelected(true);
        this.bysz = 0;
        this.byic = new JSlider();
        this.byic.setMinimum(1);
        this.byic.setMaximum(50000);
        this.byic.setValue(5000);
        this.byic.addChangeListener(new ouv(this));
        JPanel jPanel = new JPanel(new FlowLayout(0));
        jPanel.add(new JLabel("Brush Radius(R):"));
        jPanel.add(this.byic);
        this.bysw = new JSlider();
        this.bysw.setMinimum(1);
        this.bysw.setMaximum(50);
        this.bysw.setValue(10);
        this.bysw.addChangeListener(new ouy(this));
        jComponent2 = new JPanel(new FlowLayout(0));
        jComponent2.add(new JLabel("Brush Strength(T):"));
        jComponent2.add(this.bysw);
        this.byta = new JTextField("0");
        this.byta.setPreferredSize(new Dimension(50, 18));
        JPanel jPanel2 = new JPanel(new FlowLayout(0));
        jPanel2.add(new JLabel("Height(ALT):"));
        jPanel2.add(this.byta);
        this.byta.addActionListener(new ouz(this));
        this.byta.addFocusListener(new ova(this));
        this.bytb = new JCheckBox("Absolute Height");
        this.bytb.addActionListener(new ovb(this));
        jPanel2.add(this.bytb);
        this.bytd = new JCheckBox("Use Surface Normal");
        this.bytd.addActionListener(new ovc(this));
        jPanel2.add(this.bytd);
        this.bytf = new JCheckBox("Show Light");
        this.bytf.setSelected(false);
        this.bytf.addActionListener(new ovd(this));
        jPanel2.add(this.bytf);
        this.bytg = new JCheckBox("Wireframe(W)");
        this.bytg.setSelected(false);
        this.bytg.addActionListener(new ove(this));
        jPanel2.add(this.bytg);
        JButton jButton = new JButton("Save");
        jButton.addActionListener(new ouj(this));
        jPanel2.add(jButton);
        Vector<String> vector = new Vector<String>();
        vector.add("Linear");
        vector.add("Squared");
        vector.add("InvSquared");
        vector.add("Constant");
        this.bytc = new ovf(this);
        this.bytc.setMaximumSize(new Dimension(100, 100));
        this.bytc.setPreferredSize(new Dimension(100, 100));
        this.bytc.setSize(new Dimension(100, 100));
        JComboBox jComboBox = new JComboBox(vector);
        jComboBox.setMaximumSize(new Dimension(100, 18));
        jComboBox.addActionListener(new ouk(this, jComboBox));
        jComboBox.setSelectedIndex(2);
        JPanel jPanel3 = new JPanel();
        jPanel3.setLayout(new BoxLayout(jPanel3, 3));
        this.add(jPanel3);
        jPanel3.add(jToolBar);
        jPanel3.add(jPanel2);
        jPanel3.add(jPanel);
        jPanel3.add(jComponent2);
        jPanel3.add(this.bytc);
        jPanel3.add(jComboBox);
        JButton jButton2 = new JButton("RecreatePhysics");
        jPanel3.add(jButton2);
        jButton2.addActionListener(new oul(this));
        JButton jButton3 = new JButton("Fit To Road");
        jPanel3.add(jButton3);
        jButton3.addActionListener(new oum(this));
        jPanel3.add(this.tsb());
        this.addInternalFrameListener(new oup(this));
    }

    private void tsa() {
        String string = "xml/terrain/TerrainMaterials.xml";
        Document document = null;
        try {
            document = lrq.bfw(string);
        }
        catch (Exception exception) {
            nhv.aav(5, this.getClass().getName(), "parseGlobalMaterials() : error parsing global materials" + String.valueOf(exception));
            return;
        }
        NodeList nodeList = document.getElementsByTagName("SFMaterial");
        if (nodeList.getLength() == 0) {
            nhv.aav(5, this.getClass().getName(), "parseGlobalMaterials() : no SFMaterial node found ");
            return;
        }
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Node node;
            Node node2 = nodeList.item(i);
            Node node3 = node2.getAttributes().getNamedItem("ID");
            Integer n = 0;
            if (node3 != null && node3.getNodeValue() != null) {
                n = Integer.parseInt(node3.getNodeValue());
            }
            if ((node = lrq.aae("Far", node2)) == null) continue;
            Node node4 = node.getAttributes().getNamedItem("Texture");
            if (node4 == null) {
                return;
            }
            String string2 = node4.getNodeValue();
            this.byti.put(n, new owt(string2));
        }
        document.getChildNodes();
    }

    private JPanel tsb() {
        JPanel jPanel = new JPanel();
        jPanel.setLayout(new BoxLayout(jPanel, 1));
        jPanel.setBorder(BorderFactory.createTitledBorder("Material painting..."));
        this.byth = new JList();
        this.byth.setModel(new ouq(this));
        this.byth.addListSelectionListener(new our(this));
        this.bytj = new JCheckBox("Paint Textures Mode ");
        jPanel.add(this.bytj);
        JScrollPane jScrollPane = new JScrollPane(this.byth);
        jScrollPane.setPreferredSize(new Dimension(400, 570));
        jPanel.add(jScrollPane);
        this.bytj.addActionListener(new ous(this));
        JButton jButton = new JButton("Change Material");
        jButton.addActionListener(new out(this));
        jPanel.add(jButton);
        return jPanel;
    }

    public boolean tsc() {
        Vector<String> vector = new Vector<String>();
        Vector<SFObject> vector2 = new Vector<SFObject>();
        for (dxg dxg2 : this.bwdk.aby().values()) {
            for (SFObject sFObject : dxg2.kbr()) {
                String string = sFObject.getObjectDescriptionFilename();
                if (!string.contains("terrain/ter") || string.contains("surf") || string.contains("water")) continue;
                vector.add(string);
                vector2.add(sFObject);
            }
        }
        if (vector.size() == 0) {
            return false;
        }
        if (vector.size() == 1) {
            this.aax((SFObject)vector2.get(0));
            return true;
        }
        String string = (String)JOptionPane.showInternalInputDialog(this, "Please pick mesh whose palette will be editable.", "Pick pallette mesh", 1, null, vector.toArray(), vector.get(0));
        if (string != null) {
            int n;
            for (n = 0; n < vector.size() && !((String)vector.get(n)).equals(string); ++n) {
            }
            this.aax((SFObject)vector2.get(n));
            return true;
        }
        return false;
    }

    public void close() {
        bysu = null;
        this.dispose();
    }

    void tsd() {
        Object object;
        nvt nvt2 = this.bwdk;
        JDialog jDialog = new JDialog((Frame)nvt2, true);
        jDialog.setTitle("Global Materials");
        jDialog.setSize(new Dimension(300, 700));
        JPanel jPanel = new JPanel(new BorderLayout());
        Vector<String> vector = new Vector<String>();
        for (int i = 0; i < this.byti.size(); ++i) {
            object = (owt)this.byti.get(i);
            if (object != null) {
                vector.add(((owt)object).DisplayName);
                continue;
            }
            vector.add("error not found");
        }
        JList jList = new JList(vector);
        object = new JScrollPane(jList);
        JPanel jPanel2 = new JPanel(new FlowLayout(1));
        JButton jButton = new JButton("Ok");
        jButton.addActionListener(new ouu(this, jList, jDialog));
        JButton jButton2 = new JButton("Cancel");
        jButton2.addActionListener(new ouw(this, jDialog));
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        jPanel.add((Component)object, "Center");
        jPanel.add((Component)jPanel2, "South");
        jDialog.add(jPanel);
        this.bytk = -1;
        jDialog.setVisible(true);
    }

    public void aax(SFObject sFObject) {
        Object object2;
        if (!(sFObject instanceof duw)) {
            nhv.aav(5, this.getClass().getName(), "setEditedMesh() : object not a woldmesh object");
        }
        duw duw2 = (duw)sFObject;
        ArrayList arrayList = ner.rzj();
        arrayList.add(duw2.jst());
        for (Object object2 : this.bwdk.aby().values()) {
            for (SFObject sFObject2 : ((dxg)object2).kbr()) {
                String string = sFObject2.getObjectDescriptionFilename();
                if (!string.contains("terrain/ter") || string.contains("surf") || string.contains("water") || SFGUID.equal(duw2.getGUID(), sFObject2.getGUID())) continue;
                arrayList.add(sFObject2.getGUID());
            }
        }
        this.bysv = new SFGUID[arrayList.size()];
        arrayList.toArray(this.bysv);
        this.setTitle("Terrain Mesh Editor...Currently editing:" + duw2.getObjectDescriptionFilename());
        this.tse();
        moh moh2 = (moh)this.bwdk.atj(4103);
        object2 = new oux(this);
        this.bwdk.aaa(moh2, (hgd)object2, null);
    }

    void tse() {
        if (this.bysv == null || this.bysv.length == 0 || this.bysv[0] == null) {
            nhv.aav(5, this.getClass().getName(), "setBrushPropertiesInEngine() : Engine guid is invalid or null. can not send set brush properties request");
            return;
        }
        SFTerrainEditorSetBrushRequest sFTerrainEditorSetBrushRequest = (SFTerrainEditorSetBrushRequest)this.bwdk.atj(4097);
        sFTerrainEditorSetBrushRequest.Radius = this.getRadius();
        sFTerrainEditorSetBrushRequest.jij = (float)this.bysw.getValue() / 10.0f;
        sFTerrainEditorSetBrushRequest.bmpo = this.bysv;
        sFTerrainEditorSetBrushRequest.bmpp = this.bysz;
        Float f = Float.valueOf(this.byta.getText());
        sFTerrainEditorSetBrushRequest.zoc = f == null ? 0.0f : f.floatValue();
        sFTerrainEditorSetBrushRequest.bmpq = this.bytb.isSelected();
        sFTerrainEditorSetBrushRequest.bmpr = this.bytc.tsf();
        sFTerrainEditorSetBrushRequest.bmps = this.bytd.isSelected();
        sFTerrainEditorSetBrushRequest.bmpt = this.bytf.isSelected();
        sFTerrainEditorSetBrushRequest.bmpu = this.bytg.isSelected();
        sFTerrainEditorSetBrushRequest.bmpv = this.byth.getSelectedIndex();
        if (sFTerrainEditorSetBrushRequest.bmpv < 0 || sFTerrainEditorSetBrushRequest.bmpv > 7) {
            sFTerrainEditorSetBrushRequest.bmpv = 0;
        }
        this.bwdk.aaa(sFTerrainEditorSetBrushRequest, null, null);
    }
}

