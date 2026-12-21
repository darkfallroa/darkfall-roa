// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol;

import java.util.HashMap;
import java.util.IdentityHashMap;
import spenefett.gamelogic.framework.clientcontrol.SFObjectSpaceInfoManager$SFObjectSpaceConfigType;
import spenefett.util.SFGUID;

public class SFObjectSpaceInfoManager {
    private final HashMap dpp = (HashMap)ner.rzk();
    private final HashMap dpq = (HashMap)ner.rzk();

    public final ajw adj(SFGUID sFGUID) {
        assert (sFGUID.getObjectGUID() == 0);
        return (ajw)this.dpp.get(sFGUID);
    }

    public final ajw adk(SFGUID sFGUID) {
        ajw ajw2 = this.adj(sFGUID);
        if (ajw2 != null) {
            return ajw2;
        }
        ajw2 = new ajw(this, sFGUID);
        this.dpp.put(sFGUID, ajw2);
        return ajw2;
    }

    public final aki aaa(akh akh2, SFGUID sFGUID) {
        return (aki)akh2.ejn.get(sFGUID);
    }

    public final aki aaa(akh akh2, SFGUID sFGUID, SFObjectSpaceInfoManager$SFObjectSpaceConfigType sFObjectSpaceInfoManager$SFObjectSpaceConfigType) {
        aki aki2 = this.aaa(akh2, sFGUID);
        if (aki2 != null) {
            assert (aki2.ejp == sFObjectSpaceInfoManager$SFObjectSpaceConfigType);
            return aki2;
        }
        ajw ajw2 = this.adk(sFGUID);
        aki2 = new aki(ajw2, akh2, sFObjectSpaceInfoManager$SFObjectSpaceConfigType);
        akh2.ejn.put(sFGUID, aki2);
        IdentityHashMap<akh, aki> identityHashMap = (IdentityHashMap<akh, aki>)this.dpq.get(sFGUID);
        if (identityHashMap == null) {
            identityHashMap = new IdentityHashMap<akh, aki>();
            this.dpq.put(sFGUID, identityHashMap);
        }
        identityHashMap.put(akh2, aki2);
        return aki2;
    }

    public final IdentityHashMap adl(SFGUID sFGUID) {
        return (IdentityHashMap)this.dpq.get(sFGUID);
    }

    public final void aga(int n) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < n; ++i) {
            stringBuilder.append("  ");
        }
        String string = stringBuilder.toString();
        nhv.aav(3, "SUBS", string + "BEGIN SharedOSIByOSGUID");
        for (SFGUID sFGUID : this.dpp.keySet()) {
            nhv.aav(3, "SUBS", string + "  " + String.valueOf(sFGUID) + ": " + String.valueOf(this.dpp.get(sFGUID)));
        }
        nhv.aav(3, "SUBS", string + "BEGIN SubscriberOSIByOSGUID");
        for (SFGUID sFGUID : this.dpq.keySet()) {
            IdentityHashMap identityHashMap = (IdentityHashMap)this.dpq.get(sFGUID);
            nhv.aav(3, "SUBS", string + "  BEGIN SubscriberOSIByOSGUID " + String.valueOf(sFGUID));
            for (akh akh2 : identityHashMap.keySet()) {
                nhv.aav(3, "SUBS", string + "    " + String.valueOf(akh2) + " -> " + String.valueOf(identityHashMap.get(akh2)));
            }
        }
    }

    public void aaa(aki aki2) {
        ajw ajw2;
        IdentityHashMap identityHashMap;
        SFGUID sFGUID = aki2.ejq.ehj;
        aki aki3 = (aki)aki2.ejr.ejn.remove(sFGUID);
        if (aki3 != aki2) {
            nhv.aav(5, "SFObjectSpaceInfoManager", "notifySubscriberOSIRefCountZero(): (SubscriberInfoByOSGUID) OSI " + String.valueOf(aki2) + " != " + String.valueOf(aki3 == null ? "null" : aki3) + " for " + String.valueOf(aki2.ejr));
        }
        if ((identityHashMap = (IdentityHashMap)this.dpq.get(sFGUID)) == null) {
            nhv.aav(5, "SFObjectSpaceInfoManager", "notifySubscriberOSIRefCountZero(): OSI " + String.valueOf(aki2) + ": Not found in SubscriberOSIByOSGUID");
        } else {
            aki3 = (aki)identityHashMap.remove(aki2.ejr);
            if (aki3 != aki2) {
                nhv.aav(5, "SFObjectSpaceInfoManager", "notifySubscriberOSIRefCountZero(): (SubscriberOSIByOSGUID) OSI " + String.valueOf(aki2) + " != " + String.valueOf(aki3 == null ? "null" : aki3) + " for " + String.valueOf(aki2.ejr));
            }
            if (identityHashMap.isEmpty()) {
                this.dpq.remove(sFGUID);
            }
        }
        if (aki2.ejq.dcd == 0 && (ajw2 = (ajw)this.dpp.remove(sFGUID)) != aki2.ejq) {
            nhv.aav(5, "SFObjectSpaceInfoManager", "notifySubscriberOSIRefCountZero(): SharedOSI " + String.valueOf(aki2.ejq) + " != " + String.valueOf(ajw2) + " when removing " + String.valueOf(aki2));
        }
    }
}

