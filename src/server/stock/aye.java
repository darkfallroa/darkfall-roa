// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.SFStateObjectManager$DumpTypes;
import spenefett.util.SFGUID;

public class aye {
    private final Map bpt;
    private final Map bpu;
    private Map bpv = kvs.cgz();
    private Map bpw = kvs.cgz();

    public aye() {
        this.bpt = kvs.cgz();
        this.bpu = kvs.cgz();
    }

    public final Map Gz() {
        return this.bpt;
    }

    public final void cl(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c(5, "SFStateObjectManager", "dumpStateObjectState() ObjectGUID is null.");
            return;
        }
        gct gct2 = this.cn(sFGUID);
        if (gct2 == null) {
            dkh.c(5, "SFStateObjectManager", "dumpStateObjectState() Could not find stateobject " + sFGUID);
            return;
        }
        dkh.c(3, "SFStateObjectManager", "dumpStateObjectState() #####################################");
        dkh.c(3, "SFStateObjectManager", "dumpStateObjectState()           STATEOBJECT STATE          ");
        dkh.c(3, "SFStateObjectManager", "dumpStateObjectState() #####################################");
        gct2.BL();
        dkh.c(3, "SFStateObjectManager", "dumpStateObjectState() ");
        dkh.c(3, "SFStateObjectManager", "dumpStateObjectState() ########    DUMP FINISHED    ########");
    }

    public final void GA() {
        dkh.c(3, "SFStateObjectManager", "dumpStateObjectsWithSuppressedPropertyIDs() #######################################");
        dkh.c(3, "SFStateObjectManager", "dumpStateObjectsWithSuppressedPropertyIDs()      SUPPRESSED UPDATE PROPERTYIDS     ");
        dkh.c(3, "SFStateObjectManager", "dumpStateObjectsWithSuppressedPropertyIDs() #######################################");
        Iterator iterator = this.bpt.values().iterator();
        while (iterator.hasNext()) {
            this.a(SFStateObjectManager$DumpTypes.SUPPRESSED_UPDATE_PROPERTY_IDS, (Map)iterator.next());
        }
        dkh.c(3, "SFStateObjectManager", "dumpStateObjectsWithSuppressedPropertyIDs() ########    DUMP FINISHED    ########");
    }

    private void a(SFStateObjectManager$DumpTypes sFStateObjectManager$DumpTypes, Map map2) {
        assert (sFStateObjectManager$DumpTypes != null);
        assert (map2 != null);
        switch (sFStateObjectManager$DumpTypes) {
            case SUPPRESSED_UPDATE_PROPERTY_IDS: {
                for (gct gct2 : map2.values()) {
                    if (gct2.baQ() == null) continue;
                    dkh.c(1, "", "  Suppressed update propertyIDs for " + gct2.getGUID() + " of type " + (Object)((Object)gct2.baN()));
                    int n2 = 0;
                    Iterator iterator = gct2.baQ().iterator();
                    while (iterator.hasNext()) {
                        int n3 = (Integer)iterator.next();
                        dkh.c(0, "", "(" + n2 + ") " + gct2.av(n3) + " PropertyID=" + n3);
                        ++n2;
                    }
                }
                break;
            }
            default: {
                dkh.c(5, "SFStateObjectManager", "dump() Invalid dumptype provided: " + (Object)((Object)sFStateObjectManager$DumpTypes));
                return;
            }
        }
    }

    public final boolean e(gct gct2) {
        if (gct2 == null) {
            dkh.c(5, "SFStateObjectManager", "addStateObject() StateObject is null.");
            return false;
        }
        assert (!(gct2 instanceof lzu));
        SFGUID sFGUID = gct2.getGUID().getOSGUID();
        Map map2 = (Map)this.bpt.get(sFGUID);
        if (map2 == null) {
            map2 = kvs.cgz();
            this.bpt.put(sFGUID, map2);
        } else if (map2.containsKey(gct2.getGUID())) {
            dkh.c(5, "SFStateObjectManager", "addStateObject() StateObject " + gct2.getGUID() + " already exists.");
            return false;
        }
        map2.put(gct2.getGUID(), gct2);
        return true;
    }

    public final boolean cm(SFGUID sFGUID) {
        return this.cn(sFGUID) != null;
    }

    public final gct cn(SFGUID sFGUID) {
        Map map2 = this.co(sFGUID);
        if (map2 == null) {
            return null;
        }
        return (gct)map2.get(sFGUID);
    }

    public final Map co(SFGUID sFGUID) {
        if (sFGUID.getObjectGUID() == 0) {
            return (Map)this.bpt.get(sFGUID);
        }
        return (Map)this.bpt.get(sFGUID.getOSGUID());
    }

    public final gct cp(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c(5, "SFStateObjectManager", "removeStateObject() ObjectGUID is null.");
            return null;
        }
        SFGUID sFGUID2 = sFGUID.getOSGUID();
        Map map2 = (Map)this.bpt.get(sFGUID2);
        if (map2 == null) {
            dkh.c(5, "SFStateObjectManager", "removeStateObject() Could not find stateobjectmap for " + sFGUID);
            return null;
        }
        gct gct2 = (gct)map2.remove(sFGUID);
        if (gct2 == null) {
            dkh.c(5, "SFStateObjectManager", "removeStateObject() Could not find stateobject " + sFGUID);
            return null;
        }
        if (map2.isEmpty()) {
            this.bpt.remove(sFGUID2);
        }
        return gct2;
    }

    public final boolean a(lzu lzu2) {
        List list;
        if (lzu2 == null) {
            dkh.c(5, "SFStateObjectManager", "addRelationStateObject() StateObject is null.");
            return false;
        }
        SFGUID sFGUID = lzu2.getGUID().getOSGUID();
        Map map2 = (Map)this.bpu.get(sFGUID);
        if (map2 == null) {
            map2 = kvs.cgz();
            this.bpu.put(sFGUID, map2);
        } else if (map2.containsKey(lzu2.getGUID())) {
            dkh.c(5, "SFStateObjectManager", "addRelationStateObject() StateObject " + lzu2.getGUID() + " already exists.");
            return false;
        }
        List list2 = this.cu(lzu2.rG());
        if (list2 != null) {
            if (list2.contains(lzu2.getGUID())) {
                dkh.c(5, "SFStateObjectManager", "addRelationStateObject() RelationGUID " + lzu2.getGUID() + " already exists in startpoint relationlist.");
                return false;
            }
        } else {
            list2 = kvs.Il(2);
            this.bpv.put(lzu2.rG(), list2);
        }
        if ((list = this.cr(lzu2.rH())) != null) {
            if (list.contains(lzu2.getGUID())) {
                dkh.c(5, "SFStateObjectManager", "addRelationStateObject() RelationGUID " + lzu2.getGUID() + " already exists in endpoint relationlist.");
                return false;
            }
        } else {
            list = kvs.Il(2);
            this.bpw.put(lzu2.rH(), list);
        }
        map2.put(lzu2.getGUID(), lzu2);
        list2.add(lzu2.getGUID());
        list.add(lzu2.getGUID());
        return true;
    }

    public final boolean cq(SFGUID sFGUID) {
        return this.cs(sFGUID) != null;
    }

    public final List cr(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c(5, "SFStateObjectManager", "getEndPointRelations() ObjectGUID is null.");
            return null;
        }
        return (List)this.bpw.get(sFGUID);
    }

    public final lzu cs(SFGUID sFGUID) {
        Map map2 = this.ct(sFGUID);
        if (map2 == null) {
            return null;
        }
        return (lzu)map2.get(sFGUID);
    }

    public final Map ct(SFGUID sFGUID) {
        if (sFGUID.getObjectGUID() == 0) {
            return (Map)this.bpu.get(sFGUID);
        }
        return (Map)this.bpu.get(sFGUID.getOSGUID());
    }

    public final List cu(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c(5, "SFStateObjectManager", "getStartPointRelations() ObjectGUID is null.");
            return null;
        }
        return (List)this.bpv.get(sFGUID);
    }

    public final void b(lzu lzu2) {
        Object object;
        if (lzu2 == null) {
            dkh.c(5, "SFStateObjectManager", "removeRelationStateObject() StateObject is null.");
            return;
        }
        SFGUID sFGUID = lzu2.getGUID().getOSGUID();
        Map map2 = (Map)this.bpu.get(sFGUID);
        if (map2 == null) {
            dkh.c(5, "SFStateObjectManager", "removeRelationStateObject() Could not find stateobjectmap for " + lzu2.getGUID());
        } else {
            object = (lzu)map2.remove(lzu2.getGUID());
            if (object == null) {
                dkh.c(5, "SFStateObjectManager", "removeRelationStateObject() Could not find stateobject " + lzu2.getGUID());
            }
            if (map2.isEmpty()) {
                this.bpu.remove(sFGUID);
            }
        }
        object = this.cu(lzu2.rG());
        if (object == null) {
            dkh.c(5, "SFStateObjectManager", "removeRelationStateObject() Could not find startpoint relationlist for " + lzu2);
        } else {
            if (!object.remove(lzu2.getGUID())) {
                dkh.c(5, "SFStateObjectManager", "removeRelationStateObject() Could not find relation " + lzu2.getGUID() + " in startpoint relationlist for " + lzu2);
            }
            if (object.isEmpty()) {
                this.bpv.remove(lzu2.rG());
            }
        }
        object = this.cr(lzu2.rH());
        if (object == null) {
            dkh.c(5, "SFStateObjectManager", "removeRelationStateObject() Could not find endpoint relationlist for " + lzu2);
        } else {
            if (!object.remove(lzu2.getGUID())) {
                dkh.c(5, "SFStateObjectManager", "removeRelationStateObject() Could not find relation " + lzu2.getGUID() + " in endpoint relationlist for " + lzu2);
            }
            if (object.isEmpty()) {
                this.bpw.remove(lzu2.rH());
            }
        }
    }
}

