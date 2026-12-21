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
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class sr
extends dqj {
    private Dimension dP = new Dimension(450, 650);
    JLabel Oc = new JLabel("<HTML><b>Press a button to perform the chosen task</b></HTML>");
    private JButton Od = new JButton("Remove Backup files");
    private JButton Oe = new JButton("Reposition Objectspaces");
    private JButton Of = new JButton("Generate Worlddata from Dir");
    private JButton Og = new JButton("Resolve OS GUID Conflicts");
    private JButton Oh = new JButton("Automatically place re-preprocessed XMLs");
    private JButton Oi = new JButton("Change Global Shader in XML Files");
    private JButton Oj = new JButton("Create a file dump");
    private JButton Ol = new JButton("Create a file dump from a Worlddata file");
    private JButton Om = new JButton("Scale Meshes");
    private JButton On = new JButton("Copy files from SFKuk");
    private JButton Oo = new JButton("Check for duplicate objects");
    private JButton Op = new JButton("Dump Mal-positioned ObjectSpaces");

    public sr() {
        super(false);
        this.setTitle("Maintenance Dialog");
        this.setPreferredSize(this.dP);
        this.setMinimumSize(this.dP);
        this.bX();
        this.pack();
    }

    private void bX() {
        JPanel jPanel = new JPanel();
        JPanel jPanel2 = new JPanel();
        JPanel jPanel3 = new JPanel();
        jPanel.add(this.Oc);
        jPanel2.setLayout(new BoxLayout(jPanel2, 1));
        jPanel2.add(this.Od);
        jPanel2.add(this.Oe);
        jPanel2.add(this.Of);
        jPanel2.add(this.Og);
        jPanel2.add(this.Oh);
        jPanel2.add(this.Oi);
        jPanel2.add(this.Oj);
        jPanel2.add(this.Ol);
        jPanel2.add(this.Om);
        jPanel2.add(this.On);
        jPanel2.add(this.Oo);
        this.Op.addActionListener(new rt(this));
        jPanel2.add(this.Op);
        this.ezQ.add((Component)jPanel, "North");
        this.ezQ.add((Component)jPanel2, "Center");
        this.ezQ.add((Component)jPanel3, "South");
    }

    private void nf() {
        dkh.c(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : Mal Positioned ObjectSpace Button Pressed");
        String string = hip.igT + "xml-files/objectspace/built_tiles/";
        ArrayList arrayList = kvs.cgy();
        kqo.a(new jtz(string), (FileFilter)new fyp("xml"), arrayList, true);
        dkh.c(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : Nr Of Files = " + arrayList.size());
        egs egs2 = new egs();
        hom[] homArray = egs2.aCC();
        hom hom2 = null;
        int n2 = 0;
        int n3 = 0;
        block0: for (int i2 = 0; i2 < homArray.length; ++i2) {
            hom2 = homArray[i2];
            for (jtz jtz2 : arrayList) {
                if (!jtz2.getName().equalsIgnoreCase(hom2.getName())) continue;
                ktd ktd2 = new ktd();
                SFGUID sFGUID = ktd2.au(jtz2);
                if (sFGUID == null) {
                    assert (false) : "Built Tile Position is null for SFFile =" + jtz2;
                    return;
                }
                if (sFGUID.getObjectSpaceGUID() == hom2.btH()) {
                    ++n3;
                }
                ++n2;
                continue block0;
            }
        }
        dkh.c(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : ** DONE. Found [" + n2 + "], Correctly Placed Tiles = " + n3);
    }

    private void ng() {
        dkh.c(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : Mal Positioned ObjectSpace Button Pressed");
        String string = hip.igT + "xml-files/objectspace/built_tiles/";
        ArrayList arrayList = kvs.cgy();
        kqo.a(new jtz(string), (FileFilter)new fyp("xml"), arrayList, true);
        dkh.c(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : Nr Of Files = " + arrayList.size());
        egs egs2 = new egs();
        hom[] homArray = egs2.aCC();
        hom hom2 = null;
        int n2 = 0;
        int n3 = 0;
        block0: for (int i2 = 0; i2 < homArray.length; ++i2) {
            hom2 = homArray[i2];
            for (jtz jtz2 : arrayList) {
                if (!jtz2.getName().equalsIgnoreCase(hom2.getName())) continue;
                boolean bl2 = this.a(hom2, jtz2);
                if (bl2) {
                    ++n3;
                }
                ++n2;
                continue block0;
            }
        }
        dkh.c(0, this.getClass().getName(), "doMalPositionedObjectSpaceDump() : ** DONE. Found [" + n2 + "], Correctly Placed Tiles = " + n3);
    }

    private boolean a(hom hom2, jtz jtz2) {
        ktd ktd2 = new ktd();
        SFVector3 sFVector3 = ktd2.av(jtz2);
        if (sFVector3 == null) {
            assert (false) : "Built Tile Position is null for SFFile =" + jtz2;
            return false;
        }
        if (sFVector3.equalsEpsilon(hom2.getPosition(), 0.002f)) {
            return true;
        }
        sFVector3.subtract(hom2.getPosition());
        dkh.c(4, this.getClass().getName(), "checkTilePosition() : Position not equal for Tile [" + hom2.getName() + "]. Difference is = " + sFVector3);
        return false;
    }

    static /* synthetic */ void a(sr sr2) {
        sr2.ng();
    }
}

