// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class ebx {
    private eby ablv;
    private SFGUID ablw;
    private String ablx;
    long ably;
    private boolean ablz;
    private int NodeID = -1;
    private String ablu;

    ebx(eby eby2, SFGUID sFGUID, boolean bl, String string, String string2) {
        this.ablv = eby2;
        this.ablw = sFGUID;
        this.ablz = bl;
        this.ably = 0L;
        this.ablx = string;
        this.ablu = string2;
        this.klg();
    }

    public int getNodeID() {
        if (this.NodeID == -1) {
            this.NodeID = net.dwk(this.ablw.getObjectSpaceGUID());
        }
        return this.NodeID;
    }

    public String toString() {
        String string = "PSOGuid " + this.ablw.toString() + " - InternalLogin " + this.ablz + " - LastUseTime " + this.ably + " SessionKey " + this.ablx;
        return string;
    }

    public boolean klb() {
        return this.ablz;
    }

    public long klc() {
        return this.ably;
    }

    public eby kld() {
        return this.ablv;
    }

    public SFGUID kle() {
        return this.ablw;
    }

    public String klf() {
        return this.ablx;
    }

    public void klg() {
        this.ablv.aaa(this);
    }

    public String kkz() {
        return this.ablu;
    }
}

