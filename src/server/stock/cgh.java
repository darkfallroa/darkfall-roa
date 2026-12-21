// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class cgh {
    private String dCO = null;
    private String dT = null;
    private List akp = kvs.cgy();
    private List dCP = kvs.cgy();

    public String ads() {
        return this.dCO;
    }

    public void fi(String string) {
        this.dCO = string;
    }

    public String getObjectName() {
        return this.dT;
    }

    public void n(String string) {
        this.dT = string;
    }

    public List adt() {
        return this.dCP;
    }

    public void a(frs frs2) {
        this.dCP.add(frs2);
    }

    public void adu() {
        this.dCP.clear();
    }

    public void b(lzg lzg2) {
        this.akp.add(lzg2);
    }

    public List getObjects() {
        return this.akp;
    }

    public void adv() {
        this.akp.clear();
    }

    public void adw() {
        this.dCO = null;
        this.dT = null;
        this.akp.clear();
    }
}

