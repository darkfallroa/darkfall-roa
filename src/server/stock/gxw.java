// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.io.File;
import java.util.Collections;
import java.util.List;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JInternalFrame;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.LayoutStyle;
import javax.swing.table.DefaultTableModel;

public class gxw
extends JInternalFrame {
    private JButton hMU;
    private JButton hMV;
    private JButton hMW;
    private JButton hMX;
    private JButton hMY;
    private JPanel hMZ;
    private JTable hNa;
    private JProgressBar tY;
    private JScrollPane tZ;
    public List hNb = kvs.cgy();
    private frh fx = null;
    public static gxw hNc = null;
    private final int hNd = 500;
    private int hNe = 400;
    private int[] hNf = new int[500];
    private hwc hNg = null;
    private int hNh = 10;
    private int hNi = 100;
    private Vector WN = new Vector();

    public gxw() {
        this.hf();
        this.it();
    }

    private void hf() {
        this.tZ = new JScrollPane();
        this.hNa = new JTable();
        this.hMU = new JButton();
        this.hMX = new JButton();
        this.tY = new JProgressBar();
        this.hMZ = new JPanel();
        this.hMW = new JButton();
        this.hMV = new JButton();
        this.hMY = new JButton();
        this.setTitle("Mesh Texel Statistics");
        this.hNa.setModel(new DefaultTableModel(new Object[][]{{null, null, null, null}, {null, null, null, null}, {null, null, null, null}, {null, null, null, null}}, new String[]{"Title 1", "Title 2", "Title 3", "Title 4"}));
        this.tZ.setViewportView(this.hNa);
        this.hMU.setText("Add Mesh Files");
        this.hMX.setText("Process");
        this.hMZ.setBorder(BorderFactory.createBevelBorder(0));
        GroupLayout groupLayout = new GroupLayout(this.hMZ);
        this.hMZ.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 701, Short.MAX_VALUE));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 249, Short.MAX_VALUE));
        this.hMW.setText("Filter");
        this.hMV.setText("Clear");
        this.hMY.setText("ResetSel");
        this.hMY.addActionListener(new bj(this));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout2.createSequentialGroup().addContainerGap().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.tZ, GroupLayout.Alignment.LEADING, -1, 705, Short.MAX_VALUE).addComponent(this.hMZ, GroupLayout.Alignment.LEADING, -1, -1, Short.MAX_VALUE).addGroup(GroupLayout.Alignment.LEADING, groupLayout2.createSequentialGroup().addComponent(this.hMU).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.hMW).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.hMV).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.hMY).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, -1, Short.MAX_VALUE).addComponent(this.hMX, -2, 93, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.tY, -2, 290, -2))).addContainerGap()));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.hMU).addComponent(this.hMW).addComponent(this.hMV).addComponent(this.hMX).addComponent(this.hMY)).addComponent(this.tY, -2, 23, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.tZ, -2, 359, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.hMZ, -1, -1, Short.MAX_VALUE)));
        this.pack();
    }

    private void cl(ActionEvent actionEvent) {
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    private void it() {
        hNc = this;
        this.setClosable(true);
        this.hMX.addActionListener(new bq(this));
        this.hMU.addActionListener(new bo(this));
        this.hNa.setModel(new bfd(this));
        this.blI();
        this.hMW.addActionListener(new bn(this));
        this.hNg = new hwc(this);
        Dimension dimension = this.hMZ.getSize();
        this.hMZ.setLayout(new BorderLayout());
        this.hMZ.add((Component)this.hNg, "Center");
        this.setResizable(true);
        this.hMY.addActionListener(new bl(this));
        this.hMV.addActionListener(new cd(this));
    }

    private void aCy() {
        this.WN.clear();
        this.hNb.clear();
        this.hNa.updateUI();
    }

    private void blB() {
        int[] nArray = this.hNa.getSelectedRows();
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            ((ejo)this.hNb.get((int)((Integer)this.WN.get((int)nArray[i2])).intValue())).foK = null;
        }
        this.hNa.updateUI();
    }

    private void blC() {
        int n2 = this.hNe * this.hNh / 500;
        int n3 = this.hNe * this.hNi / 500;
        this.WN.clear();
        for (int i2 = 0; i2 < this.hNb.size(); ++i2) {
            ejz ejz2 = ((ejo)this.hNb.get((int)i2)).foK;
            if (ejz2 != null && (ejz2.fpI < (float)n2 || ejz2.fpI > (float)n3)) continue;
            this.WN.add(i2);
        }
        this.hNa.updateUI();
    }

    private void blD() {
        ejz ejz2;
        int n2;
        for (int i2 = 0; i2 < 500; ++i2) {
            this.hNf[i2] = 0;
        }
        float f2 = -1.0f;
        for (n2 = 0; n2 < this.hNb.size(); ++n2) {
            ejz2 = ((ejo)this.hNb.get((int)n2)).foK;
            if (ejz2 == null || !(ejz2.fpI < 30000.0f) || f2 != -1.0f && !(ejz2.fpI > f2)) continue;
            f2 = ejz2.fpI;
        }
        f2 = this.hNe;
        for (n2 = 0; n2 < this.hNb.size(); ++n2) {
            int n3;
            ejz2 = ((ejo)this.hNb.get((int)n2)).foK;
            if (ejz2 == null || (n3 = (int)(500.0f * ejz2.fpI / f2)) < 0 || n3 >= 500) continue;
            int n4 = n3;
            this.hNf[n4] = this.hNf[n4] + 1;
        }
        if (this.hNg != null) {
            this.hNg.updateUI();
        }
    }

    private void blE() {
        int n2;
        JFileChooser jFileChooser = new JFileChooser();
        jFileChooser.setCurrentDirectory(new File(hip.igT + "mesh/" + "/"));
        jFileChooser.setMultiSelectionEnabled(true);
        jFileChooser.setFileFilter(new ixr("sfm", "sfm mesh files(*.sfm)"));
        if (jFileChooser.showOpenDialog(this) == 0) {
            for (n2 = 0; n2 < jFileChooser.getSelectedFiles().length; ++n2) {
                File file = jFileChooser.getSelectedFiles()[n2];
                String string = file.getName().toLowerCase();
                if (string.startsWith("terrain_") || string.contains("lake") || string.contains("swamp") || string.contains("water")) continue;
                ejo ejo2 = new ejo();
                ejo2.Filename = file.getAbsolutePath();
                this.hNb.add(ejo2);
            }
        }
        for (n2 = 0; n2 < this.hNb.size(); ++n2) {
            this.WN.add(n2);
        }
        this.hNa.updateUI();
    }

    private void blF() {
        this.tY.setMaximum(this.hNb.size() - 1);
        this.hMU.setEnabled(false);
        this.hMX.setEnabled(false);
        gky gky2 = (gky)this.fx.g(4097);
        gky2.wu(50);
        this.fx.a(gky2);
    }

    public void blG() {
        this.hMU.setEnabled(true);
        this.hMX.setEnabled(true);
        this.blH();
        this.hNa.updateUI();
    }

    public void a(int n2, ejz ejz2) {
        ((ejo)this.hNb.get((int)n2)).foK = ejz2;
        this.tY.setValue(n2);
        if (n2 % 300 == 0) {
            this.blH();
            this.hNa.updateUI();
        }
    }

    private void blH() {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(igi.iQm);
        String string = xStream.toXML(this.hNb);
        String string2 = hip.igT + "xml-files/worldbuilder/mesh_texel_stats.xml";
        kqo.c(new jtz(string2), string);
        this.blD();
    }

    private void blI() {
        String string;
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(igi.iQm);
        String string2 = hip.igT + "xml-files/worldbuilder/mesh_texel_stats.xml";
        try {
            string = kqo.qH(string2);
        }
        catch (Exception exception) {
            return;
        }
        try {
            this.hNb = (List)xStream.fromXML(string);
        }
        catch (Exception exception) {
            dkh.c(5, this.getClass().getName(), "loadStats() :failed to xstream file " + string);
            exception.printStackTrace();
        }
        this.blD();
        Collections.sort(this.hNb);
        this.WN.clear();
        for (int i2 = 0; i2 < this.hNb.size(); ++i2) {
            this.WN.add(i2);
        }
    }

    public String yd(int n2) {
        return ((ejo)this.hNb.get((int)n2)).Filename;
    }

    public boolean ye(int n2) {
        return ((ejo)this.hNb.get((int)n2)).foK != null;
    }

    static /* synthetic */ void a(gxw gxw2, ActionEvent actionEvent) {
        gxw2.cl(actionEvent);
    }

    static /* synthetic */ void a(gxw gxw2) {
        gxw2.blF();
    }

    static /* synthetic */ void b(gxw gxw2) {
        gxw2.blE();
    }

    static /* synthetic */ void c(gxw gxw2) {
        gxw2.blC();
    }

    static /* synthetic */ void d(gxw gxw2) {
        gxw2.blB();
    }

    static /* synthetic */ void e(gxw gxw2) {
        gxw2.aCy();
    }

    static /* synthetic */ int a(gxw gxw2, int n2) {
        gxw2.hNh = n2;
        return gxw2.hNh;
    }

    static /* synthetic */ int b(gxw gxw2, int n2) {
        gxw2.hNi = n2;
        return gxw2.hNi;
    }

    static /* synthetic */ int f(gxw gxw2) {
        return gxw2.hNh;
    }

    static /* synthetic */ int g(gxw gxw2) {
        return gxw2.hNi;
    }

    static /* synthetic */ int[] h(gxw gxw2) {
        return gxw2.hNf;
    }

    static /* synthetic */ int i(gxw gxw2) {
        return gxw2.hNe;
    }

    static /* synthetic */ Vector j(gxw gxw2) {
        return gxw2.WN;
    }
}

