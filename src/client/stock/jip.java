// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFIObserverForNotificationsMarket;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jip
extends jgg {
    private final ndk aueq = new jiq(this);
    private final ndk auer = new jir(this);
    private final ndk aues = new jis(this);
    lfr auet;
    lfr atuq;
    private lfp apru;
    private final jeo aueu;
    final SFGuiDarkfall auev;
    private final lev auew;
    private final laz auex;
    private final lev auey;
    private final laz auez;
    private final lev aufa;
    private final laz aufb;
    private jja aufc;
    private Map aufd = ner.rzk();
    private Map aufe = ner.rzk();
    private Map auff = ner.rzk();
    jix aufg;
    private boolean Initialized;
    boolean aufh = false;
    private final ndk aufi = new jit(this);
    final ndk aufj = new jiu(this);
    private final SFIObserverForNotificationsMarket aufk = new jiv(this);

    public jip(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.auev = sFGuiDarkfall;
        if (this.nvk().anto.mfm()) {
            this.nvk().anto.mfp();
        }
        jeo jeo2 = new jeo(sFGuiDarkfall, null, new SFPoint(0, 0), new SFSize(this.ovt() / 2 + 1, this.ovu() - 420), nfb.brmh.fjh());
        this.aal(jeo2);
        jeo jeo3 = new jeo(sFGuiDarkfall, null, new SFPoint(jeo2.ovn() + jeo2.ovt() + 5, 0), new SFSize(this.ovt() / 2 - 5, this.ovu() - 420), nfb.brmi.fjh());
        this.aal(jeo3);
        this.aueu = new jeo(sFGuiDarkfall, null, new SFPoint(0, this.ovu() - 110), new SFSize(this.ovt(), 50), null);
        this.aal(this.aueu);
        this.auew = new lev((kbr)sFGuiDarkfall, null, new SFPoint(5, 30), new SFSize(jeo2.ovt() - 12, jeo2.ovu() - 32), sFGuiDarkfall.axaf);
        jeo2.aal(this.auew);
        lbb lbb2 = new lbb(sFGuiDarkfall.awtk.awmg, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.auex = new laz(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(this.auew.ovt() - 20, 0), lbb2);
        this.auew.pvk().ouf().aaa(this.auex);
        this.auey = new lev((kbr)sFGuiDarkfall, null, new SFPoint(5, 30), new SFSize(jeo3.ovt() - 12, jeo3.ovu() - 32), sFGuiDarkfall.axaf);
        jeo3.aal(this.auey);
        this.auez = new laz(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(this.auey.ovt() - 20, 0), lbb2);
        this.auey.pvk().ouf().aaa(this.auez);
        this.aufc = new jja(sFGuiDarkfall, null, new SFPoint(0, this.ovu() - 420), new SFSize(jeo2.ovt() + 10, 310));
        this.aal(this.aufc);
        jeo jeo4 = new jeo(sFGuiDarkfall, null, new SFPoint(this.aufc.ovn() + this.aufc.ovt() - 5, this.aufc.ovo() + 5), new SFSize(jeo3.ovt(), 300), nfb.brmj.fjh());
        this.aal(jeo4);
        this.aufa = new lev((kbr)sFGuiDarkfall, null, new SFPoint(5, 30), new SFSize(jeo4.ovt() - 12, jeo4.ovu() - 32), sFGuiDarkfall.axaf);
        jeo4.aal(this.aufa);
        this.aufb = new laz(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(this.aufa.ovt() - 20, 0), lbb2);
        this.aufa.pvk().ouf().aaa(this.aufb);
        this.nxv();
    }

    @Override
    public void cnd() {
        super.cnd();
    }

    private void nxv() {
        int n = 5;
        int n2 = 3;
        int n3 = 120;
        int n4 = 2 + (this.ovt() - (n3 + n) * n2) / 2;
        this.auet = new lfr((kbr)this.auev, null, new SFPoint(n4, 10), new SFSize(n3, 32), SFControlButton$Mode.Click, this.auev.awyx, nfb.brpg.fjh());
        this.aueu.aal(this.auet);
        this.auet.bga(true);
        n4 = n + n3 + this.auet.ovn();
        this.atuq = new lfr((kbr)this.auev, null, new SFPoint(n4, 10), new SFSize(n3, 32), SFControlButton$Mode.Click, this.auev.awyx, nfb.brph.fjh());
        this.aueu.aal(this.atuq);
        this.atuq.bga(true);
        n4 = n + n3 + this.atuq.ovn();
        this.apru = new lfr((kbr)this.auev, null, new SFPoint(n4, 10), new SFSize(n3, 32), SFControlButton$Mode.Click, this.auev.awyx, nfb.bqli.fjh());
        this.aueu.aal(this.apru);
        this.apru.bga(false);
        if (!this.Initialized) {
            this.bal(true);
            this.Initialized = true;
        }
    }

    void nxw() {
        if (this.aufg.hip < 0) {
            return;
        }
        this.nvk().antn.aaa(this.aufg.auft);
    }

    void aeb(List list) {
        if (list == null) {
            return;
        }
        int n = 5;
        int n2 = 40;
        int n3 = 5;
        for (Object object : this.aufe.values()) {
            ((SFComponent)object).ous();
        }
        this.aufe.clear();
        for (Object object : list) {
            jix jix2 = new jix(this, this.auev, null, new SFPoint(5, 0), new SFSize(this.auex.ovt() - 10, 40), (azu)object, 1);
            this.auez.aal(jix2);
            ((azu)object).aos(jix2.hip);
            this.aufe.put(((azu)object).ID, jix2);
            jix2.ddv(n);
            this.auez.ddx(n += n2 + n3);
        }
    }

    void aec(List list) {
        if (list == null) {
            return;
        }
        int n = 5;
        int n2 = 40;
        int n3 = 5;
        for (Object object : this.aufd.values()) {
            ((SFComponent)object).ous();
        }
        this.aufd.clear();
        for (Object object : list) {
            jix jix2 = new jix(this, this.auev, null, new SFPoint(5, 0), new SFSize(this.auex.ovt() - 10, 40), (azu)object, 0);
            this.auex.aal(jix2);
            ((azu)object).aos(jix2.hip);
            this.aufd.put(((azu)object).ID, jix2);
            jix2.ddv(n);
            this.auex.ddx(n += n2 + n3);
        }
    }

    void aed(List list) {
        if (list == null) {
            return;
        }
        int n = 5;
        int n2 = 40;
        int n3 = 5;
        for (Object object : this.auff.values()) {
            ((SFComponent)object).ous();
        }
        this.auff.clear();
        for (Object object : list) {
            jix jix2 = new jix(this, this.auev, null, new SFPoint(5, 0), new SFSize(this.auex.ovt() - 10, 40), (azu)object, -1);
            this.aufb.aal(jix2);
            ((azu)object).aos(jix2.hip);
            this.auff.put(((azu)object).ID, jix2);
            jix2.ddv(n);
            this.aufb.ddx(n += n2 + n3);
        }
    }

    public void nxx() {
        List list = this.auev.mfz().aoft.omi();
        this.aec(list);
        List list2 = this.auev.mfz().aoft.omj();
        this.aeb(list2);
        List list3 = this.auev.mfz().aoft.omk();
        this.aed(list3);
    }

    @Override
    public void cne() {
        super.cne();
        if (this.Initialized) {
            this.bal(false);
            this.Initialized = false;
        }
    }

    void mff() {
        if (this.auev.antn.mfm()) {
            this.auev.antn.nvs();
        }
    }

    void aaa(jix jix2) {
        if (this.aufg != null) {
            this.aufg.atvf.abw(SFColorRGBA.COLORSHIFT_NEUTRAL);
            this.aufg.atvf.aag(this.aufg.aufu.dyk(0));
        }
        if (jix2 != null) {
            this.aufg = jix2;
            this.atsp = nfb.broi.fjh();
        }
    }

    @Override
    public boolean cww(int n) {
        int n2;
        int n3;
        super.cww(n);
        if (this.auew.own()) {
            n3 = Math.abs(n) * this.auev.pac() * 15;
            n2 = n3 * n;
            this.auex.ddv(this.auex.ovo() + n2);
        }
        if (this.auey.own()) {
            n3 = Math.abs(n) * this.auev.pac() * 15;
            n2 = n3 * n;
            this.auez.ddv(this.auez.ovo() + n2);
        }
        return true;
    }

    @Override
    protected void nur() {
        super.nur();
        this.nxx();
    }

    private void nxy() {
    }

    private void bal(boolean bl) {
        this.auet.pti().aaa(bl, this.aufj);
        this.atuq.pti().aaa(bl, this.atst);
        this.apru.pti().aaa(bl, this.aufi);
        this.auev.mfz().aoft.olz().aaa(bl, this.aufk);
        this.nvk().mfz().aoft.olq().aaa(bl, this.aueq);
        this.nvk().mfz().aoft.olr().aaa(bl, this.auer);
        this.nvk().mfz().aoft.ols().aaa(bl, this.aues);
    }

    public jja nxz() {
        return this.aufc;
    }

    @Override
    public boolean nvl() {
        if (this.aufg != null) {
            this.nvk().mfz().aoft.dcr(this.aufg.auft.ID);
            this.aufg = null;
            this.auet.bga(true);
            this.atuq.bga(true);
        }
        return false;
    }

    static /* synthetic */ SFGuiDarkfall aaa(jip jip2) {
        return jip2.nvk();
    }

    static /* synthetic */ SFGuiDarkfall aab(jip jip2) {
        return jip2.nvk();
    }

    static /* synthetic */ SFGuiDarkfall aac(jip jip2) {
        return jip2.nvk();
    }

    static /* synthetic */ ndk aad(jip jip2) {
        return jip2.atst;
    }
}

