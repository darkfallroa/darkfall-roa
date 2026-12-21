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
import spenefett.util.SFDarkfallConfig;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker$MarkerTypes;
import spenefett.worldbuilder.managers.SFLevelConverter;

public class opa
extends JInternalFrame {
    JTextField bxtx;
    private JButton bxxg;
    private JButton bxty;
    private JButton bwop;
    private JCheckBox bxxh;
    private JCheckBox bxxi;
    private JCheckBox bxxj;
    private JPanel bxtz;
    private JCheckBox bxxk;
    private JButton bxft;
    JTextField bxub;
    private JLabel icj;
    private JPanel bwcf;
    private JPanel bwih;
    oxc bxuc;
    private nvt bwdk;

    public opa() {
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.bxub = new JTextField();
        this.icj = new JLabel();
        this.bxtx = new JTextField();
        this.bxtz = new JPanel();
        this.bwih = new JPanel();
        this.bwop = new JButton();
        this.bxft = new JButton();
        this.bxty = new JButton();
        this.bxxk = new JCheckBox();
        this.bxxj = new JCheckBox();
        this.bxxh = new JCheckBox();
        this.bxxi = new JCheckBox();
        this.bxxg = new JButton();
        this.setClosable(true);
        this.setIconifiable(true);
        this.setTitle("Level Converter");
        this.bxub.setEditable(false);
        this.icj.setText("Selected Tile(s):");
        this.bxtx.setEditable(false);
        GroupLayout groupLayout = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.icj).addPreferredGap(0).add((Component)this.bxub, -1, 313, Short.MAX_VALUE).add(18, 18, 18).add((Component)this.bxtx, -2, 80, -2).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.icj).add((Component)this.bxub, -2, -1, -2).add((Component)this.bxtx, -2, -1, -2)).addContainerGap(-1, Short.MAX_VALUE)));
        GroupLayout groupLayout2 = new GroupLayout((Container)this.bxtz);
        this.bxtz.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(0, 512, Short.MAX_VALUE));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(0, 524, Short.MAX_VALUE));
        this.bwop.setText("Convert Selected");
        this.bwop.addActionListener(new opb(this));
        this.bxft.setText("Select All");
        this.bxft.addActionListener(new opc(this));
        this.bxty.setText("Clear All");
        this.bxty.addActionListener(new opd(this));
        this.bxxk.setText("Process Dynamic Data ONLY");
        this.bxxk.addActionListener(new ope(this));
        this.bxxj.setSelected(true);
        this.bxxj.setText("Edit \"zones.xml\"");
        this.bxxj.addActionListener(new opf(this));
        this.bxxh.setText("Create zones for empty levels");
        this.bxxi.setText("Write map marker objects file WARNING: Completely overwrites map_markers.xml file");
        this.bxxg.setText("StitchNormals");
        GroupLayout groupLayout3 = new GroupLayout((Container)this.bwih);
        this.bwih.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.bxxi).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add(21, 21, 21).add((Component)this.bxxh)).add((Component)this.bxxj).add((Component)this.bxxk)).addPreferredGap(0, 43, Short.MAX_VALUE).add((Component)this.bxxg).addPreferredGap(0).add((GroupLayout.Group)groupLayout3.createParallelGroup(2, false).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((Component)this.bxty, -2, 79, -2).addPreferredGap(0).add((Component)this.bxft)).add((Component)this.bwop, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout3.createParallelGroup(2).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((Component)this.bwop).addPreferredGap(0).add((GroupLayout.Group)groupLayout3.createParallelGroup(3).add((Component)this.bxft).add((Component)this.bxty).add((Component)this.bxxg))).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((Component)this.bxxi).addPreferredGap(0).add((Component)this.bxxk).addPreferredGap(0).add((Component)this.bxxj).addPreferredGap(0).add((Component)this.bxxh))).addContainerGap(-1, Short.MAX_VALUE)));
        GroupLayout groupLayout4 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((Component)this.bxtz, -1, -1, Short.MAX_VALUE).add((Component)this.bwcf, -1, -1, Short.MAX_VALUE).add(2, (Component)this.bwih, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((Component)this.bwcf, -2, -1, -2).addPreferredGap(0).add((Component)this.bxtz, -1, -1, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.bwih, -2, -1, -2).addContainerGap()));
        this.pack();
    }

    void adt(ActionEvent actionEvent) {
        this.bxuc.tte();
    }

    void acl(ActionEvent actionEvent) {
        this.bxuc.mvn();
    }

    void ads(ActionEvent actionEvent) {
        this.tom();
    }

    void adu(ActionEvent actionEvent) {
        if (this.bxxj.isSelected()) {
            this.bxxk.setSelected(false);
            this.bxxh.setEnabled(true);
        }
    }

    void adv(ActionEvent actionEvent) {
        if (this.bxxk.isSelected()) {
            this.bxxj.setSelected(false);
            this.bxxh.setSelected(false);
            this.bxxh.setEnabled(false);
        }
    }

    private void tes() {
        this.bxxg.addActionListener(new opg(this));
        this.bxuc = new oxc();
        this.bxtz.add((Component)this.bxuc, "Center");
        this.bxtz.repaint();
        new Thread(new oph(this)).start();
    }

    void tpd() {
        mor mor2 = (mor)this.bwdk.atj(4111);
        ArrayList arrayList = ner.rzj();
        int[][] nArray = this.bxuc.ttf();
        for (int i = 0; i < nArray.length; ++i) {
            for (int j = 0; j < nArray[i].length; ++j) {
                if (nArray[i][j] == 0) continue;
                String string = "terrain_" + SFDarkfallConfig.aag(new ngk(i, j)).toLowerCase();
                arrayList.add(string);
            }
        }
        String[] stringArray = new String[arrayList.size()];
        stringArray = arrayList.toArray(stringArray);
        mor2.abt(stringArray);
        this.bwdk.aaa(mor2, null, null);
    }

    synchronized void tok() {
        Point point = this.bxuc.ttg();
        if (point == null) {
            return;
        }
        List list = this.bxuc.tth();
        SFMinimapMarker sFMinimapMarker = new SFMinimapMarker();
        sFMinimapMarker.tpw().height = 10;
        sFMinimapMarker.tpw().width = 10;
        sFMinimapMarker.aaf(Color.cyan);
        sFMinimapMarker.aad(Color.cyan);
        sFMinimapMarker.aaa(SFMinimapMarker$MarkerTypes.SPAWN_POINT);
        sFMinimapMarker.aai(point);
        list.clear();
        list.add(sFMinimapMarker);
        this.bxuc.aak(null);
    }

    private void tom() {
        ArrayList arrayList = ner.rzj();
        int[][] nArray = this.bxuc.ttf();
        for (int i = 0; i < nArray.length; ++i) {
            for (int j = 0; j < nArray[i].length; ++j) {
                lqo lqo2;
                if (nArray[i][j] == 0 || !(lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/objectspace/built_tiles/" + SFDarkfallConfig.aag(new ngk(i, j)).toLowerCase())).exists()) continue;
                arrayList.add(lqo2);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        SFLevelConverter sFLevelConverter = new SFLevelConverter();
        sFLevelConverter.aac(arrayList, false);
        sFLevelConverter.bss(!this.bxxk.isSelected());
        sFLevelConverter.bsr(this.bxxj.isSelected());
        sFLevelConverter.bsp(this.bxxh.isSelected());
        sFLevelConverter.bsq(this.bxxi.isSelected());
        hfy hfy2 = (hfy)this.bwdk.aac(4124);
        hfy2.bfa(net.boyu);
        hfy2.aknb = sFLevelConverter;
        this.bwdk.aaa(hfy2);
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }
}

