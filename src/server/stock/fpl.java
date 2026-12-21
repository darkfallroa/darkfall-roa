// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class fpl
extends esw {
    private Map glX = kvs.cgz();
    private Map glY = kvs.cgz();
    private Map glZ = kvs.cgz();
    private Map gma = kvs.cgz();
    private Map gmb = kvs.cgz();
    private Map gmc = kvs.cgz();
    private Map gmd = kvs.cgz();
    private Map gme = kvs.cgz();

    public final gtk a(fxo fxo2) {
        if (fxo2.aYn()) {
            dkh.c(5, "SFObjectInfoManager", "lookupPlayer(): Key can return multiple results:" + fxo2);
            assert (false);
            return null;
        }
        switch (fxo2.gYN) {
            case 2: {
                return this.jt(fxo2.gYO);
            }
            case 4: {
                return this.ub(fxo2.gYP);
            }
            case 3: {
                return this.ju(fxo2.gYO);
            }
        }
        dkh.c(5, "SFObjectInfoManager", "lookupPlayer(): Invalid KeyType in " + fxo2);
        assert (false);
        return null;
    }

    public final gtk[] b(fxo fxo2) {
        if (!fxo2.aYn()) {
            gtk gtk2 = this.a(fxo2);
            if (gtk2 == null) {
                return null;
            }
            return new gtk[]{gtk2};
        }
        switch (fxo2.gYN) {
            case 1: {
                return this.js(fxo2.gYO);
            }
        }
        dkh.c(5, "SFObjectInfoManager", "lookupPlayers(): Invalid KeyType in " + fxo2);
        assert (false);
        return null;
    }

    private final gtk[] js(String string) {
        if (string == null) {
            dkh.c(5, "SFObjectInfoManager", "lookupPlayersAccount(): AccountName is null");
            return null;
        }
        gtk[] gtkArray = null;
        Object v2 = this.glX.get(string.toLowerCase());
        if (v2 == null) {
            gtkArray = new gtk[]{};
        } else if (v2 instanceof gtk) {
            gtkArray = new gtk[]{(gtk)v2};
        } else {
            Set set = (Set)v2;
            gtkArray = set.toArray(new gtk[set.size()]);
        }
        return gtkArray;
    }

    private final gtk jt(String string) {
        if (string == null) {
            dkh.c(5, "SFObjectInfoManager", "lookupPlayerAccountOnline(): AccountName is null");
            return null;
        }
        Object v2 = this.glX.get(string.toLowerCase());
        if (v2 instanceof gtk) {
            gtk gtk2 = (gtk)v2;
            if (gtk2.hFC != null) {
                return gtk2;
            }
            return null;
        }
        Set set = (Set)v2;
        for (gtk gtk3 : set) {
            if (gtk3.hFC == null) continue;
            return gtk3;
        }
        return null;
    }

    private final gtk ub(int n2) {
        return (gtk)this.glY.get(n2);
    }

    private final gtk ju(String string) {
        if (string == null) {
            dkh.c(5, "SFObjectInfoManager", "registerPlayer(): CharacterName is null");
            assert (false);
            return null;
        }
        return (gtk)this.glZ.get(string.toLowerCase());
    }

    private void b(gtk gtk2) {
        gtk gtk3 = (gtk)this.glY.remove(gtk2.kT.getObjectSpaceGUID());
        if (gtk3 != null) {
            dkh.c(5, "SFObjectInfoManager", "registerPlayer(): Removed " + gtk3 + " from CharID map in order to register " + gtk2);
            assert (false);
        }
        if ((gtk3 = (gtk)this.glZ.get(gtk2.rH.toLowerCase())) != null) {
            dkh.c(5, "SFObjectInfoManager", "registerPlayer(): Removing " + gtk3 + " from CharName map in order to register " + gtk2);
            this.hj(gtk3.kT);
            gtk3 = null;
        }
        this.glY.put(gtk2.kT.getObjectSpaceGUID(), gtk2);
        this.glZ.put(gtk2.rH.toLowerCase(), gtk2);
        Object v2 = this.glX.get(gtk2.gS.toLowerCase());
        if (v2 == null) {
            this.glX.put(gtk2.gS.toLowerCase(), gtk2);
        } else if (v2 instanceof gtk) {
            gtk3 = (gtk)v2;
            if (gtk3.f(gtk2)) {
                dkh.c(5, "SFObjectInfoManager", "registerPlayer(): Removed " + gtk3 + " from Account map in order to register " + gtk2);
                gtk3 = null;
                assert (false);
            }
            if (gtk3 == null) {
                this.glX.put(gtk2.gS.toLowerCase(), gtk2);
            } else {
                HashSet<gtk> hashSet = new HashSet<gtk>();
                hashSet.add(gtk2);
                hashSet.add(gtk3);
                this.glX.put(gtk2.gS.toLowerCase(), hashSet);
            }
        } else {
            HashSet hashSet = (HashSet)v2;
            Iterator iterator = hashSet.iterator();
            while (iterator.hasNext()) {
                gtk3 = (gtk)iterator.next();
                if (!gtk3.f(gtk2)) continue;
                dkh.c(5, "SFObjectInfoManager", "registerPlayer(): Removed " + gtk3 + " from Account map in order to register " + gtk2);
                iterator.remove();
                assert (false);
            }
            hashSet.add(gtk2);
        }
        this.c(gtk2);
    }

    private void hj(SFGUID sFGUID) {
        Object v2;
        gtk gtk2 = (gtk)this.glY.remove(sFGUID.getObjectSpaceGUID());
        if (gtk2 == null) {
            dkh.c(5, "SFObjectInfoManager", "unregisterPlayer(): Couldn't find " + sFGUID + " in CharID map");
            return;
        }
        gtk gtk3 = (gtk)this.glZ.remove(gtk2.rH.toLowerCase());
        if (gtk3 == null) {
            dkh.c(5, "SFObjectInfoManager", "unregisterPlayer(): Player in CharID Map [" + gtk2 + "] not found in CharName map");
            assert (false);
        } else if (!gtk3.f(gtk2)) {
            dkh.c(5, "SFObjectInfoManager", "unregisterPlayer(): Player in CharID Map [" + gtk2 + "] doesn't match player in CharName map [" + gtk3 + "]");
            return;
        }
        if ((v2 = this.glX.get(gtk2.gS.toLowerCase())) == null) {
            dkh.c(5, "SFObjectInfoManager", "unregisterPlayer(): Player in CharID Map [" + gtk2 + "] not found in Account map");
            assert (false);
            return;
        }
        if (v2 instanceof gtk) {
            gtk3 = (gtk)v2;
            if (!gtk3.f(gtk2)) {
                dkh.c(5, "SFObjectInfoManager", "unregisterPlayer(): Player in CharID Map [" + gtk2 + "] doesn't match player in Account Map [" + gtk3 + "]");
                assert (false);
                return;
            }
            this.glX.remove(v2);
        } else {
            HashSet hashSet = (HashSet)v2;
            Iterator iterator = hashSet.iterator();
            gtk3 = null;
            while (iterator.hasNext()) {
                gtk3 = (gtk)iterator.next();
                if (gtk3.f(gtk2)) {
                    iterator.remove();
                    break;
                }
                gtk3 = null;
            }
            if (gtk3 == null) {
                dkh.c(5, "SFObjectInfoManager", "unregisterPlayer(): Player in CharID Map [" + gtk2 + "] not found in Account Map's Set");
                assert (false);
                return;
            }
            if (hashSet.isEmpty()) {
                dkh.c(5, "SFObjectInfoManager", "unregisterPlayer(): Account Map's Set is empty after removal of [" + gtk2 + "] - shouldn't happen");
                this.glX.remove(gtk2.gS.toLowerCase());
            } else if (hashSet.size() == 1) {
                gtk gtk4 = (gtk)hashSet.iterator().next();
                this.glX.put(gtk4.gS.toLowerCase(), gtk4);
            }
        }
        this.e(gtk2);
    }

    private void a(SFGUID sFGUID, SFGUID sFGUID2, int n2) {
        gtk gtk2 = (gtk)this.glY.get(sFGUID.getObjectSpaceGUID());
        if (gtk2 == null) {
            dkh.c(5, "SFObjectInfoManager", "registerPlayerOnline(): Player " + sFGUID + " not registered");
            assert (false);
            return;
        }
        if (gtk2.NodeID == n2) {
            if (gtk2.hFC == null && sFGUID2 == null) {
                return;
            }
            if (gtk2.hFC != null && sFGUID2 != null && gtk2.hFC.equals(sFGUID2)) {
                return;
            }
        }
        gtk2.hFC = sFGUID2;
        gtk2.NodeID = n2;
        this.d(gtk2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 26881: {
                this.a((jwd)sFMessageBase);
                break;
            }
            case 26882: {
                this.a((amc)sFMessageBase);
                break;
            }
            case 26883: {
                this.a((lfj)sFMessageBase);
                break;
            }
            case 26884: {
                this.a((icx)sFMessageBase);
                break;
            }
            case 26886: {
                this.a((cdl)sFMessageBase);
                break;
            }
            case 26887: {
                this.a((lwg)sFMessageBase);
                break;
            }
            case 26890: {
                this.a((lgu)sFMessageBase);
                break;
            }
            case 11034: {
                lpv lpv2 = (lpv)sFMessageBase;
                if (lpv2.lqO == 26889) {
                    this.g(lpv2);
                    break;
                }
                super.receiveMessage(sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private final void a(jwd jwd2) {
        if (jwd2.gP == 0) {
            dkh.c(5, "SFObjectInfoManager", "handleObjectInfoManagerUnregisterPlayerMessage(): AccountID is 0");
            return;
        }
        if (jwd2.gS == null) {
            dkh.c(5, "SFObjectInfoManager", "handleObjectInfoManagerRegisterPlayerMessage(): AccountName is null");
            return;
        }
        if (jwd2.rH == null) {
            dkh.c(5, "SFObjectInfoManager", "handleObjectInfoManagerUnregisterPlayerMessage(): CharacterName is null");
            assert (false);
            return;
        }
        if (jwd2.kT == null) {
            dkh.c(5, "SFObjectInfoManager", "handleObjectInfoManagerRegisterPlayerMessage(): PSOGUID is null");
            return;
        }
        gtk gtk2 = new gtk();
        gtk2.NodeID = 0;
        gtk2.hFC = null;
        gtk2.gP = jwd2.gP;
        gtk2.gS = jwd2.gS;
        gtk2.rH = jwd2.rH;
        gtk2.kT = jwd2.kT;
        this.b(gtk2);
    }

    private final void a(amc amc2) {
        if (amc2.kT == null) {
            dkh.c(5, "SFObjectInfoManager", "handleObjectInfoManagerUnregisterPlayerMessage(): PSOGUID is null");
            return;
        }
        this.hj(amc2.kT);
    }

    private final void a(lfj lfj2) {
        if (lfj2.kT == null) {
            dkh.c(5, "SFObjectInfoManager", "handleObjectInfoManagerLookupPlayerRequestMessage(): PSOGUID is null");
            assert (false);
            return;
        }
        if (lfj2.hFC != null && lfj2.NodeID == 0) {
            dkh.c(5, "SFObjectInfoManager", "handleObjectInfoManagerPlayerOnlineMessage(): POGUID is set but NodeID is 0");
            assert (false);
            return;
        }
        if (lfj2.hFC == null && lfj2.NodeID != 0) {
            dkh.c(5, "SFObjectInfoManager", "handleObjectInfoManagerPlayerOnlineMessage(): POGUID is null but NodeID is set");
            assert (false);
            return;
        }
        this.a(lfj2.kT, lfj2.hFC, lfj2.NodeID);
    }

    private final void a(icx icx2) {
        fgk fgk2 = (fgk)this.MessageDelegator.a(26885, this.getGUID(), icx2.cC());
        fgk2.bu = icx2.bu;
        fgk2.dzq = icx2.dzq;
        if (icx2.dzq == null) {
            dkh.c(5, "SFObjectInfoManager", "handleObjectInfoManagerLookupPlayerRequestMessage(): Key is null");
            assert (false);
        } else {
            fgk2.gbP = this.b(icx2.dzq);
        }
        this.MessageDelegator.d(fgk2);
    }

    private final void a(cdl cdl2) {
        if (cdl2.dzq == null) {
            dkh.c(5, "SFObjectInfoManager", "handleObjectInfoManagerForwardMessage(): Key is null");
            assert (false);
            return;
        }
        if (cdl2.dzr == null) {
            dkh.c(5, "SFObjectInfoManager", "handleObjectInfoManagerForwardMessage(): MessageToForward is null");
            assert (false);
            return;
        }
        gtk[] gtkArray = this.b(cdl2.dzq);
        if (gtkArray == null || gtkArray.length == 0) {
            return;
        }
        for (gtk gtk2 : gtkArray) {
            SFMessageBase sFMessageBase = (SFMessageBase)cdl2.dzr.clone();
            sFMessageBase.hD(gtk2.kT);
            this.MessageDelegator.d(sFMessageBase);
        }
    }

    private final void a(lwg lwg2) {
        switch (lwg2.boU) {
            case 1: {
                this.b(lwg2);
                break;
            }
            case 2: {
                this.c(lwg2);
                break;
            }
            case 3: {
                this.d(lwg2);
                break;
            }
            default: {
                this.b(lwg2.cC(), 1, lwg2.bu, null);
                dkh.c(5, "SFObjectInfoManager", "handleObjectInfoManagerSensorRequestMessage() : Invalid Sensor-Type, " + lwg2.boU + "!");
                assert (false);
                break;
            }
        }
    }

    private final void b(lwg lwg2) {
        if (this.MessageDelegator == null) {
            dkh.c(5, "SFObjectInfoManager", "handleObjectInfoManagerCreateSensorRequestMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        if (lwg2.lzK == null) {
            this.b(lwg2.cC(), 2, lwg2.bu, null);
            dkh.c(5, "SFObjectInfoManager", "handleObjectInfoManagerCreateSensorRequestMessage() : Sensor key is null!");
            assert (false);
            return;
        }
        Set set = null;
        iks iks2 = null;
        switch (lwg2.lzK.gYN) {
            case 1: 
            case 2: {
                if (lwg2.lzK.gYO == null || lwg2.lzK.gYO.length() == 0) {
                    this.b(lwg2.cC(), 3, lwg2.bu, null);
                    dkh.c(5, "SFObjectInfoManager", "handleObjectInfoManagerCreateSensorRequestMessage() : Sensor key is invalid - String key-type indicated, but invalid string-data supplied!");
                    assert (false);
                    return;
                }
                if (!this.glX.containsKey(lwg2.lzK.gYO.toLowerCase())) {
                    this.b(lwg2.cC(), 3, lwg2.bu, null);
                    return;
                }
                set = (Set)this.gma.get(lwg2.lzK.gYO.toLowerCase());
                break;
            }
            case 3: {
                if (lwg2.lzK.gYO == null || lwg2.lzK.gYO.length() == 0) {
                    this.b(lwg2.cC(), 3, lwg2.bu, null);
                    dkh.c(5, "SFObjectInfoManager", "handleObjectInfoManagerCreateSensorRequestMessage() : Sensor key is invalid - String key-type indicated, but invalid string-data supplied!");
                    assert (false);
                    return;
                }
                if (!this.glZ.containsKey(lwg2.lzK.gYO.toLowerCase())) {
                    this.b(lwg2.cC(), 3, lwg2.bu, null);
                    return;
                }
                set = (Set)this.gmb.get(lwg2.lzK.gYO.toLowerCase());
                break;
            }
            case 4: {
                if (lwg2.lzK.gYP < 0) {
                    this.b(lwg2.cC(), 3, lwg2.bu, null);
                    dkh.c(5, "SFObjectInfoManager", "handleObjectInfoManagerCreateSensorRequestMessage() : Sensor key is invalid - Integer key-type indicated, but negative integer-data supplied");
                    assert (false);
                    return;
                }
                if (!this.glY.containsKey(lwg2.lzK.gYP)) {
                    this.b(lwg2.cC(), 3, lwg2.bu, null);
                    return;
                }
                set = (Set)this.gmc.get(lwg2.lzK.gYP);
            }
        }
        if (set != null) {
            for (iks iks3 : set) {
                if (iks3.erA.compareTo(lwg2.cC()) != 0) continue;
                iks2 = iks3;
                break;
            }
            if (iks2 != null) {
                this.b(lwg2.cC(), 4, lwg2.bu, null);
                return;
            }
        }
        iks2 = new iks(this.MessageDelegator.DT(), lwg2.cC(), lwg2.lzK);
        this.gmd.put(iks2.GUID, iks2);
        if (set != null) {
            set.add(iks2);
        } else {
            set = kvs.cgA();
            set.add(iks2);
            switch (lwg2.lzK.gYN) {
                case 1: 
                case 2: {
                    this.gma.put(lwg2.lzK.gYO.toLowerCase(), set);
                    break;
                }
                case 3: {
                    this.gmb.put(lwg2.lzK.gYO.toLowerCase(), set);
                    break;
                }
                case 4: {
                    this.gmc.put(lwg2.lzK.gYP, set);
                }
            }
        }
        set = (Set)this.gme.get(lwg2.cC());
        if (set != null) {
            set.add(iks2);
        } else {
            set = kvs.cgA();
            set.add(iks2);
            this.gme.put(lwg2.cC(), set);
        }
        this.b(lwg2.cC(), 0, lwg2.bu, iks2.GUID);
    }

    private final void c(lwg lwg2) {
        if (this.MessageDelegator == null) {
            dkh.c(5, "SFObjectInfoManager", "handleObjectInfoManagerRemoveSensorRequestMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        iks iks2 = null;
        Set set = null;
        if (lwg2.ab != null) {
            iks2 = (iks)this.gmd.remove(lwg2.ab);
            if (iks2 == null) {
                this.b(lwg2.cC(), 5, lwg2.bu, null);
                dkh.c(5, "SFObjectInfoManager", "handleObjectInfoManagerRemoveSensorRequestMessage() : No sensor found matching supplied GUID! GUID: " + lwg2.ab.toString());
                return;
            }
        } else {
            if (lwg2.lzK == null) {
                this.b(lwg2.cC(), 2, lwg2.bu, null);
                dkh.c(5, "SFObjectInfoManager", "handleObjectInfoManagerRemoveSensorRequestMessage() : No sensor key or GUID supplied!");
                return;
            }
            switch (lwg2.lzK.gYN) {
                case 1: 
                case 2: {
                    set = (Set)this.gma.get(lwg2.lzK.gYO.toLowerCase());
                    break;
                }
                case 3: {
                    set = (Set)this.gmb.get(lwg2.lzK.gYO.toLowerCase());
                    break;
                }
                case 4: {
                    set = (Set)this.gmc.get(lwg2.lzK.gYP);
                }
            }
            if (set != null) {
                for (iks iks3 : set) {
                    if (iks3.erA.compareTo(lwg2.cC()) != 0) continue;
                    iks2 = iks3;
                    break;
                }
            }
            if (iks2 == null) {
                this.b(lwg2.cC(), 5, lwg2.bu, null);
                dkh.c(5, "SFObjectInfoManager", "handleObjectInfoManagerRemoveSensorRequestMessage() : No sensor found that matches the supplied key and the message sender's GUID! Key: " + lwg2.lzK.toString() + ", Sender GUID: " + lwg2.cC().toString());
                return;
            }
            this.gmd.remove(iks2.GUID);
        }
        switch (iks2.dzq.gYN) {
            case 1: 
            case 2: {
                set = (Set)this.gma.get(iks2.dzq.gYO.toLowerCase());
                if (set == null) break;
                set.remove(iks2);
                if (!set.isEmpty()) break;
                this.gma.remove(iks2.dzq.gYO.toLowerCase());
                break;
            }
            case 3: {
                set = (Set)this.gmb.get(iks2.dzq.gYO.toLowerCase());
                if (set == null) break;
                set.remove(iks2);
                if (!set.isEmpty()) break;
                this.gmb.remove(iks2.dzq.gYO.toLowerCase());
                break;
            }
            case 4: {
                set = (Set)this.gmc.get(iks2.dzq.gYP);
                if (set == null) break;
                set.remove(iks2);
                if (!set.isEmpty()) break;
                this.gmc.remove(iks2.dzq.gYP);
            }
        }
        set = (Set)this.gme.get(iks2.erA);
        set.remove(iks2);
        if (set.isEmpty()) {
            this.gme.remove(iks2.erA);
        }
        this.MessageDelegator.gA(iks2.GUID);
        this.b(lwg2.cC(), 0, lwg2.bu, null);
    }

    private final void d(lwg lwg2) {
        assert (false);
    }

    private final void a(lgu lgu2) {
        if (lgu2.kT == null) {
            dkh.c(5, "SFObjectInfoManager", "handleObjectInfoManagerRenamePlayerMessage(): PSOGUID is null");
            assert (false);
            return;
        }
        if (lgu2.liI == null) {
            dkh.c(5, "SFObjectInfoManager", "handleObjectInfoManagerRenamePlayerMessage(): NewPlayerName is null");
            assert (false);
            return;
        }
        gtk gtk2 = (gtk)this.glY.get(lgu2.kT.getObjectSpaceGUID());
        if (gtk2 == null) {
            dkh.c(5, "SFObjectInfoManager", "handleObjectInfoManagerRenamePlayerMessage(): No player found for " + lgu2.kT);
            assert (false);
            return;
        }
        gtk gtk3 = (gtk)this.glZ.remove(gtk2.rH.toLowerCase());
        if (gtk3 == null) {
            dkh.c(5, "SFObjectInfoManager", "handleObjectInfoManagerRenamePlayerMessage(): Player [" + gtk2 + "] not found in CharName map");
            assert (false);
        }
        gtk2.rH = lgu2.liI;
        this.glZ.put(gtk2.rH.toLowerCase(), gtk2);
    }

    private final void b(SFGUID sFGUID, int n2, int n3, SFGUID sFGUID2) {
        if (this.MessageDelegator == null) {
            dkh.c(5, "SFObjectInfoManager", "sendObjectInfoManagerSensorResponseMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        laz laz2 = (laz)this.MessageDelegator.a(26888, this.GUID, sFGUID);
        laz2.pq = n2;
        laz2.bu = n3;
        laz2.ab = sFGUID2;
        this.MessageDelegator.w(laz2);
    }

    private void c(gtk gtk2) {
    }

    private void d(gtk gtk2) {
        gtk[] gtkArray = new gtk[]{gtk2};
        Set set = null;
        set = (Set)this.gma.get(gtk2.gS.toLowerCase());
        if (set != null) {
            this.a(set, gtkArray);
        }
        set = null;
        set = (Set)this.gmb.get(gtk2.rH.toLowerCase());
        if (set != null) {
            this.a(set, gtkArray);
        }
        set = null;
        set = (Set)this.gmc.get(gtk2.kT.getObjectSpaceGUID());
        if (set != null) {
            this.a(set, gtkArray);
        }
    }

    private void e(gtk gtk2) {
        gtk[] gtkArray = new gtk[]{gtk2};
        Set set = null;
        set = (Set)this.gma.get(gtk2.gS.toLowerCase());
        if (set != null) {
            this.a(set, gtkArray);
        }
        set = null;
        set = (Set)this.gmb.get(gtk2.rH.toLowerCase());
        if (set != null) {
            this.a(set, gtkArray);
        }
        set = null;
        set = (Set)this.gmc.get(gtk2.kT.getObjectSpaceGUID());
        if (set != null) {
            this.a(set, gtkArray);
        }
    }

    private void a(Set set, gtk[] gtkArray) {
        for (iks iks2 : set) {
            this.a(iks2.erA, iks2.GUID, iks2.dzq, gtkArray);
        }
    }

    private void a(SFGUID sFGUID, SFGUID sFGUID2, fxo fxo2, gtk[] gtkArray) {
        if (this.MessageDelegator == null) {
            dkh.c(5, "SFObjectInfoManager", "sendObjectInfoManagerSensorEventMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        jab jab2 = (jab)this.MessageDelegator.a(26889, this.GUID, sFGUID);
        jab2.ab = sFGUID2;
        jab2.dzq = fxo2;
        jab2.gbP = gtkArray;
        jab2.jse = true;
        this.MessageDelegator.w(jab2);
    }

    private void g(lpv lpv2) {
        Set set = (Set)this.gme.remove(lpv2.lqR);
        if (set != null && !set.isEmpty()) {
            for (iks iks2 : set) {
                this.gmd.remove(iks2.GUID);
                switch (iks2.dzq.gYN) {
                    case 1: 
                    case 2: {
                        Set set2 = (Set)this.gma.get(iks2.dzq.gYO.toLowerCase());
                        if (set2 == null) break;
                        set2.remove(iks2);
                        if (!set2.isEmpty()) break;
                        this.gma.remove(iks2.dzq.gYO.toLowerCase());
                        break;
                    }
                    case 3: {
                        Set set2 = (Set)this.gmb.get(iks2.dzq.gYO.toLowerCase());
                        if (set2 == null) break;
                        set2.remove(iks2);
                        if (!set2.isEmpty()) break;
                        this.gmb.remove(iks2.dzq.gYO.toLowerCase());
                        break;
                    }
                    case 4: {
                        Set set2 = (Set)this.gmc.get(iks2.dzq.gYP);
                        if (set2 == null) break;
                        set2.remove(iks2);
                        if (!set2.isEmpty()) break;
                        this.gmc.remove(iks2.dzq.gYP);
                    }
                }
                this.MessageDelegator.gA(iks2.GUID);
            }
            set.clear();
        }
    }
}

