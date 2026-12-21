// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.Box;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.border.EtchedBorder;
import spenefett.util.SFGUID;

public class ocn
extends nzd {
    private nnl[] bwrk = null;
    private SFGUID bufk = null;
    private nyf[] bwrl = null;
    private nym[] bwrm = null;
    private nym[] bwrn = null;
    private nwf[] bwro = null;
    private nwf[] bwrp = null;
    JSlider[] bwrq = null;
    private float bwrr = 100.0f;
    private int bwrs = 0;
    private int bwrt = 100;
    nzt[] bwru = null;
    nzt[] bwrv;
    nzt bwrw;
    private nyc bwrx = new nyc("Lock Weights?", false);
    private Dimension bwry = new Dimension(500, 650);
    private nvt bwdk = null;
    private String bwrz = "no title";
    private boolean bwsa = true;
    private float bwsb = 0.0f;
    private float bwsc = 5.0f;

    public ocn(nvt nvt2, String string, SFGUID sFGUID, nnl[] nnlArray) {
        this.bwrz = string;
        this.bwdk = nvt2;
        this.bufk = sFGUID;
        this.bwrk = nnlArray;
        this.setTitle("| " + this.bwrz + "| NrOfTracks [" + this.bwrk.length + "]");
        this.setPreferredSize(this.bwry);
        this.setMinimumSize(this.bwry);
        this.setClosable(true);
        int n = this.bwrk.length;
        this.bwrl = new nyf[n];
        this.bwrm = new nym[n];
        this.bwrn = new nym[n];
        this.bwro = new nwf[n];
        this.bwrp = new nwf[n];
        this.bwrq = new JSlider[n];
        this.bwru = new nzt[n];
        this.bwrv = new nzt[n];
        this.thy();
        Box box2 = Box.createVerticalBox();
        JScrollPane jScrollPane = new JScrollPane(box2);
        this.bwhv.add((Component)jScrollPane, "Center");
        JPanel jPanel = null;
        for (int i = 0; i < this.bwrk.length; ++i) {
            jPanel = this.aab(this.bwrk[i], i);
            box2.add(jPanel);
        }
        box2.add(this.thx());
        this.pack();
    }

    private JPanel thx() {
        JPanel jPanel = new JPanel(new FlowLayout(0));
        jPanel.setPreferredSize(new Dimension(480, 100));
        jPanel.setBorder(new EtchedBorder());
        this.bwrw = new nzt("Global Blending", this.bwsb, 1.0f, 0.0f, 2);
        this.bwrw.aab(new oco(this));
        jPanel.add(this.bwrw);
        jPanel.add(this.bwrx);
        return jPanel;
    }

    private void thy() {
        JPanel jPanel = new JPanel(new FlowLayout());
        JLabel jLabel = new JLabel(this.bwrz);
        jPanel.add(jLabel);
        this.bwhv.add((Component)jPanel, "North");
    }

    private JPanel aab(nnl nnl2, int n) {
        JPanel jPanel = new JPanel(new FlowLayout(2));
        jPanel.setBorder(new EtchedBorder(1, Color.white, Color.black));
        jPanel.setPreferredSize(new Dimension(480, 150));
        if (nnl2 == null) {
            nhv.aav(5, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationBlendingDialog", "createTrackPane() : AnimationTrack [" + n + "] is null!");
            return jPanel;
        }
        JPanel jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.bwrn[n] = new nym("Weight", Float.toString(nnl2.kpt()));
        jPanel2.add(this.bwrn[n]);
        this.bwrq[n] = new JSlider(this.bwrs, this.bwrt);
        this.bwrq[n].setValue((int)(nnl2.kpt() * this.bwrr));
        this.bwrq[n].addChangeListener(new ocp(this, n));
        jPanel2.add(this.bwrq[n]);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.bwru[n] = new nzt("Speed", this.bwsb, this.bwsc, this.bwrk[n].kps(), 2);
        this.bwru[n].aab(new ocq(this, n));
        jPanel2.add(this.bwru[n]);
        jPanel.add(jPanel2);
        this.bwrv[n] = new nzt("Track Position (secs)", this.bwsb, this.bwsc, (float)nnl2.kpu(), 2);
        this.bwrv[n].aab(new ocr(this, n));
        jPanel.add(this.bwrv[n]);
        this.bwrl[n] = new nyf("TrackNr", Integer.toString(nnl2.kpp()));
        jPanel.add(this.bwrl[n]);
        this.bwrm[n] = new nym("SetName", nnl2.ral());
        jPanel.add(this.bwrm[n]);
        int n2 = 0;
        if (nnl2.kpr()) {
            n2 = 1;
        }
        this.bwro[n] = new nwf("Enabled:", (Object[])new String[]{"FALSE", "TRUE"}, n2);
        jPanel.add(this.bwro[n]);
        n2 = nnl2.kpn() - 1;
        if (n2 < 0) {
            n2 = 0;
        }
        this.bwrp[n] = new nwf("Priority:", (Object[])new String[]{"LOW", "HIGH"}, n2);
        jPanel.add(this.bwrp[n]);
        return jPanel;
    }

    @Override
    protected void tgg() {
        for (int i = 0; i < this.bwrk.length; ++i) {
            enk enk2 = (enk)this.bwdk.aac(7428);
            enk2.bfa(this.bufk);
            enk2.aal(net.bowf);
            enk2.cik(this.bwrk[i].kpp());
            int n = 0;
            if (this.bwrm[i].nbh()) {
                n |= 0x20;
                int n2 = Integer.parseInt(this.bwrm[i].ter());
                enk2.cil(n2);
            }
            if (this.bwro[i].nbh()) {
                n |= 0x10;
                if (this.bwro[i].nlf() == 0) {
                    this.bwrk[i].avj(false);
                    enk2.avj(false);
                } else {
                    this.bwrk[i].avj(true);
                    enk2.avj(true);
                }
            }
            if (this.bwrp[i].nbh()) {
                n |= 1;
                if (this.bwrp[i].nlf() == 0) {
                    this.bwrk[i].cii(1);
                    enk2.cii(1);
                } else {
                    this.bwrk[i].cii(2);
                    enk2.cii(2);
                }
            }
            if (n == 0) continue;
            enk2.cij(n);
            nhv.aav(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationTrackPropertyDialog", "ApplyChanges() : Sending AnimationTrack Message!");
            this.bwdk.aaa(enk2);
        }
    }

    void aac(float f, int n) {
        enk enk2 = (enk)this.bwdk.aac(7428);
        enk2.cij(8);
        enk2.cik(this.bwrk[n].kpp());
        enk2.bfa(this.bufk);
        enk2.aal(net.boyu);
        enk2.agf(f);
        this.bwdk.aaa(enk2);
    }

    void aki(int n, int n2) {
        float f = (float)n / this.bwrr;
        this.bwrn[n2].bvb(Float.toString(f));
        enk enk2 = (enk)this.bwdk.aac(7428);
        enk2.cij(4);
        enk2.cik(this.bwrk[n2].kpp());
        enk2.bfa(this.bufk);
        enk2.aal(net.boyu);
        enk2.arj(f);
        this.bwdk.aaa(enk2);
        if (this.bwrx.tfp()) {
            for (int i = 0; i < this.bwrk.length; ++i) {
                if (i == n2) continue;
                if (n + this.bwrq[i].getValue() >= this.bwrt && this.bwrq[i].getValue() != this.bwrs) {
                    this.bwrq[i].setValue(this.bwrt - n);
                    float f2 = (float)this.bwrq[i].getValue() / this.bwrr;
                    this.bwrn[i].bvb(Float.toString(f2));
                    enk2 = (enk)this.bwdk.aac(7428);
                    enk2.cij(4);
                    enk2.cik(this.bwrk[i].kpp());
                    enk2.bfa(this.bufk);
                    enk2.aal(net.boyu);
                    enk2.arj(f2);
                    this.bwdk.aaa(enk2);
                }
                n += this.bwrq[i].getValue();
            }
        }
    }

    void aad(float f, int n) {
        enk enk2 = (enk)this.bwdk.aac(7428);
        enk2.cij(2);
        enk2.cik(this.bwrk[n].kpp());
        enk2.bfa(this.bufk);
        enk2.aal(net.boyu);
        enk2.ari(f);
        this.bwdk.aaa(enk2);
    }

    void azx(float f) {
        nhv.aav(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationBlendingDialog", "applyGlobalBlendingSliderChanges() : GobalPrio!");
        enk enk2 = (enk)this.bwdk.aac(7428);
        enk2.cij(64);
        enk2.cik(0);
        enk2.bfa(this.bufk);
        enk2.aal(net.boyu);
        enk2.arj(f);
        this.bwdk.aaa(enk2);
    }
}

