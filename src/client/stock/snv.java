// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.File;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class snv
extends JInternalFrame {
    private static final long cypb = 1L;
    private nvt bwdk = null;
    private JTextField cyop = new JTextField(8);
    private JTextField cypc = new JTextField(8);
    private JTextField cypd = new JTextField(8);
    private JTextField cype = new JTextField("10", 8);
    private JTextField cypf = new JTextField("25", 8);
    private JTextField cypg = new JTextField("45", 8);
    private JTextField cyph = new JTextField("2", 8);
    private JComboBox cypi = new JComboBox<String>(new String[]{"east", "west", "north", "south"});
    private JTextArea cyos = new JTextArea(12, 60);
    private JButton cypj = new JButton("From camera");
    JButton cypk = new JButton("Carve");

    public snv() {
        super("Cave Tool", true, true, false, true);
        this.ytd();
        this.pack();
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    private void ytd() {
        JPanel jPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.insets = new Insets(2, 4, 2, 4);
        gridBagConstraints.anchor = 17;
        int n = 0;
        this.aaa(jPanel, gridBagConstraints, n++, "Tile", this.cyop);
        this.aaa(jPanel, gridBagConstraints, n++, "Local X", this.cypc);
        this.aaa(jPanel, gridBagConstraints, n++, "Local Z", this.cypd);
        this.aaa(jPanel, gridBagConstraints, n++, "Radius", this.cype);
        this.aaa(jPanel, gridBagConstraints, n++, "Depth", this.cypf);
        this.aaa(jPanel, gridBagConstraints, n++, "Heading", this.cypi);
        this.aaa(jPanel, gridBagConstraints, n++, "Tunnel length", this.cypg);
        this.aaa(jPanel, gridBagConstraints, n++, "Wall material slot", this.cyph);
        this.cyop.setEditable(false);
        this.cyop.setToolTipText("Filled in from the camera position");
        this.cypc.setToolTipText("<HTML>Tile-local coordinates, -512..512.<br>Use <B>From camera</B> to fill these in from where you are standing.</HTML>");
        this.cype.setToolTipText("Half the width of the shaft and tunnel");
        this.cypf.setToolTipText("<HTML>How far below the surface the shaft floor sits.<br>Deepened automatically if the tunnel would otherwise break out of a slope.</HTML>");
        this.cyph.setToolTipText("<HTML>Which of the tile's material slots to texture the cave walls with.<br>Run <TT>sftm.py info</TT> on the tile to list them; on the tutorial islands slot 2 is rock-gray-dark.</HTML>");
        JPanel jPanel2 = new JPanel();
        jPanel2.add(this.cypj);
        jPanel2.add(this.cypk);
        this.cyos.setEditable(false);
        this.cyos.setLineWrap(true);
        this.cyos.setWrapStyleWord(true);
        this.cyos.setText("Pick a spot with From camera, then Carve.\n\nThis edits the tile's terrain source on disk. Save any terrain edits FIRST --\nthey would otherwise be overwritten. Afterwards reload the tile to see the\ncave in the viewport, and run makelevel.cmd <tile> to get it into the game.");
        this.cypj.addActionListener(new snw(this));
        this.cypk.addActionListener(new snx(this));
        JLabel jLabel = new JLabel("<html><b>Unfinished - not reliable.</b> Multi-segment carves leave holes at the joins.<br>Prefer editing the tile's .sftm in Blender (scripts/sftm.py export / import).</html>");
        jLabel.setForeground(new Color(160, 0, 0));
        jLabel.setBorder(BorderFactory.createEmptyBorder(6, 8, 6, 8));
        JPanel jPanel3 = new JPanel(new BorderLayout());
        jPanel3.add((Component)jLabel, "North");
        jPanel3.add((Component)jPanel, "Center");
        JPanel jPanel4 = new JPanel(new BorderLayout());
        jPanel4.add((Component)jPanel3, "North");
        jPanel4.add((Component)jPanel2, "Center");
        jPanel4.add((Component)new JScrollPane(this.cyos), "South");
        this.getContentPane().add(jPanel4);
        this.setPreferredSize(new Dimension(560, 460));
    }

    private void aaa(JPanel jPanel, GridBagConstraints gridBagConstraints, int n, String string, Component component) {
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = n;
        jPanel.add((Component)new JLabel(string), gridBagConstraints);
        gridBagConstraints.gridx = 1;
        jPanel.add(component, gridBagConstraints);
    }

    void yte() {
        SFVector3 sFVector3 = SFWorldbuilderGlobals.bvxf;
        if (sFVector3 == null) {
            this.csf("No camera position available yet -- move the camera in the viewport first.");
            return;
        }
        String string = SFDarkfallConfig.ajj(sFVector3);
        if (string == null) {
            this.csf("Camera is outside the world bounds (" + snv.bfz(sFVector3.x) + ", " + snv.bfz(sFVector3.z) + ").");
            return;
        }
        string = string.toLowerCase();
        ngk ngk2 = SFDarkfallConfig.ajg(sFVector3);
        SFVector3 sFVector32 = SFDarkfallConfig.aae(ngk2);
        float f = sFVector32.x + SFDarkfallConfig.bpkg.x / 2.0f;
        float f2 = sFVector32.z - SFDarkfallConfig.bpkg.z / 2.0f;
        this.cyop.setText(string);
        this.cypc.setText(snv.bfz(sFVector3.x - f));
        this.cypd.setText(snv.bfz(sFVector3.z - f2));
        this.csf("Camera is on tile " + string + " at local (" + this.cypc.getText() + ", " + this.cypd.getText() + ").");
    }

    void yti() {
        String string = this.cyop.getText().trim();
        if (string.length() == 0) {
            this.csf("No tile selected -- press From camera first.");
            return;
        }
        String string2 = SFDarkfallConfig.bprh + "mesh/terrain_" + string + "_edit.sftm";
        if (!new File(string2).exists()) {
            this.csf("This tile has no editable terrain source:\n  " + string2 + "\nOnly tiles with a _edit.sftm can be carved.");
            return;
        }
        String string3 = this.ytj();
        if (string3 == null) {
            this.csf("Could not find scripts/sftm.py. It is looked for next to the data path:\n  " + SFDarkfallConfig.bprh);
            return;
        }
        ArrayList<Object> arrayList = new ArrayList<Object>();
        arrayList.add("python");
        arrayList.add(string3);
        arrayList.add("dig");
        arrayList.add(string2);
        arrayList.add(string2);
        arrayList.add(this.cypc.getText().trim());
        arrayList.add(this.cypd.getText().trim());
        arrayList.add(this.cype.getText().trim());
        arrayList.add(this.cypf.getText().trim());
        arrayList.add((String)this.cypi.getSelectedItem());
        arrayList.add(this.cypg.getText().trim());
        arrayList.add(this.cyph.getText().trim());
        this.cypk.setEnabled(false);
        this.csf("Carving " + string + " ...");
        new Thread((Runnable)new sny(this, arrayList, string), "SFCaveTool").start();
    }

    private String ytj() {
        File file;
        File file2 = file = new File(SFDarkfallConfig.bprh);
        for (int n = 0; n < 3 && file2 != null; file2 = file2.getParentFile(), ++n) {
        }
        ArrayList<File> arrayList = new ArrayList<File>();
        if (file2 != null) {
            arrayList.add(new File(file2, "scripts" + File.separator + "sftm.py"));
        }
        arrayList.add(new File("scripts" + File.separator + "sftm.py"));
        arrayList.add(new File(".." + File.separator + ".." + File.separator + "scripts" + File.separator + "sftm.py"));
        for (File file3 : arrayList) {
            if (!file3.exists()) continue;
            return file3.getAbsolutePath();
        }
        return null;
    }

    void csf(String string) {
        this.cyos.setText(string);
        this.cyos.setCaretPosition(0);
        nhv.aav(2, this.getClass().getSimpleName(), string);
    }

    private static String bfz(float f) {
        return String.valueOf((float)Math.round(f * 10.0f) / 10.0f);
    }
}

