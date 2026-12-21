// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.framework.objectspace.SFSystemObjectSpace;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public abstract class bwh
extends bvy
implements cgj {
    public static final float nkp = 1.0f;
    public static final float nkq = 10.0f;
    public static final double nkr = 1.0;
    private Map nks = ner.rzk();
    protected SFGUID dhk = null;
    protected boolean njo = false;
    private boolean njs = true;
    private float nkt = 1.0f;
    protected double icy = 0.0;
    private float Radius = 10.0f;
    private SFVector3 nkk = null;
    private SFGUID nkl = null;
    private double nku = 0.0;
    private int[] nkm = null;
    public boolean nkn = false;
    private boolean cnji = false;
    private rgm cnjj = null;
    private boolean cnjk = false;
    private final rgo cnjl = new rkh(this);

    public void setRadius(float f) {
        this.Radius = f;
    }

    public void adc(SFVector3 sFVector3) {
        this.nkk = sFVector3;
    }

    protected final void bwl(boolean bl) {
        this.cnji = bl;
    }

    protected final SFVector3 wve() {
        return this.nkk;
    }

    protected void adm(SFGUID sFGUID, int n) {
    }

    protected final boolean wvf() {
        return this.cnjk;
    }

    void adn(SFGUID sFGUID, int n) {
        if (this.cnjk) {
            return;
        }
        this.cnjk = true;
        this.adm(sFGUID, n);
    }

    protected void amt(SFVector3 sFVector3) {
    }

    protected final void wvg() {
        if (this.cnjj != null) {
            this.cnjj.stop();
        }
    }

    public void apw(SFGUID sFGUID) {
        this.nkl = sFGUID;
    }

    public double fdh() {
        return this.nku;
    }

    public void ads(double d) {
        this.nku = d;
    }

    public void aax(int[] nArray) {
        this.nkm = nArray;
    }

    public void ajq(boolean bl) {
        this.nkn = bl;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        block5: {
            block4: {
                this.icy = sFGameTime.TotalTime;
                if (!this.njo) break block4;
                if (this.nku == -2.0) {
                    return;
                }
                if (!(sFGameTime.TotalTime > this.nku)) break block5;
                this.njo = false;
                this.wvg();
                if (this.dhk == null) break block5;
                this.fdk();
                break block5;
            }
            if (this.nks.isEmpty()) {
                this.fdb();
            } else {
                Iterator iterator = this.nks.values().iterator();
                while (iterator.hasNext()) {
                    bwt bwt2 = (bwt)iterator.next();
                    if (bwt2.nlz) continue;
                    this.aaa(bwt2, iterator);
                }
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (this.cnjj != null && this.cnjj.aaa(sFResponseBase)) {
            return;
        }
        switch (sFResponseBase.roa()) {
            case 512: {
                mtm mtm2 = (mtm)sFResponseBase;
                if (mtm2.kph() == 0) {
                    this.dhk = mtm2.gau();
                    if (!this.njo) {
                        this.fdk();
                        break;
                    }
                    if (this.cnjj == null || !this.cnjj.wqf()) break;
                    this.wvh();
                    break;
                }
                this.fdc();
                this.njo = false;
                this.wvg();
                break;
            }
            case 535: {
                this.aaa((msq)sFResponseBase);
                break;
            }
        }
    }

    protected final void fdi() {
        assert (this.dhk == null);
        assert (this.Radius > 0.0f);
        assert (this.nkk != null);
        if (1.0 > (double)this.nkt) {
            this.nkt = 1.0f;
        }
        this.njo = true;
        mlz mlz2 = null;
        if (this.nkl != null) {
            mme mme2 = (mme)this.MessageDelegator.aae(543);
            mme2.nkl = this.nkl;
            mlz2 = mme2;
        } else {
            mmi mmi2 = (mmi)this.MessageDelegator.aae(544);
            mmi2.bmgz = this.nkk;
            mlz2 = mmi2;
        }
        mlz2.blu(this.GUID);
        mlz2.bmgb = true;
        if (this.njs) {
            mlz2.ajnu = true;
            mlz2.njs = true;
            mlz2.dhk = net.boys;
        } else {
            this.dhk = this.MessageDelegator.kbu();
            mlz2.ajnu = false;
            mlz2.njs = false;
            mlz2.dhk = this.dhk;
        }
        mlz2.sok = 0.25f;
        mlz2.Radius = this.Radius;
        mlz2.bkta = this.nkn ? 30 : 0;
        this.MessageDelegator.aaa(mlz2);
        if (this.cnji && this.nkl == null) {
            if (this.cnjj == null) {
                this.cnjj = new rgm(this.MessageDelegator, this.GUID, this.cnjl);
            }
            this.cnjj.abh(this.nkk, null);
        } else {
            this.adn(null, -1);
        }
    }

    void amu(SFVector3 sFVector3) {
        if (!this.njo || sFVector3 == null) {
            return;
        }
        if (this.nkk != null && this.nkk.equalsEpsilon(sFVector3, 0.01f)) {
            return;
        }
        this.nkk = sFVector3;
        if (this.dhk != null) {
            this.wvh();
        }
        this.amt(sFVector3);
    }

    private void wvh() {
        mmu mmu2 = (mmu)this.MessageDelegator.aae(541);
        mmu2.blu(this.GUID);
        mmu2.avf(false);
        mmu2.bjk(false);
        mmu2.ayg(false);
        mmu2.bni(false);
        mmu2.bll(this.dhk);
        mmu2.bmiu = this.nkk;
        mmu2.bmiv = new nir();
        this.MessageDelegator.aaa(mmu2);
    }

    protected final bwt ays(int n) {
        assert (n > 0);
        if (this.nks.isEmpty()) {
            nhv.aav(5, "SFAreaSensorFO", "getSensoredObjectInfo() SensoredObjectInfoMap is empty.");
            return null;
        }
        for (bwt bwt2 : this.nks.values()) {
            if (bwt2.nhn != n) continue;
            return bwt2;
        }
        nhv.aav(5, "SFAreaSensorFO", "getSensoredObjectInfo() Could not find matching sensoredobjectinfo with messagetag=" + n);
        return null;
    }

    protected final bwt apx(SFGUID sFGUID) {
        assert (sFGUID != null);
        return (bwt)this.nks.get(sFGUID);
    }

    protected final Map fdj() {
        return this.nks;
    }

    protected abstract void aaa(bwt var1);

    protected abstract void aaa(bwt var1, Iterator var2);

    protected abstract void fdc();

    protected final void apy(SFGUID sFGUID) {
        assert (sFGUID != null);
        assert (this.nks.containsKey(sFGUID));
        this.nks.remove(sFGUID);
    }

    protected final void fdk() {
        assert (this.dhk != null);
        this.wvg();
        mmm mmm2 = (mmm)this.MessageDelegator.aae(535);
        mmm2.blu(this.GUID);
        mmm2.bll(this.dhk);
        this.MessageDelegator.aaa(mmm2);
    }

    private void aaa(msq msq2) {
        Object object;
        SFGUID[] sFGUIDArray;
        assert (this.dhk != null);
        if (SFDarkfallConfig.sah() && ddt.txx) {
            sFGUIDArray = (SFGUID[])this.MessageDelegator.kbw().kbs();
            object = (dxx)sFGUIDArray.kdg()[0].beo(net.bowd);
            msq2.bnek = new SFGUID[]{((SFSystemObjectSpace)object).kdm().gft};
            msq2.bnel = new int[]{((SFSystemObjectSpace)object).kdm().drp};
            msq2.bnem = new SFVector3[]{new SFVector3()};
        }
        if (msq2.bnek != null && msq2.bnek.length > 0) {
            sFGUIDArray = msq2.bnek;
            object = msq2.bnel;
            SFVector3[] sFVector3Array = msq2.bnem;
            assert (sFGUIDArray != null);
            assert (object != null);
            assert (sFVector3Array != null);
            assert (sFGUIDArray.length == ((Object)object).length);
            assert (sFGUIDArray.length == sFVector3Array.length);
            int n = sFGUIDArray.length;
            for (int i = 0; i < n; ++i) {
                object[i] = this.adi(sFGUIDArray[i], (int)object[i]);
                if (this.aaa(sFGUIDArray[i], (int)object[i], this.nkm)) continue;
                bwt bwt2 = (bwt)this.nks.get(sFGUIDArray[i]);
                if (bwt2 != null) {
                    if (!bwt2.Position.equals(sFVector3Array[i])) {
                        bwt2.Position = sFVector3Array[i];
                    }
                    bwt2.nly = this.icy;
                    continue;
                }
                bwt2 = new bwt();
                bwt2.dho = sFGUIDArray[i];
                bwt2.Position = sFVector3Array[i];
                bwt2.ResourceType = (int)object[i];
                bwt2.nlx = this.icy;
                bwt2.nly = this.icy;
                bwt2.nkz = true;
                this.nks.put(bwt2.dho, bwt2);
                this.aaa(bwt2);
            }
        }
        if (msq2.bnen != null && msq2.bnen.length > 0) {
            sFGUIDArray = msq2.bnen;
            int n = sFGUIDArray.length;
            for (int i = 0; i < n; ++i) {
                bwt bwt3 = (bwt)this.nks.remove(sFGUIDArray[i]);
                if (bwt3 == null) continue;
                bwt3.nkz = false;
                this.aaa(bwt3, null);
            }
        }
    }
}

