// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFChatEntryDisplayElementType;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kjl
extends kay {
    final int aysu;
    private final String aysv;
    private final String aysw;
    private final String[] aysx;
    private final String aysy;
    private final String aysz;
    private final String ayta;
    private final String[] aytb;
    private final boolean aytc;
    final int aytd;
    private final int[] cene;
    private final int[] cenf;
    private final int ceng;
    SFGuiDarkfall amkp;
    kjk ayte;
    private kay aytf;
    private kvo aytg;
    private SFComponentText aoqr;
    private SFComponentText ayth;
    private SFComponentText[] ayti;
    private static int aytj = 10;
    private static int aytk = 4;
    private static int aytl = 60;
    private static SFColorRGBA aytm = sjj.cwbv;
    private kwy ayry;
    private int aytn;
    private kwy aysb;
    private int aysc;
    private SFSize akyw = new SFSize(120, 30);
    private lfp ckra;
    private final boolean cllv;
    private static final SFSize ckrb = new SFSize(74, 22);
    private static final int ckrc = 6;
    private final ndk ckrd = new kjm(this);
    private final ndk cwol = new kjn(this);
    private boolean cwom;
    private lfp ayto;
    private lfp aytp;
    kdw albd = null;
    private kay aytq = null;
    private SFComponentText asip;
    private SFComponentText aytr;
    private kwy aysd;
    private kwy ayse;
    private kwy aysf;
    private kwy aysg;
    private final ndk ayts = new kjo(this);
    static final kuw aytt = new kuw(nfb.bqla);
    static final kuw aytu = new kuw(nfb.bqlb);
    private final ndk aytv = new kjp(this);
    final ndk aytw = new ran(this);

    public kjl(kbr kbr2, String string, SFPoint sFPoint, int n, are are2, kjk kjk2) {
        this(kbr2, string, sFPoint, n, kjk2, are2.gcr, new nmc(are2.gcs).fjh(), are2.gcw ? String.format("%.0f%%", Float.valueOf(are2.gda)) : "", are2.gdb, are2.gct, are2.aah, are2.gcu.fjh(), are2.gdc, are2.gcv, true, true, are2.gde, are2.gdf, are2.MeditationPoints);
    }

    public kjl(kbr kbr2, String string, SFPoint sFPoint, int n, arg arg2, kjk kjk2) {
        this(kbr2, string, sFPoint, n, kjk2, arg2.gcr, new nmc(arg2.gcs).fjh(), null, null, null, null, arg2.gdh.fjh(), null, -1, false, false, null, null, 0);
    }

    private kjl(kbr kbr2, String string, SFPoint sFPoint, int n, kjk kjk2, int n2, String string2, String string3, cbk[] cbkArray, String string4, String string5, String string6, cbk[] cbkArray2, int n3, boolean bl, boolean bl2, int[] nArray, int[] nArray2, int n4) {
        super(kbr2, string, sFPoint, new SFSize(n, 0));
        this.amkp = (SFGuiDarkfall)kbr2;
        this.ayte = kjk2;
        this.ayry = this.amkp.awyf;
        this.aytn = Math.round(this.ayry.bapz.axkb * 2);
        this.aysb = this.amkp.awye;
        this.aysc = Math.round(this.aysb.bapz.axkb * 2);
        this.aysd = this.amkp.awyg;
        this.ayse = this.amkp.awyh;
        this.aysf = this.amkp.awyi;
        this.aysg = this.amkp.awyj;
        this.aysu = n2;
        this.aysv = string2;
        this.aysw = string3;
        this.aysx = this.aab(cbkArray);
        this.aysy = string4;
        this.aysz = string5;
        this.ayta = string6;
        this.aytb = this.aaa(cbkArray2);
        this.aytd = n3;
        this.aytc = bl;
        this.cllv = bl2;
        this.cene = nArray;
        this.cenf = nArray2;
        this.ceng = n4;
        this.phk();
        this.ddx(this.aytf.ovu());
        this.aaa(this.amkp.awyn);
    }

    private String[] aaa(cbk[] cbkArray) {
        if (cbkArray == null) {
            return null;
        }
        if (cbkArray.length == 0) {
            return null;
        }
        String[] stringArray = new String[cbkArray.length];
        for (int i = 0; i < cbkArray.length; ++i) {
            stringArray[i] = cbkArray[i].fjh();
        }
        return stringArray;
    }

    private void phk() {
        this.aytf = new skt(this, this.amkp, null, SFPoint.ZERO, new SFSize(this.phn(), 0));
        int n = aytj * 2;
        int n2 = this.phm();
        this.aoqr = new SFComponentText(this.amkp, null, new SFPoint(aytj, aytj), new SFSize(n2, this.aysc), this.aysb, this.aysv);
        this.aytf.aal(this.aoqr);
        n += this.aysc;
        if (this.aysw != null) {
            this.ayth = new SFComponentText(this.amkp, null, this.phl(), new SFSize(aytl, this.aysc), this.aysb, this.aysw);
            this.aytf.aal(this.ayth);
        }
        if (this.aysx != null && this.aysx.length > 0) {
            this.ayti = new SFComponentText[this.aysx.length];
            for (int i = 0; i < this.aysx.length; ++i) {
                SFPoint sFPoint = this.aoqr.ovm().newAdded(aytk, this.aytn * (i + 1));
                SFSize sFSize = new SFSize(n2, this.aytn);
                this.ayti[i] = new SFComponentText(this.amkp, null, sFPoint, sFSize, this.ayry, this.aysx[i]);
                this.aytf.aal(this.ayti[i]);
                n += this.aytn;
            }
        }
        this.aytf.ddx(n);
        this.aytg = new kvo((kbr)this.amkp, null, this.aytf.ovm(), this.aytf.ovl(), this.amkp.annr.awhl);
        this.aytg.abw(aytm);
        this.aal(this.aytg);
        this.aal(this.aytf);
        if (this.cllv) {
            this.ckra = new lfp((kbr)this.amkp, null, this.wbo(), ckrb, SFControlButton$Mode.Click, this.amkp.awyx, "");
            this.ckra.pti().aaa(true, this.ckrd);
            this.aal(this.ckra);
            this.vwx();
        }
    }

    private SFPoint wbo() {
        int n = this.phn() - aytl - kjl.ckrb.W - 6;
        return new SFPoint(Math.max(0, n), aytj);
    }

    void vwx() {
        if (this.ckra == null) {
            return;
        }
        boolean bl = this.amkp.ckpr.erf(this.aysu);
        this.ckra.setText(bl ? nfb.ckir.fjh() : nfb.ckiq.fjh());
        boolean bl2 = bl || !this.amkp.ckpr.wbd();
        this.ckra.bga(!bl2);
    }

    private SFPoint phl() {
        return new SFPoint(this.aytf.ovt() - aytl, aytj);
    }

    private int phm() {
        int n = this.cllv ? kjl.ckrb.W + 6 : 0;
        return this.phn() - aytl - n;
    }

    private int phn() {
        return this.ovl().W;
    }

    private String[] aab(cbk[] cbkArray) {
        if (cbkArray == null) {
            return null;
        }
        if (cbkArray.length == 0) {
            return null;
        }
        String[] stringArray = new String[cbkArray.length];
        for (int i = 0; i < cbkArray.length; ++i) {
            stringArray[i] = this.aae(cbkArray[i]);
        }
        return stringArray;
    }

    private String aae(cbk cbk2) {
        hkc hkc2 = new hkc(this.amkp.anur.anyk, cbk2.fjh(), this.ayry.bapz, this.ayry.baqa, true, 0L);
        hkc2.afy(this.ovt(), this.ovt() / 2);
        StringBuilder stringBuilder = new StringBuilder();
        for (hkb hkb2 : hkc2.almc) {
            if (hkb2.getText() == null || hkb2.alkr != SFChatEntryDisplayElementType.deText) continue;
            stringBuilder.append(hkb2.getText());
        }
        return stringBuilder.toString();
    }

    public int lkb() {
        return this.aysu;
    }

    public void pho() {
        this.phq();
    }

    public void php() {
        this.phr();
    }

    private void phq() {
        if (this.aytq == null) {
            SFPoint sFPoint = this.aytf.ovm().newAdded(0, this.aytf.ovu());
            this.abt(sFPoint);
            this.bal(true);
        } else {
            this.aytq.bew(false);
        }
        this.ddx(this.aytf.ovu() + this.aytq.ovu());
    }

    private void phr() {
        if (this.aytq == null) {
            return;
        }
        this.aytq.bew(true);
        this.ddx(this.aytf.ovu());
    }

    private void abt(SFPoint sFPoint) {
        int n;
        int n2;
        Object object;
        this.aytq = new kay(this.amkp, null, sFPoint, new SFSize(this.phn(), 0));
        this.aal(this.aytq);
        int n3 = aytj;
        int n4 = this.aytq.ovt() - aytj * 2;
        if (this.aysy != null && this.aysz != null) {
            this.aytr = new SFComponentText(this.amkp, null, new SFPoint(aytj, n3), new SFSize(n4, 0), this.ayse, String.format("%s, %s", this.aysy, this.aysz));
            this.aytq.aal(this.aytr);
            this.aytr.ddx(this.aytr.pqq());
            this.aytr.abw(jze.awkw);
            n3 += this.aytr.ovu() + aytj / 2;
        }
        this.asip = new SFComponentText(this.amkp, null, new SFPoint(aytj, n3), new SFSize(n4, 0), this.aysd, this.ayta);
        this.aytq.aal(this.asip);
        int n5 = this.asip.pqn() * this.asip.pqq();
        this.asip.ddx(n5);
        n3 += n5;
        n3 += aytj;
        if (this.aytb != null && this.aytb.length > 0) {
            object = new SFComponentText(this.amkp, null, new SFPoint(aytj, n3), new SFSize(n4, 0), this.aysf, nfb.bsvz.fjh());
            ((SFComponent)object).ddx(((SFComponentText)object).pqq());
            this.aytq.aal((SFComponent)object);
            n3 += ((SFComponent)object).ovu();
            for (n2 = 0; n2 < this.aytb.length; ++n2) {
                SFComponentText sFComponentText = new SFComponentText(this.amkp, null, new SFPoint(aytj, n3), new SFSize(n4, 250), this.aysg, String.format(" - %s", this.aytb[n2]));
                n = sFComponentText.pqn() * sFComponentText.pqq();
                sFComponentText.ddx(n);
                this.aytq.aal(sFComponentText);
                n3 += sFComponentText.ovu() + 3;
            }
        }
        if (this.cene != null && this.cene.length > 0) {
            object = new SFPoint(aytj, n3);
            SFSize sFSize = new SFSize(48, 48);
            for (int i = 0; i < this.cene.length; ++i) {
                n = this.cenf != null && i < this.cenf.length ? this.cenf[i] : 1;
                ivp ivp2 = new ivp(this.amkp, (SFPoint)object, sFSize, sFSize, this.cene[i], n);
                this.aytq.aal(ivp2);
                object = ((SFPoint)object).newAdded(sFSize.W + 8, 0);
            }
            n3 += sFSize.H + aytj / 2;
        }
        if (this.ceng > 0) {
            object = new SFComponentText(this.amkp, null, new SFPoint(aytj, n3), new SFSize(n4, 20), this.ayse, nfb.bswc.aad(new nls(this.ceng)).fjh());
            ((SFComponent)object).ddx(((SFComponentText)object).pqq());
            this.aytq.aal((SFComponent)object);
            n3 += ((SFComponent)object).ovu() + aytj / 2;
        }
        int n6 = this.aytq.ovt() - aytj - this.akyw.W;
        this.aytp = new lfp((kbr)this.amkp, null, new SFPoint(n6, n3 += aytj), this.akyw, SFControlButton$Mode.Click, this.amkp.awyx, nfb.bsvy.fjh());
        this.aytq.aal(this.aytp);
        if (this.aytc) {
            n2 = n6 - aytj - this.akyw.W;
            this.ayto = new lfp((kbr)this.amkp, null, new SFPoint(n2, n3), this.akyw, SFControlButton$Mode.Click, this.amkp.awyx, nfb.bsvx.fjh());
            this.aytq.aal(this.ayto);
        }
        n3 += this.akyw.H;
        this.aytq.ddx(n3 += aytj);
    }

    private void bal(boolean bl) {
        if (this.aytp != null) {
            this.aytp.pti().aaa(bl, this.ayts);
        }
        if (this.ayto != null) {
            this.ayto.pti().aaa(bl, this.aytv);
        }
    }

    void phs() {
        this.ayte.aaa(this);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.cai(true);
        this.vwx();
    }

    @Override
    public void cne() {
        this.cai(false);
        this.bal(false);
        super.cne();
    }

    private void cai(boolean bl) {
        if (this.cwom == bl || this.amkp.ckpr == null) {
            return;
        }
        this.cwom = bl;
        this.amkp.ckpr.wbg().aaa(bl, this.cwol);
    }
}

