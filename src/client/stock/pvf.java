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
import spenefett.util.SFDarkfallConfig;

public class pvf
extends nzd {
    private nvt bwdk = null;
    private Dimension bwny = new Dimension(500, 350);
    private JButton bwop = new JButton("Convert Vegetation Meshes");
    private JButton cbps = new JButton("Generate Vegetation For Tile(s)");

    public pvf() {
        super(false);
        this.setClosable(true);
        this.setPreferredSize(this.bwny);
        this.setTitle("Mesh Vegetation Creation Dialog");
        this.tge();
        this.pack();
    }

    private void tge() {
        JPanel jPanel = new JPanel(new FlowLayout(2));
        JPanel jPanel2 = new JPanel(new FlowLayout(2));
        this.bwop.addActionListener(new pvg(this));
        jPanel2.add(this.bwop);
        this.bwhv.add((Component)jPanel, "Center");
        this.bwhv.add((Component)jPanel2, "South");
    }

    void ufe() {
        String string = SFDarkfallConfig.bprh + "worldbuilder/vegetation/";
        lqo lqo2 = new lqo(string + "vegetation.xml");
        hgv hgv2 = (hgv)this.bwdk.aac(4116);
        hgv2.cwb(hgv.aktl);
        hgv2.axl("");
        hgv2.axm("");
        hgv2.ast(1.0f);
        hgv2.axn("");
        hgv2.axo("");
        hgv2.aaa(new nec[]{new nec()});
        hgv2.axk(lqo2.getPath());
        hgv2.axp("nature/");
        this.bwdk.aaa(hgv2);
    }

    private void uff() {
        String string = SFDarkfallConfig.bprh + "worldbuilder/vegetation/";
        List list = this.adp(string, "Generate Vegetation for Tile");
        for (lqo lqo2 : list) {
            hgv hgv2 = (hgv)this.bwdk.aac(4116);
            hgv2.cwb(hgv.aktm);
            hgv2.axl("");
            hgv2.axm("axaxa.sfm");
            hgv2.ast(1.0f);
            hgv2.axk(string + "vegetation.xml");
            hgv2.axp("nature/");
            hgv2.axq(string + "region_material.xml");
            hgv2.axo(lqo2.getPath());
            hgv2.axn("terrain/" + lqo2.getName());
            nec nec2 = new nec();
            nec2.setMeshName("");
            nec2.bqh("");
            hgv2.aaa(new nec[]{nec2});
            this.bwdk.aaa(hgv2);
        }
    }

    private List adp(String string, String string2) {
        pxa pxa2 = new pxa("xml", "XML Files");
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(string);
            nwx2.addChoosableFileFilter(pxa2);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(2);
            nwx2.setMultiSelectionEnabled(true);
            n = nwx2.showDialog(this, string2);
        }
        catch (Exception exception) {
            nhv.brk("FileChooser exception: " + String.valueOf(exception));
            return ner.rzj();
        }
        ArrayList arrayList = ner.rzj();
        if (n == 0) {
            lqo[] lqoArray = nwx2.tfc();
            for (int i = 0; i < lqoArray.length; ++i) {
                arrayList.add(lqoArray[i]);
            }
        }
        return arrayList;
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }
}

