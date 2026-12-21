// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.pet.SFPetMessenger$CreateRoute;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class qbu {
    private static final Set cdjc = ner.rzn();
    private static final Set cjwb = ner.rzn();
    private static Set cdjd = ner.rzn();
    private static final Map cjyu = ner.rzk();
    private static final Set ckgm = ner.rzn();

    private qbu() {
    }

    public static synchronized void bpf(SFGUID sFGUID) {
        qbu.aby(sFGUID, false);
    }

    public static synchronized void aby(SFGUID sFGUID, boolean bl) {
        if (sFGUID == null) {
            return;
        }
        boolean bl2 = cdjc.add(sFGUID);
        if (bl) {
            cjwb.add(sFGUID);
        }
        if (bl2 || bl) {
            // empty if block
        }
    }

    public static synchronized void abm(Set set2) {
        cdjd = set2 == null ? ner.rzn() : set2;
    }

    private static synchronized Set unz() {
        return cdjd;
    }

    public static synchronized void bpg(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        cdjc.remove(sFGUID);
        cjwb.remove(sFGUID);
        Iterator iterator = cjyu.entrySet().iterator();
        while (iterator.hasNext()) {
            if (!sFGUID.equals(iterator.next().getValue())) continue;
            iterator.remove();
        }
    }

    public static synchronized void adl(SFGUID sFGUID, SFGUID sFGUID2) {
        if (sFGUID == null || sFGUID2 == null) {
            return;
        }
        cjyu.put(sFGUID, sFGUID2);
    }

    public static synchronized SFGUID btj(SFGUID sFGUID) {
        return sFGUID == null ? null : (SFGUID)cjyu.get(sFGUID);
    }

    public static synchronized SFGUID btk(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        ckgm.remove(sFGUID);
        return (SFGUID)cjyu.remove(sFGUID);
    }

    private static synchronized Set wgj() {
        Set set2 = ner.rzn();
        set2.addAll(cjwb);
        return set2;
    }

    public static synchronized void btl(SFGUID sFGUID) {
        if (sFGUID != null) {
            ckgm.add(sFGUID);
        }
    }

    public static synchronized boolean btm(SFGUID sFGUID) {
        return sFGUID != null && ckgm.contains(sFGUID);
    }

    public static synchronized SFPetMessenger$CreateRoute aae(SFVector3 sFVector3, boolean bl) {
        if (qbu.ami(sFVector3) != null) {
            return SFPetMessenger$CreateRoute.LOCAL;
        }
        if (bl && qzg.aaa(sFVector3, ahe.dhd)) {
            return SFPetMessenger$CreateRoute.RELAY;
        }
        return SFPetMessenger$CreateRoute.FALLBACK;
    }

    private static synchronized SFGUID ami(SFVector3 sFVector3) {
        return qzg.aab(sFVector3, cjwb, ahe.dhd);
    }

    private static synchronized SFGUID amj(SFVector3 sFVector3) {
        return qzg.aaa(sFVector3, cjwb, ahe.dhd);
    }

    public static synchronized SFGUID amk(SFVector3 sFVector3) {
        SFGUID sFGUID = qbu.ami(sFVector3);
        if (sFGUID != null) {
            nhv.aav(3, "SFPetMessenger", "getAINodeSystemOSGUID() owner at " + String.valueOf(sFVector3) + " -> AI node " + String.valueOf(sFGUID) + " (zone " + qzg.esz(sFGUID.getNodeID()) + " owns the owner's tile).");
            return sFGUID;
        }
        SFGUID sFGUID2 = qbu.uoa();
        if (sFGUID2 != null) {
            nhv.aav(3, "SFPetMessenger", "getAINodeSystemOSGUID() owner at " + String.valueOf(sFVector3) + " -> AI node " + String.valueOf(sFGUID2) + " (FALLBACK: none of the " + cjwb.size() + " logged-in AI node(s) owns that tile" + (ahe.dhd.isEmpty() ? "; zone table is EMPTY on this node" : "") + ").");
        }
        return sFGUID2;
    }

    public static synchronized SFGUID uoa() {
        Iterator iterator = cjwb.iterator();
        if (iterator.hasNext()) {
            return (SFGUID)iterator.next();
        }
        Iterator iterator2 = cdjc.iterator();
        if (iterator2.hasNext()) {
            return (SFGUID)iterator2.next();
        }
        return net.bowe;
    }

    public static synchronized boolean uob() {
        return qbu.uoa() != null;
    }

    private static void aaa(ekm ekm2, SFGUID sFGUID, String string, SFVector3 sFVector3, String string2, SFGUID sFGUID2) {
        qcj qcj2 = (qcj)ekm2.aap(13337, sFGUID, sFGUID2);
        qcj2.aial = sFGUID;
        qcj2.cdga = string;
        qcj2.Position = sFVector3.createCopy();
        qcj2.cdwt = string2 == null ? "" : string2;
        ekm2.abc(qcj2);
    }

    public static boolean aaa(SFGUID sFGUID, String string, SFVector3 sFVector3, ekm ekm2) {
        return qbu.aaa(sFGUID, string, sFVector3, null, ekm2);
    }

    public static boolean aaa(SFGUID sFGUID, String string, SFVector3 sFVector3, String string2, ekm ekm2) {
        if (sFGUID == null || string == null || sFVector3 == null || ekm2 == null) {
            nhv.aav(5, "SFPetMessenger", "sendPetCreate() Invalid arguments.");
            return false;
        }
        Set set2 = qbu.unz();
        SFPetMessenger$CreateRoute sFPetMessenger$CreateRoute = qbu.aae(sFVector3, !set2.isEmpty());
        if (sFPetMessenger$CreateRoute != SFPetMessenger$CreateRoute.RELAY) {
            var7_7 = qbu.amk(sFVector3);
            if (var7_7 != null) {
                qbu.aaa(ekm2, sFGUID, string, sFVector3, string2, (SFGUID)var7_7);
                qbu.adl(sFGUID, (SFGUID)var7_7);
                return true;
            }
        } else {
            var7_7 = qbu.uoa();
            if (var7_7 != null) {
                qbu.aaa(ekm2, sFGUID, string, sFVector3, string2, (SFGUID)var7_7);
                qbu.adl(sFGUID, (SFGUID)var7_7);
            }
            nhv.aav(3, "SFPetMessenger", "sendPetCreate() owner " + String.valueOf(sFGUID) + " at " + String.valueOf(sFVector3) + ": canonical owner node " + qzg.aab(sFVector3, ahe.dhd) + " is not logged in here (" + cjwb.size() + " logged-in); provisional create -> " + String.valueOf(var7_7) + " (declines unless its zone covers), relaying to " + set2.size() + " peer gamelogic node(s).");
        }
        if (set2.isEmpty()) {
            nhv.aav(5, "SFPetMessenger", "sendPetCreate() No AI node and no gamelogic peers known; cannot summon a pet.");
            return false;
        }
        for (SFGUID sFGUID2 : set2) {
            qbu.aaa(ekm2, sFGUID, string, sFVector3, string2, sFGUID2);
        }
        qbu.btl(sFGUID);
        return true;
    }

    public static boolean aab(SFGUID sFGUID, String string, SFVector3 sFVector3, String string2, ekm ekm2) {
        if (sFGUID == null || string == null || sFVector3 == null || string2 == null || ekm2 == null) {
            return false;
        }
        boolean bl = qbu.btm(sFGUID);
        SFGUID sFGUID2 = qbu.btj(sFGUID);
        Set set2 = ner.rzn();
        if (sFGUID2 != null) {
            set2.add(sFGUID2);
        } else if (!bl) {
            set2.addAll(qbu.wgj());
        }
        for (SFGUID sFGUID3 : set2) {
            qbu.aaa(ekm2, sFGUID, string, sFVector3, string2, sFGUID3);
        }
        if (bl) {
            for (SFGUID sFGUID3 : qbu.unz()) {
                qbu.aaa(ekm2, sFGUID, string, sFVector3, string2, sFGUID3);
            }
        }
        return !set2.isEmpty() || bl;
    }

    public static boolean aaa(SFGUID sFGUID, ekm ekm2) {
        Cloneable cloneable;
        Object object;
        Object object2;
        if (sFGUID == null || ekm2 == null) {
            nhv.aav(5, "SFPetMessenger", "sendPetRemove() Invalid arguments.");
            return false;
        }
        boolean bl = qbu.btm(sFGUID);
        SFGUID sFGUID2 = qbu.btk(sFGUID);
        Set set2 = ner.rzn();
        if (sFGUID2 != null) {
            set2.add(sFGUID2);
        } else if (!bl) {
            SFGUID sFGUID3;
            set2.addAll(qbu.wgj());
            if (set2.isEmpty() && (sFGUID3 = qbu.uoa()) != null) {
                set2.add(sFGUID3);
            }
        }
        boolean bl2 = false;
        if (!set2.isEmpty()) {
            object2 = set2.iterator();
            while (object2.hasNext()) {
                object = (SFGUID)object2.next();
                cloneable = (qck)ekm2.aap(13338, sFGUID, (SFGUID)object);
                ((qck)cloneable).aial = sFGUID;
                ekm2.abc((SFMessageBase)cloneable);
            }
            bl2 = true;
            if (!bl) {
                return true;
            }
        }
        if ((object2 = qbu.unz()).isEmpty()) {
            if (!bl2) {
                nhv.aav(5, "SFPetMessenger", "sendPetRemove() No AI node and no gamelogic peers known.");
            }
            return bl2;
        }
        object = object2.iterator();
        while (object.hasNext()) {
            cloneable = (SFGUID)object.next();
            qck qck2 = (qck)ekm2.aap(13338, sFGUID, (SFGUID)cloneable);
            qck2.aial = sFGUID;
            ekm2.abc(qck2);
        }
        return true;
    }

    public static boolean aaa(SFMessageBase sFMessageBase, ekm ekm2) {
        Cloneable cloneable;
        Object object;
        if (sFMessageBase == null || ekm2 == null) {
            return false;
        }
        if (sFMessageBase instanceof qcj) {
            object = (qcj)sFMessageBase;
            SFGUID sFGUID = qbu.amj(((qcj)object).Position);
            Cloneable cloneable2 = cloneable = sFGUID != null ? sFGUID : qbu.uoa();
            if (cloneable != null && !rlp.clc(((qcj)object).cdwt)) {
                qbu.adl(((qcj)object).aial, (SFGUID)cloneable);
            }
        } else {
            object = sFMessageBase instanceof qck ? qbu.btk(((qck)sFMessageBase).aial) : null;
            Cloneable cloneable3 = cloneable = object != null ? object : qbu.uoa();
        }
        if (cloneable == null) {
            return false;
        }
        sFMessageBase.bfa((SFGUID)cloneable);
        object = "";
        if (sFMessageBase instanceof qcj) {
            int n = qzg.aab(((qcj)sFMessageBase).Position, ahe.dhd);
            object = n == ((SFGUID)cloneable).getNodeID() ? " (canonical owner of the owner's tile)" : " (provisional; canonical owner is node " + n + " - it declines unless it really covers the owner)";
        }
        nhv.aav(3, "SFPetMessenger", "relayToAINode() Forwarding pet message " + sFMessageBase.kor() + " from " + String.valueOf(sFMessageBase.aej()) + " -> AI node " + String.valueOf(cloneable) + (String)object);
        ekm2.abc(sFMessageBase);
        return true;
    }
}

