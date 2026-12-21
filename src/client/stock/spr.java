// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import spenefett.util.SFDarkfallConfig;

public class spr
extends nzd {
    private static final String cyva = "water_level_textured.sfm";
    final JTextField cyvb = new JTextField("ff32", 8);
    private final JLabel cyvc = new JLabel(" ");
    final JLabel cyvd = new JLabel(" ");
    final JCheckBox cyve = new JCheckBox("Mark below sea level", true);
    final JCheckBox cyvf = new JCheckBox("Mark caves/tunnels", true);
    final JCheckBox cyvg = new JCheckBox("Grid", true);
    final spy cyvh = new spy(this);
    String aah;
    private spq cyvi;
    private sqb cyvj;
    BufferedImage cyvk;
    boolean[][] cyvl;
    boolean[][] cyvm;
    boolean[][] cyvn;
    boolean cdpl;

    public spr() {
        super(false);
        this.setClosable(true);
        this.setResizable(true);
        this.setTitle("Water Quad Editor");
        this.yud();
        this.pack();
    }

    private void yud() {
        JPanel jPanel = new JPanel(new FlowLayout(0));
        jPanel.add(new JLabel("Tile:"));
        jPanel.add(this.cyvb);
        JButton jButton = new JButton("Load");
        jButton.addActionListener(new sps(this));
        jPanel.add(jButton);
        jPanel.add(this.cyve);
        jPanel.add(this.cyvf);
        jPanel.add(this.cyvg);
        spt spt2 = new spt(this);
        this.cyve.addActionListener(spt2);
        this.cyvf.addActionListener(spt2);
        this.cyvg.addActionListener(spt2);
        JPanel jPanel2 = new JPanel(new FlowLayout(0));
        JButton jButton2 = new JButton("Revert to saved");
        jButton2.addActionListener(new spu(this));
        jPanel2.add(jButton2);
        JButton jButton3 = new JButton("All water");
        jButton3.addActionListener(new spv(this));
        jPanel2.add(jButton3);
        JButton jButton4 = new JButton("All air");
        jButton4.addActionListener(new spw(this));
        jPanel2.add(jButton4);
        JButton jButton5 = new JButton("Save water plane");
        jButton5.addActionListener(new spx(this));
        jPanel2.add(jButton5);
        jPanel2.add(this.cyvd);
        JPanel jPanel3 = new JPanel(new BorderLayout());
        jPanel3.add((Component)this.cyvc, "West");
        this.cyvh.setPreferredSize(new Dimension(700, 700));
        this.cyvh.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
        this.bwhv.setLayout(new BorderLayout());
        this.bwhv.add((Component)jPanel, "North");
        this.bwhv.add((Component)this.cyvh, "Center");
        JPanel jPanel4 = new JPanel(new BorderLayout());
        jPanel4.add((Component)jPanel2, "North");
        jPanel4.add((Component)jPanel3, "South");
        this.bwhv.add((Component)jPanel4, "South");
        this.bat("Enter a tile name and press Load.");
    }

    private String csg(String string) {
        return SFDarkfallConfig.bprh + "mesh" + File.separator + string;
    }

    private File csh(String string) {
        return new File(this.csg("terrain_" + string + "_waterplain_coast.sfm"));
    }

    void csi(String string) {
        if (string == null || string.length() == 0) {
            this.bat("Enter a tile name first.");
            return;
        }
        File file = new File(this.csg(cyva));
        File file2 = new File(this.csg("terrain_" + string + ".ter"));
        File file3 = this.csh(string);
        try {
            if (!file.exists()) {
                throw new IOException("missing stock plane " + file.getPath());
            }
            if (!file2.exists()) {
                throw new IOException("missing terrain " + file2.getPath());
            }
            this.cyvi = spq.aap(file);
            this.cyvj = sqb.aaq(file2);
            this.cyvk = this.cyvj.yui();
            if (file3.exists()) {
                this.cyvl = spq.aap(file3).yuc();
            } else {
                this.cyvl = new boolean[70][70];
                this.cbc(true);
            }
            this.cyvm = new boolean[70][70];
            this.cyvn = new boolean[70][70];
            for (int i = 0; i < 70; ++i) {
                for (int j = 0; j < 70; ++j) {
                    this.cyvm[i][j] = this.cyvj.asf(i, j);
                    this.cyvn[i][j] = this.cyvj.asg(i, j);
                }
            }
            this.aah = string;
            this.cdpl = false;
            this.cyvh.repaint();
            this.yuf();
        }
        catch (Exception exception) {
            nhv.aav(5, this.getClass().getSimpleName(), "loadTile() " + String.valueOf(exception));
            this.bat("Could not load " + string + ": " + exception.getMessage());
            this.cyvl = null;
            this.cyvk = null;
            this.cyvh.repaint();
        }
    }

    void cbb(boolean bl) {
        if (this.cyvl == null) {
            return;
        }
        this.cbc(bl);
        this.cdpl = true;
        this.cyvh.repaint();
        this.yuf();
    }

    private void cbc(boolean bl) {
        for (int i = 0; i < 70; ++i) {
            for (int j = 0; j < 70; ++j) {
                this.cyvl[i][j] = bl;
            }
        }
    }

    private int yue() {
        int n = 0;
        for (int i = 0; i < 70; ++i) {
            for (int j = 0; j < 70; ++j) {
                if (!this.cyvl[i][j]) continue;
                ++n;
            }
        }
        return n;
    }

    void yuf() {
        int n = this.yue();
        int n2 = 4900;
        this.bat(this.aah + ": " + n + " of 4900 quads hold water, " + (4900 - n) + " cut" + (this.cdpl ? "   [unsaved]" : ""));
    }

    private void bat(String string) {
        this.cyvc.setText("  " + string);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    void hkh() {
        if (this.cyvl == null || this.cyvi == null || this.aah == null) {
            this.bat("Load a tile first.");
            return;
        }
        if (this.yue() == 0) {
            this.bat("Every quad is cut - there would be no plane left to write.");
            return;
        }
        File file = this.csh(this.aah);
        try {
            File file2 = new File(file.getPath() + ".bak");
            if (file.exists() && !file2.exists()) {
                try (FileInputStream fileInputStream = new FileInputStream(file);
                     FileOutputStream fileOutputStream = new FileOutputStream(file2);){
                    byte[] byArray = new byte[65536];
                    int n = ((InputStream)fileInputStream).read(byArray);
                    while (n > 0) {
                        ((OutputStream)fileOutputStream).write(byArray, 0, n);
                        n = ((InputStream)fileInputStream).read(byArray);
                    }
                }
            }
            this.cyvi.aaa(file, this.cyvl);
            this.cdpl = false;
            this.yuf();
            JOptionPane.showMessageDialog(this, "Wrote " + file.getName() + "\n\nNow rebuild its collision or the holes stay solid:\nTools -> Mesh Preprocess Steps -> Collision PreProcess", "Water plane saved", 1);
        }
        catch (Exception exception) {
            nhv.aav(5, this.getClass().getSimpleName(), "save() " + String.valueOf(exception));
            this.bat("Could not save: " + exception.getMessage());
        }
    }
}

