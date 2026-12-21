// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class bwc {
    public SFGUID dho = null;
    public double njm = 0.0;
    public int cnjh = 0;

    bwc(bwb bwb2) {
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

