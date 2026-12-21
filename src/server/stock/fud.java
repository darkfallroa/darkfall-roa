// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFGUID;

public class fud
extends esw {
    private Map dbk = kvs.cgz();

    public void a(izv izv2) {
        assert (izv2 != null);
        ea ea2 = (ea)this.dbk.get(izv2.getGUID());
        if (ea2 != null) {
            dkh.c(5, "SFCityManagement", "notifyCityCreated() CityInfo for city " + izv2.getGUID() + " already exists.");
            return;
        }
        ea2 = new ea();
        ea2.gH = izv2;
        this.dbk.put(ea2.gH.getGUID(), ea2);
        dkh.c(0, "SFCityManagement", "notifyCityCreated() Created " + ea2);
    }

    public void hq(SFGUID sFGUID) {
        assert (sFGUID != null);
        ea ea2 = (ea)this.dbk.remove(sFGUID);
        if (ea2 == null) {
            dkh.c(5, "SFCityManagement", "notifyCityRemoved() Could not find cityinfo for city " + sFGUID);
            return;
        }
        dkh.c(0, "SFCityManagement", "notifyCityRemoved() Removed " + ea2);
    }
}

