// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fpj
extends fxl
implements hbm {
    private int bu = -1;
    private SFGUID glA = null;
    private String glB = null;
    private String glC = null;
    private String K = null;

    fpj() {
        super(21508);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public String oP() {
        return this.K;
    }

    public void bM(String string) {
        this.K = string;
    }

    public String aSF() {
        return this.glB;
    }

    public void jq(String string) {
        this.glB = string;
    }

    public SFGUID aSG() {
        return this.glA;
    }

    public void hi(SFGUID sFGUID) {
        this.glA = sFGUID;
    }

    public String aSH() {
        return this.glC;
    }

    public void jr(String string) {
        this.glC = string;
    }
}

