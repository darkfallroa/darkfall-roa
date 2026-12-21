// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.SFObjectSpaceInfoManager;
import spenefett.gamelogic.framework.clientcontrol.SFObjectSpaceInfoManager$SFObjectSpaceConfigType;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;

public class akk {
    public static final boolean ekg = false;
    public final ako ekh;
    public final SFObjectSpaceInfoManager eki;
    public final akf ekj;

    akk(ako ako2) {
        this.ekh = ako2;
        this.eki = ako2.ekw;
        this.ekj = ako2.ekv;
    }

    private static final boolean aab(awk awk2) {
        if (!(awk2 instanceof avx)) {
            return false;
        }
        return !(awk2 instanceof awt);
    }

    public static final boolean aan(awk awk2) {
        if (awk2 == null || awk2.cci() == null) {
            return false;
        }
        if (!awk2.cci().equalsObjectSpace(net.boye)) {
            return false;
        }
        if (awk2 instanceof avo) {
            return "special_effects/sfx_waterspout_glide.xml".equals(((avo)awk2).getFileName());
        }
        return awk2.ccj() == 164;
    }

    public final void aac(awk awk2) {
        Object object;
        assert (awk2 != null);
        boolean bl = awk2 instanceof avp;
        if (bl && ((avp)(object = (avp)awk2)).cby() == 0) {
            return;
        }
        object = this.eki.adj(awk2.cci().getOSGUID());
        if (object == null) {
            return;
        }
        IdentityHashMap identityHashMap = this.eki.adl(awk2.cci().getOSGUID());
        if (identityHashMap == null || identityHashMap.isEmpty()) {
            return;
        }
        boolean bl2 = !bl && awk2 instanceof avo;
        boolean bl3 = !bl && !bl2 && awk2 instanceof avw;
        boolean bl4 = !bl && !bl2 && !bl3 && awk2 instanceof awc;
        for (Map.Entry entry : identityHashMap.entrySet()) {
            avp avp2;
            akh akh2 = (akh)entry.getKey();
            aki aki2 = (aki)entry.getValue();
            if (aki2.bgj()) continue;
            if (((ajw)object).ehk) {
                if (bl2) {
                    continue;
                }
            } else if (!bl ? !bl3 && !bl4 && !akk.aan(awk2) : (avp2 = (avp)awk2).cby() != akh2.eja.getNodeID()) continue;
            if (!this.aaa(akh2, awk2, false, aki2)) continue;
            this.ekh.aaa(akh2, awk2, aki2, false);
        }
    }

    public final void aad(awk awk2) {
        assert (awk2 != null);
        if (SFStateObjectConstants$StateObjectTypes.containsRelatedObjects(awk2.ccg())) {
            if (awk2 instanceof avo) {
                this.ekh.afp(awk2.cci());
            } else if (awk2 instanceof awj) {
                awj awj2 = (awj)awk2;
                this.ekh.aai(awj2.ccf().TargetObjectGUID, awk2.cci());
            }
        }
        if (awk2.cct().isEmpty()) {
            return;
        }
        boolean bl = awk2 instanceof avo;
        if (bl) {
            return;
        }
        this.ekh.aab(awk2, false);
    }

    public final void aaa(awj awj2) {
        assert (awj2 != null);
        SFGUID sFGUID = awj2.ccf().TargetObjectGUID;
        avo avo2 = (avo)this.ekh.bgo().aet(sFGUID);
        if (avo2 == null) {
            nhv.aav(5, "SFSubscriptionLogic", "handleSpecialEffectStateObjectCreated(): Could not find MeshStateObject " + String.valueOf(sFGUID) + " for " + String.valueOf(awj2));
            assert (false);
            return;
        }
        if (!this.ekh.aah(sFGUID, awj2.cci())) {
            nhv.aav(5, "SFSubscriptionLogic", "handleSpecialEffectStateObjectCreated(): Could not associate " + String.valueOf(awj2) + " with " + String.valueOf(sFGUID) + " - already added");
        }
        for (akh akh2 : avo2.cct().keySet()) {
            this.aaa(akh2, awj2);
        }
    }

