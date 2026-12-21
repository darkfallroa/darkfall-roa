// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class mlp
extends mlr {
    public static final int bmcb = 1;
    public static final int bmcc = 2;
    public static final int bmcd = 4;
    protected int bmce = 0;
    protected SFGUID aimq = null;

    mlp() {
        this.clt(260);
    }

    public int rie() {
        return this.bmce;
    }

    public void drz(int n) {
        this.bmce = n;
    }

    public SFGUID leu() {
        return this.aimq;
    }

    public void bhv(SFGUID sFGUID) {
        this.aimq = sFGUID;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder(1024);
        stringBuilder.append("{SF2DLifeRequest: super=");
        stringBuilder.append(super.toString());
        stringBuilder.append(";");
        stringBuilder.append("SF2DLifeRequestType=");
        stringBuilder.append(mlp.dsa(this.bmce));
        stringBuilder.append(",");
        stringBuilder.append("NewGUID=");
        stringBuilder.append(this.aimq);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    private static String dsa(int n) {
        StringBuilder stringBuilder = new StringBuilder(1024);
        n = mlp.aaa(stringBuilder, n, 1, "Delete2DObject");
        n = mlp.aaa(stringBuilder, n, 2, "Clone2DObject");
        if ((n = mlp.aaa(stringBuilder, n, 4, "ChangeGUID")) != 0) {
            assert (false) : n;
            stringBuilder.append("+" + n);
        }
        return stringBuilder.toString();
    }
}

