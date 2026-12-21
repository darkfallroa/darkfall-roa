// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.framework.object.duel.SFDuelMemberStatus;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jbv
extends kuh {
    public static final String atgi = jbv.class.getSimpleName();
    final Map atgj = ner.rzk();
    final Map atgk = ner.bpa(false);
    final SFComponentText atgl;
    private final kvo atgm;
    private final lfp atgn;
    private final lfp atgo;
    private final lfp atgp;
    final SFGuiDarkfall atgq;
    private final SFSize atgr = new SFSize(150, 32);
    private final kvo atgs;
    final int atgt;
    final int atgu;
    private final ndq atgv = new jbw(this);
    private final ndk atgw = new jbz(this);
    private final ndq atgx = new jca(this);
    private final ndq atgy = new jcb(this);
    private final ndq atgz = new jcc(this);
    private final ndq atha = new jcd(this);
    private final ndq athb = new jce(this);
    private final ndq athc = new jcf(this);
    private final ndk athd = new jcg(this);
    private final ndk athe = new jbx(this);
    private final ndk athf = new jby(this);

    public jbv(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.annn);
        this.atgq = sFGuiDarkfall;
        int n = 4;
        this.atgl = new SFComponentText(sFGuiDarkfall, null, new SFPoint(0, n), new SFSize(this.ovt(), 32), sFGuiDarkfall.awvy, "");
        this.aal(this.atgl);
        int n2 = 50;
        this.atgt = n + this.atgl.ovu() + 10;
        this.atgu = this.ovu() - (this.atgt + n2);
        n = this.ovu() - n2;
        this.atgm = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(0, n), new SFSize(this.ovt(), n2), sFGuiDarkfall.annr.awhl);
        this.aal(this.atgm);
        this.atgm.abw(sjj.cwcx);
        this.atgn = new lfp(this.axfv, null, new SFPoint((this.ovt() - this.atgr.W) / 2, n + (n2 - this.atgr.H) / 2), new SFSize(this.atgr.W, this.atgr.H), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "");
        this.aal(this.atgn);
        this.atgo = new lfp(this.axfv, null, new SFPoint((this.ovt() - this.atgr.W) / 2, n + (n2 - this.atgr.H) / 2), new SFSize(this.atgr.W, this.atgr.H), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bsxu.fjh());
        this.aal(this.atgo);
        this.atgo.bew(true);
        SFSize sFSize2 = new SFSize(14, 14);
        this.atgs = jdj.aaa(sFGuiDarkfall, new SFPoint(this.atgn.ovn() + this.atgn.ovt() + 6, this.atgn.ovo() + (this.atgn.ovu() - sFSize2.H) / 2), sFSize2, nfb.bsxv.fjh(), nfb.bsxw.fjh().split("\n"));
        this.aal(this.atgs);
        int n3 = 150;
        int n4 = 32;
        this.atgp = new lfp(this.axfv, null, new SFPoint(this.ovt() - (n3 + 4), 4), new SFSize(n3, n4), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bsxq.fjh());
        this.aal(this.atgp);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bal(true);
    }

    @Override
    public void cne() {
        super.cne();
        this.bal(false);
    }

    boolean aaa(brc brc2) {
        return brc2.cau() == this.atgq.mfz().aofz.aumn.getObjectSpaceGUID();
    }

    void aaa(bqz bqz2, brc brc2) {
        if (bqz2 == null) {
            return;
        }
        if (brc2 == null) {
            return;
        }
        if (brc2.euz() == SFDuelMemberStatus.FIGHTING) {
            this.atgo.bew(false);
            this.atgn.bew(true);
        } else {
            this.atgo.bew(true);
            this.atgn.bew(false);
            this.atgn.bga(!bqx.aaa(bqz2.miw, brc2.euz(), brc2.cav()));
            this.atgn.setText(brc2.euz() == SFDuelMemberStatus.READY ? nfb.bsxt.fjh() : nfb.bsxs.fjh());
        }
        for (jcj jcj2 : this.atgk.values()) {
            if (bqx.aaa(bqz2.miw, brc2.euz(), brc2.cav(), jcj2.cav())) {
                jcj2.nst();
                continue;
            }
            jcj2.nsu();
        }
        if (brc2.euz() == SFDuelMemberStatus.FIGHTING) {
            this.atgp.setText(nfb.bsxr.fjh());
        } else {
            this.atgp.setText(nfb.bsxq.fjh());
        }
    }

    void aaa(jch jch2, int n, boolean bl) {
        jcj jcj2 = (jcj)this.atgk.get(n);
        if (jcj2 == null) {
            nhv.acy(atgi, "removeMemberFromTeam() Attempted to remove member from non existent team component with team id " + n);
            return;
        }
        jcj2.aaa(jch2, bl);
    }

    void aaa(jch jch2, int n) {
        jcj jcj2 = (jcj)this.atgk.get(n);
        if (jcj2 == null) {
            nhv.acy(atgi, "addMemberComponentToTeam() Attempted to add member to non existent team component with team id " + n);
            return;
        }
        jcj2.aaa(jch2);
    }

    public void bal(boolean bl) {
        jnc jnc2 = this.atgq.mfz().aohf;
        jnc2.oir().aaa(bl, this.atha);
        jnc2.ois().aaa(bl, this.athb);
        jnc2.oit().aaa(bl, this.athc);
        jnc2.oic().aaa(bl, this.atgv);
        jnc2.oif().aaa(bl, this.atgx);
        jnc2.oig().aaa(bl, this.atgy);
        jnc2.oih().aaa(bl, this.atgz);
        this.atgq.mgb().aaa(bl, this.atgw);
        this.atgn.pti().aaa(bl, this.athd);
        this.atgo.pti().aaa(bl, this.athe);
        this.atgp.pti().aaa(bl, this.athf);
    }

    void nsr() {
        int n = 6;
        int n2 = 267;
        int n3 = this.atgk.values().size();
        int n4 = n + (n2 + n) * n3;
        SFSize sFSize = new SFSize(n2, this.atgu);
        this.ddw(n4);
        this.atgl.ddw(n4);
        this.atgm.ddw(n4);
        this.atgn.ddu((n4 - this.atgr.W) / 2);
        this.atgs.ddu(this.atgn.ovn() + this.atgn.ovt() + 6);
        this.atgp.ddu(n4 - (this.atgp.ovt() + 4));
        Iterator iterator = this.atgk.values().iterator();
        int n5 = 0;
        while (iterator.hasNext()) {
            jcj jcj2 = (jcj)iterator.next();
            jcj2.ddu(n * (n5 + 1) + sFSize.W * n5);
            jcj2.aak(sFSize);
            ++n5;
        }
    }
}

