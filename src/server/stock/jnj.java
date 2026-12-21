// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.LayoutManager;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import org.jdesktop.layout.GroupLayout;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker$MarkerTypes;

public class jnj
extends JInternalFrame {
    private JTextField hcZ;
    private JButton jLf;
    private JButton hdd;
    private JButton ayo;
    private JCheckBox jLg;
    private JCheckBox jLh;
    private JPanel daL;
    private JCheckBox jLi;
    private JButton hde;
    private JTextField hdf;
    private JLabel dv;
    private JPanel tV;
    private JPanel tX;
    private lfw hdh;
    private frh fx;

    public jnj() {
        this.hf();
        this.it();
    }

    private void hf() {
        this.tV = new JPanel();
        this.hdf = new JTextField();
        this.dv = new JLabel();
        this.hcZ = new JTextField();
        this.daL = new JPanel();
        this.tX = new JPanel();
        this.ayo = new JButton();
        this.hde = new JButton();
        this.hdd = new JButton();
        this.jLi = new JCheckBox();
        this.jLh = new JCheckBox();
        this.jLg = new JCheckBox();
        this.jLf = new JButton();
        this.setClosable(true);
        this.setIconifiable(true);
        this.setTitle("Level Converter");
        this.hdf.setEditable(false);
        this.dv.setText("Selected Tile(s):");
        this.hcZ.setEditable(false);
        GroupLayout groupLayout = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.dv).addPreferredGap(0).add((Component)this.hdf, -1, 313, Short.MAX_VALUE).add(18, 18, 18).add((Component)this.hcZ, -2, 80, -2).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.dv).add((Component)this.hdf, -2, -1, -2).add((Component)this.hcZ, -2, -1, -2)).addContainerGap(-1, Short.MAX_VALUE)));
        GroupLayout groupLayout2 = new GroupLayout((Container)this.daL);
        this.daL.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(0, 512, Short.MAX_VALUE));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(0, 524, Short.MAX_VALUE));
        this.ayo.setText("Convert Selected");
        this.ayo.addActionListener(new ldx(this));
        this.hde.setText("Select All");
        this.hde.addActionListener(new ldu(this));
        this.hdd.setText("Clear All");
        this.hdd.addActionListener(new lds(this));
        this.jLi.setText("Process Dynamic Data ONLY");
        this.jLi.addActionListener(new ldr(this));
        this.jLh.setSelected(true);
        this.jLh.setText("Edit \"zones.xml\"");
        this.jLh.addActionListener(new ldq(this));
        this.jLg.setText("Create zones for empty levels");
        this.jLf.setText("StitchNormals");
        GroupLayout groupLayout3 = new GroupLayout((Container)this.tX);
        this.tX.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add(21, 21, 21).add((Component)this.jLg)).add((Component)this.jLh).add((Component)this.jLi)).addPreferredGap(0, 43, Short.MAX_VALUE).add((Component)this.jLf).addPreferredGap(0).add((GroupLayout.Group)groupLayout3.createParallelGroup(2, false).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((Component)this.hdd, -2, 79, -2).addPreferredGap(0).add((Component)this.hde)).add((Component)this.ayo, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout3.createParallelGroup(2).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((Component)this.ayo).addPreferredGap(0).add((GroupLayout.Group)groupLayout3.createParallelGroup(3).add((Component)this.hde).add((Component)this.hdd).add((Component)this.jLf))).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((Component)this.jLi).addPreferredGap(0).add((Component)this.jLh).addPreferredGap(0).add((Component)this.jLg))).addContainerGap(-1, Short.MAX_VALUE)));
        GroupLayout groupLayout4 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((Component)this.daL, -1, -1, Short.MAX_VALUE).add((Component)this.tV, -1, -1, Short.MAX_VALUE).add(2, (Component)this.tX, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((Component)this.tV, -2, -1, -2).addPreferredGap(0).add((Component)this.daL, -1, -1, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.tX, -2, -1, -2).addContainerGap()));
        this.pack();
    }

    private void bW(ActionEvent actionEvent) {
        this.hdh.clo();
    }

    private void bX(ActionEvent actionEvent) {
        this.hdh.selectAll();
    }

    private void bY(ActionEvent actionEvent) {
        this.boJ();
    }

    private void cJ(ActionEvent actionEvent) {
        if (this.jLh.isSelected()) {
            this.jLi.setSelected(false);
            this.jLg.setEnabled(true);
        }
    }

    private void cK(ActionEvent actionEvent) {
        if (this.jLi.isSelected()) {
            this.jLh.setSelected(false);
            this.jLg.setSelected(false);
            this.jLg.setEnabled(false);
        }
    }

    private void it() {
        this.jLf.addActionListener(new ldp(this));
        this.hdh = new lfw();
        this.daL.add((Component)this.hdh, "Center");
        this.daL.repaint();
        new Thread(new fvu(this, null)).start();
    }

    private void Vr() {
        jkc jkc2 = (jkc)this.fx.uk(4111);
        ArrayList arrayList = kvs.cgy();
        int[][] nArray = this.hdh.clp();
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            for (int i3 = 0; i3 < nArray[i2].length; ++i3) {
                if (nArray[i2][i3] == 0) continue;
                String string = "terrain_" + hip.i(new o(i2, i3)).toLowerCase();
                arrayList.add(string);
            }
        }
        String[] stringArray = new String[arrayList.size()];
        stringArray = arrayList.toArray(stringArray);
        jkc2.C(stringArray);
        this.fx.a(jkc2, null, null);
    }

    private synchronized void baG() {
        Point point = this.hdh.clq();
        if (point == null) {
            return;
        }
        List list = this.hdh.clr();
        cq cq2 = new cq();
        cq2.getDefaultSize().height = 10;
        cq2.getDefaultSize().width = 10;
        cq2.c(Color.cyan);
        cq2.a(Color.cyan);
        cq2.a(SFMinimapMarker$MarkerTypes.SPAWN_POINT);
        cq2.a(point);
        list.clear();
        list.add(cq2);
        this.hdh.k(null);
    }

    private void boJ() {
        ArrayList arrayList = kvs.cgy();
        int[][] nArray = this.hdh.clp();
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            for (int i3 = 0; i3 < nArray[i2].length; ++i3) {
                jtz jtz2;
                if (nArray[i2][i3] == 0 || !(jtz2 = new jtz(hip.igT + "xml-files/objectspace/built_tiles/" + hip.i(new o(i2, i3)).toLowerCase())).exists()) continue;
                arrayList.add(jtz2);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        bqz bqz2 = new bqz();
        bqz2.a(arrayList, false);
        bqz2.dx(!this.jLi.isSelected());
        bqz2.dw(this.jLh.isSelected());
        bqz2.dv(this.jLg.isSelected());
        jlp jlp2 = (jlp)this.fx.g(4124);
        jlp2.hD(bvd.cVT);
        jlp2.jKb = bqz2;
        this.fx.a(jlp2);
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    static /* synthetic */ void a(jnj jnj2, ActionEvent actionEvent) {
        jnj2.bY(actionEvent);
    }

    static /* synthetic */ void b(jnj jnj2, ActionEvent actionEvent) {
        jnj2.bX(actionEvent);
    }

    static /* synthetic */ void c(jnj jnj2, ActionEvent actionEvent) {
        jnj2.bW(actionEvent);
    }

    static /* synthetic */ void d(jnj jnj2, ActionEvent actionEvent) {
        jnj2.cK(actionEvent);
    }

    static /* synthetic */ void e(jnj jnj2, ActionEvent actionEvent) {
        jnj2.cJ(actionEvent);
    }

    static /* synthetic */ void a(jnj jnj2) {
        jnj2.Vr();
    }

    static /* synthetic */ lfw b(jnj jnj2) {
        return jnj2.hdh;
    }

    static /* synthetic */ JTextField c(jnj jnj2) {
        return jnj2.hdf;
    }

    static /* synthetic */ JTextField d(jnj jnj2) {
        return jnj2.hcZ;
    }

    static /* synthetic */ void e(jnj jnj2) {
        jnj2.baG();
    }
}