    public final void aaa(akh akh2, ahv ahv2) {
        Map map2 = this.ekh.bgo().bil().bgb();
        for (Map map3 : map2.values()) {
            block6: for (awk awk2 : map3.values()) {
                Object object;
                aka aka2 = awk2.cch();
                assert (aka2 != null);
                if (aka2.ehv != ahv2.dmd) continue;
                switch (aka2.ehv) {
                    case 1: {
                        assert (awk2 instanceof aum);
                        assert (aka2 instanceof akc);
                        object = (akc)aka2;
                        ahv ahv3 = ((akc)object).eic;
                        assert (ahv3 != null);
                        if (ahv2.equals(ahv3)) break;
                        continue block6;
                    }
                    case 3: {
                        assert (awk2 instanceof avw);
                        assert (aka2 instanceof akc);
                        object = (akc)aka2;
                        ahv ahv3 = ((akc)object).eic;
                        assert (ahv3 != null);
                        if (ahv2.equals(ahv3)) break;
                        continue block6;
                    }
                    case 7: {
                        object = (akc)aka2;
                        ahv ahv3 = ((akc)object).eic;
                        if (ahv2.equals(ahv3)) break;
                        nhv.acv("SFSubscriptionLogic", "handleSubscriberKeyAddition(): Subscriber " + String.valueOf(akh2) + " Key " + String.valueOf(ahv2) + ": DuelKey not found: " + String.valueOf(ahv3));
                        continue block6;
                    }
                    default: {
                        return;
                    }
                }
                object = this.eki.aaa(akh2, awk2.cci().getOSGUID(), SFObjectSpaceInfoManager$SFObjectSpaceConfigType.SUBSCRIBE);
                ((aki)object).afn(null);
                if (this.aaa(akh2, awk2, false, (aki)object)) {
                    this.ekh.aaa(akh2, awk2, (aki)object, true);
                }
                ((aki)object).afo(null);
            }
        }
    }

    public final void aab(akh akh2, ahv ahv2) {
        Iterator iterator = akh2.bgi().values().iterator();
        ArrayList arrayList = null;
        while (iterator.hasNext()) {
            akq akq2 = (akq)iterator.next();
            aka aka2 = akq2.ema.cch();
            if (aka2.ehv != ahv2.dmd || aka2.ehv != 3 && aka2.ehv != 7) continue;
            akc akc2 = (akc)aka2;
            ahv ahv3 = akc2.eic;
            assert (ahv3 != null);
            if (!ahv2.equals(ahv3)) continue;
            if (arrayList == null) {
                arrayList = ner.rzj();
            }
            arrayList.add(akq2);
        }
        if (arrayList != null) {
            int n = arrayList.size();
            for (int i = 0; i < n; ++i) {
                this.ekh.aac((akq)arrayList.get(i), true);
            }
        }
    }

    private final void aaa(akh akh2, awj awj2) {
        if (akh2.ejc) {
            return;
        }
        SFGUID sFGUID = awj2.ccf().IgnoreSubscriberGUID;
        if (sFGUID != null && sFGUID.equals(akh2.eja)) {
            return;
        }
        aki aki2 = this.eki.aaa(akh2, awj2.cci().getOSGUID());
        if (aki2 != null && aki2.bgj()) {
            return;
        }
        this.ekh.aaa(akh2, awj2, aki2, false);
    }

    private final void aaa(akh akh2, awk awk2) {
        Collection collection = this.ekh.afq(awk2.cci());
        if (collection == null || collection.isEmpty()) {
            return;
        }
        for (SFGUID sFGUID : collection) {
            awj awj2 = (awj)this.ekh.bgo().aet(sFGUID);
            if (awj2 == null) continue;
            this.aaa(akh2, awj2);
        }
    }

    public final void aaa(ake ake2) {
        ArrayList arrayList = ner.rzj();
        for (akq akq2 : ake2.bgi().values()) {
            if (SFStateObjectConstants$StateObjectTypes.skipRemoveWhenRemovingAOI(akq2.ema.ccg())) continue;
            arrayList.add(akq2);
        }
        int n = arrayList.size();
        for (int i = 0; i < n; ++i) {
            akq akq3 = (akq)arrayList.get(i);
            if (!ake2.afi(akq3.ema.cci())) continue;
            this.ekh.aac(akq3, true);
        }
    }

