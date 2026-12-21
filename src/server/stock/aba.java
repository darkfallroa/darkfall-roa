// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class aba
extends cld {
    public static final int acM = 1;
    public static final int acN = 2;
    public static final int acO = 4;
    protected int acP = 0;
    protected SFGUID acQ = null;

    aba() {
        this.cd(260);
    }

    public int rE() {
        return this.acP;
    }

    public void cQ(int n2) {
        this.acP = n2;
    }

    public SFGUID rF() {
        return this.acQ;
    }

    public void aH(SFGUID sFGUID) {
        this.acQ = sFGUID;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder(1024);
        stringBuilder.append("{SF2DLifeRequest: super=");
        stringBuilder.append(super.toString());
        stringBuilder.append(";");
        stringBuilder.append("SF2DLifeRequestType=");
        stringBuilder.append(aba.cR(this.acP));
        stringBuilder.append(",");
        stringBuilder.append("NewGUID=");
        stringBuilder.append(this.acQ);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    private static String cR(int n2) {
        StringBuilder stringBuilder = new StringBuilder(1024);
        n2 = aba.a(stringBuilder, n2, 1, "Delete2DObject");
        n2 = aba.a(stringBuilder, n2, 2, "Clone2DObject");
        if ((n2 = aba.a(stringBuilder, n2, 4, "ChangeGUID")) != 0) {
            assert (false) : n2;
            stringBuilder.append("+" + n2);
        }
        return stringBuilder.toString();
    }
}

