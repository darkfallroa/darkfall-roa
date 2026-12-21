// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFVector3;

public class dlc
extends djq {
    private int EffectType = 0;
    private int xko = 0;
    private float etu = 0.0f;
    private float Magnitude = 0.0f;
    private float Radius = 0.0f;

    public int cff() {
        return this.EffectType;
    }

    public void ans(int n) {
        this.EffectType = n;
    }

    public int ixh() {
        return this.xko;
    }

    public void cay(int n) {
        this.xko = n;
    }

    public float ggz() {
        return this.etu;
    }

    public void aik(float f) {
        this.etu = f;
    }

    public float cfg() {
        return this.Magnitude;
    }

    public void acc(float f) {
        this.Magnitude = f;
    }

    public float getRadius() {
        return this.Radius;
    }

    public void setRadius(float f) {
        this.Radius = f;
    }

    @Override
    public void aae(dhf dhf2) {
        super.aae(dhf2);
        dlc dlc2 = (dlc)dhf2;
        dlc2.ans(this.EffectType);
        dlc2.cay(this.xko);
        dlc2.aik(this.etu);
        dlc2.acc(this.Magnitude);
        dlc2.setRadius(this.Radius);
    }

    @Override
    public void imp() {
        assert (this.vum != null);
        this.aaf(this.vum);
    }

    private void aaf(dnq dnq2) {
        djy djy2 = (djy)this.rcs.bzj(dnq2.hjm);
        if (djy2 == null) {
            nhv.aav(5, "SFFlameThrowerSkill", "sendFunctionFlameThrowerEffectMessage() Could not find parentskill '" + kps.dww(dnq2.hjm) + "' of skill '" + this.ioq() + "'");
            return;
        }
        assert (djy2.imd().nev != null);
        assert (djy2.imd().nex != null);
        SFVector3 sFVector3 = djy2.imd().nev;
        nir nir2 = djy2.imd().nex;
        SFVector3 sFVector32 = new SFVector3(0.0f, 0.0f, 1.0f);
        SFVector3 sFVector33 = nir2.akc(sFVector32);
        sFVector33.normalize();
        fns fns2 = (fns)this.MessageDelegator.aap(9230, this.GUID, this.MessageDelegator.getGUID());
        if (this.rcs.isy() instanceof cux) {
            cux cux2 = (cux)this.rcs.isy();
            nhz nhz2 = cux2.hgn().bjj(dnq2.hjm);
            fns2.ahul = (int[])nhz2.bszv;
            fns2.ahum = (float[])nhz2.bszw;
        }
        fns2.hig = this.ilv();
        fns2.SourceObjectGUID = this.rcs.isy().getGUID();
        fns2.TargetObjectGUID = dnq2.TargetObjectGUID;
        fns2.hjk = fns2.SourceObjectGUID;
        fns2.hjl = this.rcs.isy().getResourceType();
        fns2.hjm = dnq2.hjm;
        fns2.drr = aiq.aaa(this.rcs.isy());
        fns2.xsw = dnq2.xsw;
        fns2.Magnitude = this.Magnitude;
        fns2.Duration = 6.0;
        fns2.ahui = 1.0f;
        fns2.aaa(dnq2.njz);
        fns2.hjo = dnq2.hjo;
        fns2.EffectType = this.EffectType;
        fns2.hji = 0;
        fns2.xku = 1;
        fns2.EffectDuration = -3.0;
        fns2.ahun = this.rcs.bzu(dnq2.hjo);
        fns2.ahuo = this.rcs.isy().haw();
        fns2.xsx = dnq2.xsx;
        fns2.SourcePosition = dnq2.SourcePosition;
        fns2.etu = this.etu;
        fns2.Radius = this.Radius;
        fns2.ahux = this.rcs.isy().gdz().getGUID();
        fns2.Position = sFVector3;
        fns2.Direction = sFVector33;
        fns2.SourceRotation = nir2;
        fns2.nkm = new int[]{SFResourceConstants.ucl, SFResourceConstants.utx};
        fns2.ahuy = SFFunctionConstants.nia;
        fns2.xko = this.xko;
        this.MessageDelegator.abf(fns2);
    }
}

