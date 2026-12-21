// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class hee {
    private jbz hVz;
    private SFGUID bia;
    private String ehT;
    long hVA;
    private boolean hVB;
    private int NodeID = -1;
    private String hVC;

    hee(jbz jbz2, SFGUID sFGUID, boolean bl2, String string, String string2) {
        this.hVz = jbz2;
        this.bia = sFGUID;
        this.hVB = bl2;
        this.hVA = 0L;
        this.ehT = string;
        this.hVC = string2;
        this.bpj();
    }

    public int getNodeID() {
        if (this.NodeID == -1) {
            this.NodeID = bvd.jE(this.bia.getObjectSpaceGUID());
        }
        return this.NodeID;
    }

    public String toString() {
        String string = "PSOGuid " + this.bia.toString() + " - InternalLogin " + this.hVB + " - LastUseTime " + this.hVA + " SessionKey " + this.ehT;
        return string;
    }

    public boolean bpg() {
        return this.hVB;
    }

    public long bph() {
        return this.hVA;
    }

    public jbz bpi() {
        return this.hVz;
    }

    public SFGUID EC() {
        return this.bia;
    }

    public String amk() {
        return this.ehT;
    }

    public void bpj() {
        this.hVz.a(this);
    }

    public String bpk() {
        return this.hVC;
    }
}

