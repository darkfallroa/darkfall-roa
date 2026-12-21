// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class ngb {
    private int NodeID = -1;
    private Map btbi = ner.rzk();
    private static int btbj = 2000;
    private static ngb btbk = null;

    private ngb() {
    }

    public static ngb sbn() {
        if (btbk == null) {
            btbk = new ngb();
        }
        return btbk;
    }

    public nga sbo() {
        SFGUID sFGUID = this.sbq();
        return this.dwy(sFGUID.getObjectSpaceGUID());
    }

    public nga sbp() {
        return this.dwy(++btbj + net.rzz());
    }

    final SFGUID sbq() {
        SFGUID sFGUID = new SFGUID(this.NodeID, ++btbj, 0);
        while (this.btbi.containsKey(sFGUID)) {
            sFGUID = new SFGUID(this.NodeID, ++btbj, 0);
        }
        return sFGUID;
    }

    public nga dwy(int n) {
        assert (this.NodeID != -1) : "NodeID is -1 !";
        return this.ajt(this.NodeID, n);
    }

    public nga ajt(int n, int n2) {
        SFGUID sFGUID = new SFGUID(n, n2, 0);
        nga nga2 = null;
        if (this.btbi.containsKey(sFGUID)) {
            return (nga)this.btbi.get(sFGUID);
        }
        nga2 = new nga(n, n2);
        this.btbi.put(nga2.sbk(), nga2);
        if (SFDarkfallConfig.saf() || SFDarkfallConfig.sag()) {
            nga2.dwx(1);
        } else if (SFDarkfallConfig.sal()) {
            nga2.dwx(2);
        } else if (SFDarkfallConfig.sah()) {
            if (n == 1024) {
                nga2.dwx(1);
            } else if (SFDarkfallConfig.dwp(n)) {
                nga2.dwx(2);
            } else if (n == 7000) {
                nga2.dwx(1);
            }
        } else {
            nga2.dwx(0);
        }
        return nga2;
    }

    boolean bnb(SFGUID sFGUID) {
        return this.btbi.remove(sFGUID) != null;
    }

    public final void dwz(int n) {
        if (this.NodeID == -1) {
            this.NodeID = n;
        } else {
            System.out.println("# ERROR # Cannot set NodeID more than once!");
        }
    }

    public final int sbr() {
        return this.NodeID;
    }
}