    public final void aaa(akh akh2, awk awk2, boolean bl, ahy ahy2) {
        Object object;
        boolean bl2 = false;
        if (akh2.ari() != null) {
            boolean bl3 = bl2 = akh2 instanceof ake && (awk2.cci().equalsObjectSpace(akh2.ari()) || awk2.cci().getObjectSpaceGUID() == akh2.ari().getObjectSpaceGUID() - 20000000) && awk2 instanceof awu;
        }
        if (bl2) {
            object = null;
            for (akq akq2 : akh2.bgi().values()) {
                if (!akq2.ema.cci().equalsObjectSpace(awk2.cci()) || !(akq2.ema instanceof awu)) continue;
                object = akq2;
                break;
            }
            if (object != null) {
                this.ekh.aac((akq)object, false);
            }
        }
        object = awk2.cci().getOSGUID();
        if (awk2 instanceof avt) {
            assert (false) : "can this happen?";
            nhv.aav(5, "SFSubscriptionLogic", "handleAOIAddition(): Ignoring " + String.valueOf(awk2) + " for subscriber " + String.valueOf(akh2));
            return;
        }
        if (!bl && !(awk2 instanceof avo)) {
            nhv.aav(5, "SFSubscriptionLogic", "handleAOIAddition(): Subscriber " + String.valueOf(akh2) + " stateobject " + String.valueOf(awk2) + " is not a meshobject");
            return;
        }
        aki aki2 = this.eki.aaa(akh2, (SFGUID)object, SFObjectSpaceInfoManager$SFObjectSpaceConfigType.SUBSCRIBE);
        if (aki2.ejp == SFObjectSpaceInfoManager$SFObjectSpaceConfigType.IGNORE) {
            return;
        }
        aki2.afn(null);
        if (aki2.ejq.ehk) {
            this.ekh.aaa(akh2, awk2, aki2, false);
        } else {
            this.ekh.aaa(akh2, awk2, aki2, false);
        }
        this.ekh.aaa(awk2, false);
        aki2.afo(null);
    }

    public final void aaa(akh akh2, akq akq2) {
        awk awk2 = akq2.ema;
        aki aki2 = this.eki.aaa(akh2, awk2.cci().getOSGUID());
        if (aki2 == null) {
            nhv.aav(5, "SFSubscriptionLogic", "handleAOIRemoval(): Subscriber " + String.valueOf(akh2) + " has no OSI for stateobject " + String.valueOf(awk2));
            return;
        }
        if (aki2.ejq.ehk) {
            boolean bl = this.aaf(akh2, awk2);
            this.ekh.aac(akq2, false);
            if (!bl) {
                this.ekh.aab(akh2, awk2.cci().getOSGUID());
            }
        } else {
            this.ekh.aac(akq2, false);
        }
    }

    private boolean aaf(akh akh2, awk awk2) {
        if (!(awk2 instanceof avo)) {
            return false;
        }
        alg alg2 = this.ekh.bgo();
        if (alg2.aet(awk2.cci()) != null) {
            return false;
        }
        Map map2 = alg2.bil().aeu(awk2.cci().getOSGUID());
        if (map2 == null) {
            return false;
        }
        for (awk awk3 : map2.values()) {
            if (!(awk3 instanceof avo) || !akh2.afi(awk3.cci())) continue;
            return true;
        }
        return false;
    }

