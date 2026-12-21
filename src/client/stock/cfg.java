// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;

public class cfg {
    public final int[] osq;
    public final int[] osr;
    public final boolean oss;
    public final boolean ost;

    public cfg(int[] nArray, int[] nArray2, boolean bl, boolean bl2) {
        this.osq = nArray2;
        this.osr = nArray;
        this.oss = bl;
        this.ost = bl2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFWiretapParams: ServerAttributeTypes=[");
        int n = this.osr.length;
        for (int i = 0; i < n; ++i) {
            if (i > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(SFAttributeTypes.adx(this.osr[i]));
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

