// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class dls {
    public SFGUID bp = null;
    public double Vn = 0.0;
    final /* synthetic */ koq evl;

    private dls(koq koq2) {
        this.evl = koq2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFRunningEffect: MeshObjectGUID=");
        stringBuilder.append(this.bp);
        stringBuilder.append(" EffectTimeoutTime=");
        stringBuilder.append(this.Vn);
        return stringBuilder.toString();
    }

    /* synthetic */ dls(koq koq2, azc azc2) {
        this(koq2);
    }
}

