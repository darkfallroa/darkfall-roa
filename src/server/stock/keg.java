// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;
import spenefett.util.SFGUID;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker$MarkerTypes;

public class keg
extends JInternalFrame {
    private JTextField hcZ;
    private JButton avr;
    private JPanel daL;
    private JTextField hdf;
    private JLabel dv;
    private JPanel tV;
    private lfw hdh;
    private frh fx;

    public keg() {
        this.hf();
        this.it();
    }

    private void hf() {
        this.tV = new JPanel();
        this.dv = new JLabel();
        this.hdf = new JTextField();
        this.hcZ = new JTextField();
        this.daL = new JPanel();
        this.avr = new JButton();
        this.setClosable(true);
        this.dv.setText("Selected Tile(s):");
        this.hdf.setEditable(false);
        this.hcZ.setEditable(false);
        GroupLayout groupLayout = new GroupLayout(this.daL);
        this.daL.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 629, Short.MAX_VALUE));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 523, Short.MAX_VALUE));
        this.avr.setText("Load");
        this.avr.addActionListener(new lrs(this));
        GroupLayout groupLayout2 = new GroupLayout(this.tV);
        this.tV.setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addComponent(this.dv).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.hdf, -2, 333, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 125, Short.MAX_VALUE).addComponent(this.hcZ, -2, 90, -2)).addComponent(this.daL, GroupLayout.Alignment.TRAILING, -1, -1, Short.MAX_VALUE).addComponent(this.avr)).addContainerGap()));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.dv).addComponent(this.hdf, -2, -1, -2).addComponent(this.hcZ, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.daL, -1, -1, Short.MAX_VALUE).addGap(27, 27, 27).addComponent(this.avr).addContainerGap()));
        GroupLayout groupLayout3 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout3);
        groupLayout3.setHorizontalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addComponent(this.tV, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        groupLayout3.setVerticalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addComponent(this.tV, -1, -1, Short.MAX_VALUE).addContainerGap()));
        this.pack();
    }

    private void q(ActionEvent actionEvent) {
        this.bVQ();
    }

    private void it() {
        this.hdh = new lfw();
        this.daL.add((Component)this.hdh, "Center");
        this.daL.repaint();
        new Thread(new khj(this, null)).start();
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

    private void bVQ() {
        Object object;
        ArrayList arrayList = kvs.cgy();
        int[][] nArray = this.hdh.clp();
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            for (int i3 = 0; i3 < nArray[i2].length; ++i3) {
                Object object2;
                if (nArray[i2][i3] == 0 || !((File)(object2 = new jtz(hip.igT + "xml-files/objectspace/built_tiles/" + hip.i(new o(i2, i3)).toLowerCase()))).exists()) continue;
                arrayList.add(object2);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        ktd ktd2 = new ktd();
        Map map2 = kvs.cgz();
        for (Comparable<File> comparable : arrayList) {
            object = comparable.bUB();
            if (object == null || ((jtz[])object).length == 0) {
                return;
            }
            for (jtz jtz2 : object) {
                String string;
                if (jtz2.isDirectory() || !(string = jtz2.getAbsolutePath().toLowerCase()).endsWith(".xml")) continue;
                SFGUID sFGUID = ktd2.au(jtz2);
                if (sFGUID == null) {
                    dkh.c(4, this.getClass().getSimpleName(), "loadLevels() : File is not an ObjectSpace: " + jtz2);
                    continue;
                }
                if (map2.containsKey(sFGUID)) {
                    String string2 = "[" + jtz2.getName() + "] has the same GUID [" + sFGUID + "] as file [" + (String)map2.get(sFGUID) + "] that is already loaded. Fix this GUID conflict. Aborting load.";
                    dkh.c(5, this.getClass().getSimpleName(), "loadLevels() : " + string2);
                    JOptionPane.showMessageDialog(this, string2, "Error loading tile", 0);
                    return;
                }
                map2.put(sFGUID, string);
            }
        }
        dkh.c(0, this.getClass().getSimpleName(), "loadLevels() : GUIDs are ok. Lets actually load stuff.");
        for (Comparable<File> comparable : map2.keySet()) {
            object = (String)map2.get(comparable);
            gky gky2 = (gky)this.fx.g(4097);
            gky2.hD(bvd.cVT);
            gky2.l(bvd.cUO);
            gky2.wu(1);
            gky2.setFileName((String)object);
            this.fx.a(gky2);
        }
        map2.clear();
        this.dispose();
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    static /* synthetic */ void a(keg keg2, ActionEvent actionEvent) {
        keg2.q(actionEvent);
    }

    static /* synthetic */ lfw a(keg keg2) {
        return keg2.hdh;
    }

    static /* synthetic */ JTextField b(keg keg2) {
        return keg2.hdf;
    }

    static /* synthetic */ JTextField c(keg keg2) {
        return keg2.hcZ;
    }

    static /* synthetic */ void d(keg keg2) {
        keg2.baG();
    }
}

