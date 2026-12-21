// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JPanel;

public class hap
extends dqj {
    private frh fx = null;
    private Dimension dP = new Dimension(500, 350);
    private JButton ayo = new JButton("Convert Vegetation Meshes");
    private JButton hQy = new JButton("Generate Vegetation For Tile(s)");

    public hap() {
        super(false);
        this.setClosable(true);
        this.setPreferredSize(this.dP);
        this.setTitle("Mesh Vegetation Creation Dialog");
        this.bX();
        this.pack();
    }

    private void bX() {
        JPanel jPanel = new JPanel(new FlowLayout(2));
        JPanel jPanel2 = new JPanel(new FlowLayout(2));
        this.ayo.addActionListener(new lkd(this));
        jPanel2.add(this.ayo);
        this.ezQ.add((Component)jPanel, "Center");
        this.ezQ.add((Component)jPanel2, "South");
    }

    private void bnf() {
        String string = hip.igT + "worldbuilder/vegetation/";
        jtz jtz2 = new jtz(string + "vegetation.xml");
        of of2 = (of)this.fx.g(4116);
        of2.bA(of.Je);
        of2.ao("");
        of2.ap("");
        of2.aj(1.0f);
        of2.setXMLFileName("");
        of2.aq("");
        of2.a(new ges[]{new ges()});
        of2.an(jtz2.getPath());
        of2.ar("nature/");
        this.fx.a(of2);
    }

    private void bng() {
        String string = hip.igT + "worldbuilder/vegetation/";
        List list = this.O(string, "Generate Vegetation for Tile");
        for (jtz jtz2 : list) {
            of of2 = (of)this.fx.g(4116);
            of2.bA(of.Jf);
            of2.ao("");
            of2.ap("axaxa.sfm");
            of2.aj(1.0f);
            of2.an(string + "vegetation.xml");
            of2.ar("nature/");
            of2.as(string + "region_material.xml");
            of2.aq(jtz2.getPath());
            of2.setXMLFileName("terrain/" + jtz2.getName());
            ges ges2 = new ges();
            ges2.setMeshName("");
            ges2.kp("");
            of2.a(new ges[]{ges2});
            this.fx.a(of2);
        }
    }

    private List O(String string, String string2) {
        fez fez2 = new fez("xml", "XML Files");
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(string);
            krn2.addChoosableFileFilter(fez2);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(2);
            krn2.setMultiSelectionEnabled(true);
            n2 = krn2.showDialog(this, string2);
        }
        catch (Exception exception) {
            dkh.print("FileChooser exception: " + exception);
            return kvs.cgy();
        }
        ArrayList arrayList = kvs.cgy();
        if (n2 == 0) {
            jtz[] jtzArray = krn2.cft();
            for (int i2 = 0; i2 < jtzArray.length; ++i2) {
                arrayList.add(jtzArray[i2]);
            }
        }
        return arrayList;
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    static /* synthetic */ void a(hap hap2) {
        hap2.bnf();
    }
}

