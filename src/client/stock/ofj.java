// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.List;
import javax.swing.Box;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EtchedBorder;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;

public class ofj
extends nzd {
    private SFAnimatedMeshObjectClient bwsw;
    private nnl bwwj;
    private nnh bwwk;
    nzt bwzt;
    nzt bwzu;
    private Dimension bwry = new Dimension(500, 450);
    private nvt bwdk = null;
    private float bwsb = 0.0f;
    private float bwsc = 5.0f;

    public ofj(nvt nvt2, SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient, nnh nnh2) {
        this.bwdk = nvt2;
        this.bwsw = sFAnimatedMeshObjectClient;
        this.bwwk = nnh2;
        List list = this.bwsw.gck().spe();
        nnl nnl2 = (nnl)list.get(0);
        if (this.bwwk.soj() && list.size() > 1) {
            nhv.aav(0, this.getClass().getSimpleName(), "SFAnimationSpecialEffectDialog() : Getting partial track");
            nnl2 = (nnl)list.get(1);
        }
        this.bwwj = nnl2;
        assert (this.bwwj != null);
        this.setTitle("Specialeffect editor");
        this.setPreferredSize(this.bwry);
        this.setMinimumSize(this.bwry);
        this.setClosable(true);
        this.thy();
        Box box2 = Box.createVerticalBox();
        JScrollPane jScrollPane = new JScrollPane(box2);
        this.bwhv.add((Component)jScrollPane, "Center");
        JPanel jPanel = null;
        jPanel = this.aad((nnl)list.get(0));
        box2.add(jPanel);
        this.pack();
    }

    private void thy() {
        JPanel jPanel = new JPanel(new FlowLayout());
        JLabel jLabel = new JLabel("Animation State: " + this.bwwk.getSetName());
        jPanel.add(jLabel);
        this.bwhv.add((Component)jPanel, "North");
    }

    private JPanel aad(nnl nnl2) {
        JPanel jPanel = new JPanel(new FlowLayout(2));
        jPanel.setBorder(new EtchedBorder(1, Color.white, Color.black));
        jPanel.setPreferredSize(new Dimension(480, 150));
        if (nnl2 == null) {
            nhv.aav(5, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationBlendingDialog", "createTrackPane() : AnimationTrack is null!");
            return jPanel;
        }
        JPanel jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.bwzt = new nzt("Speed", this.bwsb, this.bwsc, 0.0f, 2);
        this.bwzt.aab(new ofk(this));
        jPanel2.add(this.bwzt);
        jPanel.add(jPanel2);
        this.bwzu = new nzt("Track Position (secs)", 0.0f, this.bwwk.sok(), (float)nnl2.kpu(), 2);
        this.bwzu.aab(new ofl(this));
        jPanel.add(this.bwzu);
        return jPanel;
    }

    void azy(float f) {
        enk enk2 = (enk)this.bwdk.aac(7428);
        enk2.cij(8);
        enk2.cik(this.bwwj.kpp());
        enk2.bfa(this.bwsw.getGUID());
        enk2.aal(net.boyu);
        enk2.agf(f);
        this.bwdk.aaa(enk2);
    }

    void azz(float f) {
        enk enk2 = (enk)this.bwdk.aac(7428);
        enk2.cij(2);
        enk2.cik(this.bwwj.kpp());
        enk2.bfa(this.bwsw.getGUID());
        enk2.aal(net.boyu);
        enk2.ari(f);
        this.bwdk.aaa(enk2);
    }
}

