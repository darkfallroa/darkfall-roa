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
import spenefett.util.SFDarkfallConfig;

public class ops
extends JInternalFrame {
    private JButton byfg;
    private JButton byfh;
    private JButton byfi;
    private JButton byfj;
    private JButton byfk;
    private JPanel byfl;
    private JTable byfm;
    private JProgressBar bwii;
    private JScrollPane hzy;
    public List byfn = ner.rzj();
    private nvt bwdk = null;
    public static ops byfo = null;
    private final int byfp = 500;
    int byfq = 400;
    int[] byfr = new int[500];
    private oqa byfs = null;
    int byft = 10;
    int byfu = 100;
    Vector byfv = new Vector();

    public ops() {
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.hzy = new JScrollPane();
        this.byfm = new JTable();
        this.byfg = new JButton();
        this.byfj = new JButton();
        this.bwii = new JProgressBar();
        this.byfl = new JPanel();
        this.byfi = new JButton();
        this.byfh = new JButton();
        this.byfk = new JButton();
        this.setTitle("Mesh Texel Statistics");
        this.byfm.setModel(new DefaultTableModel(new Object[][]{{null, null, null, null}, {null, null, null, null}, {null, null, null, null}, {null, null, null, null}}, new String[]{"Title 1", "Title 2", "Title 3", "Title 4"}));
        this.hzy.setViewportView(this.byfm);
        this.byfg.setText("Add Mesh Files");
        this.byfj.setText("Process");
        this.byfl.setBorder(BorderFactory.createBevelBorder(0));
        GroupLayout groupLayout = new GroupLayout(this.byfl);
        this.byfl.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 701, Short.MAX_VALUE));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 249, Short.MAX_VALUE));
        this.byfi.setText("Filter");
        this.byfh.setText("Clear");
        this.byfk.setText("ResetSel");
        this.byfk.addActionListener(new opt(this));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout2.createSequentialGroup().addContainerGap().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.hzy, GroupLayout.Alignment.LEADING, -1, 705, Short.MAX_VALUE).addComponent(this.byfl, GroupLayout.Alignment.LEADING, -1, -1, Short.MAX_VALUE).addGroup(GroupLayout.Alignment.LEADING, groupLayout2.createSequentialGroup().addComponent(this.byfg).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.byfi).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.byfh).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.byfk).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, -1, Short.MAX_VALUE).addComponent(this.byfj, -2, 93, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bwii, -2, 290, -2))).addContainerGap()));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.byfg).addComponent(this.byfi).addComponent(this.byfh).addComponent(this.byfj).addComponent(this.byfk)).addComponent(this.bwii, -2, 23, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.hzy, -2, 359, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.byfl, -1, -1, Short.MAX_VALUE)));
        this.pack();
    }

    void adw(ActionEvent actionEvent) {
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    private void tes() {
        byfo = this;
        this.setClosable(true);
        this.byfj.addActionListener(new opu(this));
        this.byfg.addActionListener(new opv(this));
        this.byfm.setModel(new opz(this));
        this.tpn();
        this.byfi.addActionListener(new opw(this));
        this.byfs = new oqa(this);
        Dimension dimension = this.byfl.getSize();
        this.byfl.setLayout(new BorderLayout());
        this.byfl.add((Component)this.byfs, "Center");
        this.setResizable(true);
        this.byfk.addActionListener(new opx(this));
        this.byfh.addActionListener(new opy(this));
    }

    void tpf() {
        this.byfv.clear();
        this.byfn.clear();
        this.byfm.updateUI();
    }

    void tpg() {
        int[] nArray = this.byfm.getSelectedRows();
        for (int i = 0; i < nArray.length; ++i) {
            ((opr)this.byfn.get((int)((Integer)this.byfv.get((int)nArray[i])).intValue())).byff = null;
        }
        this.byfm.updateUI();
    }

    void tph() {
        int n = this.byfq * this.byft / 500;
        int n2 = this.byfq * this.byfu / 500;
        this.byfv.clear();
        for (int i = 0; i < this.byfn.size(); ++i) {
            mqm mqm2 = ((opr)this.byfn.get((int)i)).byff;
            if (mqm2 != null && (mqm2.bmxs < (float)n || mqm2.bmxs > (float)n2)) continue;
            this.byfv.add(i);
        }
        this.byfm.updateUI();
    }

    private void tpi() {
        mqm mqm2;
        int n;
        for (int i = 0; i < 500; ++i) {
            this.byfr[i] = 0;
        }
        float f = -1.0f;
        for (n = 0; n < this.byfn.size(); ++n) {
            mqm2 = ((opr)this.byfn.get((int)n)).byff;
            if (mqm2 == null || !(mqm2.bmxs < 30000.0f) || f != -1.0f && !(mqm2.bmxs > f)) continue;
            f = mqm2.bmxs;
        }
        f = this.byfq;
        for (n = 0; n < this.byfn.size(); ++n) {
            int n2;
            mqm2 = ((opr)this.byfn.get((int)n)).byff;
            if (mqm2 == null || (n2 = (int)(500.0f * mqm2.bmxs / f)) < 0 || n2 >= 500) continue;
            int n3 = n2;
            this.byfr[n3] = this.byfr[n3] + 1;
        }
        if (this.byfs != null) {
            this.byfs.updateUI();
        }
    }

    void tpj() {
        int n;
        JFileChooser jFileChooser = new JFileChooser();
        jFileChooser.setCurrentDirectory(new File(SFDarkfallConfig.bprh + "mesh//"));
        jFileChooser.setMultiSelectionEnabled(true);
        jFileChooser.setFileFilter(new pxc("sfm", "sfm mesh files(*.sfm)"));
        if (jFileChooser.showOpenDialog(this) == 0) {
            for (n = 0; n < jFileChooser.getSelectedFiles().length; ++n) {
                File file = jFileChooser.getSelectedFiles()[n];
                String string = file.getName().toLowerCase();
                if (string.startsWith("terrain_") || string.contains("lake") || string.contains("swamp") || string.contains("water")) continue;
                opr opr2 = new opr();
                opr2.Filename = file.getAbsolutePath();
                this.byfn.add(opr2);
            }
        }
        for (n = 0; n < this.byfn.size(); ++n) {
            this.byfv.add(n);
        }
        this.byfm.updateUI();
    }

    void tpk() {
        this.bwii.setMaximum(this.byfn.size() - 1);
        this.byfg.setEnabled(false);
        this.byfj.setEnabled(false);
        hge hge2 = (hge)this.bwdk.aac(4097);
        hge2.cvj(50);
        this.bwdk.aaa(hge2);
    }

    public void tpl() {
        this.byfg.setEnabled(true);
        this.byfj.setEnabled(true);
        this.tpm();
        this.byfm.updateUI();
    }

    public void aaa(int n, mqm mqm2) {
        ((opr)this.byfn.get((int)n)).byff = mqm2;
        this.bwii.setValue(n);
        if (n % 300 == 0) {
            this.tpm();
            this.byfm.updateUI();
        }
    }

    private void tpm() {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(NativeClassLoader.Instance);
        String string = xStream.toXML(this.byfn);
        String string2 = SFDarkfallConfig.bprh + "xml-files/worldbuilder/mesh_texel_stats.xml";
        lqq.aab(new lqo(string2), string);
        this.tpi();
    }

    private void tpn() {
        String string;
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(NativeClassLoader.Instance);
        String string2 = SFDarkfallConfig.bprh + "xml-files/worldbuilder/mesh_texel_stats.xml";
        try {
            string = lqq.bez(string2);
        }
        catch (Exception exception) {
            return;
        }
        try {
            this.byfn = (List)xStream.fromXML(string);
        }
        catch (Exception exception) {
            nhv.aav(5, this.getClass().getName(), "loadStats() :failed to xstream file " + string);
            exception.printStackTrace();
        }
        this.tpi();
        Collections.sort(this.byfn);
        this.byfv.clear();
        for (int i = 0; i < this.byfn.size(); ++i) {
            this.byfv.add(i);
        }
    }

    public String ecy(int n) {
        return ((opr)this.byfn.get((int)n)).Filename;
    }

    public boolean ecz(int n) {
        return ((opr)this.byfn.get((int)n)).byff != null;
    }
}

