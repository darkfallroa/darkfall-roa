// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class fyj
extends gbp
implements hbm {
    public SFVector3 gZv = null;
    public jei gZw = null;
    public SFVector3[] gZx = null;
    public String gZy = null;
    public boolean db = false;
    public String gZz = null;
    public int gZA = -1;
    public int bu = -1;
    public SFGUID dBb = null;

    fyj() {
        super(23041);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public SFVector3 aYJ() {
        return this.gZv;
    }

    public void bt(SFVector3 sFVector3) {
        this.gZv = sFVector3;
    }

    public jei aYK() {
        return this.gZw;
    }

    public void F(jei jei2) {
        this.gZw = jei2;
    }

    public SFVector3[] aYL() {
        return this.gZx;
    }

    public void e(SFVector3[] sFVector3Array) {
        this.gZx = sFVector3Array;
    }

    public String aYM() {
        return this.gZy;
    }

    public void kb(String string) {
        this.gZy = string;
    }

    public boolean asO() {
        return this.db;
    }

    public void fz(boolean bl2) {
        this.db = bl2;
    }

    public String aYN() {
        return this.gZz;
    }

    public void kc(String string) {
        this.gZz = string;
    }

    public int aYO() {
        return this.gZA;
    }

    public void uS(int n2) {
        this.gZA = n2;
    }

    public SFGUID acQ() {
        return this.dBb;
    }

    public void eu(SFGUID sFGUID) {
        this.dBb = sFGUID;
    }
}

