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
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.level.SFLevelObject;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class oyh
extends JInternalFrame {
    float bcfp = 0.01f;
    private JFrame bzbo = null;
    private Cursor bzbp = new Cursor(3);
    private Cursor bzbq = new Cursor(0);
    private nvt bwdk = null;
    private lrb bwaf = new lrb("xml");
    private JCheckBox bzbr;
    private JCheckBox bzbs;
    private JCheckBox bzbt;
    private JCheckBox bzbu;
    private JCheckBox bzbv;
    private JCheckBox bzbw;
    private JCheckBox bzbx;
    private JCheckBox bzby;
    private JCheckBox bzbz;
    private JCheckBox bzca;
    private JCheckBox bzcb;
    JProgressBar bzcc;
    private JCheckBox bzcd;
    private JCheckBox bzce;
    private JCheckBox bzcf;
    private JCheckBox bzcg;
    private JCheckBox bzch;
    private JCheckBox bzci;
    private JCheckBox bzcj;
    private JCheckBox bzck;
    private JCheckBox bzcl;
    private JCheckBox bzcm;
    private JButton bzcn;
    private JLabel icj;
    private JPanel bwcf;
    private JPanel bwcg;
    private JPanel bwih;
    private final String[] bzco = new String[]{"hum_f.xml", "hum_m.xml", "dwarf_f.xml", "dwarf_m.xml", "ork_f.xml", "ork_m.xml", "mahirim_f.xml", "mahirim_m.xml", "alfar_f.xml", "alfar_m.xml", "mirdain_f.xml", "mirdain_m.xml"};

    public oyh(JFrame jFrame) {
        this.bzbo = jFrame;
        this.cpz();
        this.bzcj.setEnabled(false);
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.bzcd = new JCheckBox();
        this.bwcg = new JPanel();
        this.bzbr = new JCheckBox();
        this.bzca = new JCheckBox();
        this.bzce = new JCheckBox();
        this.bzbu = new JCheckBox();
        this.bzbv = new JCheckBox();
        this.bzby = new JCheckBox();
        this.bzbz = new JCheckBox();
        this.bzbt = new JCheckBox();
        this.bzbw = new JCheckBox();
        this.bzbx = new JCheckBox();
        this.bzcf = new JCheckBox();
        this.bzbs = new JCheckBox();
        this.bzcn = new JButton();
        this.bwih = new JPanel();
        this.bzcb = new JCheckBox();
        this.bzcm = new JCheckBox();
        this.bzcg = new JCheckBox();
        this.bzck = new JCheckBox();
        this.bzci = new JCheckBox();
        this.bzcj = new JCheckBox();
        this.bzch = new JCheckBox();
        this.bzcl = new JCheckBox();
        this.bzcc = new JProgressBar();
        this.icj = new JLabel();
        this.setClosable(true);
        this.setTitle("Darkfall MaintenanceHamlet Dialog");
        this.bwcf.setBorder(BorderFactory.createTitledBorder("Redundant files"));
        this.bzcd.setText("Remove WorldBuilder-created backup directories");
        this.bzcd.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bzcd.setMargin(new Insets(0, 0, 0, 0));
        GroupLayout groupLayout = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.bzcd).addContainerGap(276, Short.MAX_VALUE)));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.bzcd).addContainerGap(-1, Short.MAX_VALUE)));
        this.bwcg.setBorder(BorderFactory.createTitledBorder("Consistency checking for built world"));
        this.bzbr.setText("Check for duplicate objects (same object at same position)");
        this.bzbr.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bzbr.setMargin(new Insets(0, 0, 0, 0));
        this.bzca.setText("Check for Wrongly positioned tile objectspaces");
        this.bzca.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bzca.setMargin(new Insets(0, 0, 0, 0));
        this.bzce.setText("Resolve OS GUID Conflicts");
        this.bzce.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bzce.setMargin(new Insets(0, 0, 0, 0));
        this.bzbu.setText("Check for objects outside of tile");
        this.bzbu.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bzbu.setMargin(new Insets(0, 0, 0, 0));
        this.bzbu.addActionListener(new oyi(this));
        this.bzbv.setText("Check for Objects out of world-bounds");
        this.bzbv.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bzbv.setMargin(new Insets(0, 0, 0, 0));
        this.bzbv.addActionListener(new oyp(this));
        this.bzby.setText("Check Used Objects");
        this.bzby.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bzby.setMargin(new Insets(0, 0, 0, 0));
        this.bzbz.setText("Check used shaders");
        this.bzbz.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bzbz.setMargin(new Insets(0, 0, 0, 0));
        this.bzbt.setText("Check for missing tiles");
        this.bzbt.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bzbt.setMargin(new Insets(0, 0, 0, 0));
        this.bzbw.setText("Check that all Tile OS's have valid Mesh & OS types, and meshes exist.");
        this.bzbw.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bzbw.setMargin(new Insets(0, 0, 0, 0));
        this.bzbx.setText("Check for tile OSs with wrong GUID");
        this.bzcf.setText("Show location of all vendors (in dynamic level file)");
        this.bzbs.setText("Check For duplicate sea & built tiles");
        GroupLayout groupLayout2 = new GroupLayout((Container)this.bwcg);
        this.bwcg.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.bzbs).add((Component)this.bzcf).add((Component)this.bzbx).add((Component)this.bzca).add((Component)this.bzbr).add((Component)this.bzbu).add((Component)this.bzce).add((Component)this.bzbv).add((Component)this.bzby).add((Component)this.bzbz).add((Component)this.bzbt).add((Component)this.bzbw)).addContainerGap(170, Short.MAX_VALUE)));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.bzbw).addPreferredGap(0).add((Component)this.bzca).addPreferredGap(0).add((Component)this.bzbr).addPreferredGap(0).add((Component)this.bzbu).addPreferredGap(0).add((Component)this.bzce).addPreferredGap(0).add((Component)this.bzbv).addPreferredGap(0).add((Component)this.bzby).addPreferredGap(0).add((Component)this.bzbz).addPreferredGap(0).add((Component)this.bzbt).addPreferredGap(0).add((Component)this.bzbx).addPreferredGap(0).add((Component)this.bzcf).addPreferredGap(0).add((Component)this.bzbs).addContainerGap(-1, Short.MAX_VALUE)));
        this.bzcn.setText("Do Maintenenance");
        this.bzcn.addActionListener(new oyq(this));
        this.bwih.setBorder(BorderFactory.createTitledBorder("Gamelogic consistency"));
        this.bzcb.setText("Find references to non-existing resources");
        this.bzcb.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bzcb.setMargin(new Insets(0, 0, 0, 0));
        this.bzcm.setText("Validate player animation state mappings");
        this.bzcm.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bzcm.setMargin(new Insets(0, 0, 0, 0));
        this.bzcg.setText("Validate player attachpoints");
        this.bzcg.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bzcg.setMargin(new Insets(0, 0, 0, 0));
        this.bzck.setText("Validate Vendor inventories");
        this.bzck.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bzck.setMargin(new Insets(0, 0, 0, 0));
        this.bzci.setText("Validate loot inventories");
        this.bzci.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bzci.setMargin(new Insets(0, 0, 0, 0));
        this.bzcj.setText("Validate Quest Structure");
        this.bzcj.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bzcj.setMargin(new Insets(0, 0, 0, 0));
        this.bzcj.addActionListener(new oyr(this));
        this.bzch.setText("Check engine XML resource types");
        this.bzch.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bzch.setMargin(new Insets(0, 0, 0, 0));
        this.bzch.addActionListener(new oys(this));
        this.bzcl.setText("Vendor Sanity check.");
        this.bzcl.setToolTipText("Checks all vendor files for errors in files and quests. A sanity check!");
        this.bzcl.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bzcl.setMargin(new Insets(0, 0, 0, 0));
        GroupLayout groupLayout3 = new GroupLayout((Container)this.bwih);
        this.bwih.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createParallelGroup(2, false).add(1, (Component)this.bzcm, -1, -1, Short.MAX_VALUE).add(1, (Component)this.bzcb, -1, -1, Short.MAX_VALUE)).add((Component)this.bzcg).add((Component)this.bzck).add((Component)this.bzci).add((Component)this.bzcj).add((Component)this.bzch).add((Component)this.bzcl)).addContainerGap(310, Short.MAX_VALUE)));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((Component)this.bzcb, -2, 15, -2).addPreferredGap(0).add((Component)this.bzcm).addPreferredGap(0).add((Component)this.bzcg).addPreferredGap(0).add((Component)this.bzck).addPreferredGap(0).add((Component)this.bzci).addPreferredGap(0).add((Component)this.bzcj).addPreferredGap(0).add((Component)this.bzch).addPreferredGap(0).add((Component)this.bzcl).addContainerGap(17, Short.MAX_VALUE)));
        this.icj.setText("Progress:");
        GroupLayout groupLayout4 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((Component)this.bwcf, -1, -1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout4.createSequentialGroup().add((Component)this.bzcn).addPreferredGap(0, 213, Short.MAX_VALUE).add((Component)this.icj, -2, 53, -2).addPreferredGap(0).add((Component)this.bzcc, -2, 162, -2)).add((Component)this.bwcg, -1, -1, Short.MAX_VALUE).add((Component)this.bwih, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((Component)this.bwcf, -2, -1, -2).addPreferredGap(0).add((Component)this.bwcg, -2, -1, -2).addPreferredGap(1).add((Component)this.bwih, -2, -1, -2).addPreferredGap(0, 27, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout4.createParallelGroup(2).add((GroupLayout.Group)groupLayout4.createParallelGroup(3).add((Component)this.bzcn).add((Component)this.icj)).add((Component)this.bzcc, -2, -1, -2)).addContainerGap()));
        this.pack();
    }

    void aez(ActionEvent actionEvent) {
    }

    void afa(ActionEvent actionEvent) {
    }

    void afb(ActionEvent actionEvent) {
    }

    void afc(ActionEvent actionEvent) {
    }

    void afd(ActionEvent actionEvent) {
        int n = 0;
        if (this.bzca.isSelected()) {
            ++n;
        }
        if (this.bzbr.isSelected()) {
            ++n;
        }
        if (this.bzbu.isSelected()) {
            ++n;
        }
        if (this.bzcb.isSelected()) {
            ++n;
        }
        if (this.bzbv.isSelected()) {
            ++n;
        }
        if (this.bzcm.isSelected()) {
            ++n;
        }
        if (this.bzcg.isSelected()) {
            ++n;
        }
        if (this.bzby.isSelected()) {
            ++n;
        }
        if (this.bzci.isSelected()) {
            ++n;
        }
        if (this.bzck.isSelected()) {
            ++n;
        }
        if (this.bzbz.isSelected()) {
            ++n;
        }
        if (this.bzbt.isSelected()) {
            ++n;
        }
        if (this.bzcf.isSelected()) {
            ++n;
        }
        Object object = "";
        boolean bl = true;
        if (n > 1) {
            bl = false;
        }
        if (this.bzbw.isSelected()) {
            this.tui();
        }
        if (this.bzca.isSelected()) {
            this.tos();
        }
        if (this.bzbr.isSelected()) {
            this.tuo();
        }
        if (this.bzbu.isSelected()) {
            this.tul();
        }
        if (this.bzcb.isSelected()) {
            JOptionPane.showInternalMessageDialog(this, "For Quest Validation Use The Quest Validation Dialog Under Menu Tools");
        }
        if (this.bzbv.isSelected()) {
            this.tug();
        }
        if (this.bzcm.isSelected()) {
            object = (String)object + this.bry(bl);
        }
        if (this.bzcg.isSelected()) {
            object = (String)object + this.brx(bl);
        }
        if (this.bzby.isSelected()) {
            object = (String)object + this.bru(bl);
        }
        if (this.bzci.isSelected()) {
            object = (String)object + this.brs(bl);
        }
        if (this.bzck.isSelected()) {
            object = (String)object + this.brt(bl);
        }
        if (this.bzbz.isSelected()) {
            object = (String)object + this.brw(bl);
        }
        if (this.bzbt.isSelected()) {
            this.brr(bl);
        }
        if (this.bzch.isSelected()) {
            this.tup();
        }
        if (this.bzcl.isSelected()) {
            this.tum();
        }
        if (this.bzbx.isSelected()) {
            this.tur();
        }
        if (this.bzcf.isSelected()) {
            this.tue();
        }
        if (this.bzbs.isSelected()) {
            this.tud();
        }
        if (!bl) {
            this.adj("Result of multuple checks.", (String)object);
        }
    }

    private void tud() {
        Object object;
        int n;
        int n2;
        ArrayList arrayList = ner.rzj();
        Object object2 = "";
        this.akl(0, 0);
        object2 = (String)object2 + " --- Duplicate sea&built tiles tiles ---\n";
        for (n2 = 0; n2 < 32; ++n2) {
            for (n = 0; n < 32; ++n) {
                String string = SFDarkfallConfig.bprh + "xml-files/objectspace/built_tiles/" + SFDarkfallConfig.aag(new ngk(n2, n)).toLowerCase();
                object = new lqo(string);
                if (!((File)object).exists()) continue;
                arrayList.add(((File)object).getName());
            }
        }
        nhv.aav(0, this.getClass().getSimpleName(), "findDuplicateLandAndSeaTiles() : Land Tiles = " + arrayList.size());
        n2 = 0;
        for (n = 0; n < 32; ++n) {
            for (int i = 0; i < 32; ++i) {
                object = SFDarkfallConfig.bprh + "xml-files/objectspace/sea_tiles/" + SFDarkfallConfig.aag(new ngk(n, i)).toLowerCase();
                lqo lqo2 = new lqo((String)object);
                if (!lqo2.exists()) continue;
                String string = lqo2.getName();
                if (arrayList.contains(string)) {
                    object2 = (String)object2 + " Tile [" + string + "] exists in both built_tile and sea_tiles directories.\n";
                } else {
                    arrayList.add(lqo2.getName());
                }
                ++n2;
            }
        }
        object2 = (String)object2 + " --- Missing tiles ---\n";
        for (n = 0; n < 32; ++n) {
            for (int i = 0; i < 32; ++i) {
                object = SFDarkfallConfig.aag(new ngk(n, i)).toLowerCase();
                if (arrayList.contains(object)) continue;
                object2 = (String)object2 + " Tile [" + (String)object + "] is missing from both built_tile and sea_tiles directories.\n";
            }
        }
        String string = "Checking for duplicate Built tiles and Sea Tiles. Sea Tiles = " + n2 + ", Total = " + arrayList.size();
        this.tuh();
        this.adj(string, (String)object2);
    }

    private void tue() {
        Map map2 = ahe.dgw;
        if (map2 == null || map2.isEmpty()) {
            String string = "Vendors is empty!";
            nhv.aav(4, this.getClass().getSimpleName(), "showLocationOfAllVendors() :" + string);
            JOptionPane.showMessageDialog(this, string);
            return;
        }
        oyt oyt2 = new oyt(this);
        oyt2.bmb();
    }

    void tuf() {
        Object object = "";
        Map map2 = ahe.dgw;
        int n = 0;
        int n2 = 0;
        for (Integer n3 : map2.keySet()) {
            String string = SFDarkfallConfig.dwq(n3);
            object = (String)object + "\nLevel name: " + string + ", ID = " + n3 + "\n";
            this.akl(++n2, map2.size());
            List list = (List)map2.get(n3);
            for (SFLevelObject sFLevelObject : list) {
                object = (String)object + ((cfv)sFLevelObject).fum() + "\n";
                ++n;
            }
        }
        String string = "Checking For missing tile meshes and xmls. TotalCount = " + n;
        this.tuh();
        this.adj(string, (String)object);
    }

    private String brq(boolean bl) {
        int n;
        lqo lqo2;
        String string;
        Object object = "\n-- Finding missing tiles --\n";
        String string2 = SFDarkfallConfig.bprh + "level/";
        String string3 = SFDarkfallConfig.bprh + "xml/terrain/";
        String string4 = SFDarkfallConfig.bprh + "mesh/";
        ArrayList arrayList = ner.rzj();
        lqq.aaa(new lqo(string2), null, arrayList, true);
        for (lqo lqo3 : arrayList) {
            string = lqo3.getName().toLowerCase();
            if (!string.endsWith(".lvl") || (lqo2 = new lqo(string3 + "terrain_" + (string = string.substring(0, n = string.lastIndexOf("."))) + ".xml")).exists()) continue;
            object = (String)object + "\n" + lqo2.getAbsolutePath() + " is missing";
        }
        for (lqo lqo3 : arrayList) {
            string = lqo3.getName().toLowerCase();
            if (!string.endsWith(".lvl") || (lqo2 = new lqo(string4 + "terrain_" + (string = string.substring(0, n = string.lastIndexOf("."))) + ".sfm")).exists()) continue;
            object = (String)object + "\n" + lqo2.getAbsolutePath() + " is missing";
        }
        if (bl) {
            this.adj("Result finding missing tiles", (String)object);
        }
        return object;
    }

    private String brr(boolean bl) {
        String[] stringArray = new String[]{};
        ArrayList arrayList = ner.rzj();
        for (int i = 0; i < stringArray.length; ++i) {
            arrayList.add(stringArray[i]);
        }
        Object object = "\n-- Finding missing levels --\n";
        String string = SFDarkfallConfig.bprh + "level/";
        ArrayList arrayList2 = ner.rzj();
        ArrayList arrayList3 = ner.rzj();
        pxh pxh2 = new pxh();
        pxg[] pxgArray = pxh2.ugm();
        for (int i = 0; i < pxgArray.length; ++i) {
            Object object2 = pxgArray[i];
            String string2 = lqq.bfj(((pxg)object2).ugg());
            lqo lqo2 = new lqo(string + string2 + ".lvl");
            if (lqo2.exists() || arrayList.contains(string2)) continue;
            arrayList2.add("\n" + lqo2.getAbsolutePath() + " is missing");
            arrayList3.add(((pxg)object2).ugg());
        }
        Collections.sort(arrayList2);
        for (Object object2 : arrayList2) {
            object = (String)object + (String)object2;
        }
        if (bl) {
            this.adj("Result finding missing tiles", (String)object);
        }
        return object;
    }

    private void tug() {
        luo luo2 = new luo();
        nhv.aav(0, this.getClass().getName(), "checkForOutOfBoundsObjects() : ");
        Object object = "";
        String string = SFDarkfallConfig.bprh + "xml-files/objectspace/built_tiles";
        List list = this.aag(string, "Check Objects out of World Bounds", 1);
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            Object object2;
            Object object32;
            ArrayList arrayList = ner.rzj();
            lqo lqo2 = (lqo)iterator.next();
            ArrayList arrayList2 = ner.rzj();
            lqq.aaa(lqo2, (FileFilter)this.bwaf, arrayList, true);
            nhv.aav(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : Nr Of Files = " + arrayList.size());
            for (Object object32 : arrayList) {
                if (!((File)object32).exists() || !((File)object32).isFile() || (object2 = luo2.aac((lqo)object32, false)) == null) continue;
                arrayList2.addAll(object2.values());
            }
            Object object4 = null;
            object32 = null;
            object2 = arrayList2.iterator();
            while (object2.hasNext()) {
                SFObject sFObject = (SFObject)object2.next();
                if (!(sFObject instanceof bbj) || sFObject.getObjectType() != 24) continue;
                object4 = ((bbj)((Object)sFObject)).getPosition();
                object32 = sFObject.getObjectDescriptionFilename();
                nhv.aav(0, this.getClass().getSimpleName(), "checkObjectsOutsideOfTile() : Found Tile Obj [" + String.valueOf(sFObject) + "]");
                break;
            }
            if (object4 == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "checkObjectsOutsideOfTile() : Terrain Position not found. Using TileDir. [" + lqo2.getName() + "]");
                object32 = lqo2.getName();
            }
            int n = 0;
            for (SFObject sFObject : arrayList2) {
                SFVector3 sFVector3;
                if (!(sFObject instanceof bbj) || (sFVector3 = ((bbj)((Object)sFObject)).getPosition()).isWithinBounds()) continue;
                ++n;
                nhv.aav(5, this.getClass().getSimpleName(), "checkObjectsOutsideOfTile() : Object [" + sFObject.getObjectDescriptionFilename() + "] with pos [" + String.valueOf(sFVector3) + "] and GUID [" + String.valueOf(sFObject.getGUID()) + "] is outside of tile [" + (String)object32 + "]");
            }
            object = (String)object + "Found [" + n + "] of [" + arrayList2.size() + "] Objects outside of tile [" + (String)object32 + "]\n";
        }
        this.adj("These are the OutOf Bounds Tiles", (String)object);
    }

    private String brs(boolean bl) {
        Object object = "\n-- Validating Monster inventories --\n";
        ncf ncf2 = new ncf(true);
        String string = SFDarkfallConfig.bprh + "xml-files/server/resourcecontainers/monster inventory/";
        boolean bl2 = ncf2.bpz(string);
        object = bl2 ? (String)object + "\n ALL IS OK" : (String)object + ncf2.ezv();
        if (bl) {
            this.adj("Result Checking used objects", (String)object);
        }
        return object;
    }

    private String brt(boolean bl) {
        Object object = "\n-- Validating Vendor inventories --\n";
        ncf ncf2 = new ncf(true);
        String string = SFDarkfallConfig.bprh + "xml-files/server/resourcecontainers/shop inventory/";
        boolean bl2 = ncf2.bqc(string);
        object = bl2 ? (String)object + "\n ALL IS OK" : (String)object + ncf2.ezv();
        if (bl) {
            this.adj("Result Checking used objects", (String)object);
        }
        return object;
    }

    private String bru(boolean bl) {
        Object object;
        String string = SFDarkfallConfig.bprh + "xml/";
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(string);
            object = new pxa("xml", "XML Files");
            nwx2.addChoosableFileFilter((javax.swing.filechooser.FileFilter)object);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(2);
            nwx2.setMultiSelectionEnabled(false);
            n = nwx2.showDialog(this, "Select SFFile");
        }
        catch (Exception exception) {
            nhv.brk("FileChooser exception: " + String.valueOf(exception));
            return "ERROR";
        }
        object = nwx2.tfa();
        if (n == 0 && object != null) {
            return this.abd(((File)object).getName(), bl);
        }
        return "CANCELD";
    }

    private String abd(String string, boolean bl) {
        String string2 = "\n-- Checking Usage of Object [" + string + "] --\n";
        String string3 = SFDarkfallConfig.bprh + "xml-files/objectspace/built_tiles";
        List list = this.aag(string3, "Select Objectspaces", 2);
        int n = 0;
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            ArrayList arrayList = ner.rzj();
            lqo lqo2 = (lqo)iterator.next();
            lqq.aaa(lqo2, (FileFilter)this.bwaf, arrayList, true);
            int n2 = 0;
            for (lqo lqo3 : arrayList) {
                int n3;
                if (!lqo3.exists() || !lqo3.isFile()) continue;
                String string4 = lqo3.getAbsolutePath().toLowerCase();
                String string5 = "";
                try {
                    string5 = lqq.bez(string4);
                }
                catch (FileNotFoundException fileNotFoundException) {
                    fileNotFoundException.printStackTrace();
                }
                catch (IOException iOException) {
                    iOException.printStackTrace();
                    return "ERROR";
                }
                if ((n3 = string5.split(string).length - 1) <= 0) continue;
                n2 += n3;
            }
            if (n2 <= 0) continue;
            string2 = string2 + "\n---Result for [" + lqo2.getName() + "] --------------\nOccurances = " + n2;
            n += n2;
        }
        string2 = string2 + "\n---END Result --------------\nTotal Occurances = " + n;
        if (bl) {
            this.adj("Result Checking used objects", string2);
        }
        return string2;
    }

    private String brv(boolean bl) {
        ArrayList arrayList;
        Object object = "\n-- Checking Used Objects --\n";
        String string = SFDarkfallConfig.bprh + "xml-files/objectspace/built_tiles";
        List list = this.aag(string, "Select Objectspaces", 2);
        Object object2 = list.iterator();
        while (object2.hasNext()) {
            arrayList = ner.rzj();
            lqo lqo2 = (lqo)object2.next();
            Object object3 = ner.rzj();
            lqq.aaa(lqo2, (FileFilter)this.bwaf, arrayList, true);
            nhv.aav(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : Nr Of Files in [" + lqo2.getName() + "] = " + arrayList.size());
            ntp.swz();
            for (lqo lqo3 : arrayList) {
                if (!lqo3.exists() || !lqo3.isFile()) continue;
                ntp.abn(lqo3);
            }
            object = (String)object + "\n---Result for [" + lqo2.getName() + "] --------------\nTotal Objects = " + ntp.bvrc + ", Unique OIjects =" + ntp.bvra.size();
        }
        object = (String)object + "\n---Checking used objects --\n";
        object2 = ntp.bvra;
        arrayList = new ArrayList(object2.values());
        Collections.sort(arrayList);
        nhv.aav(0, this.getClass().getSimpleName(), "checkUsedObjects() : UsedObj,size = " + object2.size() + ", SortedObjs.size = " + arrayList.size());
        for (Object object3 : arrayList) {
            object = (String)object + "\n--- Object [" + ((ntr)object3).lfj() + "] is used [" + ((ntr)object3).sxa() + "] times.";
        }
        if (bl) {
            this.adj("Result Checking used objects", (String)object);
        }
        return object;
    }

    private String brw(boolean bl) {
        ArrayList arrayList;
        Object object = "\n-- Checking Used Shaders --\n";
        String string = SFDarkfallConfig.bprh + "xml/";
        List list = this.aag(string, "Select Objectspaces", 2);
        ntq.swz();
        Object object2 = list.iterator();
        while (object2.hasNext()) {
            arrayList = ner.rzj();
            lqo lqo2 = (lqo)object2.next();
            lqq.aaa(lqo2, (FileFilter)this.bwaf, arrayList, true);
            nhv.aav(0, this.getClass().getName(), "checkUsedShaders() : Nr Of Files in [" + lqo2.getName() + "] = " + arrayList.size());
            ntq.aft(arrayList);
            object = (String)object + "\n---Result for [" + lqo2.getName() + "] --------------\nTotal Shaders = " + ntq.bvrc + ", Unique OIjects =" + ntq.bvra.size();
        }
        object = (String)object + "\n---Checking used shaders --\n";
        object2 = ntq.bvra;
        arrayList = new ArrayList(object2.values());
        Collections.sort(arrayList);
        nhv.aav(0, this.getClass().getSimpleName(), "checkUsedShaders() : UsedObj,size = " + object2.size() + ", SortedObjs.size = " + arrayList.size());
        for (ntr ntr2 : arrayList) {
            object = (String)object + "\n--- Object [" + ntr2.lfj() + "] is used [" + ntr2.sxa() + "] times.";
        }
        if (bl) {
            this.adj("Result Checking used shaders", (String)object);
        }
        return object;
    }

    private String brx(boolean bl) {
        Object object = "\n-- VALIDATING PLAYER ATTACHPOINTS --\n";
        boolean bl2 = true;
        for (int i = 0; i < this.bzco.length; ++i) {
            lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/object/animation/" + this.bzco[i]);
            if (!ntn.buq(this.bzco[i])) {
                object = (String)object + "\n---Result for [" + this.bzco[i] + "] --------------\n" + ntn.bvqw;
                bl2 = false;
                continue;
            }
            nhv.aav(0, this.getClass().getSimpleName(), "checkHavePlayerCharactersMappedAllStates() : ALL OK for file= " + this.bzco[i]);
        }
        if (bl2) {
            object = (String)object + "ALL IS OK!\n";
        }
        if (bl) {
            this.adj("Result of validating Attachpoints", (String)object);
        }
        return object;
    }

    private String bry(boolean bl) {
        Object object = "\n-- VALIDATING PLAYER STATE MAPPINGS --\n";
        boolean bl2 = true;
        for (int i = 0; i < this.bzco.length; ++i) {
            lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/object/animation/" + this.bzco[i]);
            if (!ntn.abm(lqo2)) {
                object = (String)object + "\n---Result for [" + this.bzco[i] + "] --------------\n" + ntn.bvqv;
                bl2 = false;
                continue;
            }
            nhv.aav(0, this.getClass().getSimpleName(), "checkHavePlayerCharactersMappedAllStates() : ALL OK for file= " + this.bzco[i]);
        }
        if (bl2) {
            object = (String)object + "ALL IS OK!\n";
        }
        if (bl) {
            this.adj("Result of validating animation state mappings", (String)object);
        }
        return object;
    }

    private void aap(String string, int n, int n2) {
        this.bzcc.setString("");
        this.bzcc.setStringPainted(true);
        this.bzcc.setMinimum(0);
        this.bzcc.setMaximum(n);
        if (n == 0) {
            this.bzcc.setIndeterminate(true);
        }
    }

    public void akl(int n, int n2) {
        oyu oyu2 = new oyu(this, n2, n);
        SwingUtilities.invokeLater(oyu2);
    }

    private void tuh() {
        this.bzcc.setString("");
        this.bzcc.setValue(0);
    }

    private void tui() {
        nhv.aav(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : ");
        this.aap(null, 0, 0);
        String string = SFDarkfallConfig.bprh + "xml-files/objectspace/built_tiles";
        ArrayList arrayList = ner.rzj();
        lqq.aaa(new lqo(string), (FileFilter)new lrb("xml"), arrayList, true);
        nhv.aav(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : Nr Of Files = " + arrayList.size());
        oyv oyv2 = new oyv(this, arrayList);
        oyv2.bmb();
    }

    void agl(List list) {
        pxh pxh2 = new pxh();
        pxg[] pxgArray = pxh2.ugm();
        pxg pxg2 = null;
        luo luo2 = new luo();
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        ArrayList arrayList3 = ner.rzj();
        block0: for (int i = 0; i < pxgArray.length; ++i) {
            this.akl(i, pxgArray.length);
            pxg2 = pxgArray[i];
            for (Object object : list) {
                if (!((File)object).getName().equalsIgnoreCase(pxg2.ugg())) continue;
                if (!luo2.abe((lqo)object)) {
                    arrayList.add("[" + ((File)object).getName() + "] does not have the correct OS type set!");
                }
                if (luo2.abd((lqo)object)) {
                    if (luo2.abc((lqo)object)) continue block0;
                    arrayList2.add("[" + ((File)object).getName() + "] does not contain Mesh with correct resourceType(Tile)");
                    continue block0;
                }
                arrayList3.add("[terrain_" + ((File)object).getName() + "] does not exist!");
                continue block0;
            }
        }
        Object object = "";
        String string = "Found [" + arrayList.size() + "] tiles with wrong OS type.\n[" + arrayList2.size() + "] tiles with wrong tile-mesh types.\n[" + arrayList3.size() + "] tiles with missing tile meshes.\n";
        Collections.sort(arrayList);
        Collections.sort(arrayList2);
        Collections.sort(arrayList3);
        nhv.aav(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : ** DONE. " + (String)string);
        if (!(arrayList.isEmpty() && arrayList3.isEmpty() && arrayList2.isEmpty())) {
            for (String string2 : arrayList) {
                object = (String)object + string2 + "\n";
            }
            for (String string2 : arrayList2) {
                object = (String)object + string2 + "\n";
            }
            for (String string2 : arrayList3) {
                object = (String)object + string2 + "\n";
            }
        } else {
            object = (String)object + "Your tile-objectspaces seem to be ok!";
        }
        this.tuh();
        this.adj(string, (String)object);
    }

    private void tuj() {
        nhv.aav(0, this.getClass().getName(), "checkForTileMeshes() : ");
        this.aap(null, 0, 0);
        oyw oyw2 = new oyw(this);
        oyw2.bmb();
    }

    void tuk() {
        Object object;
        Object object22;
        int n;
        Object object3 = "\n-- Finding missing tiles --\n";
        String string = SFDarkfallConfig.bprh + "xml/terrain/";
        String string2 = SFDarkfallConfig.bprh + "mesh/";
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        pxh pxh2 = new pxh();
        pxg[] pxgArray = pxh2.ugm();
        for (n = 0; n < pxgArray.length; ++n) {
            this.akl(n, pxgArray.length);
            object22 = pxgArray[n];
            object = new lqo(string + "terrain_" + ((pxg)object22).ugg());
            if (((File)object).exists()) continue;
            arrayList.add("\n" + ((File)object).getAbsolutePath() + " is missing");
        }
        object3 = (String)object3 + "\n--- Checking meshes ---";
        for (n = 0; n < pxgArray.length; ++n) {
            this.akl(n, pxgArray.length);
            object22 = pxgArray[n];
            object = lqq.bfj(((pxg)object22).ugg());
            lqo lqo2 = new lqo(string2 + "terrain_" + (String)object + ".sfm");
            if (lqo2.exists()) continue;
            arrayList2.add("\n" + lqo2.getAbsolutePath() + " is missing");
        }
        Collections.sort(arrayList);
        Collections.sort(arrayList2);
        for (Object object22 : arrayList) {
            object3 = (String)object3 + (String)object22;
        }
        for (Object object22 : arrayList2) {
            object3 = (String)object3 + (String)object22;
        }
        String string3 = "Checking For missing tile meshes and xmls";
        this.tuh();
        this.adj(string3, (String)object3);
    }

    private void tos() {
        nhv.aav(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : ");
        this.aap(null, 0, 0);
        String string = SFDarkfallConfig.bprh + "xml-files/objectspace/built_tiles";
        ArrayList arrayList = ner.rzj();
        lqq.aaa(new lqo(string), (FileFilter)new lrb("xml"), arrayList, true);
        nhv.aav(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : Nr Of Files = " + arrayList.size());
        oyj oyj2 = new oyj(this, arrayList);
        oyj2.bmb();
    }

    void agm(List list) {
        pxh pxh2 = new pxh();
        pxg[] pxgArray = pxh2.ugm();
        pxg pxg2 = null;
        int n = 0;
        int n2 = 0;
        luo luo2 = new luo();
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        ArrayList arrayList3 = ner.rzj();
        ArrayList arrayList4 = ner.rzj();
        block0: for (int i = 0; i < pxgArray.length; ++i) {
            this.akl(i, pxgArray.length);
            pxg2 = pxgArray[i];
            for (Object object : list) {
                if (!((File)object).getName().equalsIgnoreCase(pxg2.ugg())) continue;
                boolean bl = this.aaa(pxg2, (lqo)object, arrayList, luo2);
                if (bl) {
                    ++n2;
                }
                ++n;
                if (!luo2.abe((lqo)object)) {
                    arrayList2.add("[" + ((File)object).getName() + "] does not have the correct OS type set!");
                }
                if (luo2.abd((lqo)object)) {
                    if (luo2.abc((lqo)object)) continue block0;
                    arrayList3.add("[" + ((File)object).getName() + "] does not contain Mesh with correct resourceType(Tile)");
                    continue block0;
                }
                arrayList4.add("[terrain_" + ((File)object).getName() + "] does not exist!");
                continue block0;
            }
        }
        String string = "Found [" + n + "] Tiles. Correctly Placed Tiles = " + n2;
        Object object = "";
        nhv.aav(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : ** DONE. " + string);
        if (n != n2 && !arrayList.isEmpty()) {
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
        this.tuh();
        this.adj(string, (String)object);
    }

    private void adj(String string, String string2) {
        nzh nzh2 = new nzh(null, true);
        nzh2.setLocationRelativeTo(this.bwdk);
        nzh2.bvm(string);
        nzh2.bvl(string2);
        nzh2.setVisible(true);
    }

    private boolean aaa(pxg pxg2, lqo lqo2, List list, luo luo2) {
        SFVector3 sFVector3 = luo2.abb(lqo2);
        if (sFVector3 == null) {
            return false;
        }
        if (sFVector3.equalsEpsilon(pxg2.ugh(), 0.002f)) {
            return true;
        }
        sFVector3.subtract(pxg2.ugh());
        String string = "[" + pxg2.ugg() + "] has wrong position. Difference is = " + String.valueOf(sFVector3);
        nhv.aav(4, this.getClass().getName(), "checkTilePosition() : " + string);
        list.add(string);
        return false;
    }

    private void tul() {
        nhv.aav(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : ");
        String string = SFDarkfallConfig.bprh + "xml-files/objectspace/built_tiles";
        List list = this.aag(string, "Check for Objects Outside tile", 1);
        if (list.isEmpty()) {
            return;
        }
        this.aap("", 0, 0);
        oyk oyk2 = new oyk(this, list);
        oyk2.bmb();
    }

    void agn(List list) {
        luo luo2 = new luo();
        Object object = "";
        Object object2 = "";
        int n = 0;
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            Object object3;
            Object object4;
            Object object52;
            this.akl(n, list.size());
            ++n;
            ArrayList arrayList = ner.rzj();
            lqo lqo2 = (lqo)iterator.next();
            ArrayList arrayList2 = ner.rzj();
            lqq.aaa(lqo2, (FileFilter)this.bwaf, arrayList, true);
            nhv.aav(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : Nr Of Files = " + arrayList.size());
            for (Object object52 : arrayList) {
                if (!((File)object52).exists() || !((File)object52).isFile() || (object4 = luo2.aac((lqo)object52, false)) == null) continue;
                arrayList2.addAll(object4.values());
            }
            Object object6 = null;
            object52 = null;
            for (SFObject sFObject : arrayList2) {
                if (!(sFObject instanceof bbj) || !Pattern.matches("terrain_[a-zA-Z][a-fA-F]{0,1}[0-9]{2}", (CharSequence)(object3 = lqq.bfj(sFObject.getObjectDescriptionFilename().toLowerCase())))) continue;
                object6 = ((bbj)((Object)sFObject)).getPosition();
                object52 = object3;
                object52 = ((String)object52).substring("terrain_".length());
                nhv.aav(0, this.getClass().getSimpleName(), "checkObjectsOutsideOfTile() : Found Tile Obj [" + String.valueOf(sFObject) + "]");
                break;
            }
            if (object6 == null) {
                object4 = "TerrainPosition not found for Tile OS = " + lqo2.getName();
                nhv.aav(5, this.getClass().getSimpleName(), "checkObjectsOutsideOfTile() : " + (String)object4);
                object = (String)object + (String)object4 + "\n";
                continue;
            }
            object2 = (String)object2 + "--- Checking Tile [" + (String)object52 + "] \n";
            object4 = new Rectangle(-513 + (int)((SFVector3)object6).x, -513 + (int)((SFVector3)object6).z, 1026, 1026);
            int n2 = 0;
            object3 = arrayList2.iterator();
            while (object3.hasNext()) {
                SFVector3 sFVector3;
                SFObject sFObject = (SFObject)object3.next();
                if (!(sFObject instanceof bbj) || ((Rectangle2D)object4).contains((sFVector3 = ((bbj)((Object)sFObject)).getPosition()).getX(), sFVector3.getZ())) continue;
                ++n2;
                String string = "Object: " + String.valueOf(sFObject.getGUID()) + " (" + sFObject.getObjectDescriptionFilename() + ") with pos [" + String.valueOf(sFVector3) + "] is outside of tile [" + (String)object52 + "]";
                object2 = (String)object2 + string + "\n";
                nhv.aav(5, this.getClass().getSimpleName(), "checkObjectsOutsideOfTile() : " + string);
            }
            if (n2 <= 0) continue;
            object = (String)object + "Found [" + n2 + "] of [" + arrayList2.size() + "] Objects outside of tile [" + (String)object52 + "]\n";
        }
        this.tuh();
        this.adj("Results of check for Objects outside of the tile: \n" + (String)object, (String)object2);
    }

    private void tum() {
        this.aap("", 0, 0);
        oyl oyl2 = new oyl(this);
        oyl2.bmb();
    }

    void tun() {
        lvf lvf2 = new lvf();
        lvf2.qpk();
        String string = lvf2.qpl();
        this.akl(10, 10);
        this.tuh();
        this.adj("Results of check for Quest Structure Errors.", string);
    }

    private void tuo() {
        nhv.aav(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : ");
        String string = SFDarkfallConfig.bprh + "xml-files/objectspace/built_tiles";
        List list = this.aag(string, "Check for Overlapping objects", 2);
        if (list.isEmpty()) {
            return;
        }
        this.aap("", 0, 0);
        oym oym2 = new oym(this, list);
        oym2.bmb();
    }

    void ago(List list) {
        luo luo2 = new luo();
        nhv.aav(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : ");
        Object object = "Duplicate check:\n";
        Object object2 = "Result of Duplicate check:\n";
        boolean bl = false;
        int n = 0;
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            Object object3;
            Serializable serializable2;
            ArrayList arrayList = ner.rzj();
            lqo lqo2 = (lqo)iterator.next();
            ArrayList arrayList2 = ner.rzj();
            lqq.aaa(lqo2, (FileFilter)this.bwaf, arrayList, true);
            nhv.aav(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : Tile = " + lqo2.getName() + ". Files = " + arrayList.size());
            for (Serializable serializable2 : arrayList) {
                if (!((File)serializable2).exists() || !((File)serializable2).isFile() || (object3 = luo2.aac((lqo)serializable2, false)) == null) continue;
                arrayList2.addAll(object3.values());
            }
            Object object4 = null;
            serializable2 = new HashSet();
            object3 = arrayList2.iterator();
            while (object3.hasNext()) {
                SFObject sFObject = (SFObject)object3.next();
                if (!(sFObject instanceof bbj)) continue;
                if (sFObject.getObjectType() == 24) {
                    object4 = sFObject.getObjectDescriptionFilename();
                }
                SFVector3 sFVector3 = ((bbj)((Object)sFObject)).getPosition();
                SFVector3 sFVector32 = ((bbj)((Object)sFObject)).cob();
                for (SFObject sFObject2 : arrayList2) {
                    oyx oyx2;
                    boolean bl2;
                    if (!(sFObject2 instanceof bbj)) continue;
                    SFVector3 sFVector33 = ((bbj)((Object)sFObject2)).getPosition();
                    SFVector3 sFVector34 = ((bbj)((Object)sFObject2)).cob();
                    if (sFObject == sFObject2) continue;
                    SFVector3 sFVector35 = new SFVector3(sFVector3);
                    sFVector35.subtract(sFVector33);
                    SFVector3 sFVector36 = new SFVector3(sFVector32);
                    sFVector36.subtract(sFVector34);
                    if (!sFObject.getObjectDescriptionFilename().equals(sFObject2.getObjectDescriptionFilename()) || !sFVector3.equalsEpsilon(sFVector33, this.bcfp)) continue;
                    bl = true;
                    if (sFObject instanceof dww && sFObject2 instanceof dww || !(bl2 = ((HashSet)serializable2).add(oyx2 = new oyx(this, sFVector3, sFVector33)))) continue;
                    object2 = (String)object2 + "[" + lqo2.getName() + "] " + String.valueOf(sFObject.getGUID()) + " is duplicate of " + String.valueOf(sFObject2.getGUID()) + ", Rotation Difference = " + String.valueOf(sFVector36) + ". File = " + sFObject.getObjectDescriptionFilename() + "\n";
                }
            }
            object = ((HashSet)serializable2).size() > 0 ? (String)object + "Found [" + ((HashSet)serializable2).size() + "] of [" + arrayList2.size() + "] Objects on tile [" + lqo2.getName() + "]\n" : (String)object + "No duplicates found for tile [" + lqo2.getName() + "]\n";
            this.akl(++n, list.size());
        }
        if (!bl) {
            object2 = (String)object2 + "No Duplicates found";
        }
        this.tuh();
        this.adj((String)object, (String)object2);
    }

    private void tup() {
        this.aap("", 0, 0);
        oyn oyn2 = new oyn(this);
        oyn2.bmb();
    }

    void tuq() {
        Object object = "";
        lul lul2 = new lul();
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml/");
        ArrayList arrayList = ner.rzj();
        lqq.aaa(lqo2, (FileFilter)new lrb("xml"), arrayList, true);
        boolean bl = true;
        int n = 0;
        for (lqo lqo3 : arrayList) {
            String string;
            this.akl(n, arrayList.size());
            ++n;
            if (lqo3.isDirectory() || (string = lul2.aay(lqo3)) != null) continue;
            bl = false;
            String string2 = "NULL resource for file -> " + lqo3.getName();
            object = (String)object + string2 + "\n";
        }
        if (bl) {
            object = "All is ok!";
        }
        this.tuh();
        this.adj("Results of check for valid resource-types in engine XML files.", (String)object);
    }

    private void tur() {
        this.aap("", 0, 0);
        oyo oyo2 = new oyo(this);
        oyo2.bmb();
    }

    void tus() {
        Object object = "";
        String string = SFDarkfallConfig.bprh + "xml-files/objectspace/built_tiles/";
        ArrayList arrayList = ner.rzj();
        lqq.aaa(new lqo(string), (FileFilter)new lrb("xml"), arrayList, true);
        nhv.aav(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : Nr Of Files = " + arrayList.size());
        pxh pxh2 = new pxh();
        pxg[] pxgArray = pxh2.ugm();
        pxg pxg2 = null;
        int n = 0;
        int n2 = 0;
        int n3 = pxgArray.length * pxgArray.length;
        boolean bl = true;
        for (int i = 0; i < pxgArray.length; ++i) {
            pxg2 = pxgArray[i];
            for (lqo lqo2 : arrayList) {
                if (!lqo2.getName().equalsIgnoreCase(pxg2.ugg())) continue;
                luo luo2 = new luo();
                SFGUID sFGUID = luo2.aba(lqo2);
                if (sFGUID == null) {
                    assert (false) : "Built Tile Position is null for SFFile =" + String.valueOf(lqo2);
                    return;
                }
                if (sFGUID.getObjectSpaceGUID() != pxg2.ugj()) {
                    bl = false;
                    String string2 = "Tile [" + pxg2.ugg() + "] has wrong ID. ID = " + pxg2.ugj() + ". Should be = " + sFGUID.getObjectSpaceGUID();
                    object = (String)object + string2 + "\n";
                }
                ++n2;
                ++n;
                this.akl(i, n3);
            }
        }
        if (bl) {
            object = "All is ok!";
        }
        this.tuh();
        this.adj("Results of check for Tiles with wrong OS GUID", (String)object);
        nhv.aav(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : ** DONE. Found [" + n + "], Correctly Placed Tiles = " + n2);
    }

    public List aag(String string, String string2, int n) {
        lqo[] lqoArray;
        Object object;
        nwx nwx2 = null;
        int n2 = 0;
        try {
            nwx2 = new nwx(string);
            object = new pxa("xml", "XML Files");
            nwx2.addChoosableFileFilter((javax.swing.filechooser.FileFilter)object);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(n);
            nwx2.setMultiSelectionEnabled(true);
            n2 = nwx2.showDialog(this, string2);
        }
        catch (Exception exception) {
            nhv.brk("FileChooser exception: " + String.valueOf(exception));
            return null;
        }
        object = ner.rzj();
        if (n2 == 0 && (lqoArray = nwx2.tfc()) != null) {
            nhv.aav(0, this.getClass().getSimpleName(), "Want to preprocess [" + lqoArray.length + "] SFFile(s)");
            for (int i = 0; i < lqoArray.length; ++i) {
                object.add(lqoArray[i]);
            }
        }
        return object;
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }
}

