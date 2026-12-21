// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.util.SFGUID;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class soa
extends JInternalFrame {
    private static final long cyqc = 1L;
    private static final float cyqd = 0.01f;
    private static final float cyqe = 100.0f;
    private nvt bwdk = null;
    private JLabel cyqf = new JLabel("nothing selected");
    private JTextField cyqg = new JTextField("1.0", 8);
    private JTextArea cyos = new JTextArea(7, 52);

    public soa() {
        super("Resize Object", true, true, false, true);
        this.ytd();
        this.pack();
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    private void ytd() {
        JPanel jPanel = new JPanel(new FlowLayout(0));
        JButton jButton = new JButton("Read selected");
        jPanel.add(jButton);
        jPanel.add(this.cyqf);
        JPanel jPanel2 = new JPanel(new FlowLayout(0));
        jPanel2.add(new JLabel("Scale:"));
        jPanel2.add(this.cyqg);
        JButton jButton2 = new JButton("Apply");
        JButton jButton3 = new JButton("-10%");
        JButton jButton4 = new JButton("+10%");
        JButton jButton5 = new JButton("Reset to 1.0");
        jPanel2.add(jButton2);
        jPanel2.add(jButton3);
        jPanel2.add(jButton4);
        jPanel2.add(jButton5);
        this.cyos.setEditable(false);
        this.cyos.setLineWrap(true);
        this.cyos.setWrapStyleWord(true);
        JPanel jPanel3 = new JPanel(new BorderLayout());
        jPanel3.add((Component)jPanel, "North");
        jPanel3.add((Component)jPanel2, "Center");
        jPanel3.add((Component)new JScrollPane(this.cyos), "South");
        this.getContentPane().add(jPanel3);
        jButton.addActionListener(new sob(this));
        jButton2.addActionListener(new soc(this));
        jButton3.addActionListener(new sod(this));
        jButton4.addActionListener(new soe(this));
        jButton5.addActionListener(new sof(this));
        this.csf("Select a prop, press Read selected, then set a scale and Apply.\nScaling is uniform, and collision is NOT rescaled with the mesh.\nSaved in the objectspace and shown in the editor, but makelevel does not carry it - the prop is back at 1.0 in the game.");
    }

    private duw ytk() {
        SFObject sFObject;
        SFGUID sFGUID = SFWorldbuilderGlobals.zvd;
        if (sFGUID == null) {
            this.csf("Nothing is selected. Click the prop you want to resize first.");
            return null;
        }
        SFObject sFObject2 = sFObject = this.bwdk != null ? this.bwdk.aad(sFGUID) : null;
        if (!(sFObject instanceof duw)) {
            this.csf(this.byh(sFGUID) + " is not a mesh object, so it has no scale to change.");
            return null;
        }
        return (duw)sFObject;
    }

    void ytl() {
        duw duw2 = this.ytk();
        if (duw2 == null) {
            return;
        }
        this.cyqf.setText(this.byh(duw2.getGUID()));
        this.cyqg.setText(String.valueOf(duw2.getScale()));
        this.csf(this.byh(duw2.getGUID()) + " is currently at scale " + duw2.getScale() + ".");
    }

    void ytm() {
        float f;
        try {
            f = Float.parseFloat(this.cyqg.getText().trim());
        }
        catch (NumberFormatException numberFormatException) {
            this.csf("'" + this.cyqg.getText() + "' is not a number.");
            return;
        }
        this.bhj(f);
    }

    void bhi(float f) {
        duw duw2 = this.ytk();
        if (duw2 == null) {
            return;
        }
        this.bhj(duw2.getScale() * f);
    }

    void bhj(float f) {
        duw duw2 = this.ytk();
        if (duw2 == null) {
            return;
        }
        if (Float.isNaN(f) || f < 0.01f || f > 100.0f) {
            this.csf("Scale must be between 0.01 and 100.0. Asked for " + f + ".");
            return;
        }
        SFGUID sFGUID = duw2.getGUID();
        gdf gdf2 = (gdf)this.bwdk.aac(1029);
        gdf2.bfa(sFGUID);
        gdf2.cqm(1);
        gdf2.setScale(f);
        this.bwdk.aaa(gdf2);
        duw2.setScale(f);
        this.cyqf.setText(this.byh(sFGUID));
        this.cyqg.setText(String.valueOf(f));
        this.csf("Resized " + this.byh(sFGUID) + " to scale " + f + ".\nCollision is still at the mesh's original size - fine for scenery, not for anything that has to be walked on or blocked against.\nSave the objectspace to keep it. The .lvl format has no scale field, so this will not show up in the game after makelevel.");
    }

    private String byh(SFGUID sFGUID) {
        SFObject sFObject;
        SFObject sFObject2 = sFObject = this.bwdk != null ? this.bwdk.aad(sFGUID) : null;
        if (sFObject == null) {
            return String.valueOf(sFGUID);
        }
        String string = sFObject.getObjectDescriptionFilename();
        if (string == null || string.length() == 0) {
            return String.valueOf(sFGUID);
        }
        int n = string.lastIndexOf(47);
        return n >= 0 ? string.substring(n + 1) : string;
    }

    private void csf(String string) {
        this.cyos.setText(string);
        this.cyos.setCaretPosition(0);
        nhv.aav(2, this.getClass().getSimpleName(), string);
    }
}

