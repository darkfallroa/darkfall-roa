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

public class dxt
extends dqj {
    private igg cBI;
    private fyc eJU;
    private hb eJV;
    private lke eJW;
    private lke eJX;
    private Dimension cnB = new Dimension(500, 450);
    private frh fx = null;
    private float cpL = 0.0f;
    private float cpM = 5.0f;

    public dxt(frh frh2, igg igg2, hb hb2) {
        this.fx = frh2;
        this.cBI = igg2;
        this.eJV = hb2;
        List list = this.cBI.bEb().ahG();
        fyc fyc2 = (fyc)list.get(0);
        if (this.eJV.isPartial() && list.size() > 1) {
            dkh.c(0, this.getClass().getSimpleName(), "SFAnimationSpecialEffectDialog() : Getting partial track");
            fyc2 = (fyc)list.get(1);
        }
        this.eJU = fyc2;
        assert (this.eJU != null);
        this.setTitle("Specialeffect editor");
        this.setPreferredSize(this.cnB);
        this.setMinimumSize(this.cnB);
        this.setClosable(true);
        this.LO();
        Box box2 = Box.createVerticalBox();
        JScrollPane jScrollPane = new JScrollPane(box2);
        this.ezQ.add((Component)jScrollPane, "Center");
        JPanel jPanel = null;
        jPanel = this.c((fyc)list.get(0));
        box2.add(jPanel);
        this.pack();
    }

    private void LO() {
        JPanel jPanel = new JPanel(new FlowLayout());
        JLabel jLabel = new JLabel("Animation State: " + this.eJV.getSetName());
        jPanel.add(jLabel);
        this.ezQ.add((Component)jPanel, "North");
    }

    private JPanel c(fyc fyc2) {
        JPanel jPanel = new JPanel(new FlowLayout(2));
        jPanel.setBorder(new EtchedBorder(1, Color.white, Color.black));
        jPanel.setPreferredSize(new Dimension(480, 150));
        if (fyc2 == null) {
            dkh.c(5, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationBlendingDialog", "createTrackPane() : AnimationTrack is null!");
            return jPanel;
        }
        JPanel jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.eJW = new lke("Speed", this.cpL, this.cpM, 0.0f, 2);
        this.eJW.a(new jxg(this));
        jPanel2.add(this.eJW);
        jPanel.add(jPanel2);
        this.eJX = new lke("Track Position (secs)", 0.0f, this.eJV.fl(), (float)fyc2.dR(), 2);
        this.eJX.a(new jxd(this));
        jPanel.add(this.eJX);
        return jPanel;
    }

    private void fm(float f2) {
        ezb ezb2 = (ezb)this.fx.g(7428);
        ezb2.V(8);
        ezb2.W(this.eJU.dN());
        ezb2.hD(this.cBI.getGUID());
        ezb2.l(bvd.cVT);
        ezb2.g(f2);
        this.fx.a(ezb2);
    }

    private void fn(float f2) {
        ezb ezb2 = (ezb)this.fx.g(7428);
        ezb2.V(2);
        ezb2.W(this.eJU.dN());
        ezb2.hD(this.cBI.getGUID());
        ezb2.l(bvd.cVT);
        ezb2.B(f2);
        this.fx.a(ezb2);
    }

    static /* synthetic */ lke a(dxt dxt2) {
        return dxt2.eJW;
    }

    static /* synthetic */ void a(dxt dxt2, float f2) {
        dxt2.fn(f2);
    }

    static /* synthetic */ lke b(dxt dxt2) {
        return dxt2.eJX;
    }

    static /* synthetic */ void b(dxt dxt2, float f2) {
        dxt2.fm(f2);
    }
}

