// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.trigger.SFTriggerVolumeDefinition;
import spenefett.gamelogic.framework.object.trigger.SFTriggerVolumeDefinition$Shapes;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class sph
extends JInternalFrame {
    private static final long cysz = 1L;
    private nvt bwdk = null;
    private rsb cyta = null;
    private final JTextField cytb = new JTextField(18);
    private final JComboBox cytc = new JComboBox<String>(new String[]{"BOX", "CYLINDER", "SPHERE"});
    private final JTextField cytd = new JTextField(10);
    private final JTextField cyte = new JTextField(10);
    private final JTextField cytf = new JTextField(10);
    private final JTextField cytg = new JTextField(10);
    private final JTextField cyth = new JTextField(10);
    private final JTextField cyti = new JTextField(10);
    private final JTextField cytj = new JTextField(10);
    private final JTextField cytk = new JTextField(10);
    private final JTextField cytl = new JTextField(10);
    private final JTextField cytm = new JTextField(10);
    private final JTextField cytn = new JTextField(10);
    private final JCheckBox cyto = new JCheckBox("Enabled", true);
    private final JButton cytp = new JButton("From camera");
    private final JButton cytq = new JButton("Apply");
    private final JButton cytr = new JButton("Refresh from volume");
    private final JButton cyts = new JButton("Write triggervolumes.xml");
    private final JTextArea cytt = new JTextArea(9, 62);

    public sph() {
        super("Trigger Volume", true, true, false, true);
        this.ytd();
        this.pack();
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    public void aaa(rsb rsb2) {
        this.cyta = rsb2;
        this.ytx();
    }

    private void ytd() {
        JPanel jPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.insets = new Insets(2, 4, 2, 4);
        gridBagConstraints.anchor = 17;
        int n = 0;
        this.aaa(jPanel, gridBagConstraints, n++, "Name", this.cytb);
        this.aaa(jPanel, gridBagConstraints, n++, "Shape", this.cytc);
        this.aaa(jPanel, gridBagConstraints, n++, "X", this.cytd);
        this.aaa(jPanel, gridBagConstraints, n++, "Y", this.cyte);
        this.aaa(jPanel, gridBagConstraints, n++, "Z", this.cytf);
        this.aaa(jPanel, gridBagConstraints, n++, "Radius", this.cytg);
        this.aaa(jPanel, gridBagConstraints, n++, "Half width (X)", this.cyth);
        this.aaa(jPanel, gridBagConstraints, n++, "Half height (Y)", this.cyti);
        this.aaa(jPanel, gridBagConstraints, n++, "Half depth (Z)", this.cytj);
        this.aaa(jPanel, gridBagConstraints, n++, "Pitch X (deg)", this.cytk);
        this.aaa(jPanel, gridBagConstraints, n++, "Yaw Y (deg)", this.cytl);
        this.aaa(jPanel, gridBagConstraints, n++, "Roll Z (deg)", this.cytm);
        this.aaa(jPanel, gridBagConstraints, n++, "Cooldown (s)", this.cytn);
        this.aaa(jPanel, gridBagConstraints, n++, "", this.cyto);
        this.cytb.setToolTipText("<HTML>Matched against triggervolumes.xml when writing, so this is<br>what ties the shape to its conditions and actions. Keep it stable.</HTML>");
        this.cytg.setToolTipText("Sphere and cylinder only, metres");
        this.cyth.setToolTipText("Box only. HALF the full width, metres");
        this.cyti.setToolTipText("Box and cylinder. HALF the full height, metres");
        this.cytj.setToolTipText("Box only. HALF the full depth, metres");
        String string = "<HTML>Degrees. Box and cylinder; a sphere ignores it.<br>You can also just rotate the volume with the normal rotate tool in the<br>viewport - these fields follow it, and Apply is not needed for that.<br>The server tests the rotated shape exactly, all three axes.</HTML>";
        this.cytk.setToolTipText("<HTML>Degrees. Box and cylinder; a sphere ignores it.<br>You can also just rotate the volume with the normal rotate tool in the<br>viewport - these fields follow it, and Apply is not needed for that.<br>The server tests the rotated shape exactly, all three axes.</HTML>");
        this.cytl.setToolTipText("<HTML>Degrees. Box and cylinder; a sphere ignores it.<br>You can also just rotate the volume with the normal rotate tool in the<br>viewport - these fields follow it, and Apply is not needed for that.<br>The server tests the rotated shape exactly, all three axes.</HTML>");
        this.cytm.setToolTipText("<HTML>Degrees. Box and cylinder; a sphere ignores it.<br>You can also just rotate the volume with the normal rotate tool in the<br>viewport - these fields follow it, and Apply is not needed for that.<br>The server tests the rotated shape exactly, all three axes.</HTML>");
        this.cytn.setToolTipText("<HTML>Seconds before the same player can set it off again. Dropped when<br>they leave, so a big number means once per visit. 0 re-fires every second.</HTML>");
        JPanel jPanel2 = new JPanel();
        jPanel2.add(this.cytp);
        jPanel2.add(this.cytq);
        jPanel2.add(this.cytr);
        jPanel2.add(this.cyts);
        this.cytt.setEditable(false);
        this.cytt.setLineWrap(true);
        this.cytt.setWrapStyleWord(true);
        this.cytp.addActionListener(new spi(this));
        this.cytq.addActionListener(new spj(this));
        this.cytr.addActionListener(new spk(this));
        this.cyts.addActionListener(new spl(this));
        JPanel jPanel3 = new JPanel(new BorderLayout());
        jPanel3.add((Component)jPanel, "North");
        jPanel3.add((Component)jPanel2, "Center");
        jPanel3.add((Component)new JScrollPane(this.cytt), "South");
        this.getContentPane().add(jPanel3);
        this.setPreferredSize(new Dimension(600, 620));
    }

    private void aaa(JPanel jPanel, GridBagConstraints gridBagConstraints, int n, String string, Component component) {
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = n;
        jPanel.add((Component)new JLabel(string), gridBagConstraints);
        gridBagConstraints.gridx = 1;
        jPanel.add(component, gridBagConstraints);
    }

    void ytx() {
        if (this.cyta == null) {
            this.csf("No volume selected.");
            return;
        }
        SFTriggerVolumeDefinition sFTriggerVolumeDefinition = this.cyta.xqj();
        this.cytb.setText(sFTriggerVolumeDefinition.Name == null ? "" : sFTriggerVolumeDefinition.Name);
        this.cytc.setSelectedItem(sFTriggerVolumeDefinition.cqlc.name());
        this.cytd.setText(String.valueOf(sFTriggerVolumeDefinition.Position.x));
        this.cyte.setText(String.valueOf(sFTriggerVolumeDefinition.Position.y));
        this.cytf.setText(String.valueOf(sFTriggerVolumeDefinition.Position.z));
        this.cytg.setText(String.valueOf(sFTriggerVolumeDefinition.Radius));
        this.cyth.setText(String.valueOf(sFTriggerVolumeDefinition.cqfx));
        this.cyti.setText(String.valueOf(sFTriggerVolumeDefinition.cqld));
        this.cytj.setText(String.valueOf(sFTriggerVolumeDefinition.cqle));
        this.cytk.setText(String.valueOf((float)Math.toDegrees(sFTriggerVolumeDefinition.Rotation.x)));
        this.cytl.setText(String.valueOf((float)Math.toDegrees(sFTriggerVolumeDefinition.Rotation.y)));
        this.cytm.setText(String.valueOf((float)Math.toDegrees(sFTriggerVolumeDefinition.Rotation.z)));
        this.cytn.setText(String.valueOf(sFTriggerVolumeDefinition.cqlf));
        this.cyto.setSelected(sFTriggerVolumeDefinition.Enabled);
        this.setTitle("Trigger Volume - " + this.cyta.getDisplayName());
        this.csf(this.aag(sFTriggerVolumeDefinition));
    }

    private String aag(SFTriggerVolumeDefinition sFTriggerVolumeDefinition) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Bounding sphere the engine will sense: ").append(sFTriggerVolumeDefinition.xqm()).append(" m\n\n");
        if (sFTriggerVolumeDefinition.cqlj.isEmpty()) {
            stringBuilder.append("Conditions: none - this volume fires for anyone who walks in.\n");
        } else {
            stringBuilder.append("Conditions (read only, edit in triggervolumes.xml):\n");
            for (Object object : sFTriggerVolumeDefinition.cqlj) {
                stringBuilder.append("    ").append(object).append('\n');
            }
        }
        if (sFTriggerVolumeDefinition.cqlk.isEmpty()) {
            stringBuilder.append("\nActions: NONE. The server skips a volume with no actions, so add one in triggervolumes.xml before this will do anything.\n");
        } else {
            stringBuilder.append("\nActions (read only, edit in triggervolumes.xml):\n");
            for (Object object : sFTriggerVolumeDefinition.cqlk) {
                stringBuilder.append("    ").append(object).append('\n');
            }
        }
        stringBuilder.append("\nApply redraws the shape here. Write puts the geometry in the server file; gamelogic reads it at startup, so restart the node to see it in game.");
        return stringBuilder.toString();
    }

    void yte() {
        SFVector3 sFVector3 = SFWorldbuilderGlobals.bvxf;
        if (sFVector3 == null) {
            this.csf("No camera position yet - move the camera in the viewport first.");
            return;
        }
        this.cytd.setText(String.valueOf(sFVector3.x));
        this.cyte.setText(String.valueOf(sFVector3.y));
        this.cytf.setText(String.valueOf(sFVector3.z));
        this.csf("Filled in the camera position. Apply to move the volume there.");
    }

    void xvr() {
        String string;
        if (this.cyta == null) {
            this.csf("No volume selected.");
            return;
        }
        SFTriggerVolumeDefinition sFTriggerVolumeDefinition = this.cyta.xqj();
        String string2 = string = this.cytb.getText() == null ? "" : this.cytb.getText().trim();
        if (string.isEmpty()) {
            this.csf("A volume needs a name - it is what ties the shape to its rules in triggervolumes.xml.");
            return;
        }
        SFTriggerVolumeDefinition$Shapes sFTriggerVolumeDefinition$Shapes = SFTriggerVolumeDefinition$Shapes.fromString((String)this.cytc.getSelectedItem());
        if (sFTriggerVolumeDefinition$Shapes == null) {
            this.csf("Unknown shape.");
            return;
        }
        sFTriggerVolumeDefinition.Name = string;
        sFTriggerVolumeDefinition.cqlc = sFTriggerVolumeDefinition$Shapes;
        sFTriggerVolumeDefinition.Radius = this.aaa(this.cytg, sFTriggerVolumeDefinition.Radius);
        sFTriggerVolumeDefinition.cqfx = this.aaa(this.cyth, sFTriggerVolumeDefinition.cqfx);
        sFTriggerVolumeDefinition.cqld = this.aaa(this.cyti, sFTriggerVolumeDefinition.cqld);
        sFTriggerVolumeDefinition.cqle = this.aaa(this.cytj, sFTriggerVolumeDefinition.cqle);
        SFVector3 sFVector3 = new SFVector3((float)Math.toRadians(this.aaa(this.cytk, (float)Math.toDegrees(sFTriggerVolumeDefinition.Rotation.x))), (float)Math.toRadians(this.aaa(this.cytl, (float)Math.toDegrees(sFTriggerVolumeDefinition.Rotation.y))), (float)Math.toRadians(this.aaa(this.cytm, (float)Math.toDegrees(sFTriggerVolumeDefinition.Rotation.z))));
        sFTriggerVolumeDefinition.cqlf = this.aaa(this.cytn, sFTriggerVolumeDefinition.cqlf);
        sFTriggerVolumeDefinition.Enabled = this.cyto.isSelected();
        SFVector3 sFVector32 = new SFVector3(this.aaa(this.cytd, sFTriggerVolumeDefinition.Position.x), this.aaa(this.cyte, sFTriggerVolumeDefinition.Position.y), this.aaa(this.cytf, sFTriggerVolumeDefinition.Position.z));
        nir nir2 = new nir();
        nir2.akb(sFVector3);
        this.cyta.setRotation(nir2);
        this.cyta.setPosition(sFVector32);
        this.cyta.xqw();
        if (sFTriggerVolumeDefinition.xqm() <= 0.0f) {
            this.csf("Applied, but this volume has no extents yet so it senses nothing. Set a radius, or the three half extents for a box.\n\n" + this.aag(sFTriggerVolumeDefinition));
        } else {
            this.csf("Applied.\n\n" + this.aag(sFTriggerVolumeDefinition));
        }
        this.setTitle("Trigger Volume - " + this.cyta.getDisplayName());
    }

    void yri() {
        String string;
        List list = this.yty();
        if (list.isEmpty()) {
            this.csf("No trigger volumes found in the loaded object spaces.");
            return;
        }
        if (this.cyta != null) {
            this.xvr();
        }
        this.csf((string = rry.aix(list)) == null ? "Nothing written." : string);
    }

    private List yty() {
        ArrayList<SFTriggerVolumeDefinition> arrayList = new ArrayList<SFTriggerVolumeDefinition>();
        if (this.bwdk == null) {
            nhv.aav(5, this.getClass().getName(), "collectVolumes() No desktop, cannot reach the object spaces");
            return arrayList;
        }
        Map map2 = this.bwdk.aby();
        if (map2 == null) {
            return arrayList;
        }
        for (dxg dxg2 : map2.values()) {
            if (dxg2 == null) continue;
            for (SFObject sFObject : dxg2.kbr()) {
                if (!(sFObject instanceof rsb)) continue;
                arrayList.add(((rsb)sFObject).xqj());
            }
        }
        return arrayList;
    }

    private float aaa(JTextField jTextField, float f) {
        String string = jTextField.getText();
        if (string == null || string.trim().isEmpty()) {
            return f;
        }
        try {
            return Float.parseFloat(string.trim());
        }
        catch (NumberFormatException numberFormatException) {
            this.csf("Not a number: " + string + " - kept " + f);
            return f;
        }
    }

    private void csf(String string) {
        this.cytt.setText(string);
        this.cytt.setCaretPosition(0);
    }
}

