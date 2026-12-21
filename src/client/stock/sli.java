// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class sli
implements ndk {
    final /* synthetic */ sla cwwj;

    sli(sla sla2) {
        this.cwwj = sla2;
    }

    @Override
    public void observeEvent() {
        kdw kdw2 = this.cwwj.cwvb;
        int n = this.cwwj.cwvc;
        this.cwwj.cwvb = null;
        this.cwwj.cwvc = 0;
        if (kdw2 == null || n == 0) {
            return;
        }
        kup kup2 = (kup)kdw2.pcu();
        SFGUID sFGUID = this.cwwj.ypv();
        if (kup2 != null && kup2.poq() == sla.cwuw && sFGUID == null) {
            this.cwwj.cro("[Slayer] Hand in at a board or Slayer Master.");
        } else if (kup2 != null && kup2.poq() == sla.cwuw) {
            this.cwwj.lyu().aofz.aas(sFGUID, 14, n);
        }
    }
}

