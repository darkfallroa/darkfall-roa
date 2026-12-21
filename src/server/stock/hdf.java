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
import javax.swing.BorderFactory;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker$MarkerTypes;

public class hdf
extends JInternalFrame {
    private JTextField hcZ;
    private JButton hdd;
    private JButton ayo;
    private JPanel daL;
    private JButton hUp;
    private JButton hde;
    private JTextField hdf;
    private JLabel dv;
    private JPanel tV;
    private JPanel tX;
    private JProgressBar tY;
    private lfw hdh;
    private frh fx;
    private boolean hUq = false;
    private boolean hUr = false;

    public hdf() {
        this.hf();
        this.it();
    }

    private void hf() {
        this.tV = new JPanel();
        this.ayo = new JButton();
        this.hUp = new JButton();
        this.daL = new JPanel();
        this.hcZ = new JTextField();
        this.hdf = new JTextField();
        this.dv = new JLabel();
        this.hdd = new JButton();
        this.hde = new JButton();
        this.tX = new JPanel();
        this.tY = new JProgressBar();
        this.setClosable(true);
        this.setIconifiable(true);
        this.setTitle("Convert Dungeon");
        this.ayo.setText("Convert");
        this.ayo.addActionListener(new hfb(this));
        this.hUp.setText("Move Dungeon to Tile");
        this.hUp.addActionListener(new hev(this));
        GroupLayout groupLayout = new GroupLayout(this.daL);
        this.daL.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 532, Short.MAX_VALUE));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 525, Short.MAX_VALUE));
        this.hcZ.setEditable(false);
        this.hdf.setEditable(false);
        this.dv.setText("Selected Tile(s):");
        this.hdd.setText("Clear All");
        this.hdd.addActionListener(new hex(this));
        this.hde.setText("Select All");
        this.hde.addActionListener(new hey(this));
        this.tX.setBorder(BorderFactory.createTitledBorder("Progress"));
        GroupLayout groupLayout2 = new GroupLayout(this.tX);
        this.tX.setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addComponent(this.tY, -1, 500, Short.MAX_VALUE).addContainerGap()));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addComponent(this.tY, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        GroupLayout groupLayout3 = new GroupLayout(this.tV);
        this.tV.setLayout(groupLayout3);
        groupLayout3.setHorizontalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addComponent(this.hUp).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.ayo).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 166, Short.MAX_VALUE).addComponent(this.hdd).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.hde)).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.TRAILING, false).addGroup(GroupLayout.Alignment.LEADING, groupLayout3.createSequentialGroup().addContainerGap().addComponent(this.tX, -1, -1, Short.MAX_VALUE)).addGroup(GroupLayout.Alignment.LEADING, groupLayout3.createSequentialGroup().addContainerGap().addComponent(this.daL, -1, -1, Short.MAX_VALUE)).addGroup(GroupLayout.Alignment.LEADING, groupLayout3.createSequentialGroup().addGap(20, 20, 20).addComponent(this.dv).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.hdf, -2, 333, -2).addGap(18, 18, 18).addComponent(this.hcZ, -2, 90, -2)))).addContainerGap()));
        groupLayout3.setVerticalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.dv).addComponent(this.hdf, -2, -1, -2).addComponent(this.hcZ, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.daL, -2, -1, -2).addGap(18, 18, 18).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.hUp).addComponent(this.ayo).addComponent(this.hde).addComponent(this.hdd)).addGap(18, 18, 18).addComponent(this.tX, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        GroupLayout groupLayout4 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout4);
        groupLayout4.setHorizontalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout4.createSequentialGroup().addComponent(this.tV, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        groupLayout4.setVerticalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout4.createSequentialGroup().addComponent(this.tV, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        this.pack();
    }

    private void cm(ActionEvent actionEvent) {
        this.boK();
    }

    private void bY(ActionEvent actionEvent) {
        this.boJ();
    }

    private void bW(ActionEvent actionEvent) {
        this.hdh.clo();
    }

    private void bX(ActionEvent actionEvent) {
        this.hdh.selectAll();
    }

    private void it() {
        this.hdh = new lfw();
        this.daL.add((Component)this.hdh, "Center");
        this.daL.repaint();
        new Thread(new ffy(this, null)).start();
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

    private List boI() {
        ArrayList arrayList = kvs.cgy();
        int[][] nArray = this.hdh.clp();
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            for (int i3 = 0; i3 < nArray[i2].length; ++i3) {
                jtz[] jtzArray;
                jtz jtz2;
                if (nArray[i2][i3] == 0 || !(jtz2 = new jtz(hip.igT + "xml-files/objectspace/dungeons/" + hip.i(new o(i2, i3)).toLowerCase())).exists()) continue;
                for (jtz jtz3 : jtzArray = jtz2.bUB()) {
                    if (!jtz3.isDirectory() || !jtz3.getName().startsWith("dungeon")) continue;
                    arrayList.add(jtz3);
                }
            }
        }
        return arrayList;
    }

    private void boJ() {
        Object object;
        Object object22;
        List list = this.boI();
        if (list.isEmpty()) {
            return;
        }
        boolean bl2 = true;
        for (Object object22 : list) {
            String string;
            this.Z((jtz)object22);
            if (!this.hUq) {
                string = "No Portal in dungeon: " + ((File)object22).getName() + " for Tile [" + ((jtz)object22).bUC().getName() + "]. Can not convert.";
                dkh.c(5, this.getClass().getSimpleName(), "moveDungeon() : " + string);
                JOptionPane.showMessageDialog(this, string, "Error Converting dungeon", 0);
                bl2 = false;
            }
            if (this.hUr) continue;
            string = "No Sphere in dungeon" + ((File)object22).getName() + " for Tile [" + ((jtz)object22).bUC().getName() + "]. Can not convert.";
            dkh.c(5, this.getClass().getSimpleName(), "moveDungeon() : " + string);
            JOptionPane.showMessageDialog(this, string, "Error Converting dungeon", 0);
            bl2 = false;
        }
        if (!bl2) {
            object = "A Dungeon is missing essential files. Not Converting";
            dkh.c(5, this.getClass().getSimpleName(), "moveDungeon() : " + (String)object);
            JOptionPane.showMessageDialog(this, object, "Error Converting dungeon", 0);
            return;
        }
        object = new bqz();
        ((bqz)object).a(list, true);
        ((bqz)object).dx(true);
        object22 = (jlp)this.fx.g(4124);
        ((SFMessageBase)object22).hD(bvd.cVT);
        ((jlp)object22).jKb = object;
        this.fx.a((SFMessageBase)object22);
    }

    private void boK() {
        List list = this.boI();
        if (list.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Could not find any files");
            return;
        }
        for (jtz jtz2 : list) {
            this.Z(jtz2);
        }
        JOptionPane.showMessageDialog(this, "Moving done. Check log for errors");
    }

    private void Z(jtz jtz2) {
        Object object;
        if (!jtz2.exists() || !jtz2.isDirectory()) {
            dkh.c(4, this.getClass().getSimpleName(), "moveDungeon() : File [" + jtz2 + "] is invalid.");
            return;
        }
        String string = kqo.qR(jtz2.bUC().getName());
        int n2 = -1;
        try {
            n2 = Integer.parseInt(jtz2.getName().substring(jtz2.getName().length() - 1));
        }
        catch (NumberFormatException numberFormatException) {
            numberFormatException.printStackTrace();
        }
        if (n2 == -1) {
            JOptionPane.showMessageDialog(this, "Dungeon directory name has wrong format. Check the Wiki.  -> " + jtz2, "Error finding dungeon number.", 0);
            return;
        }
        dkh.c(0, this.getClass().getSimpleName(), "moveDungeon() : Level for dungeon = " + string);
        SFVector3 sFVector3 = hip.lI(string);
        sFVector3.x += 512.0f;
        sFVector3.z += 512.0f;
        SFVector3 sFVector32 = null;
        ArrayList arrayList = kvs.cgy();
        jtz[] jtzArray = jtz2.a(new fyp("xml"));
        String string2 = kqo.qM(hip.igT + "xml-files/objectspace/");
        for (jtz object22 : jtzArray) {
            if (object22.isDirectory()) continue;
            object = kqo.qM(object22.getAbsolutePath());
            assert (((String)object).startsWith(string2)) : "OSFilename does not start with Dir filename.";
            object = ((String)object).substring(string2.length());
            arrayList.add(object);
        }
        Map map2 = kvs.cgz();
        ktd ktd2 = new ktd();
        if (arrayList != null && !arrayList.isEmpty()) {
            for (String string3 : arrayList) {
                map2.putAll(ktd2.c(jtz2, string3, false));
            }
        }
        this.hUq = false;
        this.hUr = false;
        for (kof kof2 : map2.values()) {
            if (kof2 instanceof jrm) {
                sFVector32 = ((jrm)kof2).getPosition();
                object = "Got Sphereshape with position = " + sFVector32;
                dkh.c(0, this.getClass().getSimpleName(), "convertObjectsToCity() : " + (String)object);
                this.hUr = true;
            } else if (kof2 instanceof gjn) {
                object = (gjn)kof2;
                dkh.c(0, this.getClass().getSimpleName(), "convertToLevelFormat() : Found SFPortalRepresentationObject in: " + string);
                this.hUq = true;
            }
            if (!this.hUq || !this.hUr) continue;
            break;
        }
        if (sFVector32 == null) {
            dkh.c(5, this.getClass().getSimpleName(), "moveDungeon() : SpherePosition is null. Prolly missing Sphere Shape object in dungeon");
            JOptionPane.showMessageDialog(this, "Missing Sphere shape object in Dungeon files!", "Error Moving dungeon", 0);
            return;
        }
        SFVector3 sFVector33 = new SFVector3(sFVector3);
        sFVector33.subtract(sFVector32);
        sFVector33.y = (float)(-2000 * n2) - sFVector32.y;
        eky eky2 = new eky();
        eky2.hn(true);
        eky2.a(jtzArray, 1.0, sFVector33);
        dkh.c(0, this.getClass().getSimpleName(), "moveDungeon() : Moved file [" + jtz2.getName() + "] this much: " + sFVector33);
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    static /* synthetic */ void a(hdf hdf2, ActionEvent actionEvent) {
        hdf2.bY(actionEvent);
    }

    static /* synthetic */ void b(hdf hdf2, ActionEvent actionEvent) {
        hdf2.cm(actionEvent);
    }

    static /* synthetic */ void c(hdf hdf2, ActionEvent actionEvent) {
        hdf2.bW(actionEvent);
    }

    static /* synthetic */ void d(hdf hdf2, ActionEvent actionEvent) {
        hdf2.bX(actionEvent);
    }

    static /* synthetic */ lfw a(hdf hdf2) {
        return hdf2.hdh;
    }

    static /* synthetic */ JTextField b(hdf hdf2) {
        return hdf2.hdf;
    }

    static /* synthetic */ JTextField c(hdf hdf2) {
        return hdf2.hcZ;
    }

    static /* synthetic */ void d(hdf hdf2) {
        hdf2.baG();
    }
}

