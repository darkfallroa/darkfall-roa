// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Dimension;
import java.io.FileFilter;
import java.util.ArrayList;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ook
extends nzd {
    private Dimension bwny = new Dimension(450, 650);
    JLabel bwpq = new JLabel("<HTML><b>Press a button to perform the chosen task</b></HTML>");
    private JButton bxvp = new JButton("Remove Backup files");
    private JButton bxvq = new JButton("Reposition Objectspaces");
    private JButton bxvr = new JButton("Generate Worlddata from Dir");
    private JButton bxvs = new JButton("Resolve OS GUID Conflicts");
    private JButton bxvt = new JButton("Automatically place re-preprocessed XMLs");
    private JButton bxvu = new JButton("Change Global Shader in XML Files");
    private JButton bxvv = new JButton("Create a file dump");
    private JButton bxvw = new JButton("Create a file dump from a Worlddata file");
    private JButton bxvx = new JButton("Scale Meshes");
    private JButton bxvy = new JButton("Copy files from SFKuk");
    private JButton bxvz = new JButton("Check for duplicate objects");
    private JButton bxwa = new JButton("Dump Mal-positioned ObjectSpaces");

    public ook() {
        super(false);
        this.setTitle("MaintenanceHamlet Dialog");
        this.setPreferredSize(this.bwny);
        this.setMinimumSize(this.bwny);
        this.tge();
        this.pack();
    }

    private void tge() {
        JPanel jPanel = new JPanel();
        JPanel jPanel2 = new JPanel();
        JPanel jPanel3 = new JPanel();
        jPanel.add(this.bwpq);
        jPanel2.setLayout(new BoxLayout(jPanel2, 1));
        jPanel2.add(this.bxvp);
        jPanel2.add(this.bxvq);
        jPanel2.add(this.bxvr);
        jPanel2.add(this.bxvs);
        jPanel2.add(this.bxvt);
        jPanel2.add(this.bxvu);
        jPanel2.add(this.bxvv);
        jPanel2.add(this.bxvw);
        jPanel2.add(this.bxvx);
        jPanel2.add(this.bxvy);
        jPanel2.add(this.bxvz);
        this.bxwa.addActionListener(new ool(this));
        jPanel2.add(this.bxwa);
        this.bwhv.add((Component)jPanel, "North");
        this.bwhv.add((Component)jPanel2, "Center");
        this.bwhv.add((Component)jPanel3, "South");
    }

    private void tor() {
        nhv.aav(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : Mal Positioned ObjectSpace Button Pressed");
        String string = SFDarkfallConfig.bprh + "xml-files/objectspace/built_tiles/";
        ArrayList arrayList = ner.rzj();
        lqq.aaa(new lqo(string), (FileFilter)new lrb("xml"), arrayList, true);
        nhv.aav(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : Nr Of Files = " + arrayList.size());
        pxh pxh2 = new pxh();
        pxg[] pxgArray = pxh2.ugm();
        pxg pxg2 = null;
        int n = 0;
        int n2 = 0;
        block0: for (int i = 0; i < pxgArray.length; ++i) {
            pxg2 = pxgArray[i];
            for (lqo lqo2 : arrayList) {
                if (!lqo2.getName().equalsIgnoreCase(pxg2.ugg())) continue;
                luo luo2 = new luo();
                SFGUID sFGUID = luo2.aba(lqo2);
                if (sFGUID == null) {
                    assert (false) : "Built Tile Position is null for SFFile =" + String.valueOf(lqo2);
                    return;
                }
                if (sFGUID.getObjectSpaceGUID() == pxg2.ugj()) {
                    ++n2;
                }
                ++n;
                continue block0;
            }
        }
        nhv.aav(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : ** DONE. Found [" + n + "], Correctly Placed Tiles = " + n2);
    }

    void tos() {
        nhv.aav(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : Mal Positioned ObjectSpace Button Pressed");
        String string = SFDarkfallConfig.bprh + "xml-files/objectspace/built_tiles/";
        ArrayList arrayList = ner.rzj();
        lqq.aaa(new lqo(string), (FileFilter)new lrb("xml"), arrayList, true);
        nhv.aav(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : Nr Of Files = " + arrayList.size());
        pxh pxh2 = new pxh();
        pxg[] pxgArray = pxh2.ugm();
        pxg pxg2 = null;
        int n = 0;
        int n2 = 0;
        block0: for (int i = 0; i < pxgArray.length; ++i) {
            pxg2 = pxgArray[i];
            for (lqo lqo2 : arrayList) {
                if (!lqo2.getName().equalsIgnoreCase(pxg2.ugg())) continue;
                boolean bl = this.aaa(pxg2, lqo2);
                if (bl) {
                    ++n2;
                }
                ++n;
                continue block0;
            }
        }
        nhv.aav(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : ** DONE. Found [" + n + "], Correctly Placed Tiles = " + n2);
    }

    private boolean aaa(pxg pxg2, lqo lqo2) {
        luo luo2 = new luo();
        SFVector3 sFVector3 = luo2.abb(lqo2);
        if (sFVector3 == null) {
            assert (false) : "Built Tile Position is null for SFFile =" + String.valueOf(lqo2);
            return false;
        }
        if (sFVector3.equalsEpsilon(pxg2.ugh(), 0.002f)) {
            return true;
        }
        sFVector3.subtract(pxg2.ugh());
        nhv.aav(4, this.getClass().getName(), "checkTilePosition() : Position not equal for Tile [" + pxg2.ugg() + "]. Difference is = " + String.valueOf(sFVector3));
        return false;
    }
}

