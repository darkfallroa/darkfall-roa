// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class rml {
    public static final double coek = 10.0;
    public static final float coel = 100.0f;
    private final rmp coem;
    private final SFGUID coen;
    private final SFGUID[] coeo;
    private final rmj coep = new rmj(10.0);
    private float bnhc = Float.NaN;

    public rml(rmp rmp2, SFGUID sFGUID, SFGUID[] sFGUIDArray) {
        this.coem = rmp2;
        this.coen = sFGUID;
        this.coeo = sFGUIDArray != null ? sFGUIDArray : new SFGUID[]{};
    }

    public void aaa(double d, SFVector3 sFVector3, SFVector3 sFVector32, float f) {
        if (sFVector3 == null || sFVector32 == null || !this.coep.amr(d)) {
            return;
        }
        mfr mfr2 = this.coem.fai(2823);
        if (!(mfr2 instanceof mhq)) {
            return;
        }
        mhq mhq2 = (mhq)mfr2;
        ngy ngy2 = new ngy();
        ngy2.avv = new SFVector3(sFVector3);
        ngy2.Direction = rml.amy(sFVector32);
        ngy2.Length = f + 100.0f;
        mhq2.aaa(new ngy[]{ngy2});
        mhq2.dpp(5);
        mhq2.blu(this.coen);
        mhq2.dpl(0);
        mhq2.aay(this.coeo);
        this.coem.aag(mhq2);
        this.coep.aaj(mhq2.getGUID(), d);
    }

    public boolean aaf(SFResponseBase sFResponseBase) {
        if (sFResponseBase == null || sFResponseBase.roa() != 4870 || !this.coep.bwi(sFResponseBase.agm)) {
            return false;
        }
        float f = Float.NaN;
        neu[] neuArray = ((mro)sFResponseBase).roh();
        if (neuArray != null) {
            for (neu neu2 : neuArray) {
                if (neu2 == null || !(neu2.avy >= 0.0f) || !Float.isNaN(f) && !(neu2.avy < f)) continue;
                f = neu2.avy;
            }
        }
        this.bnhc = f;
        return true;
    }

    public SFVector3 aaf(SFVector3 sFVector3, SFVector3 sFVector32, float f) {
        return rml.aac(sFVector3, sFVector32, this.bnhc, f);
    }

    public static SFVector3 aac(SFVector3 sFVector3, SFVector3 sFVector32, float f, float f2) {
        float f3 = Float.isNaN(f) ? f2 : f;
        SFVector3 sFVector33 = rml.amy(sFVector32);
        return new SFVector3(sFVector3.x + sFVector33.x * f3, sFVector3.y + sFVector33.y * f3, sFVector3.z + sFVector33.z * f3);
    }

    public void xch() {
        this.coep.reset();
        this.bnhc = Float.NaN;
    }

    private static SFVector3 amy(SFVector3 sFVector3) {
        float f = sFVector3.length();
        return f > 1.0E-6f ? new SFVector3(sFVector3.x / f, sFVector3.y / f, sFVector3.z / f) : new SFVector3(0.0f, 0.0f, 1.0f);
    }
}

