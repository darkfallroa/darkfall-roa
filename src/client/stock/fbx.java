// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fbx
extends fbh {
    private boolean agqh = false;
    private SFGUID esz = null;
    private String fjk = null;
    private int fne = -1;
    private int afxj = 0;

    public fbx() {
        super(13833);
    }

    public int kuy() {
        return this.fne;
    }

    public void cld(int n) {
        this.fne = n;
    }

    public int krt() {
        return this.afxj;
    }

    public void avd(int n) {
        this.afxj = n;
    }

    public SFGUID auz() {
        return this.esz;
    }

    public void ahp(SFGUID sFGUID) {
        this.esz = sFGUID;
    }

    public String awc() {
        return this.fjk;
    }

    public void acy(String string) {
        this.fjk = string;
    }

    public boolean kvf() {
        return this.agqh;
    }

    public void awi(boolean bl) {
        this.agqh = bl;
    }
}

