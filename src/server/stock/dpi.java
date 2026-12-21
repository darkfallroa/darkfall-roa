// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;

public class dpi
extends hog {
    private Map aaT = kvs.cgz();
    private Set eyL = kvs.cgA();
    private Map cRn = kvs.cgz();
    private static final boolean eyM = true;

    SFGUID a(bxv bxv2) {
        if (bxv2.getGUID() != null) {
            dkh.c(5, "SFGUIEngineObjectManager", "registerObject(): Object already registered: " + bxv2);
            assert (false);
            return bxv2.GUID;
        }
        SFGUID sFGUID = this.MessageDelegator.DT();
        this.aaT.put(sFGUID, bxv2);
        bxv2.deJ = false;
        return sFGUID;
    }

    void b(bxv bxv2) {
        if (bxv2.getGUID() == null) {
            dkh.c(5, "SFGUIEngineObjectManager", "unregisterObject(): Object not registered: " + bxv2);
            assert (false);
            return;
        }
        bxv bxv3 = (bxv)this.aaT.remove(bxv2.getGUID());
        if (bxv3 != bxv2) {
            dkh.c(5, "SFGUIEngineObjectManager", "unregisterObject(): Internal error. O: " + bxv3 + " Object: " + bxv2);
            assert (false);
            return;
        }
        this.eyL.remove(bxv3);
        this.d(bxv3);
    }

    final void c(bxv bxv2) {
        if (bxv2.getGUID() == null) {
            return;
        }
        this.eyL.add(bxv2);
    }

    public final void cY() {
        this.asg();
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 256: {
                this.c((ny)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private final void c(ny ny2) {
        cld cld2 = (cld)this.cRn.remove(ny2.pt);
        if (cld2 == null) {
            dkh.c(5, "SFGUIEngineObjectManager", "receive2DResponse(): No pending request for " + ny2);
            assert (false);
        } else {
            return;
        }
        if (ny2.cW != 0) {
            dkh.c(5, "SFGUIEngineObjectManager", "receive2DResponse(): Error: " + ny2);
        }
    }

    private final void d(bxv bxv2) {
        if (bxv2 instanceof gcp) {
            this.a((gcp)bxv2);
        } else if (bxv2 instanceof eir) {
            this.a((eir)bxv2);
        } else {
            dkh.c(5, "SFGUIEngineObjectManager", "sendDeleteRequest(): Unhandled class " + bxv2);
        }
        bxv2.deJ = false;
    }

    private final void a(gcp gcp2) {
        gsw gsw2 = (gsw)this.MessageDelegator.ef(259);
        gsw2.ada = this.getGUID();
        gsw2.bT = gcp2.getGUID();
        gsw2.hEY = 2;
        gsw2.awP = true;
        gsw2.jse = true;
        this.cRn.put(gsw2.getGUID(), gsw2);
        this.MessageDelegator.a(gsw2);
    }

    private final void a(eir eir2) {
        eep eep2 = (eep)this.MessageDelegator.ef(257);
        eep2.ada = this.getGUID();
        eep2.bT = eir2.getGUID();
        eep2.bsG = 2048;
        eep2.awP = true;
        eep2.jse = true;
        this.cRn.put(eep2.getGUID(), eep2);
        this.MessageDelegator.a(eep2);
    }

    private final void asg() {
        if (this.eyL.isEmpty()) {
            return;
        }
        Iterator iterator = this.eyL.iterator();
        while (iterator.hasNext()) {
            bxv bxv2 = (bxv)iterator.next();
            if (!bxv2.Za()) continue;
            this.e(bxv2);
            iterator.remove();
        }
    }

    private final void e(bxv bxv2) {
        if (bxv2 instanceof gcp) {
            this.b((gcp)bxv2);
        } else if (bxv2 instanceof eir) {
            this.b((eir)bxv2);
        } else {
            dkh.c(5, "SFGUIEngineObjectManager", "commitObjectChanges(): Unhandled class " + bxv2);
            assert (false);
        }
    }

    private final void b(gcp gcp2) {
        gsw gsw2 = (gsw)this.MessageDelegator.ef(259);
        gsw2.hEY = 0;
        gsw2.ada = this.getGUID();
        gsw2.bT = gcp2.getGUID();
        gsw2.awP = true;
        gsw2.jse = true;
        gcp2.a(gsw2);
        if (!gcp2.deJ) {
            gsw2.hEY |= 1;
            gcp2.deJ = true;
        }
        gcp2.YW();
        this.cRn.put(gsw2.getGUID(), gsw2);
        this.MessageDelegator.a(gsw2);
    }

    private final void b(eir eir2) {
        eep eep2 = (eep)this.MessageDelegator.ef(257);
        eep2.bsG = 0;
        eep2.ada = this.getGUID();
        eep2.bT = eir2.getGUID();
        eep2.awP = true;
        eep2.jse = true;
        eir2.b(eep2);
        if (!eir2.deJ) {
            eep2.bsG = 1;
            eir2.deJ = true;
        }
        eir2.YW();
        this.cRn.put(eep2.getGUID(), eep2);
        this.MessageDelegator.a(eep2);
    }
}

