// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class bwm {
    public SFGUID dho = null;
    public double njm = 0.0;

    bwm(bwl bwl2) {
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFRunningEffect: MeshObjectGUID=");
        stringBuilder.append(this.dho);
        stringBuilder.append(" EffectTimeoutTime=");
        stringBuilder.append(this.njm);
        return stringBuilder.toString();
    }
}

