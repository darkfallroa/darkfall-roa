// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class cqx
extends SFPhysicalObject
implements cgj {
    protected Map qvl = ner.rzk();
    protected Set qvm = ner.rzl();
    protected Set qvn = ner.rzl();
    protected int qvo = Integer.MAX_VALUE;
    protected int qvp = Integer.MAX_VALUE;
    protected int qvq = -2147483647;
    private SFVector3 jmx = new SFVector3();
    private SFVector3 qvr = new SFVector3();
    private SFVector3 qvs = new SFVector3();
    protected boolean qvt = false;
    protected bbl qvu = null;

    public int bvu() {
        return -1;
    }

    public cqx(boolean bl) {
        super(bl);
    }

    public boolean awe(SFGUID sFGUID) {
        if (this.qvl.isEmpty()) {
            return false;
        }
        return this.qvl.containsKey(sFGUID);
    }

    public int gwq() {
        return this.qvl.size();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }

    public int awf(SFGUID sFGUID) {
        if (!this.awe(sFGUID)) {
            return 20;
        }
        if (this.qvl.remove(sFGUID) != null) {
            return 13;
        }
        return 21;
    }

    public void abx(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (!this.awe(sFGUID));
        sFGUID2 = sFGUID2 == null ? net.boys : sFGUID2;
        this.qvl.put(sFGUID, sFGUID2);
    }

    public boolean awg(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        return this.qvn.contains(sFGUID);
    }

    public void awh(SFGUID sFGUID) {
        assert (sFGUID != null);
        if (this.qvn.contains(sFGUID)) {
            return;
        }
        this.qvn.add(sFGUID);
    }

    public void awi(SFGUID sFGUID) {
        assert (sFGUID != null);
        if (!this.awg(sFGUID)) {
            return;
        }
        this.qvn.remove(sFGUID);
    }

    public int gwr() {
        return this.qvo;
    }

    public void bhs(int n) {
        this.qvo = n;
    }

    public boolean gws() {
        return this.qvl.size() >= this.qvo;
    }

    public boolean bht(int n) {
        return this.qvq <= n && this.qvp >= n;
    }

    public int aaa(eoj eoj2) {
        if (crb.bid(this.bvu()) && !crb.adg(this.getResourceType(), eoj2.getRaceType())) {
            return 11;
        }
        if (this.gws()) {
            return 2;
        }
        if (this.awe(eoj2.kpx())) {
            return 5;
        }
        if (!this.bht(eoj2.kpz())) {
            if (this.qvq > eoj2.kpz()) {
                return 6;
            }
            if (this.qvp < eoj2.kpz()) {
                return 7;
            }
            assert (false) : "Can not reach this code!";
        }
        if (this.qvq >= 0 && !eoj2.kqa()) {
            return 33;
        }
        return 1;
    }

    public int gwt() {
        return this.qvp;
    }

    public void bhu(int n) {
        this.qvp = n;
    }

    public int gwu() {
        return this.qvq;
    }

    public void bhv(int n) {
        this.qvq = n;
    }

    public SFVector3 gwv() {
        return this.jmx;
    }

    public void aej(SFVector3 sFVector3) {
        this.jmx = sFVector3;
    }

    public boolean gww() {
        return this.qvt;
    }

    public void aoe(boolean bl) {
        this.qvt = bl;
    }

    @Override
    public void gwm() {
        super.gwm();
        assert (this.gdz() != null);
        Map map2 = afl.acb(this.gdz().getFileName());
        assert (map2 != null);
        afk afk2 = (afk)map2.get("AttachPoint_Player_Spawn_Location");
        assert (afk2 != null);
        assert (this.gdz().gax() != null);
        this.qvr = this.gdz().gax().akc(afk2.amy());
        this.qvs = new SFVector3(this.gwv());
        this.qvs.add(this.qvr);
        bbl bbl2 = (bbl)SFGamelogicInfo.sdp().get(this.getResourceType());
        if (bbl2 == null) {
            return;
        }
        this.aaa(bbl2);
    }

    public void gwx() {
        this.gwm();
    }

    public bbl gwy() {
        return this.qvu;
    }

    public void aaa(bbl bbl2) {
        this.qvu = bbl2;
    }

    public SFVector3 gwz() {
        return this.qvs;
    }
}

