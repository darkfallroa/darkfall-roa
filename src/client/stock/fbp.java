// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fbp
extends fbh
implements ekp {
    private int nhn = -1;
    private SFGUID lzt;
    private String xjt;

    fbp() {
        super(13951);
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    public SFGUID era() {
        return this.lzt;
    }

    public void ant(SFGUID sFGUID) {
        this.lzt = sFGUID;
    }

    public String kvb() {
        return this.xjt;
    }

    public void aur(String string) {
        this.xjt = string;
    }
}

