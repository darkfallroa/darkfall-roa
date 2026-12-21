// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class acz
extends gcu
implements lct {
    protected Map Rs = kvs.cgz();
    protected Set aif = kvs.cgA();
    protected Set aig = kvs.cgA();
    protected int aih = Integer.MAX_VALUE;
    protected int aii = Integer.MAX_VALUE;
    protected int aij = -2147483647;
    private SFVector3 aik = new SFVector3();
    private SFVector3 ail = new SFVector3();
    private SFVector3 aim = new SFVector3();
    protected boolean ain = false;
    protected ld vO = null;

    public int ta() {
        return -1;
    }

    public acz(boolean bl2) {
        super(bl2);
    }

    public boolean aQ(SFGUID sFGUID) {
        if (this.Rs.isEmpty()) {
            return false;
        }
        return this.Rs.containsKey(sFGUID);
    }

    public int tb() {
        return this.Rs.size();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }

    public int aR(SFGUID sFGUID) {
        if (!this.aQ(sFGUID)) {
            return 20;
        }
        if (this.Rs.remove(sFGUID) != null) {
            return 13;
        }
        return 21;
    }

    public void ac(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (!this.aQ(sFGUID));
        sFGUID2 = sFGUID2 == null ? bvd.cVR : sFGUID2;
        this.Rs.put(sFGUID, sFGUID2);
    }

    public boolean aW(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        return this.aig.contains(sFGUID);
    }

    public void aX(SFGUID sFGUID) {
        assert (sFGUID != null);
        if (this.aig.contains(sFGUID)) {
            return;
        }
        this.aig.add(sFGUID);
    }

    public void aY(SFGUID sFGUID) {
        assert (sFGUID != null);
        if (!this.aW(sFGUID)) {
            return;
        }
        this.aig.remove(sFGUID);
    }

    public int tc() {
        return this.aih;
    }

    public void dc(int n2) {
        this.aih = n2;
    }

    public boolean td() {
        return this.Rs.size() >= this.aih;
    }

    public boolean dd(int n2) {
        return this.aij <= n2 && this.aii >= n2;
    }

    public int a(lbp lbp2) {
        if (this.ta() == 1) {
            assert (dvy.po(this.br()));
            if (!dvy.ax(this.br(), lbp2.getRaceType())) {
                return 11;
            }
        }
        if (this.td()) {
            return 2;
        }
        if (this.aQ(lbp2.aBJ())) {
            return 5;
        }
        if (!this.dd(lbp2.aBH())) {
            if (this.aij > lbp2.aBH()) {
                return 6;
            }
            if (this.aii < lbp2.aBH()) {
                return 7;
            }
            assert (false) : "Can not reach this code!";
        }
        return 1;
    }

    public int te() {
        return this.aii;
    }

    public void de(int n2) {
        this.aii = n2;
    }

    public int tf() {
        return this.aij;
    }

    public void df(int n2) {
        this.aij = n2;
    }

    public SFVector3 tg() {
        return this.aik;
    }

    public void v(SFVector3 sFVector3) {
        this.aik = sFVector3;
    }

    public boolean th() {
        return this.ain;
    }

    public void aF(boolean bl2) {
        this.ain = bl2;
    }

    @Override
    protected void q() {
        super.q();
        assert (this.bu() != null);
        Map map2 = ezk.iG(this.bu().getFileName());
        assert (map2 != null);
        dqc dqc2 = (dqc)map2.get("AttachPoint_Player_Spawn_Location");
        assert (dqc2 != null);
        assert (this.bu().getRotation() != null);
        this.ail = this.bu().getRotation().cx(dqc2.kD());
        this.aim = new SFVector3(this.tg());
        this.aim.add(this.ail);
        ld ld2 = (ld)hsj.bwx().get(this.br());
        if (ld2 == null) {
            return;
        }
        this.a(ld2);
    }

    public void ti() {
        this.q();
    }

    public ld jE() {
        return this.vO;
    }

    public void a(ld ld2) {
        this.vO = ld2;
    }

    public SFVector3 tj() {
        return this.aim;
    }
}

