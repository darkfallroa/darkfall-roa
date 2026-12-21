// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JPanel;
import spenefett.util.SFDarkfallConfig;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class ojl
extends nzd {
    private nvt bwdk = null;
    private Dimension bwny = new Dimension(300, 600);
    private lqo bxih = new lqo(SFDarkfallConfig.bprh + "worldbuilder/vegetation/region_material.xml");
    private JButton bxii = new JButton("Set Mesh Edit Mode");
    private JButton bxij = new JButton("Save Mesh");
    nxx bxik;
    List bxil;
    private ojo bxim;

    public ojl() {
        super(false);
        this.setClosable(true);
        this.setPreferredSize(this.bwny);
        this.bxim = new ojo(this);
        this.tge();
        this.setTitle("Mesh Material Editor");
        this.pack();
    }

    private void tge() {
        JPanel jPanel = new JPanel(new FlowLayout(2));
        JPanel jPanel2 = new JPanel(new FlowLayout(2));
        JPanel jPanel3 = new JPanel(new BorderLayout());
        this.aab(jPanel3);
        this.bxii.addActionListener(new ojm(this));
        this.bxii.setToolTipText("<HTML><B>Remember to Select the correct object before setting this mode!</B></HTML>");
        jPanel2.add(this.bxii);
        this.bxij.addActionListener(new ojn(this));
        this.bxij.setToolTipText("<HTML>Saves the edited Mesh</HTML>");
        jPanel2.add(this.bxij);
        this.bwhv.add((Component)jPanel, "North");
        this.bwhv.add((Component)jPanel3, "Center");
        this.bwhv.add((Component)jPanel2, "South");
    }

    private void aab(JPanel jPanel) {
        this.bxil = this.tlm();
        Object[] objectArray = new String[this.bxil.size()];
        for (int i = 0; i < this.bxil.size(); ++i) {
            ojp ojp2 = (ojp)this.bxil.get(i);
            objectArray[i] = ojp2 != null ? ojp2.swp() : "(unnamed material " + i + ")";
        }
        this.bxik = new nxx(objectArray, "Textures", true);
        this.bxik.aaa(this.bxim);
        jPanel.add((Component)this.bxik, "West");
    }

    private List tlm() {
        pxr pxr2 = new pxr();
        return pxr2.acs(this.bxih);
    }

    void tln() {
        if (this.bwdk != null) {
            hge hge2 = (hge)this.bwdk.aac(4097);
            hge2.cvj(40);
            hge2.ahm(SFWorldbuilderGlobals.zvd);
            this.bwdk.aaa(hge2);
        } else {
            nhv.aav(5, this.getClass().getName(), "sendMeshSaveMessage() : WBDesktop is null!!");
        }
    }

    public nvt thc() {
        return this.bwdk;
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }
}

