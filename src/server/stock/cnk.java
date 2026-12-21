// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFGUID;

public class cnk {
    private List dNS = kvs.Il(2);

    public void a(dsi dsi2) {
        if (this.dNS.contains(dsi2)) {
            dkh.c(5, "SFMultiMessageEventSink", "addEventSink() MessageEventSink was already added: " + dsi2);
            return;
        }
        this.dNS.add(dsi2);
    }

    public boolean b(dsi dsi2) {
        return this.dNS.contains(dsi2);
    }

    public boolean eG(SFGUID sFGUID) {
        int n2 = this.dNS.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            dsi dsi2 = (dsi)this.dNS.get(i2);
            if (!dsi2.fE(sFGUID)) continue;
            return true;
        }
        return false;
    }

    public List ahU() {
        return this.dNS;
    }

    public void eH(SFGUID sFGUID) {
        int n2 = this.dNS.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            dsi dsi2 = (dsi)this.dNS.get(i2);
            if (!dsi2.fE(sFGUID)) continue;
            this.dNS.remove(i2);
            return;
        }
        dkh.c(5, "SFMultiMessageEventSink", "removeEventSink() Could not find eventsink with EventListenerGUID=" + sFGUID);
    }
}

