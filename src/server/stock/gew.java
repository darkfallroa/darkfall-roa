// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class gew
extends esw {
    private Map hgX = kvs.cgz();

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11789: {
                this.a((dpg)sFMessageBase);
                break;
            }
            case 11790: {
                this.a((kmd)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(dpg dpg2) {
        if (dpg2.eyK == 1) {
            if (!this.hgX.containsKey(dpg2.eyJ)) {
                gms gms2 = new gms();
                gms2.fGI = dpg2.cC();
                gms2.fGJ = dpg2.aau;
                this.hgX.put(dpg2.eyJ, gms2);
            }
        } else if (dpg2.eyK == 2 && this.hgX.containsKey(dpg2.eyJ)) {
            this.hgX.remove(dpg2.eyJ);
        }
    }

    private void a(kmd kmd2) {
        if (this.hgX.containsKey(kmd2.aOf())) {
            gms gms2 = (gms)this.hgX.get(kmd2.aOf());
            if (kmd2.ccH()) {
                kmd kmd3 = (kmd)this.MessageDelegator.a(11790, kmd2.cC(), (SFGUID)gms2.fGI);
                kmd3.nm(kmd2.aOf());
                kmd3.nS(true);
                kmd3.mP(true);
                this.MessageDelegator.w(kmd3);
                return;
            }
            iaf iaf2 = (iaf)this.MessageDelegator.a(11791, this.GUID, kmd2.cC());
            iaf2.nm(kmd2.aOf());
            iaf2.jz((SFGUID)gms2.fGI);
            iaf2.jA((SFGUID)gms2.fGJ);
            this.MessageDelegator.w(iaf2);
        } else {
            iaf iaf3 = (iaf)this.MessageDelegator.a(11791, this.GUID, kmd2.cC());
            iaf3.nm(kmd2.aOf());
            iaf3.jz(bvd.cVR);
            iaf3.jA(bvd.cVR);
            this.MessageDelegator.w(iaf3);
        }
    }
}

