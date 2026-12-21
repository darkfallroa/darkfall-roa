// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class dbd {
    private int mnv = -1;
    private String ljs = "Name not found";
    private SFGUID dbz = null;

    public dbd() {
    }

    public dbd(int n, String string, SFGUID sFGUID) {
        this.mnv = n;
        this.ljs = string;
        this.dbz = sFGUID;
    }

    public int euu() {
        return this.mnv;
    }

    public void axh(int n) {
        this.mnv = n;
    }

    public String iad() {
        return this.ljs;
    }

    public void apq(String string) {
        this.ljs = string;
    }

    public SFGUID boo() {
        return this.dbz;
    }

    public void avt(SFGUID sFGUID) {
        this.dbz = sFGUID;
    }
}

