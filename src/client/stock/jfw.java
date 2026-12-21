// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import spenefett.gamelogic.framework.clientcontrol.market.SFMarketConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFIObserverForItemsMarket$Type;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;
import spenefett.util.SFVector3;

public class jfw
extends jgg {
    private final hsc atqu;
    private final jfu atqv;
    private final jfc atqw;
    private final String atqx;
    private final String atqy;
    private final String ckmr;
    private final String ckms;
    private final BigDecimal cvga;
    private final String cvgb;
    private final SFColorRGBA cvgc;
    private static final SFColorRGBA cvgd = new SFColorRGBA(1.0f, 0.72f, 0.25f);
    private static final SFColorRGBA cvge = new SFColorRGBA(1.0f, 0.8f, 0.45f, 1.0f);
    private final String atqz;
    private final long atra;
    private final float atrb;
    private final int atrc;
    private final int atrd;
    private final int atre;
    private ljb atrf;
    private boolean atrg;
    public jga atrh;

    public jfc wgq() {
        return this.atqw;
    }

    public jfw(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, ipi ipi2, jfu jfu2, int n, float f, String string2, long l, String string3, int n2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        Object object;
        Object object2;
        this.axgw = true;
        this.atrf = new ljb(sFGuiDarkfall);
        this.atqu = ipi2.ngb();
        this.atqv = jfu2;
        this.atrd = n;
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        this.atqx = this.atqu.mia().fjh();
        this.atrc = this.atqu.mjz();
        this.atrb = f;
        this.atqy = string2;
        this.atqz = string3;
        this.atra = l;
        this.atre = n2;
        this.ckmr = qzu.cfz(string2);
        this.ckms = (this.ckmr != null ? new nmc(qzu.cga(this.ckmr)) : nfb.ckmy).fjh();
        SFVector3 sFVector3 = this.amkp.mfz().aofz.obb();
        this.cvga = reu.aaa(this.atqu.aobs.Type, string2, sFVector3);
        if (this.cvga.signum() > 0) {
            BigDecimal bigDecimal = reu.aaa(BigDecimal.valueOf(f).multiply(BigDecimal.valueOf(this.atrc)), this.cvga);
            this.cvgb = nfb.cxtb.aad(new nly(reu.aam(this.cvga)), new nly(SFMarketConstants.aab(bigDecimal)), new nly(this.ckms)).fjh();
        } else {
            this.cvgb = null;
        }
        this.cvgc = jfw.aas(this.cvga);
        float f2 = 1.0f;
        if (this.atqu.adb(1232) != null) {
            float f3 = this.atqu.adb(1232).aom();
            float f4 = this.atqu.adb(1234).aom();
            f2 = f3 / f4;
        }
        if (this.amkp.mfz().aoft.omq() <= 0) {
            this.atrf.aaa(nfb.brli.fjh(), new jfx(this));
        }
        if (this.atrd == 1) {
            this.atrf.aaa(nfb.brlj.fjh(), new jfy(this));
            this.atqw = jfu2.atqn;
        } else {
            this.atrf.aaa(nfb.brlk.fjh(), new jfz(this));
            this.atqw = jfu2.atqo;
        }
        this.atrh = new jga(this, sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(0, 31), this);
        this.aal(this.atrh);
        this.atrh.dbj(this.atqw.atpb.ovt());
        kvo kvo2 = new kvo((kbr)this.amkp, null, new SFPoint(2, 0), new SFSize(30, 30), new nkh(SFPoint.ZERO, new SFSize(64, 64), "gui/paperdoll/placeholder_64x64_2.dds", true, true));
        this.aal(kvo2);
        kvo kvo3 = new kvo((kbr)this.amkp, null, new SFPoint(2, 2), new SFSize(28, 28), this.atqu.mjw().fja());
        this.aal(kvo3);
        iuk iuk2 = new iuk(sFGuiDarkfall, null, new SFPoint(5, 25), new SFSize(24, 2), this.nvk().anod, 0.0f, 1.0f, f2, nfb.bqei);
        this.aal(iuk2);
        iuk2.bew(true);
        if (f2 < 1.0f) {
            iuk2.ahn(f2);
            iuk2.bew(false);
        }
        SFComponentText sFComponentText = new SFComponentText(this.amkp, null, new SFPoint(42, 8), new SFSize(this.atqw.atpb.ovt() - 30, 20), sFGuiDarkfall.awtt, this.atqu.mia().fjh());
        this.aal(sFComponentText);
        this.atrh.dbj(this.atqw.atpc.ovt());
        float f5 = this.atqu.mjz();
        SFComponentText sFComponentText2 = new SFComponentText(this.amkp, null, new SFPoint(this.atqw.atpc.ovn(), 8), new SFSize(this.atqw.atpc.ovt(), 20), sFGuiDarkfall.awtu, numberFormat.format(f5));
        this.aal(sFComponentText2);
        this.atrh.dbj(this.atqw.atpd.ovt());
        SFComponentText sFComponentText3 = new SFComponentText(this.amkp, null, new SFPoint(this.atqw.atpd.ovn(), 8), new SFSize(this.atqw.atpd.ovt(), 20), sFGuiDarkfall.awtu, numberFormat.format(f));
        this.aal(sFComponentText3);
        if (this.atqw.atpe != null) {
            this.atrh.dbj(this.atqw.atpe.ovt());
            object2 = SFMarketConstants.aaa(this.amkp.mfz().aofz.obb(), string2.toLowerCase(), new BigDecimal(f));
            object = new SFComponentText(this.amkp, null, new SFPoint(this.atqw.atpe.ovn(), 8), new SFSize(this.atqw.atpe.ovt(), 20), sFGuiDarkfall.awtu, SFMarketConstants.aab((BigDecimal)object2));
            this.aal((SFComponent)object);
        }
        this.atrh.dbj(this.atqw.atpf.ovt());
        object2 = new SFComponentText(this.amkp, null, new SFPoint(this.atqw.atpf.ovn(), 8), new SFSize(this.atqw.atpf.ovt(), 20), sFGuiDarkfall.awtu, (String)SFGamelogicInfo.sdw().get(string2.toLowerCase()));
        this.aal((SFComponent)object2);
        this.atrh.dbj(this.atqw.ckmn.ovt());
        object = this.cvga.signum() <= 0 ? sFGuiDarkfall.awtu : new kxa(sFGuiDarkfall.awtk.awin, cvgd, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE);
        SFComponentText sFComponentText4 = new SFComponentText(this.amkp, null, new SFPoint(this.atqw.ckmn.ovn(), 8), new SFSize(this.atqw.ckmn.ovt(), 20), (kwy)object, this.ckms);
        this.aal(sFComponentText4);
        this.atrh.dbj(this.atqw.cvfw.ovt());
        SFComponentText sFComponentText5 = new SFComponentText(this.amkp, null, new SFPoint(this.atqw.cvfw.ovn(), 8), new SFSize(this.atqw.cvfw.ovt(), 20), (kwy)object, reu.aam(this.ykr()));
        this.aal(sFComponentText5);
        this.atrh.dbj(this.atqw.atpg.ovt());
        SFComponentText sFComponentText6 = new SFComponentText(this.amkp, null, new SFPoint(this.atqw.atpg.ovn(), 8), new SFSize(this.atqw.atpg.ovt(), 20), sFGuiDarkfall.awtu, this.abp(l));
        this.aal(sFComponentText6);
        this.atrh.dbj(this.atqw.atph.ovt());
        SFComponentText sFComponentText7 = new SFComponentText(this.amkp, null, new SFPoint(this.atqw.atph.ovn(), 8), new SFSize(this.atqw.atph.ovt(), 20), sFGuiDarkfall.awtu, string3);
        this.aal(sFComponentText7);
        this.atrh.abl(this.cvgc);
    }

    private static SFColorRGBA aas(BigDecimal bigDecimal) {
        if (bigDecimal == null || bigDecimal.signum() <= 0) {
            return SFColorRGBA.COLORSHIFT_NEUTRAL;
        }
        BigDecimal bigDecimal2 = reu.wnh();
        float f = bigDecimal2.signum() > 0 ? Math.min(1.0f, bigDecimal.floatValue() / bigDecimal2.floatValue()) : 1.0f;
        SFColorRGBA sFColorRGBA = SFColorRGBA.COLORSHIFT_NEUTRAL;
        SFColorRGBA sFColorRGBA2 = cvge;
        return new SFColorRGBA(sFColorRGBA.r + (sFColorRGBA2.r - sFColorRGBA.r) * f, sFColorRGBA.g + (sFColorRGBA2.g - sFColorRGBA.g) * f, sFColorRGBA.b + (sFColorRGBA2.b - sFColorRGBA.b) * f, sFColorRGBA.a + (sFColorRGBA2.a - sFColorRGBA.a) * f);
    }

    public float nus() {
        return SFMarketConstants.aaa(this.amkp.mfz().aofz.obb(), this.atqy.toLowerCase(), new BigDecimal(this.atrb)).floatValue();
    }

    @Override
    public void lyq() {
        super.lyq();
        this.nvb();
        if (this.nvk().paf() && this.atrd == 1) {
            this.nvd();
        }
    }

    @Override
    public void lyr() {
        super.lyr();
    }

    @Override
    public void lzj() {
        this.nvb();
        this.atrf.pzv();
    }

    @Override
    public void mug() {
        super.mug();
        if (!this.atrg) {
            this.atrh.abl(sjj.cwcm);
        }
    }

    @Override
    public void muh() {
        super.muh();
        if (!this.atrg) {
            this.atrh.abl(this.cvgc);
        }
    }

    @Override
    public void lzu() {
        super.lzu();
        ArrayList arrayList = ner.rzj();
        this.nvk().aaa(this.atqu, this.atqu.mjw(), (List)arrayList);
        if (this.cvgb != null) {
            arrayList.add(new kdu(new kdv(new kxa(this.amkp.awtk.awin, cvgd, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP)), this.cvgb));
        }
        this.amkp.aaa(this.atqu.mjw().fja(), arrayList);
    }

    public String fsk() {
        return this.atqx;
    }

    public String bkj() {
        return this.atqz;
    }

    public String nut() {
        return this.atqy;
    }

    public String wad() {
        return this.ckmr;
    }

    public String wae() {
        return this.ckms;
    }

    public BigDecimal ykq() {
        return this.cvga;
    }

    public BigDecimal ykr() {
        return reu.aal(this.cvga);
    }

    public long nuu() {
        return this.atra;
    }

    public float nuv() {
        return this.atrb;
    }

    public int nuw() {
        return this.atrc;
    }

    public int nux() {
        return this.atre;
    }

    public hsc cib() {
        return this.atqu;
    }

    public boolean nuy() {
        return this.atrd == 1;
    }

    public void nuz() {
        this.atrg = true;
        this.atrh.abl(sjj.cwcm);
    }

    public void nva() {
        this.atrg = false;
        this.atrh.abl(this.cvgc);
    }

    public boolean ahe() {
        return this.atrg;
    }

    private void nvb() {
        this.amkp.mfz().aoft.aaa(this);
    }

    void nge() {
        this.amkp.mfz().aoft.dcu(this.atqu.aobs.Type);
    }

    void nvc() {
        this.nvb();
        this.nvk().anto.mfp();
        if (this.atrd == 2) {
            this.nvk().mfz().aoft.dcu(this.atqu.aobs.Type);
            this.nvk().antn.aaa(null, SFIObserverForItemsMarket$Type.Buy);
        }
    }

    void nvd() {
        this.nvb();
        this.nvk().anto.mfp();
        if (this.atrd == 1) {
            this.nvk().anto.mfn();
            this.nvk().anto.aaa(nfb.brll.fjh(), 2, new SFSize(500, 350));
        }
    }
}

