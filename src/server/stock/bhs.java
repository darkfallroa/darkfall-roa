// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.geom.Rectangle2D;
import java.io.File;
import java.io.FileFilter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.SwingUtilities;
import org.jdesktop.layout.GroupLayout;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bhs
extends JInternalFrame {
    private float csL = 0.01f;
    private JFrame csM = null;
    private Cursor bvh = new Cursor(3);
    private Cursor csN = new Cursor(0);
    private frh fx = null;
    private fyp csO = new fyp("xml");
    private JCheckBox csP;
    private JCheckBox csQ;
    private JCheckBox csR;
    private JCheckBox csS;
    private JCheckBox csT;
    private JCheckBox csU;
    private JCheckBox csV;
    private JCheckBox csW;
    private JCheckBox csX;
    private JCheckBox csY;
    private JCheckBox csZ;
    private JProgressBar cta;
    private JCheckBox ctb;
    private JCheckBox ctc;
    private JCheckBox ctd;
    private JCheckBox cte;
    private JCheckBox ctf;
    private JCheckBox ctg;
    private JCheckBox cth;
    private JCheckBox cti;
    private JCheckBox ctj;
    private JCheckBox ctk;
    private JButton ctl;
    private JLabel dv;
    private JPanel tV;
    private JPanel tW;
    private JPanel tX;
    private final String[] ctm = new String[]{"hum_f.xml", "hum_m.xml", "dwarf_f.xml", "dwarf_m.xml", "ork_f.xml", "ork_m.xml", "mahirim_f.xml", "mahirim_m.xml", "alfar_f.xml", "alfar_m.xml", "mirdain_f.xml", "mirdain_m.xml"};

    public bhs(JFrame jFrame) {
        this.csM = jFrame;
        this.hf();
        this.cth.setEnabled(false);
    }

    private void hf() {
        this.tV = new JPanel();
        this.ctb = new JCheckBox();
        this.tW = new JPanel();
        this.csP = new JCheckBox();
        this.csY = new JCheckBox();
        this.ctc = new JCheckBox();
        this.csS = new JCheckBox();
        this.csT = new JCheckBox();
        this.csW = new JCheckBox();
        this.csX = new JCheckBox();
        this.csR = new JCheckBox();
        this.csU = new JCheckBox();
        this.csV = new JCheckBox();
        this.ctd = new JCheckBox();
        this.csQ = new JCheckBox();
        this.ctl = new JButton();
        this.tX = new JPanel();
        this.csZ = new JCheckBox();
        this.ctk = new JCheckBox();
        this.cte = new JCheckBox();
        this.cti = new JCheckBox();
        this.ctg = new JCheckBox();
        this.cth = new JCheckBox();
        this.ctf = new JCheckBox();
        this.ctj = new JCheckBox();
        this.cta = new JProgressBar();
        this.dv = new JLabel();
        this.setClosable(true);
        this.setTitle("Darkfall Maintenance Dialog");
        this.tV.setBorder(BorderFactory.createTitledBorder("Redundant files"));
        this.ctb.setText("Remove WorldBuilder-created backup directories");
        this.ctb.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.ctb.setMargin(new Insets(0, 0, 0, 0));
        GroupLayout groupLayout = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.ctb).addContainerGap(276, Short.MAX_VALUE)));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.ctb).addContainerGap(-1, Short.MAX_VALUE)));
        this.tW.setBorder(BorderFactory.createTitledBorder("Consistency checking for built world"));
        this.csP.setText("Check for duplicate objects (same object at same position)");
        this.csP.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.csP.setMargin(new Insets(0, 0, 0, 0));
        this.csY.setText("Check for Wrongly positioned tile objectspaces");
        this.csY.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.csY.setMargin(new Insets(0, 0, 0, 0));
        this.ctc.setText("Resolve OS GUID Conflicts");
        this.ctc.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.ctc.setMargin(new Insets(0, 0, 0, 0));
        this.csS.setText("Check for objects outside of tile");
        this.csS.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.csS.setMargin(new Insets(0, 0, 0, 0));
        this.csS.addActionListener(new j(this));
        this.csT.setText("Check for Objects out of world-bounds");
        this.csT.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.csT.setMargin(new Insets(0, 0, 0, 0));
        this.csT.addActionListener(new h(this));
        this.csW.setText("Check Used Objects");
        this.csW.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.csW.setMargin(new Insets(0, 0, 0, 0));
        this.csX.setText("Check used shaders");
        this.csX.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.csX.setMargin(new Insets(0, 0, 0, 0));
        this.csR.setText("Check for missing tiles");
        this.csR.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.csR.setMargin(new Insets(0, 0, 0, 0));
        this.csU.setText("Check that all Tile OS's have valid Mesh & OS types, and meshes exist.");
        this.csU.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.csU.setMargin(new Insets(0, 0, 0, 0));
        this.csV.setText("Check for tile OSs with wrong GUID");
        this.ctd.setText("Show location of all vendors (in dynamic level file)");
        this.csQ.setText("Check For duplicate sea & built tiles");
        GroupLayout groupLayout2 = new GroupLayout((Container)this.tW);
        this.tW.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.csQ).add((Component)this.ctd).add((Component)this.csV).add((Component)this.csY).add((Component)this.csP).add((Component)this.csS).add((Component)this.ctc).add((Component)this.csT).add((Component)this.csW).add((Component)this.csX).add((Component)this.csR).add((Component)this.csU)).addContainerGap(170, Short.MAX_VALUE)));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.csU).addPreferredGap(0).add((Component)this.csY).addPreferredGap(0).add((Component)this.csP).addPreferredGap(0).add((Component)this.csS).addPreferredGap(0).add((Component)this.ctc).addPreferredGap(0).add((Component)this.csT).addPreferredGap(0).add((Component)this.csW).addPreferredGap(0).add((Component)this.csX).addPreferredGap(0).add((Component)this.csR).addPreferredGap(0).add((Component)this.csV).addPreferredGap(0).add((Component)this.ctd).addPreferredGap(0).add((Component)this.csQ).addContainerGap(-1, Short.MAX_VALUE)));
        this.ctl.setText("Do Maintenenance");
        this.ctl.addActionListener(new g(this));
        this.tX.setBorder(BorderFactory.createTitledBorder("Gamelogic consistency"));
        this.csZ.setText("Find references to non-existing resources");
        this.csZ.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.csZ.setMargin(new Insets(0, 0, 0, 0));
        this.ctk.setText("Validate player animation state mappings");
        this.ctk.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.ctk.setMargin(new Insets(0, 0, 0, 0));
        this.cte.setText("Validate player attachpoints");
        this.cte.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.cte.setMargin(new Insets(0, 0, 0, 0));
        this.cti.setText("Validate Vendor inventories");
        this.cti.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.cti.setMargin(new Insets(0, 0, 0, 0));
        this.ctg.setText("Validate loot inventories");
        this.ctg.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.ctg.setMargin(new Insets(0, 0, 0, 0));
        this.cth.setText("Validate Quest Structure");
        this.cth.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.cth.setMargin(new Insets(0, 0, 0, 0));
        this.cth.addActionListener(new f(this));
        this.ctf.setText("Check engine XML resource types");
        this.ctf.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.ctf.setMargin(new Insets(0, 0, 0, 0));
        this.ctf.addActionListener(new e(this));
        this.ctj.setText("Vendor Sanity check.");
        this.ctj.setToolTipText("Checks all vendor files for errors in files and quests. A sanity check!");
        this.ctj.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.ctj.setMargin(new Insets(0, 0, 0, 0));
        GroupLayout groupLayout3 = new GroupLayout((Container)this.tX);
        this.tX.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createParallelGroup(2, false).add(1, (Component)this.ctk, -1, -1, Short.MAX_VALUE).add(1, (Component)this.csZ, -1, -1, Short.MAX_VALUE)).add((Component)this.cte).add((Component)this.cti).add((Component)this.ctg).add((Component)this.cth).add((Component)this.ctf).add((Component)this.ctj)).addContainerGap(310, Short.MAX_VALUE)));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((Component)this.csZ, -2, 15, -2).addPreferredGap(0).add((Component)this.ctk).addPreferredGap(0).add((Component)this.cte).addPreferredGap(0).add((Component)this.cti).addPreferredGap(0).add((Component)this.ctg).addPreferredGap(0).add((Component)this.cth).addPreferredGap(0).add((Component)this.ctf).addPreferredGap(0).add((Component)this.ctj).addContainerGap(17, Short.MAX_VALUE)));
        this.dv.setText("Progress:");
        GroupLayout groupLayout4 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((Component)this.tV, -1, -1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout4.createSequentialGroup().add((Component)this.ctl).addPreferredGap(0, 213, Short.MAX_VALUE).add((Component)this.dv, -2, 53, -2).addPreferredGap(0).add((Component)this.cta, -2, 162, -2)).add((Component)this.tW, -1, -1, Short.MAX_VALUE).add((Component)this.tX, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((Component)this.tV, -2, -1, -2).addPreferredGap(0).add((Component)this.tW, -2, -1, -2).addPreferredGap(1).add((Component)this.tX, -2, -1, -2).addPreferredGap(0, 27, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout4.createParallelGroup(2).add((GroupLayout.Group)groupLayout4.createParallelGroup(3).add((Component)this.ctl).add((Component)this.dv)).add((Component)this.cta, -2, -1, -2)).addContainerGap()));
        this.pack();
    }

    private void K(ActionEvent actionEvent) {
    }

    private void L(ActionEvent actionEvent) {
    }

    private void M(ActionEvent actionEvent) {
    }

    private void N(ActionEvent actionEvent) {
    }

    private void O(ActionEvent actionEvent) {
        int n2 = 0;
        if (this.csY.isSelected()) {
            ++n2;
        }
        if (this.csP.isSelected()) {
            ++n2;
        }
        if (this.csS.isSelected()) {
            ++n2;
        }
        if (this.csZ.isSelected()) {
            ++n2;
        }
        if (this.csT.isSelected()) {
            ++n2;
        }
        if (this.ctk.isSelected()) {
            ++n2;
        }
        if (this.cte.isSelected()) {
            ++n2;
        }
        if (this.csW.isSelected()) {
            ++n2;
        }
        if (this.ctg.isSelected()) {
            ++n2;
        }
        if (this.cti.isSelected()) {
            ++n2;
        }
        if (this.csX.isSelected()) {
            ++n2;
        }
        if (this.csR.isSelected()) {
            ++n2;
        }
        if (this.ctd.isSelected()) {
            ++n2;
        }
        String string = "";
        boolean bl2 = true;
        if (n2 > 1) {
            bl2 = false;
        }
        if (this.csU.isSelected()) {
            this.Mu();
        }
        if (this.csY.isSelected()) {
            this.ng();
        }
        if (this.csP.isSelected()) {
            this.MA();
        }
        if (this.csS.isSelected()) {
            this.Mx();
        }
        if (this.csZ.isSelected()) {
            JOptionPane.showInternalMessageDialog(this, "For Quest Validation Use The Quest Validation Dialog Under Menu Tools");
        }
        if (this.csT.isSelected()) {
            this.Ms();
        }
        if (this.ctk.isSelected()) {
            string = string + this.cy(bl2);
        }
        if (this.cte.isSelected()) {
            string = string + this.cx(bl2);
        }
        if (this.csW.isSelected()) {
            string = string + this.cu(bl2);
        }
        if (this.ctg.isSelected()) {
            string = string + this.cs(bl2);
        }
        if (this.cti.isSelected()) {
            string = string + this.ct(bl2);
        }
        if (this.csX.isSelected()) {
            string = string + this.cw(bl2);
        }
        if (this.csR.isSelected()) {
            this.cr(bl2);
        }
        if (this.ctf.isSelected()) {
            this.MB();
        }
        if (this.ctj.isSelected()) {
            this.My();
        }
        if (this.csV.isSelected()) {
            this.MD();
        }
        if (this.ctd.isSelected()) {
            this.Mq();
        }
        if (this.csQ.isSelected()) {
            this.Mp();
        }
        if (!bl2) {
            this.j("Result of multuple checks.", string);
        }
    }

    private void Mp() {
        Object object;
        int n2;
        int n3;
        ArrayList arrayList = kvs.cgy();
        String string = "";
        this.K(0, 0);
        string = string + " --- Duplicate sea&built tiles tiles ---\n";
        for (n3 = 0; n3 < 32; ++n3) {
            for (n2 = 0; n2 < 32; ++n2) {
                String string2 = hip.igT + "xml-files/objectspace/built_tiles/" + hip.i(new o(n3, n2)).toLowerCase();
                object = new jtz(string2);
                if (!((File)object).exists()) continue;
                arrayList.add(((File)object).getName());
            }
        }
        dkh.c(0, this.getClass().getSimpleName(), "findDuplicateLandAndSeaTiles() : Land Tiles = " + arrayList.size());
        n3 = 0;
        for (n2 = 0; n2 < 32; ++n2) {
            for (int i2 = 0; i2 < 32; ++i2) {
                object = hip.igT + "xml-files/objectspace/sea_tiles/" + hip.i(new o(n2, i2)).toLowerCase();
                jtz jtz2 = new jtz((String)object);
                if (!jtz2.exists()) continue;
                String string3 = jtz2.getName();
                if (arrayList.contains(string3)) {
                    string = string + " Tile [" + string3 + "] exists in both built_tile and sea_tiles directories.\n";
                } else {
                    arrayList.add(jtz2.getName());
                }
                ++n3;
            }
        }
        string = string + " --- Missing tiles ---\n";
        for (n2 = 0; n2 < 32; ++n2) {
            for (int i3 = 0; i3 < 32; ++i3) {
                object = hip.i(new o(n2, i3)).toLowerCase();
                if (arrayList.contains(object)) continue;
                string = string + " Tile [" + (String)object + "] is missing from both built_tile and sea_tiles directories.\n";
            }
        }
        String string4 = "Checking for duplicate Built tiles and Sea Tiles. Sea Tiles = " + n3 + ", Total = " + arrayList.size();
        this.Mt();
        this.j(string4, string);
    }

    private void Mq() {
        Map map2 = krb.kHT;
        if (map2 == null || map2.isEmpty()) {
            String string = "Vendors is empty!";
            dkh.c(4, this.getClass().getSimpleName(), "showLocationOfAllVendors() :" + string);
            JOptionPane.showMessageDialog(this, string);
            return;
        }
        d d2 = new d(this);
        d2.start();
    }

    private void Mr() {
        String string = "";
        Map map2 = krb.kHT;
        int n2 = 0;
        int n3 = 0;
        for (Integer n4 : map2.keySet()) {
            String string2 = hip.zm(n4);
            string = string + "\nLevel name: " + string2 + ", ID = " + n4 + "\n";
            this.K(++n3, map2.size());
            List list = (List)map2.get(n4);
            for (ckm ckm2 : list) {
                string = string + ((git)ckm2).bi() + "\n";
                ++n2;
            }
        }
        String string3 = "Checking For missing tile meshes and xmls. TotalCount = " + n2;
        this.Mt();
        this.j(string3, string);
    }

    private String cq(boolean bl2) {
        jtz jtz2;
        int n2;
        String string;
        String string2 = "\n-- Finding missing tiles --\n";
        String string3 = hip.igT + "level/";
        String string4 = hip.igT + "xml/" + "terrain" + "/";
        String string5 = hip.igT + "mesh/";
        ArrayList arrayList = kvs.cgy();
        kqo.a(new jtz(string3), null, arrayList, true);
        for (jtz jtz3 : arrayList) {
            string = jtz3.getName().toLowerCase();
            if (!string.endsWith(".lvl")) continue;
            n2 = string.lastIndexOf(".");
            string = string.substring(0, n2);
            jtz2 = new jtz(string4 + "terrain_" + string + ".xml");
            if (jtz2.exists()) continue;
            string2 = string2 + "\n" + jtz2.getAbsolutePath() + " is missing";
        }
        for (jtz jtz3 : arrayList) {
            string = jtz3.getName().toLowerCase();
            if (!string.endsWith(".lvl")) continue;
            n2 = string.lastIndexOf(".");
            string = string.substring(0, n2);
            jtz2 = new jtz(string5 + "terrain_" + string + ".sfm");
            if (jtz2.exists()) continue;
            string2 = string2 + "\n" + jtz2.getAbsolutePath() + " is missing";
        }
        if (bl2) {
            this.j("Result finding missing tiles", string2);
        }
        return string2;
    }

    private String cr(boolean bl2) {
        String[] stringArray = new String[]{};
        ArrayList arrayList = kvs.cgy();
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            arrayList.add(stringArray[i2]);
        }
        String string = "\n-- Finding missing levels --\n";
        String string2 = hip.igT + "level/";
        ArrayList arrayList2 = kvs.cgy();
        ArrayList arrayList3 = kvs.cgy();
        egs egs2 = new egs();
        hom[] homArray = egs2.aCC();
        for (int i3 = 0; i3 < homArray.length; ++i3) {
            Object object = homArray[i3];
            String string3 = kqo.qR(((hom)object).getName());
            jtz jtz2 = new jtz(string2 + string3 + ".lvl");
            if (jtz2.exists() || arrayList.contains(string3)) continue;
            arrayList2.add("\n" + jtz2.getAbsolutePath() + " is missing");
            arrayList3.add(((hom)object).getName());
        }
        Collections.sort(arrayList2);
        for (Object object : arrayList2) {
            string = string + (String)object;
        }
        if (bl2) {
            this.j("Result finding missing tiles", string);
        }
        return string;
    }

    private void Ms() {
        ktd ktd2 = new ktd();
        dkh.c(0, this.getClass().getName(), "checkForOutOfBoundsObjects() : ");
        String string = "";
        String string2 = hip.igT + "xml-files/objectspace/" + "built_tiles";
        List list = this.a(string2, "Check Objects out of World Bounds", 1);
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            Object object;
            Object object22;
            ArrayList arrayList = kvs.cgy();
            jtz jtz2 = (jtz)iterator.next();
            ArrayList arrayList2 = kvs.cgy();
            kqo.a(jtz2, (FileFilter)this.csO, arrayList, true);
            dkh.c(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : Nr Of Files = " + arrayList.size());
            for (Object object22 : arrayList) {
                if (!((File)object22).exists() || !((File)object22).isFile() || (object = ktd2.f((jtz)object22, false)) == null) continue;
                arrayList2.addAll(object.values());
            }
            Object object3 = null;
            object22 = null;
            object = arrayList2.iterator();
            while (object.hasNext()) {
                kof kof2 = (kof)object.next();
                if (!(kof2 instanceof bnz) || kof2.getObjectType() != 24) continue;
                object3 = ((bnz)((Object)kof2)).getPosition();
                object22 = kof2.getObjectDescriptionFilename();
                dkh.c(0, this.getClass().getSimpleName(), "checkObjectsOutsideOfTile() : Found Tile Obj [" + kof2 + "]");
                break;
            }
            if (object3 == null) {
                dkh.c(5, this.getClass().getSimpleName(), "checkObjectsOutsideOfTile() : Terrain Position not found. Using TileDir. [" + jtz2.getName() + "]");
                object22 = jtz2.getName();
            }
            int n2 = 0;
            for (kof kof3 : arrayList2) {
                SFVector3 sFVector3;
                if (!(kof3 instanceof bnz) || (sFVector3 = ((bnz)((Object)kof3)).getPosition()).isWithinBounds()) continue;
                ++n2;
                dkh.c(5, this.getClass().getSimpleName(), "checkObjectsOutsideOfTile() : Object [" + kof3.getObjectDescriptionFilename() + "] with pos [" + sFVector3 + "] and GUID [" + kof3.getGUID() + "] is outside of tile [" + (String)object22 + "]");
            }
            string = string + "Found [" + n2 + "] of [" + arrayList2.size() + "] Objects outside of tile [" + (String)object22 + "]\n";
        }
        this.j("These are the OutOf Bounds Tiles", string);
    }

    private String cs(boolean bl2) {
        String string = "\n-- Validating Monster inventories --\n";
        hcy hcy2 = new hcy(true);
        String string2 = hip.igT + "xml-files/server/resourcecontainers/monster inventory/";
        boolean bl3 = hcy2.lp(string2);
        string = bl3 ? string + "\n ALL IS OK" : string + hcy2.getErrorString();
        if (bl2) {
            this.j("Result Checking used objects", string);
        }
        return string;
    }

    private String ct(boolean bl2) {
        String string = "\n-- Validating Vendor inventories --\n";
        hcy hcy2 = new hcy(true);
        String string2 = hip.igT + "xml-files/server/resourcecontainers/shop inventory/";
        boolean bl3 = hcy2.ls(string2);
        string = bl3 ? string + "\n ALL IS OK" : string + hcy2.getErrorString();
        if (bl2) {
            this.j("Result Checking used objects", string);
        }
        return string;
    }

    private String cu(boolean bl2) {
        Object object;
        String string = hip.igT + "xml/";
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(string);
            object = new fez("xml", "XML Files");
            krn2.addChoosableFileFilter((javax.swing.filechooser.FileFilter)object);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(2);
            krn2.setMultiSelectionEnabled(false);
            n2 = krn2.showDialog(this, "Select SFFile");
        }
        catch (Exception exception) {
            dkh.print("FileChooser exception: " + exception);
            return "ERROR";
        }
        object = krn2.lR();
        if (n2 == 0 && object != null) {
            return this.f(((File)object).getName(), bl2);
        }
        return "CANCELD";
    }

    private String f(String string, boolean bl2) {
        String string2 = "\n-- Checking Usage of Object [" + string + "] --\n";
        String string3 = hip.igT + "xml-files/objectspace/" + "built_tiles";
        List list = this.a(string3, "Select Objectspaces", 2);
        int n2 = 0;
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            ArrayList arrayList = kvs.cgy();
            jtz jtz2 = (jtz)iterator.next();
            kqo.a(jtz2, (FileFilter)this.csO, arrayList, true);
            int n3 = 0;
            for (jtz jtz3 : arrayList) {
                int n4;
                if (!jtz3.exists() || !jtz3.isFile()) continue;
                String string4 = jtz3.getAbsolutePath().toLowerCase();
                String string5 = "";
                try {
                    string5 = kqo.qH(string4);
                }
                catch (FileNotFoundException fileNotFoundException) {
                    fileNotFoundException.printStackTrace();
                }
                catch (IOException iOException) {
                    iOException.printStackTrace();
                    return "ERROR";
                }
                if ((n4 = string5.split(string).length - 1) <= 0) continue;
                n3 += n4;
            }
            if (n3 <= 0) continue;
            string2 = string2 + "\n---Result for [" + jtz2.getName() + "] --------------\n" + "Occurances = " + n3;
            n2 += n3;
        }
        string2 = string2 + "\n---END Result --------------\n" + "Total Occurances = " + n2;
        if (bl2) {
            this.j("Result Checking used objects", string2);
        }
        return string2;
    }

    private String cv(boolean bl2) {
        ArrayList arrayList;
        String string = "\n-- Checking Used Objects --\n";
        String string2 = hip.igT + "xml-files/objectspace/" + "built_tiles";
        List list = this.a(string2, "Select Objectspaces", 2);
        Object object = list.iterator();
        while (object.hasNext()) {
            arrayList = kvs.cgy();
            jtz jtz2 = (jtz)object.next();
            Object object2 = kvs.cgy();
            kqo.a(jtz2, (FileFilter)this.csO, arrayList, true);
            dkh.c(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : Nr Of Files in [" + jtz2.getName() + "] = " + arrayList.size());
            gbi.bas();
            for (jtz jtz3 : arrayList) {
                if (!jtz3.exists() || !jtz3.isFile()) continue;
                gbi.U(jtz3);
            }
            string = string + "\n---Result for [" + jtz2.getName() + "] --------------\n" + "Total Objects = " + gbi.hcL + ", Unique OIjects =" + gbi.hcJ.size();
        }
        string = string + "\n---Checking used objects --\n";
        object = gbi.hcJ;
        arrayList = new ArrayList(object.values());
        Collections.sort(arrayList);
        dkh.c(0, this.getClass().getSimpleName(), "checkUsedObjects() : UsedObj,size = " + object.size() + ", SortedObjs.size = " + arrayList.size());
        for (Object object2 : arrayList) {
            string = string + "\n--- Object [" + ((rk)object2).ms() + "] is used [" + ((rk)object2).mt() + "] times.";
        }
        if (bl2) {
            this.j("Result Checking used objects", string);
        }
        return string;
    }

    private String cw(boolean bl2) {
        ArrayList arrayList;
        String string = "\n-- Checking Used Shaders --\n";
        String string2 = hip.igT + "xml/";
        List list = this.a(string2, "Select Objectspaces", 2);
        kyp.bas();
        Object object = list.iterator();
        while (object.hasNext()) {
            arrayList = kvs.cgy();
            jtz jtz2 = (jtz)object.next();
            kqo.a(jtz2, (FileFilter)this.csO, arrayList, true);
            dkh.c(0, this.getClass().getName(), "checkUsedShaders() : Nr Of Files in [" + jtz2.getName() + "] = " + arrayList.size());
            kyp.bl(arrayList);
            string = string + "\n---Result for [" + jtz2.getName() + "] --------------\n" + "Total Shaders = " + kyp.hcL + ", Unique OIjects =" + kyp.hcJ.size();
        }
        string = string + "\n---Checking used shaders --\n";
        object = kyp.hcJ;
        arrayList = new ArrayList(object.values());
        Collections.sort(arrayList);
        dkh.c(0, this.getClass().getSimpleName(), "checkUsedShaders() : UsedObj,size = " + object.size() + ", SortedObjs.size = " + arrayList.size());
        for (rk rk2 : arrayList) {
            string = string + "\n--- Object [" + rk2.ms() + "] is used [" + rk2.mt() + "] times.";
        }
        if (bl2) {
            this.j("Result Checking used shaders", string);
        }
        return string;
    }

    private String cx(boolean bl2) {
        String string = "\n-- VALIDATING PLAYER ATTACHPOINTS --\n";
        boolean bl3 = true;
        for (int i2 = 0; i2 < this.ctm.length; ++i2) {
            jtz jtz2 = new jtz(hip.igT + "xml-files/object/animation/" + this.ctm[i2]);
            if (!us.bc(this.ctm[i2])) {
                string = string + "\n---Result for [" + this.ctm[i2] + "] --------------\n" + us.SZ;
                bl3 = false;
                continue;
            }
            dkh.c(0, this.getClass().getSimpleName(), "checkHavePlayerCharactersMappedAllStates() : ALL OK for file= " + this.ctm[i2]);
        }
        if (bl3) {
            string = string + "ALL IS OK!\n";
        }
        if (bl2) {
            this.j("Result of validating Attachpoints", string);
        }
        return string;
    }

    private String cy(boolean bl2) {
        String string = "\n-- VALIDATING PLAYER STATE MAPPINGS --\n";
        boolean bl3 = true;
        for (int i2 = 0; i2 < this.ctm.length; ++i2) {
            jtz jtz2 = new jtz(hip.igT + "xml-files/object/animation/" + this.ctm[i2]);
            if (!us.u(jtz2)) {
                string = string + "\n---Result for [" + this.ctm[i2] + "] --------------\n" + us.SY;
                bl3 = false;
                continue;
            }
            dkh.c(0, this.getClass().getSimpleName(), "checkHavePlayerCharactersMappedAllStates() : ALL OK for file= " + this.ctm[i2]);
        }
        if (bl3) {
            string = string + "ALL IS OK!\n";
        }
        if (bl2) {
            this.j("Result of validating animation state mappings", string);
        }
        return string;
    }

    private void a(String string, int n2, int n3) {
        this.cta.setString("");
        this.cta.setStringPainted(true);
        this.cta.setMinimum(0);
        this.cta.setMaximum(n2);
        if (n2 == 0) {
            this.cta.setIndeterminate(true);
        }
    }

    public void K(int n2, int n3) {
        c c2 = new c(this, n3, n2);
        SwingUtilities.invokeLater(c2);
    }

    private void Mt() {
        this.cta.setString("");
        this.cta.setValue(0);
    }

    private void Mu() {
        dkh.c(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : ");
        this.a(null, 0, 0);
        String string = hip.igT + "xml-files/objectspace/" + "built_tiles";
        ArrayList arrayList = kvs.cgy();
        kqo.a(new jtz(string), (FileFilter)new fyp("xml"), arrayList, true);
        dkh.c(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : Nr Of Files = " + arrayList.size());
        b b2 = new b(this, arrayList);
        b2.start();
    }

    private void I(List list) {
        egs egs2 = new egs();
        hom[] homArray = egs2.aCC();
        hom hom2 = null;
        ktd ktd2 = new ktd();
        ArrayList arrayList = kvs.cgy();
        ArrayList arrayList2 = kvs.cgy();
        ArrayList arrayList3 = kvs.cgy();
        block0: for (int i2 = 0; i2 < homArray.length; ++i2) {
            this.K(i2, homArray.length);
            hom2 = homArray[i2];
            for (Object object : list) {
                if (!((File)object).getName().equalsIgnoreCase(hom2.getName())) continue;
                if (!ktd2.ay((jtz)object)) {
                    arrayList.add("[" + ((File)object).getName() + "] does not have the correct OS type set!");
                }
                if (ktd2.ax((jtz)object)) {
                    if (ktd2.aw((jtz)object)) continue block0;
                    arrayList2.add("[" + ((File)object).getName() + "] does not contain Mesh with correct resourceType(Tile)");
                    continue block0;
                }
                arrayList3.add("[terrain_" + ((File)object).getName() + "] does not exist!");
                continue block0;
            }
        }
        String string = "";
        String string2 = "Found [" + arrayList.size() + "] tiles with wrong OS type.\n" + "[" + arrayList2.size() + "] tiles with wrong tile-mesh types.\n" + "[" + arrayList3.size() + "] tiles with missing tile meshes.\n";
        Collections.sort(arrayList);
        Collections.sort(arrayList2);
        Collections.sort(arrayList3);
        dkh.c(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : ** DONE. " + (String)string2);
        if (!(arrayList.isEmpty() && arrayList3.isEmpty() && arrayList2.isEmpty())) {
            for (String string3 : arrayList) {
                string = string + string3 + "\n";
            }
            for (String string3 : arrayList2) {
                string = string + string3 + "\n";
            }
            for (String string3 : arrayList3) {
                string = string + string3 + "\n";
            }
        } else {
            string = string + "Your tile-objectspaces seem to be ok!";
        }
        this.Mt();
        this.j(string2, string);
    }

    private void Mv() {
        dkh.c(0, this.getClass().getName(), "checkForTileMeshes() : ");
        this.a(null, 0, 0);
        a a2 = new a(this);
        a2.start();
    }

    private void Mw() {
        Object object;
        Object object22;
        int n2;
        String string = "\n-- Finding missing tiles --\n";
        String string2 = hip.igT + "xml/" + "terrain" + "/";
        String string3 = hip.igT + "mesh/";
        ArrayList arrayList = kvs.cgy();
        ArrayList arrayList2 = kvs.cgy();
        egs egs2 = new egs();
        hom[] homArray = egs2.aCC();
        for (n2 = 0; n2 < homArray.length; ++n2) {
            this.K(n2, homArray.length);
            object22 = homArray[n2];
            object = new jtz(string2 + "terrain_" + ((hom)object22).getName());
            if (((File)object).exists()) continue;
            arrayList.add("\n" + ((File)object).getAbsolutePath() + " is missing");
        }
        string = string + "\n--- Checking meshes ---";
        for (n2 = 0; n2 < homArray.length; ++n2) {
            this.K(n2, homArray.length);
            object22 = homArray[n2];
            object = kqo.qR(((hom)object22).getName());
            jtz jtz2 = new jtz(string3 + "terrain_" + (String)object + ".sfm");
            if (jtz2.exists()) continue;
            arrayList2.add("\n" + jtz2.getAbsolutePath() + " is missing");
        }
        Collections.sort(arrayList);
        Collections.sort(arrayList2);
        for (Object object22 : arrayList) {
            string = string + (String)object22;
        }
        for (Object object22 : arrayList2) {
            string = string + (String)object22;
        }
        String string4 = "Checking For missing tile meshes and xmls";
        this.Mt();
        this.j(string4, string);
    }

    private void ng() {
        dkh.c(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : ");
        this.a(null, 0, 0);
        String string = hip.igT + "xml-files/objectspace/" + "built_tiles";
        ArrayList arrayList = kvs.cgy();
        kqo.a(new jtz(string), (FileFilter)new fyp("xml"), arrayList, true);
        dkh.c(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : Nr Of Files = " + arrayList.size());
        jbl jbl2 = new jbl(this, arrayList);
        jbl2.start();
    }

    private void J(List list) {
        egs egs2 = new egs();
        hom[] homArray = egs2.aCC();
        hom hom2 = null;
        int n2 = 0;
        int n3 = 0;
        ktd ktd2 = new ktd();
        ArrayList arrayList = kvs.cgy();
        ArrayList arrayList2 = kvs.cgy();
        ArrayList arrayList3 = kvs.cgy();
        ArrayList arrayList4 = kvs.cgy();
        block0: for (int i2 = 0; i2 < homArray.length; ++i2) {
            this.K(i2, homArray.length);
            hom2 = homArray[i2];
            for (Object object : list) {
                if (!((File)object).getName().equalsIgnoreCase(hom2.getName())) continue;
                boolean bl2 = this.a(hom2, (jtz)object, arrayList, ktd2);
                if (bl2) {
                    ++n3;
                }
                ++n2;
                if (!ktd2.ay((jtz)object)) {
                    arrayList2.add("[" + ((File)object).getName() + "] does not have the correct OS type set!");
                }
                if (ktd2.ax((jtz)object)) {
                    if (ktd2.aw((jtz)object)) continue block0;
                    arrayList3.add("[" + ((File)object).getName() + "] does not contain Mesh with correct resourceType(Tile)");
                    continue block0;
                }
                arrayList4.add("[terrain_" + ((File)object).getName() + "] does not exist!");
                continue block0;
            }
        }
        String string = "Found [" + n2 + "] Tiles. Correctly Placed Tiles = " + n3;
        Object object = "";
        dkh.c(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : ** DONE. " + string);
        if (n2 != n3 && !arrayList.isEmpty()) {
            for (String string2 : arrayList) {
                object = (String)object + string2 + "\n";
            }
            for (String string3 : arrayList2) {
                object = (String)object + string3 + "\n";
            }
            for (String string4 : arrayList3) {
                object = (String)object + string4 + "\n";
            }
            for (String string5 : arrayList4) {
                object = (String)object + string5 + "\n";
            }
        } else {
            object = (String)object + "Your tile-objectspaces seem to be ok!";
        }
        this.Mt();
        this.j(string, (String)object);
    }

    private void j(String string, String string2) {
        mi mi2 = new mi(null, true);
        mi2.setLocationRelativeTo(this.fx);
        mi2.ac(string);
        mi2.ab(string2);
        mi2.setVisible(true);
    }

    private boolean a(hom hom2, jtz jtz2, List list, ktd ktd2) {
        SFVector3 sFVector3 = ktd2.av(jtz2);
        if (sFVector3 == null) {
            return false;
        }
        if (sFVector3.equalsEpsilon(hom2.getPosition(), 0.002f)) {
            return true;
        }
        sFVector3.subtract(hom2.getPosition());
        String string = "[" + hom2.getName() + "] has wrong position. Difference is = " + sFVector3;
        dkh.c(4, this.getClass().getName(), "checkTilePosition() : " + string);
        list.add(string);
        return false;
    }

    private void Mx() {
        dkh.c(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : ");
        String string = hip.igT + "xml-files/objectspace/" + "built_tiles";
        List list = this.a(string, "Check for Objects Outside tile", 1);
        if (list.isEmpty()) {
            return;
        }
        this.a("", 0, 0);
        jbg jbg2 = new jbg(this, list);
        jbg2.start();
    }

    private void K(List list) {
        ktd ktd2 = new ktd();
        String string = "";
        String string2 = "";
        int n2 = 0;
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            Object object;
            Object object2;
            Object object32;
            this.K(n2, list.size());
            ++n2;
            ArrayList arrayList = kvs.cgy();
            jtz jtz2 = (jtz)iterator.next();
            ArrayList arrayList2 = kvs.cgy();
            kqo.a(jtz2, (FileFilter)this.csO, arrayList, true);
            dkh.c(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : Nr Of Files = " + arrayList.size());
            for (Object object32 : arrayList) {
                if (!((File)object32).exists() || !((File)object32).isFile() || (object2 = ktd2.f((jtz)object32, false)) == null) continue;
                arrayList2.addAll(object2.values());
            }
            Object object4 = null;
            object32 = null;
            for (kof kof2 : arrayList2) {
                if (!(kof2 instanceof bnz) || !Pattern.matches("terrain_[a-zA-Z][a-fA-F]{0,1}[0-9]{2}", (CharSequence)(object = kqo.qR(kof2.getObjectDescriptionFilename().toLowerCase())))) continue;
                object4 = ((bnz)((Object)kof2)).getPosition();
                object32 = object;
                object32 = ((String)object32).substring("terrain_".length());
                dkh.c(0, this.getClass().getSimpleName(), "checkObjectsOutsideOfTile() : Found Tile Obj [" + kof2 + "]");
                break;
            }
            if (object4 == null) {
                object2 = "TerrainPosition not found for Tile OS = " + jtz2.getName();
                dkh.c(5, this.getClass().getSimpleName(), "checkObjectsOutsideOfTile() : " + (String)object2);
                string = string + (String)object2 + "\n";
                continue;
            }
            string2 = string2 + "--- Checking Tile [" + (String)object32 + "] \n";
            object2 = new Rectangle(-513 + (int)((SFVector3)object4).x, -513 + (int)((SFVector3)object4).z, 1026, 1026);
            int n3 = 0;
            object = arrayList2.iterator();
            while (object.hasNext()) {
                SFVector3 sFVector3;
                kof kof3 = (kof)object.next();
                if (!(kof3 instanceof bnz) || ((Rectangle2D)object2).contains((sFVector3 = ((bnz)((Object)kof3)).getPosition()).getX(), sFVector3.getZ())) continue;
                ++n3;
                String string3 = "Object: " + kof3.getGUID() + " (" + kof3.getObjectDescriptionFilename() + ") with pos [" + sFVector3 + "] is outside of tile [" + (String)object32 + "]";
                string2 = string2 + string3 + "\n";
                dkh.c(5, this.getClass().getSimpleName(), "checkObjectsOutsideOfTile() : " + string3);
            }
            if (n3 <= 0) continue;
            string = string + "Found [" + n3 + "] of [" + arrayList2.size() + "] Objects outside of tile [" + (String)object32 + "]\n";
        }
        this.Mt();
        this.j("Results of check for Objects outside of the tile: \n" + string, string2);
    }

    private void My() {
        this.a("", 0, 0);
        jbh jbh2 = new jbh(this);
        jbh2.start();
    }

    private void Mz() {
        ebq ebq2 = new ebq();
        ebq2.azU();
        String string = ebq2.azV();
        this.K(10, 10);
        this.Mt();
        this.j("Results of check for Quest Structure Errors.", string);
    }

    private void MA() {
        dkh.c(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : ");
        String string = hip.igT + "xml-files/objectspace/" + "built_tiles";
        List list = this.a(string, "Check for Overlapping objects", 2);
        if (list.isEmpty()) {
            return;
        }
        this.a("", 0, 0);
        jbe jbe2 = new jbe(this, list);
        jbe2.start();
    }

    private void L(List list) {
        ktd ktd2 = new ktd();
        dkh.c(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : ");
        String string = "Duplicate check:\n";
        String string2 = "Result of Duplicate check:\n";
        boolean bl2 = false;
        int n2 = 0;
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            Object object;
            Serializable serializable2;
            ArrayList arrayList = kvs.cgy();
            jtz jtz2 = (jtz)iterator.next();
            ArrayList arrayList2 = kvs.cgy();
            kqo.a(jtz2, (FileFilter)this.csO, arrayList, true);
            dkh.c(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : Tile = " + jtz2.getName() + ". Files = " + arrayList.size());
            for (Serializable serializable2 : arrayList) {
                if (!((File)serializable2).exists() || !((File)serializable2).isFile() || (object = ktd2.f((jtz)serializable2, false)) == null) continue;
                arrayList2.addAll(object.values());
            }
            Object object2 = null;
            serializable2 = new HashSet();
            object = arrayList2.iterator();
            while (object.hasNext()) {
                kof kof2 = (kof)object.next();
                if (!(kof2 instanceof bnz)) continue;
                if (kof2.getObjectType() == 24) {
                    object2 = kof2.getObjectDescriptionFilename();
                }
                SFVector3 sFVector3 = ((bnz)((Object)kof2)).getPosition();
                SFVector3 sFVector32 = ((bnz)((Object)kof2)).uX();
                for (kof kof3 : arrayList2) {
                    kbb kbb2;
                    boolean bl3;
                    if (!(kof3 instanceof bnz)) continue;
                    SFVector3 sFVector33 = ((bnz)((Object)kof3)).getPosition();
                    SFVector3 sFVector34 = ((bnz)((Object)kof3)).uX();
                    if (kof2 == kof3) continue;
                    SFVector3 sFVector35 = new SFVector3(sFVector3);
                    sFVector35.subtract(sFVector33);
                    SFVector3 sFVector36 = new SFVector3(sFVector32);
                    sFVector36.subtract(sFVector34);
                    if (!kof2.getObjectDescriptionFilename().equals(kof3.getObjectDescriptionFilename()) || !sFVector3.equalsEpsilon(sFVector33, this.csL)) continue;
                    bl2 = true;
                    if (kof2 instanceof fy && kof3 instanceof fy || !(bl3 = ((HashSet)serializable2).add(kbb2 = new kbb(this, sFVector3, sFVector33)))) continue;
                    string2 = string2 + "[" + jtz2.getName() + "] " + kof2.getGUID() + " is duplicate of " + kof3.getGUID() + ", Rotation Difference = " + sFVector36 + ". File = " + kof2.getObjectDescriptionFilename() + "\n";
                }
            }
            string = ((HashSet)serializable2).size() > 0 ? string + "Found [" + ((HashSet)serializable2).size() + "] of [" + arrayList2.size() + "] Objects on tile [" + jtz2.getName() + "]\n" : string + "No duplicates found for tile [" + jtz2.getName() + "]\n";
            this.K(++n2, list.size());
        }
        if (!bl2) {
            string2 = string2 + "No Duplicates found";
        }
        this.Mt();
        this.j(string, string2);
    }

    private void MB() {
        this.a("", 0, 0);
        jbf jbf2 = new jbf(this);
        jbf2.start();
    }

    private void MC() {
        String string = "";
        rq rq2 = new rq();
        jtz jtz2 = new jtz(hip.igT + "xml/");
        ArrayList arrayList = kvs.cgy();
        kqo.a(jtz2, (FileFilter)new fyp("xml"), arrayList, true);
        boolean bl2 = true;
        int n2 = 0;
        for (jtz jtz3 : arrayList) {
            String string2;
            this.K(n2, arrayList.size());
            ++n2;
            if (jtz3.isDirectory() || (string2 = rq2.s(jtz3)) != null) continue;
            bl2 = false;
            String string3 = "NULL resource for file -> " + jtz3.getName();
            string = string + string3 + "\n";
        }
        if (bl2) {
            string = "All is ok!";
        }
        this.Mt();
        this.j("Results of check for valid resource-types in engine XML files.", string);
    }

    private void MD() {
        this.a("", 0, 0);
        jbb jbb2 = new jbb(this);
        jbb2.start();
    }

    private void ME() {
        String string = "";
        String string2 = hip.igT + "xml-files/objectspace/built_tiles/";
        ArrayList arrayList = kvs.cgy();
        kqo.a(new jtz(string2), (FileFilter)new fyp("xml"), arrayList, true);
        dkh.c(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : Nr Of Files = " + arrayList.size());
        egs egs2 = new egs();
        hom[] homArray = egs2.aCC();
        hom hom2 = null;
        int n2 = 0;
        int n3 = 0;
        int n4 = homArray.length * homArray.length;
        boolean bl2 = true;
        for (int i2 = 0; i2 < homArray.length; ++i2) {
            hom2 = homArray[i2];
            for (jtz jtz2 : arrayList) {
                if (!jtz2.getName().equalsIgnoreCase(hom2.getName())) continue;
                ktd ktd2 = new ktd();
                SFGUID sFGUID = ktd2.au(jtz2);
                if (sFGUID == null) {
                    assert (false) : "Built Tile Position is null for SFFile =" + jtz2;
                    return;
                }
                if (sFGUID.getObjectSpaceGUID() != hom2.btH()) {
                    bl2 = false;
                    String string3 = "Tile [" + hom2.getName() + "] has wrong ID. ID = " + hom2.btH() + ". Should be = " + sFGUID.getObjectSpaceGUID();
                    string = string + string3 + "\n";
                }
                ++n3;
                ++n2;
                this.K(i2, n4);
            }
        }
        if (bl2) {
            string = "All is ok!";
        }
        this.Mt();
        this.j("Results of check for Tiles with wrong OS GUID", string);
        dkh.c(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : ** DONE. Found [" + n2 + "], Correctly Placed Tiles = " + n3);
    }

    public List a(String string, String string2, int n2) {
        jtz[] jtzArray;
        Object object;
        krn krn2 = null;
        int n3 = 0;
        try {
            krn2 = new krn(string);
            object = new fez("xml", "XML Files");
            krn2.addChoosableFileFilter((javax.swing.filechooser.FileFilter)object);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(n2);
            krn2.setMultiSelectionEnabled(true);
            n3 = krn2.showDialog(this, string2);
        }
        catch (Exception exception) {
            dkh.print("FileChooser exception: " + exception);
            return null;
        }
        object = kvs.cgy();
        if (n3 == 0 && (jtzArray = krn2.cft()) != null) {
            dkh.c(0, this.getClass().getSimpleName(), "Want to preprocess [" + jtzArray.length + "] SFFile(s)");
            for (int i2 = 0; i2 < jtzArray.length; ++i2) {
                object.add(jtzArray[i2]);
            }
        }
        return object;
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    static /* synthetic */ float a(bhs bhs2) {
        return bhs2.csL;
    }

    static /* synthetic */ void a(bhs bhs2, ActionEvent actionEvent) {
        bhs2.N(actionEvent);
    }

    static /* synthetic */ void b(bhs bhs2, ActionEvent actionEvent) {
        bhs2.M(actionEvent);
    }

    static /* synthetic */ void c(bhs bhs2, ActionEvent actionEvent) {
        bhs2.O(actionEvent);
    }

    static /* synthetic */ void d(bhs bhs2, ActionEvent actionEvent) {
        bhs2.L(actionEvent);
    }

    static /* synthetic */ void e(bhs bhs2, ActionEvent actionEvent) {
        bhs2.K(actionEvent);
    }

    static /* synthetic */ void b(bhs bhs2) {
        bhs2.Mr();
    }

    static /* synthetic */ JProgressBar c(bhs bhs2) {
        return bhs2.cta;
    }

    static /* synthetic */ void a(bhs bhs2, List list) {
        bhs2.I(list);
    }

    static /* synthetic */ void d(bhs bhs2) {
        bhs2.Mw();
    }

    static /* synthetic */ void b(bhs bhs2, List list) {
        bhs2.J(list);
    }

    static /* synthetic */ void c(bhs bhs2, List list) {
        bhs2.K(list);
    }

    static /* synthetic */ void e(bhs bhs2) {
        bhs2.Mz();
    }

    static /* synthetic */ void d(bhs bhs2, List list) {
        bhs2.L(list);
    }

    static /* synthetic */ void f(bhs bhs2) {
        bhs2.MC();
    }

    static /* synthetic */ void g(bhs bhs2) {
        bhs2.ME();
    }
}

