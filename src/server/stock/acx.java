// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.util.SFGUID;

public class acx
implements Cloneable {
    private static final boolean bX = false;
    private Map ahT = kvs.cgz();
    private List ahU;
    private exv MessageDelegator;
    private SFGUID ahV;
    private SFGUID ahW;
    private cuh ahX;
    private String Filename = null;
    private igg ahY = null;

    public acx() {
        if (hip.iep) {
            this.ahU = kvs.cgy();
        }
        kn.gV().a(this);
    }

    public void a(cuh cuh2) {
        if (this.ahT.containsKey(cuh2.Lv())) {
            dkh.c(4, this.getClass().getName(), "DistanceTimer for this AnimationSet already registered. Overwriting!");
            if (hip.iep) {
                cuh cuh3 = (cuh)this.ahT.get(cuh2.Lv());
                this.ahU.remove(cuh3);
            }
        }
        this.ahT.put(cuh2.Lv(), cuh2);
        if (hip.iep) {
            this.ahU.add(cuh2);
        }
    }

    public void b(cuh cuh2) {
        Object v2 = this.ahT.remove(cuh2.Lv());
        if (hip.iep) {
            this.ahU.remove(cuh2);
        }
        if (v2 == null) {
            dkh.c(4, "SFAnimationDistanceTimerManager.unregisterDistanceTimer()", "DistanceTimer not found! Could not unregister DistanceTimer: " + cuh2);
        }
    }

    public boolean bA(String string) {
        assert (this.MessageDelegator != null) : "No MessageDelegator!";
        assert (this.ahV != null) : "No AnimationGUID!";
        boolean bl2 = false;
        if (this.ahX != null && string.equals(this.ahX.Lv())) {
            return true;
        }
        cuh cuh2 = (cuh)this.ahT.get(string);
        int n2 = 0;
        if (cuh2 != null) {
            if (this.ahW == null) {
                this.ahW = this.MessageDelegator.DT();
                n2 = 1;
            } else {
                n2 = 312;
            }
            try {
                this.ahX = (cuh)cuh2.clone();
            }
            catch (CloneNotSupportedException cloneNotSupportedException) {
                dkh.c(5, this.getClass().getName(), "activateDistanceTimer() : Omg. Could not clone DistanceTimer ->\n");
                cloneNotSupportedException.printStackTrace();
            }
            bbr bbr2 = (bbr)this.MessageDelegator.ef(3079);
            bbr2.gO(n2);
            bbr2.gP(cuh2.Ib());
            bbr2.c(this.ahV);
            bbr2.i(this.ahV);
            bbr2.cy(this.ahW);
            bbr2.I(cuh2.Id());
            bbr2.setSetName(cuh2.Lv());
            bbr2.setActive(true);
            bbr2.ca(true);
            bbr2.mP(true);
            this.MessageDelegator.a(bbr2);
            bl2 = true;
        } else if (this.ahW != null) {
            this.sU();
        }
        return bl2;
    }

    public void sU() {
        if (this.ahW != null) {
            int n2 = 8;
            bbr bbr2 = (bbr)this.MessageDelegator.ef(3079);
            bbr2.gO(n2);
            bbr2.c(this.ahV);
            bbr2.i(this.ahV);
            bbr2.cy(this.ahW);
            bbr2.setActive(false);
            bbr2.mP(true);
            this.MessageDelegator.a(bbr2);
            this.ahX = null;
        }
    }

    private void sV() {
        if (this.ahW != null) {
            int n2 = 4;
            bbr bbr2 = (bbr)this.MessageDelegator.ef(3079);
            bbr2.gO(n2);
            bbr2.c(this.ahV);
            bbr2.i(this.ahV);
            bbr2.cy(this.ahW);
            bbr2.setActive(false);
            bbr2.mP(true);
            this.MessageDelegator.a(bbr2);
            this.ahX = null;
        }
    }

    public boolean sW() {
        return this.ahX != null;
    }

    public String toString() {
        return "SFAnimationDistanceTimerManager: NrOf Registered Timers: " + this.ahT.size();
    }

    public void setMessageDelegator(exv exv2) {
        this.MessageDelegator = exv2;
    }

    public void aP(SFGUID sFGUID) {
        this.ahV = sFGUID;
    }

    public String ms() {
        return this.Filename;
    }

    public void aL(String string) {
        this.Filename = string;
    }

    public List sX() {
        return this.ahU;
    }

    public final Object clone() {
        acx acx2 = (acx)super.clone();
        if (hip.iep) {
            acx2.ahU = this.n(this.ahU);
        }
        acx2.ahT = this.b(this.ahT);
        if (this.ahX != null) {
            acx2.ahX = (cuh)this.ahX.clone();
        }
        return acx2;
    }

    private List n(List list) {
        ArrayList arrayList = kvs.cgy();
        cuh cuh2 = null;
        for (cuh cuh3 : list) {
            try {
                cuh2 = (cuh)cuh3.clone();
            }
            catch (CloneNotSupportedException cloneNotSupportedException) {
                dkh.c(5, this.getClass().getName(), "CloneArrayList() : Clone Not supported for Object [" + cuh3 + "]");
            }
            arrayList.add(cuh2);
        }
        return arrayList;
    }

    private Map b(Map map2) {
        Map map3 = kvs.cgz();
        cuh cuh2 = null;
        for (cuh cuh3 : map2.values()) {
            try {
                cuh2 = (cuh)cuh3.clone();
            }
            catch (CloneNotSupportedException cloneNotSupportedException) {
                dkh.c(5, this.getClass().getName(), "CloneArrayList() : Clone Not supported for Object [" + cuh3 + "]");
                throw new haf(cloneNotSupportedException);
            }
            map3.put(cuh2.Lv(), cuh2);
        }
        return map3;
    }

    public igg sY() {
        return this.ahY;
    }

    public Map sZ() {
        return this.ahT;
    }

    public void c(igg igg2) {
        this.ahY = igg2;
    }

    public void cleanUp() {
        this.sV();
        kn.gV().b(this);
        this.ahY = null;
    }
}