    private void aac(akh akh2, SFGUID sFGUID) {
        Object object;
        List list = null;
        for (akq akq2 : akh2.bgi().values()) {
            awc awc2;
            object = akq2.ema;
            if (!(object instanceof awc) || !sFGUID.equalsObjectSpace((awc2 = (awc)object).cci()) || !sFGUID.equals(awc2.ccb()) && !sFGUID.equals(awc2.ccc())) continue;
            if (list == null) {
                list = ner.rzj();
            }
            list.add(akq2);
        }
        if (list == null) {
            return;
        }
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            object = (akq)list.get(i);
            if (!akh2.afi(((akq)object).ema.cci())) continue;
            this.ekh.aac((akq)object, false);
        }
    }

    public final void aab(akh akh2, awk awk2) {
        aki aki2 = this.eki.aaa(akh2, awk2.cci().getOSGUID(), SFObjectSpaceInfoManager$SFObjectSpaceConfigType.SUBSCRIBE);
        boolean bl = this.aaa(akh2, awk2, true, aki2);
        if (!bl) {
            return;
        }
        assert (!(awk2 instanceof avo));
        this.ekh.aaa(akh2, awk2, aki2, true);
    }

    public final void aab(akh akh2, akq akq2) {
        awk awk2 = akq2.ema;
        aki aki2 = this.eki.aaa(akh2, awk2.cci().getOSGUID());
        if (aki2 == null) {
            nhv.aav(5, "SFSubscriptionLogic", "handleExplicitRemoval(): Subscriber " + String.valueOf(akh2) + " has no OSI for stateobject " + String.valueOf(awk2));
            return;
        }
        assert (!(awk2 instanceof avo));
        this.ekh.aac(akq2, true);
    }

    public final boolean aaa(akh akh2, awk awk2, boolean bl, aki aki2) {
        if (akh2.afi(awk2.cci())) {
            return false;
        }
        if (aki2 == null) {
            aki2 = this.eki.aaa(akh2, awk2.cci().getOSGUID());
        }
        aka aka2 = awk2.cch();
        assert (aka2 != null);
        switch (aka2.ehv) {
            case 1: {
                assert (awk2 instanceof aum);
                assert (aka2 instanceof akc);
                akc akc2 = (akc)aka2;
                ahv ahv2 = akc2.eic;
                assert (ahv2 != null);
                return akh2.aaf(ahv2);
            }
            case 2: {
                return bl;
            }
            case 3: {
                assert (awk2 instanceof avw);
                assert (aka2 instanceof akc);
                akc akc3 = (akc)aka2;
                ahv ahv3 = akc3.eic;
                assert (ahv3 != null);
                return akh2.aaf(ahv3);
            }
            case 4: {
                akh akh3 = this.ekj.aff(awk2.cci().getOSGUID());
                if (akh3 == null) {
                    nhv.aav(5, "SFSubscriptionLogic", "shouldSubscriptionBeCreated(): OwnerSubscriber was not found for " + String.valueOf(awk2));
                    return false;
                }
                ahv ahv4 = akh3.ahu(4);
                if (ahv4 == null) {
                    nhv.aav(5, "SFSubscriptionLogic", "shouldSubscriptionBeCreated(): Key 'Private' was not found in subscriber " + String.valueOf(akh3));
                    return false;
                }
                return akh2.aaf(ahv4);
            }
            case 5: {
                return !(aki2 == null ? !bl : aki2.bgj());
            }
            case 6: {
                assert (awk2 instanceof awc);
                awc awc2 = (awc)awk2;
                if (!akh2.afi(awc2.ccb())) {
                    return false;
                }
                return awc2.cam() || akh2.afi(awc2.ccc());
            }
            case 7: {
                akc akc4 = (akc)aka2;
                ahv ahv5 = akc4.eic;
                if (!akh2.aaf(ahv5)) {
                    nhv.acv("SFSubscriptionLogic", "shouldSubscriptionBeCreated(): Subscriber " + String.valueOf(akh2) + " does not contain duelkey " + String.valueOf(ahv5));
                    return false;
                }
                return true;
            }
        }
        nhv.aav(5, "SFSubscriptionLogic", "shouldSubscriptionBeCreated(): Invalid keytype provided: Subscriber " + String.valueOf(akh2) + " Definition " + String.valueOf(aka2) + " SO " + String.valueOf(awk2));
        return false;
    }

    public void aaa(akh akh2, akq akq2, aki aki2, boolean bl) {
        Object object;
        Map map2;
        awk awk2 = akq2.ema;
        boolean bl2 = awk2 instanceof avo;
        if (aki2 == null) {
            nhv.aav(5, "SFSubscriptionLogic", "handleSubscriptionCreated(): Subscriber " + String.valueOf(akh2) + " Subscription " + String.valueOf(akq2) + " OSI is null");
            assert (false);
            return;
        }
        if (bl) {
            this.aaf(akh2, awk2, bl);
        } else if (aki2.ejq.ehk) {
            if (bl2) {
                this.ekh.aaa(akh2, awk2.cci().getOSGUID(), aki2, bl);
                this.aad(akh2, awk2, bl);
                this.aac(akh2, awk2, bl);
            } else {
                this.aac(akh2, awk2, bl);
            }
        } else if (bl2) {
            this.aae(akh2, awk2, bl);
            this.aad(akh2, awk2, bl);
        } else {
            this.aae(akh2, awk2, bl);
            this.aag(akh2, awk2, bl);
        }
        if (SFStateObjectConstants$StateObjectTypes.containsRelatedObjects(awk2.ccg())) {
            this.aaa(akh2, awk2);
        }
        if (awk2.ccg() == SFStateObjectConstants$StateObjectTypes.INVENTORY_SERVER && ahw.afs(awk2.cch().ehv) && !akq2.bgt() && !(map2 = ((avf)(object = (avi)awk2)).cbf()).isEmpty()) {
            this.ekh.aaa(akh2, map2);
        }
        if (awk2.ccj() == 96) {
            nhv.aav(5, "SFSubscriptionLogic", "SFVENDOR_OBJECT subscribed. Subscriber=" + String.valueOf(akh2) + " SubscriberGUID=" + String.valueOf(akh2.eja) + " CreatureGUID=" + String.valueOf(akh2.bdz()) + " SO_GUID=" + String.valueOf(awk2.cci()) + " SO=" + String.valueOf(awk2) + " Explicit=" + bl);
            this.aai(akh2, awk2, true);
        }
        if (awk2.ccj() == 68) {
            nhv.aav(5, "SFSubscriptionLogic", "SFINTERACTION_LOGIC_QUEST subscribed. Subscriber=" + String.valueOf(akh2) + " SubscriberGUID=" + String.valueOf(akh2.eja) + " CreatureGUID=" + String.valueOf(akh2.bdz()) + " PSOGUID=" + String.valueOf(akh2.ari()) + " SO_GUID=" + String.valueOf(awk2.cci()) + " SO=" + String.valueOf(awk2));
            this.ekh.aae(akh2, awk2);
        }
        while ((object = akh2.afg(awk2.cci())) != null) {
            this.ekh.aab((gvi)object);
        }
    }

    public void aab(akh akh2, akq akq2, aki aki2, boolean bl) {
        awk awk2 = akq2.ema;
        boolean bl2 = awk2 instanceof avo;
        if (bl2) {
            this.aac(akh2, awk2);
            this.aag(akh2, awk2);
        }
        if (bl) {
            this.aab(akh2, awk2, bl);
        } else {
            if (aki2 == null) {
                nhv.aav(5, "SFSubscriptionLogic", "handleSubscriptionRemoved():  Subscriber " + String.valueOf(akh2) + " Subscription " + String.valueOf(akq2) + ": OSI is null");
                return;
            }
            if (aki2.ejq.ehk) {
                if (bl2) {
                    if (this.aaf(akh2, awk2)) {
                        this.aac(akh2, awk2.cci());
                    } else {
                        this.ekh.aab(akh2, awk2.cci().getOSGUID());
                    }
                }
            } else if (bl2) {
                this.aaa(akh2, awk2, true);
            } else {
                this.aab(akh2, awk2, bl);
                this.aaa(akh2, awk2, bl);
            }
        }
    }

    private void aag(akh akh2, awk awk2) {
        Collection collection = this.ekh.afq(awk2.cci());
        if (collection == null || collection.isEmpty()) {
            return;
        }
        ArrayList arrayList = ner.dwb(collection.size());
        arrayList.addAll(collection);
        for (SFGUID sFGUID : arrayList) {
            akq akq2 = akh2.afh(sFGUID);
            if (akq2 == null) continue;
            this.ekh.aac(akq2, false);
        }
    }

    private void aac(akh akh2, awk awk2) {
        awk awk3;
        awc awc2;
        SFGUID sFGUID;
        int n;
        int n2;
        List list = this.ekh.bgo().agd(awk2.cci());
        if (list != null) {
            n2 = list.size();
            for (n = 0; n < n2; ++n) {
                sFGUID = (SFGUID)list.get(n);
                awc2 = this.ekh.bgo().agc(sFGUID);
                if (awc2 == null || !(awc2 instanceof auo) || (awk3 = this.ekh.bgo().aet(awc2.ccb())) == null || !akh2.afi(awc2.cci())) continue;
                this.ekh.aah(akh2, awc2, false);
            }
        }
        if ((list = this.ekh.bgo().age(awk2.cci())) != null) {
            n2 = list.size();
            for (n = 0; n < n2; ++n) {
                sFGUID = (SFGUID)list.get(n);
                awc2 = this.ekh.bgo().agc(sFGUID);
                if (awc2 == null || !(awc2 instanceof auo) || awc2.ccb().getNodeID() == awc2.ccc().getNodeID() && (awk3 = this.ekh.bgo().aet(awc2.ccc())) == null || !akh2.afi(awc2.cci())) continue;
                this.ekh.aah(akh2, awc2, false);
            }
        }
    }

    private void aaa(akh akh2, awk awk2, boolean bl) {
        List list = this.ekh.bgo().agd(awk2.cci());
        if (list != null) {
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                awk awk3;
                SFGUID sFGUID = (SFGUID)list.get(i);
                awc awc2 = this.ekh.bgo().agc(sFGUID);
                if (awc2 == null || (awk3 = this.ekh.bgo().aet(awc2.ccb())) == null || !akh2.afi(awc2.cci()) || !akh2.afi(awk3.cci())) continue;
                this.ekh.aah(akh2, awk3, bl);
                this.ekh.aah(akh2, awc2, bl);
            }
        }
    }

    private void aab(akh akh2, awk awk2, boolean bl) {
        List list = this.ekh.bgo().age(awk2.cci());
        if (list != null) {
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                awk awk3;
                SFGUID sFGUID = (SFGUID)list.get(i);
                awc awc2 = this.ekh.bgo().agc(sFGUID);
                if (awc2 == null || (awk3 = this.ekh.bgo().aet(awc2.ccc())) == null || !akh2.afi(awc2.cci()) || !akh2.afi(awk3.cci())) continue;
                this.ekh.aah(akh2, awc2, bl);
                if (awk3 instanceof avo || akk.aab(awk3)) continue;
                this.ekh.aah(akh2, awk3, bl);
            }
        }
    }

    void aai(akh akh2, awk awk2, boolean bl) {
        awk awk3 = this.aaa(akh2, awk2, bl, 1033, 65);
        if (awk3 == null) {
            return;
        }
        this.aaa(akh2, awk3, bl, 1029, 68);
    }

    awk aao(awk awk2) {
        awk awk3 = this.aaa(awk2, 1033, 65);
        if (awk3 == null) {
            return null;
        }
        return this.aaa(awk3, 1029, 68);
    }

    private awk aaa(awk awk2, int n, int n2) {
        List list = this.ekh.bgo().age(awk2.cci());
        if (list == null) {
            return null;
        }
        int n3 = list.size();
        for (int i = 0; i < n3; ++i) {
            awk awk3;
            awc awc2 = this.ekh.bgo().agc((SFGUID)list.get(i));
            if (awc2 == null || awc2.cck() != n || (awk3 = this.ekh.bgo().aet(awc2.ccc())) == null || awk3.ccj() != n2) continue;
            return awk3;
        }
        return null;
    }

    private awk aaa(akh akh2, awk awk2, boolean bl, int n, int n2) {
        List list = this.ekh.bgo().age(awk2.cci());
        if (list == null) {
            return null;
        }
        int n3 = list.size();
        for (int i = 0; i < n3; ++i) {
            awk awk3;
            SFGUID sFGUID = (SFGUID)list.get(i);
            awc awc2 = this.ekh.bgo().agc(sFGUID);
            if (awc2 == null || awc2.cck() != n || (awk3 = this.ekh.bgo().aet(awc2.ccc())) == null || awk3.ccj() != n2) continue;
            aki aki2 = this.eki.aaa(akh2, awk2.cci().getOSGUID(), SFObjectSpaceInfoManager$SFObjectSpaceConfigType.SUBSCRIBE);
            aki2.afn(null);
            nhv.aav(5, "SFSubscriptionLogic", "createEndpointSubscriptionForRelationType() endpoint candidate SO=" + String.valueOf(awk3) + " Explicit=" + bl + " RelationType=" + n + " EndpointObjectType=" + n2);
            if (!akh2.afi(awk3.cci())) {
                if (!this.aaa(akh2, awk3, bl, aki2)) {
                    nhv.aav(5, "SFSubscriptionLogic", "createEndpointSubscriptionForRelationType() endpoint rejected by shouldSubscriptionBeCreated SO=" + String.valueOf(awk3) + " Explicit=" + bl);
                    aki2.afo(null);
                    return null;
                }
                this.ekh.aaa(akh2, awk3, aki2, bl);
            }
            if (!akh2.afi(awc2.cci())) {
                this.ekh.aaa(akh2, awc2, aki2, bl);
            }
            aki2.afo(null);
            return awk3;
        }
        return null;
    }

    private void aac(akh akh2, awk awk2, boolean bl) {
        awk awk3;
        awc awc2;
        SFGUID sFGUID;
        int n;
        int n2;
        assert (akh2 != null);
        assert (awk2 != null);
        List list = this.ekh.bgo().age(awk2.cci());
        if (list != null) {
            n2 = list.size();
            for (n = 0; n < n2; ++n) {
                sFGUID = (SFGUID)list.get(n);
                awc2 = this.ekh.bgo().agc(sFGUID);
                if (awc2 == null || akh2.afi(awc2.cci()) || (awk3 = this.ekh.bgo().aet(awc2.ccc())) == null || !akh2.afi(awk3.cci())) continue;
                this.ekh.aaa(akh2, awc2, null, bl);
            }
        }
        if ((list = this.ekh.bgo().agd(awk2.cci())) != null) {
            n2 = list.size();
            for (n = 0; n < n2; ++n) {
                sFGUID = (SFGUID)list.get(n);
                awc2 = this.ekh.bgo().agc(sFGUID);
                if (awc2 == null || akh2.afi(awc2.cci()) || (awk3 = this.ekh.bgo().aet(awc2.ccb())) == null || !akh2.afi(awk3.cci())) continue;
                this.ekh.aaa(akh2, awc2, null, bl);
            }
        }
    }

    public void aad(akh akh2, awk awk2, boolean bl) {
        awk awk3;
        awc awc2;
        SFGUID sFGUID;
        int n;
        int n2;
        assert (akh2 != null);
        assert (awk2 != null);
        List list = this.ekh.bgo().age(awk2.cci());
        if (list != null) {
            n2 = list.size();
            for (n = 0; n < n2; ++n) {
                sFGUID = (SFGUID)list.get(n);
                awc2 = this.ekh.bgo().agc(sFGUID);
                if (awc2 == null || !(awc2 instanceof auo) || akh2.afi(awc2.cci()) || !awc2.cam() && ((awk3 = this.ekh.bgo().aet(awc2.ccc())) == null || !akh2.afi(awk3.cci()))) continue;
                this.ekh.aaa(akh2, awc2, null, bl);
            }
        }
        if ((list = this.ekh.bgo().agd(awk2.cci())) != null) {
            n2 = list.size();
            for (n = 0; n < n2; ++n) {
                sFGUID = (SFGUID)list.get(n);
                awc2 = this.ekh.bgo().agc(sFGUID);
                if (awc2 == null || !(awc2 instanceof auo) || akh2.afi(awc2.cci()) || (awk3 = this.ekh.bgo().aet(awc2.ccb())) == null || !akh2.afi(awk3.cci())) continue;
                this.ekh.aaa(akh2, awc2, null, bl);
            }
        }
    }

    void aae(akh akh2, awk awk2, boolean bl) {
        assert (akh2 != null);
        assert (awk2 != null);
        List list = this.ekh.bgo().agd(awk2.cci());
        if (list != null) {
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                awk awk3;
                SFGUID sFGUID = (SFGUID)list.get(i);
                awc awc2 = this.ekh.bgo().agc(sFGUID);
                if (awc2 == null || akh2.afi(awc2.cci()) || (awk3 = this.ekh.bgo().aet(awc2.ccb())) == null || akh2.afi(awk3.cci())) continue;
                aki aki2 = this.eki.aaa(akh2, awk2.cci().getOSGUID(), SFObjectSpaceInfoManager$SFObjectSpaceConfigType.SUBSCRIBE);
                aki2.afn(null);
                if (this.aaa(akh2, awk3, bl, aki2)) {
                    this.ekh.aaa(akh2, awc2, aki2, bl);
                    this.ekh.aaa(akh2, awk3, aki2, bl);
                }
                aki2.afo(null);
            }
        }
    }

    void aaf(akh akh2, awk awk2, boolean bl) {
        assert (akh2 != null);
        assert (awk2 != null);
        List list = this.ekh.bgo().age(awk2.cci());
        if (list != null) {
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                awk awk3;
                SFGUID sFGUID = (SFGUID)list.get(i);
                awc awc2 = this.ekh.bgo().agc(sFGUID);
                if (awc2 == null || akh2.afi(awc2.cci()) || (awk3 = this.ekh.bgo().aet(awc2.ccc())) == null || akk.aab(awk3) || akh2.afi(awk3.cci())) continue;
                aki aki2 = this.eki.aaa(akh2, awk2.cci().getOSGUID(), SFObjectSpaceInfoManager$SFObjectSpaceConfigType.SUBSCRIBE);
                aki2.afn(null);
                if (this.aaa(akh2, awk3, bl, (aki)null)) {
                    this.ekh.aaa(akh2, awc2, aki2, bl);
                    this.ekh.aaa(akh2, awk3, aki2, bl);
                }
                aki2.afo(null);
            }
        }
    }

    void aag(akh akh2, awk awk2, boolean bl) {
        assert (akh2 != null);
        assert (awk2 != null);
        List list = this.ekh.bgo().age(awk2.cci());
        if (list != null) {
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                awk awk3;
                SFGUID sFGUID = (SFGUID)list.get(i);
                awc awc2 = this.ekh.bgo().agc(sFGUID);
                if (awc2 == null || akh2.afi(awc2.cci()) || (awk3 = this.ekh.bgo().aet(awc2.ccc())) == null || akh2.afi(awk3.cci())) continue;
                aki aki2 = this.eki.aaa(akh2, awk2.cci().getOSGUID(), SFObjectSpaceInfoManager$SFObjectSpaceConfigType.SUBSCRIBE);
                aki2.afn(null);
                if (this.aaa(akh2, awk3, bl, (aki)null)) {
                    this.ekh.aaa(akh2, awc2, aki2, bl);
                    this.ekh.aaa(akh2, awk3, aki2, bl);
                }
                aki2.afo(null);
            }
        }
    }

    public final boolean aad(akh akh2, awk awk2) {
        cef cef2 = (cef)this.ekh.getMessageDelegator().kbw().kbs().aad(awk2.cci());
        if (cef2 == null) {
            nhv.aav(5, "SFSubscriptionLogic", "canSubscriberSeeInventoryContent(): Subscriber " + String.valueOf(akh2) + " SO " + String.valueOf(awk2) + ": Can't find inventory");
            return false;
        }
        cxd cxd2 = (cxd)cef2.fmd();
        SFGUID sFGUID = cxd2.fah(akh2.eja.getNodeID());
        if (sFGUID == null) {
            nhv.aav(5, "SFSubscriptionLogic", "canSubscriberSeeInventoryContent(): Subscriber " + String.valueOf(akh2) + " SO " + String.valueOf(awk2) + ": SessionHandlerGUID is null");
            return false;
        }
        SFGUID sFGUID2 = net.bmt(sFGUID);
        bnv bnv2 = cxd2.eig().aks(sFGUID2);
        if (bnv2 == null) {
            nhv.aav(5, "SFSubscriptionLogic", "canSubscriberSeeInventoryContent(): Subscriber " + String.valueOf(akh2) + " SO " + String.valueOf(awk2) + ": Could not find clan member " + String.valueOf(sFGUID2));
            return false;
        }
        if (cxd2.getResourceType() == SFResourceConstants.uxl) {
            return bnv2.ayk().contains((Object)SFClanRole.VAULT_ONE_QUERY);
        }
        if (cxd2.getResourceType() == SFResourceConstants.uxm) {
            return bnv2.ayk().contains((Object)SFClanRole.VAULT_THREE_QUERY);
        }
        return bnv2.ayk().contains((Object)SFClanRole.VAULT_TWO_QUERY);
    }
}

