// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class cyx
extends v {
    public static final int ln = 1;
    public static final int lo = 2;
    private int Type;
    private SFGUID dzd;
    private float ehO;
    private float ehP;

    cyx() {
        this.cd(529);
    }

    public int getType() {
        return this.Type;
    }

    public void setType(int n2) {
        this.Type = n2;
    }

    public void eq(SFGUID sFGUID) {
        this.dzd = sFGUID;
    }

    public SFGUID amg() {
        return this.dzd;
    }

    public void ep(float f2) {
        this.ehO = f2;
    }

    public float amh() {
        return this.ehO;
    }

    public void eq(float f2) {
        this.ehP = f2;
    }

    public float ami() {
        return this.ehP;
    }
}

