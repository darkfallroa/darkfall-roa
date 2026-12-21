// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class hhm
implements nda {
    private int akxh;
    private final int cqzk = 48575;
    private int cqzl;
    static final /* synthetic */ boolean akxi;
    final /* synthetic */ hhd akxj;

    hhm(hhd hhd2) {
        this.akxj = hhd2;
    }

    @Override
    public final SFGUID lwl() {
        if (!akxi && !this.akxj.Initialized) {
            throw new AssertionError();
        }
        if (this.akxj.akvq.sbm() >= 48575) {
            if (this.cqzl++ == 0) {
                nhv.aav(4, "SFGuiModule", "GUI GUID range is full (48575 in use): new GUI objects get no GUID from now on");
            }
            return null;
        }
        SFGUID sFGUID = this.akxj.akvq.kbu();
        if (sFGUID == null) {
            ++this.cqzl;
            return null;
        }
        if (!akxi && sFGUID == null) {
            throw new AssertionError();
        }
        if (!akxi && sFGUID.getNodeID() != net.bpct.getNodeID()) {
            throw new AssertionError(sFGUID);
        }
        if (!akxi && sFGUID.getObjectSpaceGUID() != net.bpct.getObjectSpaceGUID()) {
            throw new AssertionError(sFGUID);
        }
        ++this.akxh;
        return sFGUID;
    }

    @Override
    public final void bjy(SFGUID sFGUID) {
        if (!akxi && !this.akxj.Initialized) {
            throw new AssertionError();
        }
        if (!akxi && sFGUID == null) {
            throw new AssertionError();
        }
        if (sFGUID == null) {
            return;
        }
        if (!akxi && sFGUID.getNodeID() != net.bpct.getNodeID()) {
            throw new AssertionError();
        }
        if (!akxi && sFGUID.getObjectSpaceGUID() != net.bpct.getObjectSpaceGUID()) {
            throw new AssertionError();
        }
        this.akxj.akvq.bna(sFGUID);
        if (!akxi && this.akxj.akvq.blo(sFGUID)) {
            throw new AssertionError();
        }
        --this.akxh;
    }

    @Override
    public final int lwm() {
        if (!akxi && !this.akxj.Initialized) {
            throw new AssertionError();
        }
        return this.akxh;
    }

    static {
        akxi = !hhd.class.desiredAssertionStatus();
    }
}

