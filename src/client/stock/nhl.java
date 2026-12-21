// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nhl
extends nhi {
    public static final nhy btij = nhy.btjl;
    private final String btik;
    private final int btil;

    public final String yrr() {
        return this.btik;
    }

    public nhl(String string, int n) {
        this.btik = string;
        this.btil = n;
    }

    @Override
    public final nlg aad(nlg ... nlgArray) {
        if (nlgArray == null) {
            nlgArray = new nlg[]{};
        }
        if (nlgArray.length != this.btil) {
            // empty if block
        }
        return new nmd(this.btik, nlgArray);
    }
}

