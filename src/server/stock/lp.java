// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFGUID;

public class lp {
    private int NodeID = -1;
    private Map se = kvs.cgz();
    private static int sf = 2000;
    private static lp sg = null;

    private lp() {
    }

    public static lp hR() {
        if (sg == null) {
            sg = new lp();
        }
        return sg;
    }

    public fro hS() {
        SFGUID sFGUID = this.hU();
        return this.aO(sFGUID.getObjectSpaceGUID());
    }

    public fro hT() {
        return this.aO(++sf + bvd.Xs());
    }

    final SFGUID hU() {
        SFGUID sFGUID = new SFGUID(this.NodeID, ++sf, 0);
        while (this.se.containsKey(sFGUID)) {
            sFGUID = new SFGUID(this.NodeID, ++sf, 0);
        }
        return sFGUID;
    }

    public fro aO(int n2) {
        assert (this.NodeID != -1) : "NodeID is -1 !";
        return this.i(this.NodeID, n2);
    }

    public fro i(int n2, int n3) {
        SFGUID sFGUID = new SFGUID(n2, n3, 0);
        fro fro2 = null;
        if (this.se.containsKey(sFGUID)) {
            return (fro)this.se.get(sFGUID);
        }
        fro2 = new fro(n2, n3);
        this.se.put(fro2.aVS(), fro2);
        if (hip.bqy() || hip.bqz()) {
            fro2.initialize(1);
        } else if (hip.bqD()) {
            fro2.initialize(2);
        } else if (hip.bqA()) {
            if (n2 == 1024) {
                fro2.initialize(1);
            } else if (hip.zl(n2)) {
                fro2.initialize(2);
            } else if (n2 == 7000) {
                fro2.initialize(1);
            }
        } else {
            fro2.initialize(0);
        }
        return fro2;
    }

    boolean B(SFGUID sFGUID) {
        return this.se.remove(sFGUID) != null;
    }

    public final void setNodeID(int n2) {
        if (this.NodeID == -1) {
            this.NodeID = n2;
        } else {
            System.out.println("# ERROR # Cannot set NodeID more than once!");
        }
    }

    public final int getNodeID() {
        return this.NodeID;
    }
}

