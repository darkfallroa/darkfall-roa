// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public abstract class cdd
extends epa
implements lct {
    public static final float dyX = 1.0f;
    public static final float dyY = 10.0f;
    public static final double dyZ = 1.0;
    private Map dza = kvs.cgz();
    protected SFGUID ab = null;
    protected boolean dzb = false;
    private boolean V = true;
    private float wB = 1.0f;
    protected double aye = 0.0;
    private float Radius = 10.0f;
    private SFVector3 dzc = null;
    private SFGUID dzd = null;
    private double dze = 0.0;
    private int[] cOv = null;
    public boolean dzf = false;

    public void setRadius(float f2) {
        this.Radius = f2;
    }

    public void ag(SFVector3 sFVector3) {
        this.dzc = sFVector3;
    }

    public void eq(SFGUID sFGUID) {
        this.dzd = sFGUID;
    }

    public double abQ() {
        return this.dze;
    }

    public void T(double d2) {
        this.dze = d2;
    }

    public void o(int[] nArray) {
        this.cOv = nArray;
    }

    public void ek(boolean bl2) {
        this.dzf = bl2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        block5: {
            block4: {
                this.aye = sFGameTime.TotalTime;
                if (!this.dzb) break block4;
                if (this.dze == -2.0) {
                    return;
                }
                if (!(sFGameTime.TotalTime > this.dze)) break block5;
                this.dzb = false;
                if (this.ab == null) break block5;
                this.abU();
                break block5;
            }
            if (this.dza.isEmpty()) {
                this.aAC();
            } else {
                Iterator iterator = this.dza.values().iterator();
                while (iterator.hasNext()) {
                    lfc lfc2 = (lfc)iterator.next();
                    if (lfc2.kWP) continue;
                    this.a(lfc2, iterator);
                }
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 512: {
                fwe fwe2 = (fwe)sFResponseBase;
                if (fwe2.getResult() == 0) {
                    this.ab = fwe2.Jr();
                    if (this.dzb) break;
                    this.abU();
                    break;
                }
                this.abT();
                this.dzb = false;
                break;
            }
            case 535: {
                this.a((cxy)sFResponseBase);
                break;
            }
        }
    }

    protected final void abR() {
        assert (this.ab == null);
        assert (this.Radius > 0.0f);
        assert (this.dzc != null);
        if (1.0 > (double)this.wB) {
            this.wB = 1.0f;
        }
        this.dzb = true;
        fii fii2 = null;
        if (this.dzd != null) {
            ick ick2 = (ick)this.MessageDelegator.ef(543);
            ick2.dzd = this.dzd;
            fii2 = ick2;
        } else {
            fzb fzb2 = (fzb)this.MessageDelegator.ef(544);
            fzb2.ggh = this.dzc;
            fii2 = fzb2;
        }
        fii2.i(this.GUID);
        fii2.wE = true;
        if (this.V) {
            fii2.awP = true;
            fii2.V = true;
            fii2.ab = bvd.cVR;
        } else {
            this.ab = this.MessageDelegator.DT();
            fii2.awP = false;
            fii2.V = false;
            fii2.ab = this.ab;
        }
        fii2.emH = 0.25f;
        fii2.Radius = this.Radius;
        fii2.eiI = this.dzf ? 30 : 0;
        this.MessageDelegator.a(fii2);
    }

    protected final lfc kX(int n2) {
        assert (n2 > 0);
        if (this.dza.isEmpty()) {
            dkh.c(5, "SFAreaSensorFO", "getSensoredObjectInfo() SensoredObjectInfoMap is empty.");
            return null;
        }
        for (lfc lfc2 : this.dza.values()) {
            if (lfc2.bu != n2) continue;
            return lfc2;
        }
        dkh.c(5, "SFAreaSensorFO", "getSensoredObjectInfo() Could not find matching sensoredobjectinfo with messagetag=" + n2);
        return null;
    }

    protected final lfc er(SFGUID sFGUID) {
        assert (sFGUID != null);
        return (lfc)this.dza.get(sFGUID);
    }

    protected final Map abS() {
        return this.dza;
    }

    protected abstract void a(lfc var1);

    protected abstract void a(lfc var1, Iterator var2);

    protected abstract void abT();

    protected final void es(SFGUID sFGUID) {
        assert (sFGUID != null);
        assert (this.dza.containsKey(sFGUID));
        this.dza.remove(sFGUID);
    }

    protected final void abU() {
        assert (this.ab != null);
        agc agc2 = (agc)this.MessageDelegator.ef(535);
        agc2.i(this.GUID);
        agc2.a(this.ab);
        this.MessageDelegator.a(agc2);
    }

    private void a(cxy cxy2) {
        Object object;
        SFGUID[] sFGUIDArray;
        assert (this.ab != null);
        if (hip.bqA() && knm.kCh) {
            sFGUIDArray = (SFGUID[])this.MessageDelegator.aKm().bkz();
            object = (cgk)sFGUIDArray.crk()[0].bu(bvd.cUM);
            cxy2.egu = new SFGUID[]{((kjn)object).cca().epW};
            cxy2.egv = new int[]{((kjn)object).cca().ecW};
            cxy2.egw = new SFVector3[]{new SFVector3()};
        }
        if (cxy2.egu != null && cxy2.egu.length > 0) {
            sFGUIDArray = cxy2.egu;
            object = cxy2.egv;
            SFVector3[] sFVector3Array = cxy2.egw;
            assert (sFGUIDArray != null);
            assert (object != null);
            assert (sFVector3Array != null);
            assert (sFGUIDArray.length == ((Object)object).length);
            assert (sFGUIDArray.length == sFVector3Array.length);
            int n2 = sFGUIDArray.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (this.a(sFGUIDArray[i2], (int)object[i2], this.cOv)) continue;
                lfc lfc2 = (lfc)this.dza.get(sFGUIDArray[i2]);
                if (lfc2 != null) {
                    if (!lfc2.Position.equals(sFVector3Array[i2])) {
                        lfc2.Position = sFVector3Array[i2];
                    }
                    lfc2.kWO = this.aye;
                    continue;
                }
                lfc2 = new lfc();
                lfc2.bp = sFGUIDArray[i2];
                lfc2.Position = sFVector3Array[i2];
                lfc2.ResourceType = (int)object[i2];
                lfc2.kWN = this.aye;
                lfc2.kWO = this.aye;
                lfc2.aat = true;
                this.dza.put(lfc2.bp, lfc2);
                this.a(lfc2);
            }
        }
        if (cxy2.egx != null && cxy2.egx.length > 0) {
            sFGUIDArray = cxy2.egx;
            int n3 = sFGUIDArray.length;
            for (int i3 = 0; i3 < n3; ++i3) {
                lfc lfc3 = (lfc)this.dza.remove(sFGUIDArray[i3]);
                if (lfc3 == null) continue;
                lfc3.aat = false;
                this.a(lfc3, null);
            }
        }
    }
}

