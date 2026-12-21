// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qrm
extends kuh {
    private static final int chhi = 8;
    private static final int chhj = 44;
    private static final int chhk = 8;
    private static final int chhl = 80;
    private static final int chhm = 24;
    private static final int chhn = 24;
    private static final int cvtm = 22;
    private final qqq chho;
    private final lfp chhp;
    private final lfp cvtn;
    private final lfp cvto;
    private static final int cvtp = 78;
    private final SFComponentText cvtq;
    private final lfp cvtr;
    private static final int cvts = 100;
    private final lfp ckgj;
    private final SFComponentText cvtt;
    private final SFComponentText cvtu;
    private final kvo cvtv;
    private final qre[] chhq = new qre[15];
    private static final int cvtw = 46;
    private static final int cvtx = 44;
    private final SFComponentText cvty;
    private final lfp[] cvtz = new lfp[rli.cnrh.length];
    private final SFComponentText cvua;
    private final nkq cvub;
    private boolean Initialized;
    private final ndk cvuc = new qrn(this);
    private final ndk chhr = new qro(this);
    private final ndk chhs = new qzf(this);
    private final ndk cvud = new shs(this);
    private final ndk cvue = new sht(this);
    private final ndk cvuf = new shu(this);
    private final ndk ckgk = new shv(this);

    public qrm(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.axar);
        int n;
        int n2;
        this.chho = new qqq(sFGuiDarkfall, null, new SFPoint(8, 8), new SFSize(sFSize.W - 16, 44));
        this.aal(this.chho);
        int n3 = 60;
        this.chhp = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(8, n3), new SFSize(78, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.cybl.fjh());
        this.aal(this.chhp);
        this.chhp.pti().aaa(true, this.chhs);
        this.chhp.bew(true);
        this.cvtn = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(90, n3), new SFSize(78, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.cybm.fjh());
        this.aal(this.cvtn);
        this.cvtn.pti().aaa(true, this.cvud);
        this.cvtn.bew(true);
        this.cvto = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(172, n3), new SFSize(78, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.cybn.fjh());
        this.aal(this.cvto);
        this.cvto.pti().aaa(true, this.cvue);
        this.cvto.bew(true);
        this.ckgj = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(262, n3), new SFSize(80, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.ckib.fjh());
        this.aal(this.ckgj);
        this.ckgj.pti().aaa(true, this.ckgk);
        this.ckgj.bew(true);
        int n4 = n3 + 24 + 8;
        this.cvty = sie.aaa(sFGuiDarkfall, this, sie.abc(sFGuiDarkfall), nfb.cybg.fjh());
        this.cvty.aaj(8, n4, 44, 24);
        for (n2 = 0; n2 < this.cvtz.length; ++n2) {
            n = rli.cnrh[n2];
            this.cvtz[n2] = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(52 + n2 * 50, n4), new SFSize(46, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.cybh.fjh().replace("%1", String.valueOf(n)));
            this.aal(this.cvtz[n2]);
            this.cvtz[n2].pti().aaa(true, new shw(this, n));
        }
        n2 = 52 + this.cvtz.length * 50 + 8;
        this.cvua = sie.aaa(sFGuiDarkfall, this, sie.aac(sFGuiDarkfall, sjj.cwby), "");
        this.cvua.aaj(n2, n4, Math.max(1, sFSize.W - 8 - n2), 24);
        this.cvub = new nkq(sFGuiDarkfall.axkk, true);
        this.cvub.slb().aaa(true, this.cvuc);
        n = n4 + 24 + 4;
        this.cvtr = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(sFSize.W - 8 - 100, n), new SFSize(100, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.cybr.fjh());
        this.aal(this.cvtr);
        this.cvtr.pti().aaa(true, this.cvuf);
        this.cvtr.bew(true);
        this.cvtq = sie.aaa(sFGuiDarkfall, this, sie.abc(sFGuiDarkfall), "");
        this.cvtq.aaj(8, n, Math.max(1, sFSize.W - 16 - 100 - 8), 24);
        int n5 = n + 24 + 8;
        this.cvtt = sie.aaa(sFGuiDarkfall, this, sie.aaz(sFGuiDarkfall), nfb.cyag.fjh());
        this.cvtt.aaj(8, n5, sFSize.W - 16, 18);
        this.cvtu = sie.aaa(sFGuiDarkfall, this, sie.abe(sFGuiDarkfall), nfb.cyah.fjh());
        this.cvtu.aaj(8, n5, sFSize.W - 16 - 6, 18);
        this.cvtv = sie.aaa(sFGuiDarkfall, this, sjj.cwbu);
        sie.aaa(this.cvtv, 8, n5 + 22 - 4, sFSize.W - 16, 1);
        int n6 = n5 + 22;
        for (int i = 0; i < this.chhq.length; ++i) {
            this.chhq[i] = new qre(sFGuiDarkfall, null, new SFPoint(8, n6 + i * 24), new SFSize(sFSize.W - 16, 22));
            this.aal(this.chhq[i]);
        }
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        this.lyt().mfz().aogl.omt().aaa(true, this.chhr);
        this.vho();
        this.vhp();
        this.ynk();
        this.cvub.aiw(1.0);
        super.cnd();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.Initialized = false;
        this.lyt().mfz().aogl.omt().aaa(false, this.chhr);
        this.cvub.slc();
        super.cne();
    }

    void vho() {
        jpo jpo2 = this.lyt().mfz().aogl;
        SFGUID sFGUID = jpo2.vgr();
        SFGUID sFGUID2 = jpo2.vgs();
        boolean bl = sFGUID != null && sFGUID.equals(sFGUID2);
        this.chho.btq(bl);
        String string = jpo2.vgt();
        if (string == null) {
            this.chho.clear();
        } else {
            this.chho.aaa(string, jpo2.vgu(), jpo2.vgv());
        }
    }

    void vhp() {
        Object object;
        Object object22;
        jpo jpo2 = this.lyt().mfz().aogl;
        SFGUID sFGUID = jpo2.vgs();
        List list = jpo2.vgq();
        boolean bl = false;
        boolean bl2 = false;
        int n = 0;
        for (Object object22 : list) {
            if (((hue)object22).moa() != null && ((hue)object22).moa().equals(sFGUID)) {
                bl = true;
            }
            if ((object = jpo2.bqn(((hue)object22).moa())) == null && !jpo2.bya(((hue)object22).moa())) {
                bl2 = true;
            }
            if (n >= this.chhq.length) continue;
            this.chhq[n].aad((hue)object22);
            this.chhq[n].abb((Integer)object);
            this.chhq[n].cac(((hue)object22).moa() != null && ((hue)object22).moa().equals(sFGUID));
            this.chhq[n].abo(jpo2.byb(((hue)object22).moa()), jpo2.ymj() > 1);
            this.chhq[n].bew(false);
            ++n;
        }
        while (n < this.chhq.length) {
            this.chhq[n].clear();
            this.chhq[n].bew(true);
            ++n;
        }
        this.chhp.bew(!bl);
        this.cvtn.bew(!bl);
        this.cvto.bew(!bl);
        boolean bl3 = !jpo2.ymi() && jpo2.bqn(sFGUID) == null && !jpo2.bya(sFGUID) && jpo2.vgt() != null;
        this.chhp.bga(!bl3);
        this.cvtn.bga(!bl3);
        this.cvto.bga(!bl3);
        object22 = new StringBuilder();
        for (SFGUID sFGUID2 : jpo2.ymf()) {
            for (hue hue2 : list) {
                if (!sFGUID2.equals(hue2.moa())) continue;
                ((StringBuilder)object22).append(((StringBuilder)object22).length() == 0 ? "" : ", ").append(hue2.aooe.fjh());
            }
        }
        this.cvtq.bdx(((StringBuilder)object22).length() == 0 ? nfb.cybs.fjh() : nfb.cybt.fjh().replace("%1", ((StringBuilder)object22).toString()));
        object = jpo2.vgr();
        boolean bl4 = object != null && ((SFGUID)object).equals(sFGUID);
        this.ckgj.bew(!bl4);
        this.cvtr.bew(!bl4);
        this.cvtr.bga(jpo2.ymf().isEmpty());
        this.ckgj.bga(jpo2.ymi() || !bl2);
    }

    void ynk() {
        jpo jpo2 = this.lyt().mfz().aogl;
        boolean bl = jpo2.vgt() != null;
        int n = jpo2.ymh();
        boolean bl2 = jpo2.ymi();
        boolean bl3 = jpo2.yme();
        boolean bl4 = bl3 && bl && !bl2 && n <= 0;
        this.cvty.bew(!bl4);
        for (lfp lfp2 : this.cvtz) {
            lfp2.bew(!bl4);
        }
        if (bl2) {
            this.cvua.bdx(nfb.cybj.fjh());
        } else if (n > 0) {
            this.cvua.bdx(nfb.cybi.fjh().replace("%1", String.valueOf(n)));
        } else if (bl && jpo2.bya(jpo2.vgs())) {
            this.cvua.bdx(nfb.cybu.fjh());
        } else {
            this.cvua.bdx("");
        }
    }

    SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }
}

