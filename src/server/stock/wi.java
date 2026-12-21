// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class wi {
    public SFGUID bp = null;
    public double Vn = 0.0;
    final /* synthetic */ jbq Vo;

    private wi(jbq jbq2) {
        this.Vo = jbq2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFRunningEffect: MeshObjectGUID=");
        stringBuilder.append(this.bp);
        stringBuilder.append(" EffectTimeoutTime=");
        stringBuilder.append(this.Vn);
        return stringBuilder.toString();
    }

    /* synthetic */ wi(jbq jbq2, hqz hqz2) {
        this(jbq2);
    }
}

