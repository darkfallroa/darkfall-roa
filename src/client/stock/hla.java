// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class hla
extends kpf {
    private static final int alpt = 2;
    final kuw alpu = new kuw(nfb.bqla);
    private final kuw alpv = new kuw(nfb.bqlb, true);
    private final koy alpw;
    final lmr alpx;
    private final lev alpy;
    private final krg alpz;
    private final SFComponentText alqa;
    final kgb cena;
    private static final int crcj = 30;
    final hli alqb;
    final kcy alqc;
    boolean alqd = false;
    private final ndk alqe = new hlb(this);
    final ndk alqf = new hlc(this);
    private final ndk alqg = new hld(this);
    private final ndn alqh = new hle(this);
    private final ndk alqi = new hlf(this);
    private final ndk alqj = new hlg(this);
    boolean Initialized;
    kdw alqk;
    kdw alql;
    boolean alqm;
    lmn alqn;
    lmi aida;
    kai alqo;

    static nlg aab(lmm lmm2) {
        if (lmm2 == lll.bdbk) {
            return nfb.bqmc;
        }
        if (lmm2 == lll.bdbl) {
            return nfb.bqmd;
        }
        if (lmm2 == lll.bdbj) {
            return nfb.bqmb;
        }
        if (lmm2 == lll.bdbm) {
            return nfb.bqme;
        }
        if (lmm2 == lll.bdbp) {
            return nfb.bqmh;
        }
        if (lmm2 == lll.bdbn && SFDarkfallConfig.dep.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_01.ordinal()) {
            return nfb.bqmf;
        }
        if (lmm2 == lll.bdbo) {
            // empty if block
        }
        return null;
    }

    public hla(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, lmr lmr2, lmm lmm2, ndk ndk2) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.axav, lmr2, lmm2, ndk2, nfb.bqwp.fjh());
    }

    private hla(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, koy koy2, lmr lmr2, lmm lmm2, ndk ndk2, String string2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, koy2, true, true, true, true, ndk2, string2);
        this.alqo = new kai(this, lmr2, false);
        this.aaa(this.alqo);
        this.alpx = (lmr)this.alqo.ouh();
        this.alpw = koy2;
        this.alqb = new hli(this.alpx, lmm2);
        this.alqc = new kcy(this.alqb.aas(SFDimension.VERTICAL));
        this.alqa = new SFComponentText(this.axfv, null, SFPoint.ZERO, SFSize.btwg, sFGuiDarkfall.awwe, nfb.bqwo.fjh());
        this.aal(this.alqa);
        this.cena = new kgb(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(260, 30), 40);
        this.cena.aaj(nfb.cxpo);
        this.cena.pen().aaa(true, new rtg(this));
        this.aal(this.cena);
        this.alpy = new lev(this.axfv, null, SFPoint.ZERO, SFSize.btwg, sFGuiDarkfall.axaf);
        this.aal(this.alpy);
        this.alpz = new krg(this.axfv, null, SFPoint.ZERO, SFSize.btwg, sFGuiDarkfall.axcd, new krj[]{sFGuiDarkfall.axci, sFGuiDarkfall.axci}, new int[]{230, 300}, this.alqb, this.alqc);
        this.alpy.pvk().ouf().aaa(this.alpz);
        this.mag();
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bal(true);
        this.alpz.psm();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        if (this.alqk != null) {
            this.mad();
        }
        if (this.alql != null) {
            this.mae();
        }
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lzu() {
        assert (this.Initialized);
        int n = this.alpz.ply();
        if (n != -1) {
            lmi lmi2 = this.alqb.cxa(n);
            LinkedList<kdu> linkedList = new LinkedList<kdu>();
            linkedList.add(new kdu(this.lyt().axbn, lmi2.qgv().fjh()));
            linkedList.add(new kdu(this.lyt().axbq, lmi2.qgw().fjh()));
            nlg nlg2 = lmi2.bdjy == null ? nfb.bqdr : this.aac(lmi2);
            nhi nhi2 = nfb.brcg;
            linkedList.add(new kdu(this.lyt().axba, nhi2.aad(nlg2).fjh()));
            this.axfv.aaa(null, linkedList);
            return;
        }
        super.lzu();
    }

    @Override
    protected void lzv() {
        super.lzv();
    }

    @Override
    public void lzw() {
        assert (this.Initialized);
        super.lzw();
        this.mag();
    }

    @Override
    public boolean aaa(int n, boolean bl, Set set2) {
        assert (this.Initialized);
        if (super.aaa(n, bl, set2)) {
            return true;
        }
        return this.alpy.aab(n, bl, set2);
    }

    SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }

    public void aaa(lmi lmi2, Boolean bl) {
        assert (this.Initialized);
        assert (this.alqk == null);
        this.alqd = bl;
        kee kee2 = this.lyt().axcu;
        SFSize sFSize = this.maf().amub.aau(kee2.axud.piq());
        this.alqk = new kdw(this.axfv, null, this.axfv.axln.ovw().getPointToCenter(sFSize), sFSize, kee2, new kea[0]);
        this.alqk.aaz(this.aab(lmi2));
        this.axfv.aaa("Binding Prompt", (SFComponent)this.alqk);
        this.alqk.owt();
        this.bas(true);
    }

    void bas(boolean bl) {
        ivg ivg2 = (ivg)this.alqk.pcu();
        ivg2.oux().aaa(bl, this.alqe);
    }

    void aaa(lmn lmn2, lmi lmi2) {
        assert (lmn2 != null);
        assert (lmi2 != null);
        lmi lmi3 = this.alpx.aac(lmn2);
        if (lmi3 == lmi2) {
            return;
        }
        if (lmi3 != null) {
            if (this.lyt().anvb.mdl().sse()) {
                this.aaa(lmn2, lmi3, lmi2);
                return;
            }
            this.alpx.aaa(lmi3, null);
        }
        this.alpx.aaa(lmi2, lmn2);
        if (this.alqd) {
            this.alqo.mak();
            this.lyt().ansf.orr();
        }
    }

    private void aaa(lmn lmn2, lmi lmi2, lmi lmi3) {
        this.alql = this.lyt().aaa(nfb.brcf.aad(lmn2.qgx(), lmi2.qgv(), lmi3.qgv()).fjh(), null, new kuw[]{this.alpu, this.alpv}, nfb.bqll.fjh(), !this.lyt().anvb.mdl().sse(), (Object)new hlk(lmn2, lmi2, lmi3), this.alpu, this.alpv, this.alqg);
    }

    ivg mac() {
        assert (this.Initialized);
        assert (this.alqk != null);
        return (ivg)this.alqk.pcu();
    }

    private void mad() {
        assert (this.Initialized);
        assert (this.alqk != null);
        this.axfv.aav(this.alqk);
        assert (this.alqk == null);
    }

    private void mae() {
        assert (this.Initialized);
        assert (this.alql != null);
        this.axfv.aav(this.alql);
        assert (this.alql == null);
    }

    private SFGuiManagerDarkfall lyu() {
        return this.lyt().mfz();
    }

    protected final hpj maf() {
        return this.lyt().annr;
    }

    private ivg aab(lmi lmi2) {
        nlg nlg2 = lmi2.qgv();
        if (lmi2 instanceof lml) {
            return new ivn(this.axfv, null, SFPoint.ZERO, this.maf().amub, this.lyt().anop, nfb.brbw.aad(nlg2), new hlh(lmi2));
        }
        if (lmi2 instanceof lmk) {
            return new ivk(this.axfv, null, SFPoint.ZERO, this.maf().amub, this.lyt().anop, nfb.brbx.aad(nlg2), new hlh(lmi2));
        }
        assert (false);
        return null;
    }

    private nlg aac(lmi lmi2) {
        lmn lmn2;
        lnd lnd2 = this.alpx.qgz().bdku;
        try {
            lmn2 = lmn.aaa(lmi2.bdjy, lnd2);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return nly.bube;
        }
        return lmn2.qgx();
    }

    private void mag() {
        int n = this.ovt() - this.alpw.azme.aznh.X * 2;
        int n2 = this.alpw.azme.aznh.X;
        int n3 = this.alpw.azme.aznh.Y;
        this.alqa.aai(new SFRectangle(n2, n3, n, 44));
        this.cena.ahl(n2 + (n - this.cena.ovt()) / 2, n3 += this.alqa.ovu());
        n3 += 30;
        int n4 = this.ovu() - ((n3 += this.alpw.azme.azni.Y) + this.pkr());
        this.alpy.aai(new SFRectangle(n2, n3, n, n4));
        n3 += n4;
        n3 += this.alpw.azme.azni.Y;
    }

    void mah() {
        int n = this.alpz.ply();
        if (n != -1) {
            lmi lmi2 = this.alqb.cxa(n);
            this.aaa(lmi2, (Boolean)false);
        }
    }

    private void bal(boolean bl) {
        this.aaa(bl, this.alqh, 46, SFKeyModifier.SetOfNone);
        this.axfv.oyw().aaa(bl, this.alqi);
        this.alpz.plh().aaa(bl, this.alqj);
    }
}

