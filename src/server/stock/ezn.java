// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.IdentityHashMap;
import spenefett.gamelogic.framework.clientcontrol.SFObjectSpaceInfoManager$SFObjectSpaceConfigType;
import spenefett.util.SFGUID;

public class ezn {
    private final HashMap fSO = (HashMap)kvs.cgz();
    private final HashMap fSP = (HashMap)kvs.cgz();

    public final kjs gB(SFGUID sFGUID) {
        assert (sFGUID.getObjectGUID() == 0);
        return (kjs)this.fSO.get(sFGUID);
    }

    public final kjs gC(SFGUID sFGUID) {
        kjs kjs2 = this.gB(sFGUID);
        if (kjs2 != null) {
            return kjs2;
        }
        kjs2 = new kjs(this, sFGUID);
        this.fSO.put(sFGUID, kjs2);
        return kjs2;
    }

    public final hmo a(cyl cyl2, SFGUID sFGUID) {
        return (hmo)cyl2.ehc.get(sFGUID);
    }

    public final hmo a(cyl cyl2, SFGUID sFGUID, SFObjectSpaceInfoManager$SFObjectSpaceConfigType sFObjectSpaceInfoManager$SFObjectSpaceConfigType) {
        hmo hmo2 = this.a(cyl2, sFGUID);
        if (hmo2 != null) {
            assert (hmo2.ipr == sFObjectSpaceInfoManager$SFObjectSpaceConfigType);
            return hmo2;
        }
        kjs kjs2 = this.gC(sFGUID);
        hmo2 = new hmo(kjs2, cyl2, sFObjectSpaceInfoManager$SFObjectSpaceConfigType);
        cyl2.ehc.put(sFGUID, hmo2);
        IdentityHashMap<cyl, hmo> identityHashMap = (IdentityHashMap<cyl, hmo>)this.fSP.get(sFGUID);
        if (identityHashMap == null) {
            identityHashMap = new IdentityHashMap<cyl, hmo>();
            this.fSP.put(sFGUID, identityHashMap);
        }
        identityHashMap.put(cyl2, hmo2);
        return hmo2;
    }

    public final IdentityHashMap gD(SFGUID sFGUID) {
        return (IdentityHashMap)this.fSP.get(sFGUID);
    }

    final void kV(int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i2 = 0; i2 < n2; ++i2) {
            stringBuilder.append("  ");
        }
        String string = stringBuilder.toString();
        dkh.c(3, "SUBS", string + "BEGIN SharedOSIByOSGUID");
        for (SFGUID sFGUID : this.fSO.keySet()) {
            dkh.c(3, "SUBS", string + "  " + sFGUID + ": " + this.fSO.get(sFGUID));
        }
        dkh.c(3, "SUBS", string + "BEGIN SubscriberOSIByOSGUID");
        for (SFGUID sFGUID : this.fSP.keySet()) {
            IdentityHashMap identityHashMap = (IdentityHashMap)this.fSP.get(sFGUID);
            dkh.c(3, "SUBS", string + "  BEGIN SubscriberOSIByOSGUID " + sFGUID);
            for (cyl cyl2 : identityHashMap.keySet()) {
                dkh.c(3, "SUBS", string + "    " + cyl2 + " -> " + identityHashMap.get(cyl2));
            }
        }
    }

    void a(hmo hmo2) {
        kjs kjs2;
        IdentityHashMap identityHashMap;
        SFGUID sFGUID = hmo2.ips.UG;
        hmo hmo3 = (hmo)hmo2.gYp.ehc.remove(sFGUID);
        if (hmo3 != hmo2) {
            dkh.c(5, "SFObjectSpaceInfoManager", "notifySubscriberOSIRefCountZero(): (SubscriberInfoByOSGUID) OSI " + hmo2 + " != " + (hmo3 == null ? "null" : hmo3) + " for " + hmo2.gYp);
        }
        if ((identityHashMap = (IdentityHashMap)this.fSP.get(sFGUID)) == null) {
            dkh.c(5, "SFObjectSpaceInfoManager", "notifySubscriberOSIRefCountZero(): OSI " + hmo2 + ": Not found in SubscriberOSIByOSGUID");
        } else {
            hmo3 = (hmo)identityHashMap.remove(hmo2.gYp);
            if (hmo3 != hmo2) {
                dkh.c(5, "SFObjectSpaceInfoManager", "notifySubscriberOSIRefCountZero(): (SubscriberOSIByOSGUID) OSI " + hmo2 + " != " + (hmo3 == null ? "null" : hmo3) + " for " + hmo2.gYp);
            }
            if (identityHashMap.isEmpty()) {
                this.fSP.remove(sFGUID);
            }
        }
        if (hmo2.ips.ipt == 0 && (kjs2 = (kjs)this.fSO.remove(sFGUID)) != hmo2.ips) {
            dkh.c(5, "SFObjectSpaceInfoManager", "notifySubscriberOSIRefCountZero(): SharedOSI " + hmo2.ips + " != " + kjs2 + " when removing " + hmo2);
        }
    }
}

