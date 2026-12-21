// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.SFStateObjectManager$DumpTypes;
import spenefett.util.SFGUID;

public class SFStateObjectManager {
    private final Map eie;
    private final Map eif;
    private Map eig = ner.rzk();
    private Map eih = ner.rzk();

    public SFStateObjectManager() {
        this.eie = ner.rzk();
        this.eif = ner.rzk();
    }

    public final Map bgb() {
        return this.eie;
    }

    public final void aer(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.aav(5, "SFStateObjectManager", "dumpStateObjectState() ObjectGUID is null.");
            return;
        }
        awk awk2 = this.aet(sFGUID);
        if (awk2 == null) {
            nhv.aav(5, "SFStateObjectManager", "dumpStateObjectState() Could not find stateobject " + String.valueOf(sFGUID));
            return;
        }
        nhv.aav(3, "SFStateObjectManager", "dumpStateObjectState() #####################################");
        nhv.aav(3, "SFStateObjectManager", "dumpStateObjectState()           STATEOBJECT STATE          ");
        nhv.aav(3, "SFStateObjectManager", "dumpStateObjectState() #####################################");
        awk2.apu();
        nhv.aav(3, "SFStateObjectManager", "dumpStateObjectState() ");
        nhv.aav(3, "SFStateObjectManager", "dumpStateObjectState() ########    DUMP FINISHED    ########");
    }

    public final void bgc() {
        nhv.aav(3, "SFStateObjectManager", "dumpStateObjectsWithSuppressedPropertyIDs() #######################################");
        nhv.aav(3, "SFStateObjectManager", "dumpStateObjectsWithSuppressedPropertyIDs()      SUPPRESSED UPDATE PROPERTYIDS     ");
        nhv.aav(3, "SFStateObjectManager", "dumpStateObjectsWithSuppressedPropertyIDs() #######################################");
        Iterator iterator = this.eie.values().iterator();
        while (iterator.hasNext()) {
            this.aaa(SFStateObjectManager$DumpTypes.SUPPRESSED_UPDATE_PROPERTY_IDS, (Map)iterator.next());
        }
        nhv.aav(3, "SFStateObjectManager", "dumpStateObjectsWithSuppressedPropertyIDs() ########    DUMP FINISHED    ########");
    }

    private void aaa(SFStateObjectManager$DumpTypes sFStateObjectManager$DumpTypes, Map map2) {
        assert (sFStateObjectManager$DumpTypes != null);
        assert (map2 != null);
        switch (sFStateObjectManager$DumpTypes.ordinal()) {
            case 0: {
                for (awk awk2 : map2.values()) {
                    if (awk2.ccm() == null) continue;
                    nhv.aav(1, "", "  Suppressed update propertyIDs for " + String.valueOf(awk2.cci()) + " of type " + String.valueOf((Object)awk2.ccg()));
                    int n = 0;
                    Iterator iterator = awk2.ccm().iterator();
                    while (iterator.hasNext()) {
                        int n2 = (Integer)iterator.next();
                        nhv.aav(0, "", "(" + n + ") " + awk2.ald(n2) + " PropertyID=" + n2);
                        ++n;
                    }
                }
                break;
            }
            default: {
                nhv.aav(5, "SFStateObjectManager", "dump() Invalid dumptype provided: " + String.valueOf((Object)sFStateObjectManager$DumpTypes));
                return;
            }
        }
    }

    public final boolean aaa(awk awk2) {
        if (awk2 == null) {
            nhv.aav(5, "SFStateObjectManager", "addStateObject() StateObject is null.");
            return false;
        }
        assert (!(awk2 instanceof awc));
        SFGUID sFGUID = awk2.cci().getOSGUID();
        Map map2 = (Map)this.eie.get(sFGUID);
        if (map2 == null) {
            map2 = ner.rzk();
            this.eie.put(sFGUID, map2);
        } else if (map2.containsKey(awk2.cci())) {
            nhv.aav(5, "SFStateObjectManager", "addStateObject() StateObject " + String.valueOf(awk2.cci()) + " already exists.");
            return false;
        }
        map2.put(awk2.cci(), awk2);
        return true;
    }

    public final boolean aes(SFGUID sFGUID) {
        return this.aet(sFGUID) != null;
    }

    public final awk aet(SFGUID sFGUID) {
        Map map2 = this.aeu(sFGUID);
        if (map2 == null) {
            return null;
        }
        return (awk)map2.get(sFGUID);
    }

    public final Map aeu(SFGUID sFGUID) {
        if (sFGUID.getObjectGUID() == 0) {
            return (Map)this.eie.get(sFGUID);
        }
        return (Map)this.eie.get(sFGUID.getOSGUID());
    }

    public final awk aev(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.aav(5, "SFStateObjectManager", "removeStateObject() ObjectGUID is null.");
            return null;
        }
        SFGUID sFGUID2 = sFGUID.getOSGUID();
        Map map2 = (Map)this.eie.get(sFGUID2);
        if (map2 == null) {
            nhv.aav(5, "SFStateObjectManager", "removeStateObject() Could not find stateobjectmap for " + String.valueOf(sFGUID));
            return null;
        }
        awk awk2 = (awk)map2.remove(sFGUID);
        if (awk2 == null) {
            nhv.aav(5, "SFStateObjectManager", "removeStateObject() Could not find stateobject " + String.valueOf(sFGUID));
            return null;
        }
        if (map2.isEmpty()) {
            this.eie.remove(sFGUID2);
        }
        return awk2;
    }

    public final boolean aaa(awc awc2) {
        List list;
        if (awc2 == null) {
            nhv.aav(5, "SFStateObjectManager", "addRelationStateObject() StateObject is null.");
            return false;
        }
        SFGUID sFGUID = awc2.cci().getOSGUID();
        Map map2 = (Map)this.eif.get(sFGUID);
        if (map2 == null) {
            map2 = ner.rzk();
            this.eif.put(sFGUID, map2);
        } else if (map2.containsKey(awc2.cci())) {
            nhv.aav(5, "SFStateObjectManager", "addRelationStateObject() StateObject " + String.valueOf(awc2.cci()) + " already exists.");
            return false;
        }
        List list2 = this.afa(awc2.ccb());
        if (list2 != null) {
            if (list2.contains(awc2.cci())) {
                nhv.aav(5, "SFStateObjectManager", "addRelationStateObject() RelationGUID " + String.valueOf(awc2.cci()) + " already exists in startpoint relationlist.");
                return false;
            }
        } else {
            list2 = ner.dwb(2);
            this.eig.put(awc2.ccb(), list2);
        }
        if ((list = this.aex(awc2.ccc())) != null) {
            if (list.contains(awc2.cci())) {
                nhv.aav(5, "SFStateObjectManager", "addRelationStateObject() RelationGUID " + String.valueOf(awc2.cci()) + " already exists in endpoint relationlist.");
                return false;
            }
        } else {
            list = ner.dwb(2);
            this.eih.put(awc2.ccc(), list);
        }
        map2.put(awc2.cci(), awc2);
        list2.add(awc2.cci());
        list.add(awc2.cci());
        return true;
    }

    public final boolean aew(SFGUID sFGUID) {
        return this.aey(sFGUID) != null;
    }

    public final List aex(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.aav(5, "SFStateObjectManager", "getEndPointRelations() ObjectGUID is null.");
            return null;
        }
        return (List)this.eih.get(sFGUID);
    }

    public final awc aey(SFGUID sFGUID) {
        Map map2 = this.aez(sFGUID);
        if (map2 == null) {
            return null;
        }
        return (awc)map2.get(sFGUID);
    }

    public final Map aez(SFGUID sFGUID) {
        if (sFGUID.getObjectGUID() == 0) {
            return (Map)this.eif.get(sFGUID);
        }
        return (Map)this.eif.get(sFGUID.getOSGUID());
    }

    public final List afa(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.aav(5, "SFStateObjectManager", "getStartPointRelations() ObjectGUID is null.");
            return null;
        }
        return (List)this.eig.get(sFGUID);
    }

    public final void aab(awc awc2) {
        Object object;
        if (awc2 == null) {
            nhv.aav(5, "SFStateObjectManager", "removeRelationStateObject() StateObject is null.");
            return;
        }
        SFGUID sFGUID = awc2.cci().getOSGUID();
        Map map2 = (Map)this.eif.get(sFGUID);
        if (map2 == null) {
            nhv.aav(5, "SFStateObjectManager", "removeRelationStateObject() Could not find stateobjectmap for " + String.valueOf(awc2.cci()));
        } else {
            object = (awc)map2.remove(awc2.cci());
            if (object == null) {
                nhv.aav(5, "SFStateObjectManager", "removeRelationStateObject() Could not find stateobject " + String.valueOf(awc2.cci()));
            }
            if (map2.isEmpty()) {
                this.eif.remove(sFGUID);
            }
        }
        object = this.afa(awc2.ccb());
        if (object == null) {
            nhv.aav(5, "SFStateObjectManager", "removeRelationStateObject() Could not find startpoint relationlist for " + String.valueOf(awc2));
        } else {
            if (!object.remove(awc2.cci())) {
                nhv.aav(5, "SFStateObjectManager", "removeRelationStateObject() Could not find relation " + String.valueOf(awc2.cci()) + " in startpoint relationlist for " + String.valueOf(awc2));
            }
            if (object.isEmpty()) {
                this.eig.remove(awc2.ccb());
            }
        }
        object = this.aex(awc2.ccc());
        if (object == null) {
            nhv.aav(5, "SFStateObjectManager", "removeRelationStateObject() Could not find endpoint relationlist for " + String.valueOf(awc2));
        } else {
            if (!object.remove(awc2.cci())) {
                nhv.aav(5, "SFStateObjectManager", "removeRelationStateObject() Could not find relation " + String.valueOf(awc2.cci()) + " in endpoint relationlist for " + String.valueOf(awc2));
            }
            if (object.isEmpty()) {
                this.eih.remove(awc2.ccc());
            }
        }
    }
}

