// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.gui.darkfall.ActionObservers$EVENT;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;
import spenefett.util.SFVector2;

public final class jwh
extends jvy {
    private final jwk[] away;
    private boolean cvzm = false;
    irh awaz;
    String awba = "";
    double arsf = 60000.0;
    nfo awbb = new nfo();
    private long awbc = 0L;
    private static final long awbd = 2000L;
    public ndk awat = new jwi(this);
    private ndk awbe = new jwj(this);
    private static final float cvzn = 1.5f;

    public int yoh() {
        return this.away.length;
    }

    public int yoi() {
        return this.awae.sti();
    }

    public int bhe(float f) {
        int n = 0;
        for (int i = 1; i < this.away.length; ++i) {
            if (!(Math.abs(this.away[i].cvzo - f) < Math.abs(this.away[n].cvzo - f))) continue;
            n = i;
        }
        return n;
    }

    public String fqu(int n) {
        int n2 = Math.max(0, Math.min(this.away.length - 1, n));
        return this.away[n2].awbj.fjh();
    }

    public void adj(int n, boolean bl) {
        int n2 = Math.max(0, Math.min(this.away.length - 1, n));
        if (n2 != this.awae.sti()) {
            this.abg(n2 - this.awae.sti(), bl);
        }
    }

    public void aab(String string, SFVector2 sFVector2) {
        this.mfn();
        if (this.awaz != null) {
            this.awaz.aaa(string, sFVector2);
        }
    }

    public nfo ose() {
        return this.awbb;
    }

    public String nig() {
        return this.awba;
    }

    public double nih() {
        if (this.awaz != null) {
            return this.awaz.nih();
        }
        return this.arsf;
    }

    public jwh(SFGuiDarkfall sFGuiDarkfall) {
        this(sFGuiDarkfall, jwh.aaf(sFGuiDarkfall));
    }

    private jwh(SFGuiDarkfall sFGuiDarkfall, jwk[] jwkArray) {
        super(sFGuiDarkfall, null, "WORLDMAP", 286, lll.bddi, jwh.aaa(jwkArray));
        this.away = jwkArray;
        this.bat(true);
    }

    @Override
    protected void lxh() {
        this.bat(false);
        super.lxh();
    }

    @Override
    protected hus mfr() {
        boolean bl;
        SFSize sFSize = jwh.aae(this.amlx);
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.anfw, sFSize);
        SFClientStateInfo sFClientStateInfo = SFClientStateInfo.kaj();
        boolean bl2 = bl = !this.cvzm && sFClientStateInfo != null && sFClientStateInfo.xqy();
        if (bl) {
            this.awae.eag(this.away.length - 1);
        }
        jwk jwk2 = this.away[this.awae.sti()];
        hwt hwt2 = new hwt(this.amlx, null, sFPoint, sFSize, jwh.aae(this.amlx).aio(1.5), new hpi(this), this.cxe(256), this.awat, this.aaa(jwk2));
        this.awaz = new irh(this.amlx, null, SFPoint.ZERO, sFSize.aav(hwt2.mpd().aorp.axdw.axud.piq()), jwk2.awbk, jwk2.awbl, this.awae);
        hwt2.aaz(this.awaz);
        this.awaz.nif().aaa(true, this.awbe);
        if (bl) {
            this.awaz.yeu();
            this.cvzm = true;
        }
        return hwt2;
    }

    @Override
    protected boolean aac(SFPersistence sFPersistence) {
        boolean bl = sFPersistence.persist("InstanceDefaultViewApplied", this.cvzm);
        boolean bl2 = bl != this.cvzm;
        this.cvzm = bl;
        return bl2 |= super.aac(sFPersistence);
    }

    @Override
    protected void bet(boolean bl) {
        if (this.mfm()) {
            SFPoint sFPoint;
            jwk jwk2 = this.away[this.awae.sti()];
            hus hus2 = this.mfl();
            irc irc2 = (irc)hus2.pcu();
            hus2.aah(this.aaa(jwk2));
            SFPoint sFPoint2 = irc2.ovw().getCenterPoint();
            if (bl && irc2.abl(sFPoint = irc2.ovk())) {
                sFPoint2 = sFPoint;
            }
            irc2.aaa(jwk2.awbk, jwk2.awbl, sFPoint2);
        }
    }

    private static SFSize aae(SFGuiDarkfall sFGuiDarkfall) {
        SFSize sFSize = ((nkh)sFGuiDarkfall.annr.anlb.ajm((int)0, (int)0)).btxx;
        sFSize = new SFSize(768, 768);
        sFSize = sFSize.aau(sFGuiDarkfall.anpi.aorp.axdw.axud.piq());
        return sFSize;
    }

    private nlg aaa(jwk jwk2) {
        nlg nlg2 = nfb.bqth.aad(jwk2.awbj);
        return nlg2;
    }

    private static jwk[] aaf(SFGuiDarkfall sFGuiDarkfall) {
        jwl[] jwlArray = new jwl[]{new jwl(1.5f, sFGuiDarkfall.annr.anlb), new jwl(0.8f, sFGuiDarkfall.annr.anlc), new jwl(0.9f, sFGuiDarkfall.annr.anlc), new jwl(1.0f, sFGuiDarkfall.annr.anlc), new jwl(1.1f, sFGuiDarkfall.annr.anlc), new jwl(1.2f, sFGuiDarkfall.annr.anlc), new jwl(1.3f, sFGuiDarkfall.annr.anlc), new jwl(1.4f, sFGuiDarkfall.annr.anlc), new jwl(1.5f, sFGuiDarkfall.annr.anlc), new jwl(0.8f, sFGuiDarkfall.annr.anld), new jwl(0.9f, sFGuiDarkfall.annr.anld), new jwl(1.0f, sFGuiDarkfall.annr.anld), new jwl(1.1f, sFGuiDarkfall.annr.anld), new jwl(1.2f, sFGuiDarkfall.annr.anld), new jwl(1.3f, sFGuiDarkfall.annr.anld), new jwl(1.4f, sFGuiDarkfall.annr.anld), new jwl(1.5f, sFGuiDarkfall.annr.anld), new jwl(0.8f, sFGuiDarkfall.annr.anle), new jwl(0.9f, sFGuiDarkfall.annr.anle), new jwl(1.0f, sFGuiDarkfall.annr.anle), new jwl(1.1f, sFGuiDarkfall.annr.anle), new jwl(1.2f, sFGuiDarkfall.annr.anle), new jwl(1.3f, sFGuiDarkfall.annr.anle), new jwl(1.4f, sFGuiDarkfall.annr.anle), new jwl(1.5f, sFGuiDarkfall.annr.anle), new jwl(0.8f, sFGuiDarkfall.annr.anlf), new jwl(0.9f, sFGuiDarkfall.annr.anlf), new jwl(1.0f, sFGuiDarkfall.annr.anlf), new jwl(1.1f, sFGuiDarkfall.annr.anlf), new jwl(1.2f, sFGuiDarkfall.annr.anlf), new jwl(1.3f, sFGuiDarkfall.annr.anlf), new jwl(1.4f, sFGuiDarkfall.annr.anlf), new jwl(1.5f, sFGuiDarkfall.annr.anlf), new jwl(1.6f, sFGuiDarkfall.annr.anlf), new jwl(1.7f, sFGuiDarkfall.annr.anlf), new jwl(1.8f, sFGuiDarkfall.annr.anlf), new jwl(1.9f, sFGuiDarkfall.annr.anlf), new jwl(2.0f, sFGuiDarkfall.annr.anlf), new jwl(2.1f, sFGuiDarkfall.annr.anlf), new jwl(2.2f, sFGuiDarkfall.annr.anlf), new jwl(2.3f, sFGuiDarkfall.annr.anlf), new jwl(2.4f, sFGuiDarkfall.annr.anlf), new jwl(2.5f, sFGuiDarkfall.annr.anlf), new jwl(2.6f, sFGuiDarkfall.annr.anlf), new jwl(2.7f, sFGuiDarkfall.annr.anlf), new jwl(2.8f, sFGuiDarkfall.annr.anlf), new jwl(2.9f, sFGuiDarkfall.annr.anlf), new jwl(3.0f, sFGuiDarkfall.annr.anlf)};
        float f = jwlArray[0].osf();
        float f2 = jwlArray[jwlArray.length - 1].osf();
        float f3 = 1.5f;
        float f4 = f2 / f;
        ArrayList<jwk> arrayList = new ArrayList<jwk>();
        for (int i = 0; i < jwlArray.length; ++i) {
            jwl jwl2 = jwlArray[i];
            float f5 = jwl2.osf();
            float f6 = (f5 - f) / (f2 - f);
            assert (f6 >= 0.0f && f6 <= 1.0f);
            float f7 = f3 + (f4 - f3) * f6;
            nlu nlu2 = new nlu(f7);
            jwk jwk2 = new jwk(sFGuiDarkfall.annr.aaa(jwl2.awbn), nlu2, jwl2.awbm, jwl2.awbn);
            jwk2.cvzo = f7;
            arrayList.add(jwk2);
        }
        jwk[] jwkArray = new jwk[arrayList.size()];
        return arrayList.toArray(jwkArray);
    }

    private static nra aaa(jwk[] jwkArray) {
        nrd nrd2 = new nrd(0, jwkArray.length - 1, 1);
        nrc nrc2 = nrd2.stq();
        nrc2.eag(jwh.aab(jwkArray));
        return nrc2;
    }

    private static int aab(jwk[] jwkArray) {
        for (int i = 0; i < jwkArray.length; ++i) {
            if (jwkArray[i].awbk != 1.0f) continue;
            return i;
        }
        return -1;
    }

    private void bat(boolean bl) {
        this.amlx.mfz().bcat.aaa(bl, lll.bddu, this.awah);
        this.amlx.mfz().bcat.aaa(bl, lll.bddv, this.awai);
    }

    @Override
    protected void bax(boolean bl) {
        if (bl && this.awbc != 0L && this.awbc + 2000L > System.currentTimeMillis()) {
            return;
        }
        if (bl) {
            this.awbc = System.currentTimeMillis();
        }
        super.bax(bl);
        ActionObservers$EVENT.WORLDMAP.triggerEvent();
    }
}

