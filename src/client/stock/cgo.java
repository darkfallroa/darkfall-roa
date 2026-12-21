// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFGUID;

public class cgo
extends cgf {
    private Map oyd = ner.rzk();

    public void aaa(bmg bmg2) {
        assert (bmg2 != null);
        cgn cgn2 = (cgn)this.oyd.get(bmg2.getGUID());
        if (cgn2 != null) {
            nhv.aav(5, "SFCityManagement", "notifyCityCreated() CityInfo for city " + String.valueOf(bmg2.getGUID()) + " already exists.");
            return;
        }
        cgn2 = new cgn();
        cgn2.oyc = bmg2;
        this.oyd.put(cgn2.oyc.getGUID(), cgn2);
        nhv.aav(0, "SFCityManagement", "notifyCityCreated() Created " + String.valueOf(cgn2));
    }

    public void aug(SFGUID sFGUID) {
        assert (sFGUID != null);
        cgn cgn2 = (cgn)this.oyd.remove(sFGUID);
        if (cgn2 == null) {
            nhv.aav(5, "SFCityManagement", "notifyCityRemoved() Could not find cityinfo for city " + String.valueOf(sFGUID));
            return;
        }
        nhv.aav(0, "SFCityManagement", "notifyCityRemoved() Removed " + String.valueOf(cgn2));
    }
}

