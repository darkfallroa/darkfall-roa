// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ayc
extends bjg {
    private static final SFSize boY = new SFSize(0, 4);
    private static final int boZ = 446;
    private final cvv oz;
    private final ffp bpa;
    private final lil bpb;
    private final ge bbj = new ge();
    private final ids on;
    private final gh bpc;
    private final att bpd;
    private final hcz bpe = new ctn(this);
    private final hcz bpf = new ctq(this);
    private final hcz bpg = new ctj(this);
    private final hcz bph = new ctl(this);
    private final hcz Wg = new ctu(this);
    private final hcz bpi = new ctv(this);
    private final hcz bpj = new cts(this);
    private final hcz bpk = new ctt(this);
    private boolean Initialized;
    private Map bpl;
    private kca bpm;

    public ayc(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize) {
        super(bcs2, string, sFPoint, sFSize, new SFSize(1, 3), SFPoint.ZERO);
        this.a(SFDimension.HORIZONTAL, 0, 462);
        this.a(SFDimension.VERTICAL, 0, 300);
        this.a(SFDimension.VERTICAL, 1, bcs2.byg.kbl.ang.H);
        bcs2.byg.getClass();
        this.a(SFDimension.VERTICAL, 2, 40);
        int n2 = ayc.boY.W;
        int n3 = ayc.boY.H;
        x x2 = new x(bcs2.kEN, 16, bcs2.kDk, bcs2.kDk, bcs2.kDe, bcs2.kDk, agd.atD, bcs2.kCZ.arq, bcs2.kDm);
        this.bpb = new lil(bcs2.aLF, bcs2.Tq, x2, bcs2.kDZ);
        this.oz = new cvv(this.fvt, (String)null, new SFPoint(n2, n3), SFSize.llm, this.bpb.Tq);
        n3 += this.oz.getHeight();
        n3 += ayc.boY.H;
        this.bpa = new ffp(bcs2, (String)null, SFPoint.ZERO, SFSize.llm, this.bpb.lkA, this.bbj);
        this.oz.akR().bPe().a(this.bpa);
        this.b(0, 0, this.oz);
        this.i(this.oz);
        this.bpd = new att((hnf)bcs2, (String)null, SFPoint.ZERO, SFSize.llm, bcs2.byg.kbl);
        this.b(1, 0, this.bpd);
        this.on = new hfa((hnf)bcs2, (String)null, SFPoint.ZERO, SFSize.llm, bcs2.end);
        this.b(2, 0, this.on);
        this.bpc = new bua(bcs2, null, new SFPoint(338, 4), new SFSize(128, 32), SFControlButton$Mode.Click, bcs2.kDZ, eab.eRS.h());
        this.bpc.eB().a(true, this.bpg);
        this.on.c(this.bpc);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.d(true);
        this.Initialized = true;
        this.Gt();
        this.Gw();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        if (this.bpm != null) {
            this.Gu();
        }
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void cK() {
        assert (this.Initialized);
        ffu ffu2 = (ffu)this.bpa.Ah();
        if (ffu2 == null) {
            super.cK();
            return;
        }
        LinkedList<az> linkedList = new LinkedList<az>();
        linkedList.add(new az(this.cM().dEE, ffu2.aOv().h()));
        this.fvt.a(null, linkedList);
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    protected final amh cN() {
        return this.cM().cN();
    }

    private void Gq() {
        ffu ffu2 = (ffu)this.bpa.getSelectedItem();
        if (ffu2 == null) {
            return;
        }
        this.a(ffu2);
    }

    private void a(ffu ffu2) {
        assert (this.bpm == null);
        if (ffu2.aOx() == null) {
            return;
        }
        if (ffu2.aOy() == null) {
            return;
        }
        jee jee2 = new jee(this.cM(), (String)null, SFPoint.ZERO, ffu2);
        lnm lnm2 = this.cM().kEV;
        SFSize sFSize = jee2.getSize().h(lnm2.Tl.bIy());
        SFPoint sFPoint = this.fvt.iqK.Se().getPointToCenter(sFSize);
        this.bpm = new kca(this.fvt, (String)null, sFPoint, sFSize, lnm2, new yh[0]);
        this.bpm.y(jee2);
        this.bS(true);
        this.fvt.a("Prompt", (eqi)this.bpm);
        this.bpm.aGt();
    }

    private void bS(boolean bl2) {
        this.bpm.aFO().a(bl2, this.bpf);
        this.Gr().adY().a(bl2, this.bpe);
    }

    private jee Gr() {
        return (jee)this.bpm.bTL();
    }

    private void Gs() {
        ffu ffu2 = (ffu)this.bpa.getSelectedItem();
        this.bpc.pv(ffu2 == null);
    }

    private boolean Gt() {
        int n2 = this.getHeight() - ayc.boY.H * 2 - this.bpc.getHeight();
        this.oz.aJ(this.getWidth(), n2);
        int n3 = this.oz.akR().bPe().aHM().W;
        if (n3 < 446) {
            n3 = 446;
        }
        this.bpa.qF(n3);
        return true;
    }

    private void Gu() {
        assert (this.Initialized);
        assert (this.bpm != null);
        this.fvt.v(this.bpm);
        assert (this.bpm == null);
    }

    private void Gv() {
        this.bpl = kvs.cgJ();
        List list = this.cN().aHM.axj().bTp();
        for (ffu ffu2 : list) {
            List list2 = (List)this.bpl.get(ffu2.aOz());
            if (list2 == null) {
                list2 = kvs.cgy();
                this.bpl.put(ffu2.aOz(), list2);
            }
            list2.add(ffu2);
        }
    }

    private void Gw() {
        this.Gv();
        this.bbj.clear();
        for (Map.Entry entry : this.bpl.entrySet()) {
            List list = (List)entry.getValue();
            int n2 = (Integer)entry.getKey();
            cex cex2 = (cex)hsj.bvJ().pi(n2);
            if (cex2 == null) {
                dkh.c(5, this.getClass().getSimpleName(), "refreshSkillTree() : Resource is null for AvatarResourceType = " + n2);
                continue;
            }
            String string = "gui/quest_tab/questtab_heading_" + kqo.qR(cex2.kS().Name) + ".dds";
            ffu ffu2 = new ffu();
            ffu2.g(cex2.KQ());
            ffu2.h(new lns("Faction: " + cex2.KQ().h()));
            ffu2.b(new lzk(128, 32, string));
            this.bbj.a((Object)ffu2, (Object)null, (Object)null);
            for (ffu ffu3 : list) {
                this.bbj.a((Object)ffu3, (Object)ffu2, null);
            }
        }
        this.bbj.a((Object)null, ffu.gbk, true);
        this.bpa.gba.notifyChanged();
        Object object = (ffu)this.bpa.aJJ.S(null);
        while (object != null) {
            if (this.bpa.aJJ.R(object)) {
                this.bpa.a(object, true, false);
            }
            object = (ffu)this.bpa.aJJ.T(object);
        }
        this.bpa.refresh();
    }

    private void d(boolean bl2) {
        this.cN().aHM.axj().bTo().a(bl2, this.bph);
        this.bpa.aFQ().a(bl2, this.bpi);
        this.bpa.Ag().a(bl2, this.bpj);
        this.bpa.aJK.bXk().a(bl2, this.Wg);
        this.oz.akR().bPe().aHN().a(bl2, this.bpk);
    }

    static /* synthetic */ boolean a(ayc ayc2) {
        return ayc2.Initialized;
    }

    static /* synthetic */ kca b(ayc ayc2) {
        return ayc2.bpm;
    }

    static /* synthetic */ void c(ayc ayc2) {
        ayc2.Gu();
    }

    static /* synthetic */ ffp d(ayc ayc2) {
        return ayc2.bpa;
    }

    static /* synthetic */ void a(ayc ayc2, boolean bl2) {
        ayc2.bS(bl2);
    }

    static /* synthetic */ kca a(ayc ayc2, kca kca2) {
        ayc2.bpm = kca2;
        return ayc2.bpm;
    }

    static /* synthetic */ void e(ayc ayc2) {
        ayc2.Gq();
    }

    static /* synthetic */ void f(ayc ayc2) {
        ayc2.Gw();
    }

    static /* synthetic */ boolean g(ayc ayc2) {
        return ayc2.Gt();
    }

    static /* synthetic */ void h(ayc ayc2) {
        ayc2.Gs();
    }
}

