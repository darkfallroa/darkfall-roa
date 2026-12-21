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

public class aik
extends cgf {
    private Map doy = ner.rzk();
    private Map doz = ner.rzk();
    private Map dpa = ner.rzk();
    private Map dpb = ner.rzk();
    private Map dpc = ner.rzk();
    private Map dpd = ner.rzk();
    private Map dpe = ner.rzk();
    private Map dpf = ner.rzk();

    public final aml aaa(amm amm2) {
        if (amm2.blb()) {
            nhv.aav(5, "SFObjectInfoManager", "lookupPlayer(): Key can return multiple results:" + String.valueOf(amm2));
            assert (false);
            return null;
        }
        switch (amm2.ehv) {
            case 2: {
                return this.acu(amm2.fah);
            }
            case 4: {
                return this.afz(amm2.fai);
            }
            case 3: {
                return this.acv(amm2.fah);
            }
        }
        nhv.aav(5, "SFObjectInfoManager", "lookupPlayer(): Invalid KeyType in " + String.valueOf(amm2));
        assert (false);
        return null;
    }

    public final aml[] aab(amm amm2) {
        if (!amm2.blb()) {
            aml aml2 = this.aaa(amm2);
            if (aml2 == null) {
                return null;
            }
            return new aml[]{aml2};
        }
        switch (amm2.ehv) {
            case 1: {
                return this.act(amm2.fah);
            }
        }
        nhv.aav(5, "SFObjectInfoManager", "lookupPlayers(): Invalid KeyType in " + String.valueOf(amm2));
        assert (false);
        return null;
    }

    private final aml[] act(String string) {
        if (string == null) {
            nhv.aav(5, "SFObjectInfoManager", "lookupPlayersAccount(): AccountName is null");
            return null;
        }
        aml[] amlArray = null;
        Object v = this.doy.get(string.toLowerCase());
        if (v == null) {
            amlArray = new aml[]{};
        } else if (v instanceof aml) {
            amlArray = new aml[]{(aml)v};
        } else {
            Set set2 = (Set)v;
            amlArray = set2.toArray(new aml[set2.size()]);
        }
        return amlArray;
    }

    private final aml acu(String string) {
        if (string == null) {
            nhv.aav(5, "SFObjectInfoManager", "lookupPlayerAccountOnline(): AccountName is null");
            return null;
        }
        Object v = this.doy.get(string.toLowerCase());
        if (v instanceof aml) {
            aml aml2 = (aml)v;
            if (aml2.fac != null) {
                return aml2;
            }
            return null;
        }
        Set set2 = (Set)v;
        for (aml aml3 : set2) {
            if (aml3.fac == null) continue;
            return aml3;
        }
        return null;
    }

    private final aml afz(int n) {
        return (aml)this.doz.get(n);
    }

    private final aml acv(String string) {
        if (string == null) {
            nhv.aav(5, "SFObjectInfoManager", "registerPlayer(): CharacterName is null");
            assert (false);
            return null;
        }
        return (aml)this.dpa.get(string.toLowerCase());
    }

    private void aaa(aml aml2) {
        aml aml3 = (aml)this.doz.remove(aml2.dbz.getObjectSpaceGUID());
        if (aml3 != null) {
            nhv.aav(5, "SFObjectInfoManager", "registerPlayer(): Removed " + String.valueOf(aml3) + " from CharID map in order to register " + String.valueOf(aml2));
            assert (false);
        }
        if ((aml3 = (aml)this.dpa.get(aml2.aai.toLowerCase())) != null) {
            nhv.aav(5, "SFObjectInfoManager", "registerPlayer(): Removing " + String.valueOf(aml3) + " from CharName map in order to register " + String.valueOf(aml2));
            this.adi(aml3.dbz);
            aml3 = null;
        }
        this.doz.put(aml2.dbz.getObjectSpaceGUID(), aml2);
        this.dpa.put(aml2.aai.toLowerCase(), aml2);
        Object v = this.doy.get(aml2.aoo.toLowerCase());
        if (v == null) {
            this.doy.put(aml2.aoo.toLowerCase(), aml2);
        } else if (v instanceof aml) {
            aml3 = (aml)v;
            if (aml3.aaf(aml2)) {
                nhv.aav(5, "SFObjectInfoManager", "registerPlayer(): Removed " + String.valueOf(aml3) + " from Account map in order to register " + String.valueOf(aml2));
                aml3 = null;
                assert (false);
            }
            if (aml3 == null) {
                this.doy.put(aml2.aoo.toLowerCase(), aml2);
            } else {
                HashSet<aml> hashSet = new HashSet<aml>();
                hashSet.add(aml2);
                hashSet.add(aml3);
                this.doy.put(aml2.aoo.toLowerCase(), hashSet);
            }
        } else {
            HashSet hashSet = (HashSet)v;
            Iterator iterator = hashSet.iterator();
            while (iterator.hasNext()) {
                aml3 = (aml)iterator.next();
                if (!aml3.aaf(aml2)) continue;
                nhv.aav(5, "SFObjectInfoManager", "registerPlayer(): Removed " + String.valueOf(aml3) + " from Account map in order to register " + String.valueOf(aml2));
                iterator.remove();
                assert (false);
            }
            hashSet.add(aml2);
        }
        this.aab(aml2);
    }

    private void adi(SFGUID sFGUID) {
        Object v;
        aml aml2 = (aml)this.doz.remove(sFGUID.getObjectSpaceGUID());
        if (aml2 == null) {
            nhv.aav(5, "SFObjectInfoManager", "unregisterPlayer(): Couldn't find " + String.valueOf(sFGUID) + " in CharID map");
            return;
        }
        aml aml3 = (aml)this.dpa.remove(aml2.aai.toLowerCase());
        if (aml3 == null) {
            nhv.aav(5, "SFObjectInfoManager", "unregisterPlayer(): Player in CharID Map [" + String.valueOf(aml2) + "] not found in CharName map");
            assert (false);
        } else if (!aml3.aaf(aml2)) {
            nhv.aav(5, "SFObjectInfoManager", "unregisterPlayer(): Player in CharID Map [" + String.valueOf(aml2) + "] doesn't match player in CharName map [" + String.valueOf(aml3) + "]");
            return;
        }
        if ((v = this.doy.get(aml2.aoo.toLowerCase())) == null) {
            nhv.aav(5, "SFObjectInfoManager", "unregisterPlayer(): Player in CharID Map [" + String.valueOf(aml2) + "] not found in Account map");
            assert (false);
            return;
        }
        if (v instanceof aml) {
            aml3 = (aml)v;
            if (!aml3.aaf(aml2)) {
                nhv.aav(5, "SFObjectInfoManager", "unregisterPlayer(): Player in CharID Map [" + String.valueOf(aml2) + "] doesn't match player in Account Map [" + String.valueOf(aml3) + "]");
                assert (false);
                return;
            }
            this.doy.remove(v);
        } else {
            HashSet hashSet = (HashSet)v;
            Iterator iterator = hashSet.iterator();
            aml3 = null;
            while (iterator.hasNext()) {
                aml3 = (aml)iterator.next();
                if (aml3.aaf(aml2)) {
                    iterator.remove();
                    break;
                }
                aml3 = null;
            }
            if (aml3 == null) {
                nhv.aav(5, "SFObjectInfoManager", "unregisterPlayer(): Player in CharID Map [" + String.valueOf(aml2) + "] not found in Account Map's Set");
                assert (false);
                return;
            }
            if (hashSet.isEmpty()) {
                nhv.aav(5, "SFObjectInfoManager", "unregisterPlayer(): Account Map's Set is empty after removal of [" + String.valueOf(aml2) + "] - shouldn't happen");
                this.doy.remove(aml2.aoo.toLowerCase());
            } else if (hashSet.size() == 1) {
                aml aml4 = (aml)hashSet.iterator().next();
                this.doy.put(aml4.aoo.toLowerCase(), aml4);
            }
        }
        this.aad(aml2);
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, int n) {
        aml aml2 = (aml)this.doz.get(sFGUID.getObjectSpaceGUID());
        if (aml2 == null) {
            nhv.aav(5, "SFObjectInfoManager", "registerPlayerOnline(): Player " + String.valueOf(sFGUID) + " not registered");
            assert (false);
            return;
        }
        if (aml2.NodeID == n) {
            if (aml2.fac == null && sFGUID2 == null) {
                return;
            }
            if (aml2.fac != null && sFGUID2 != null && aml2.fac.equals(sFGUID2)) {
                return;
            }
        }
        aml2.fac = sFGUID2;
        aml2.NodeID = n;
        this.aac(aml2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 26881: {
                this.aab((gei)sFMessageBase);
                break;
            }
            case 26882: {
                this.aab((gen)sFMessageBase);
                break;
            }
            case 26883: {
                this.aaa((geh)sFMessageBase);
                break;
            }
            case 26884: {
                this.aaa((ged)sFMessageBase);
                break;
            }
            case 26886: {
                this.aaa((gec)sFMessageBase);
                break;
            }
            case 26887: {
                this.aaa((gel)sFMessageBase);
                break;
            }
            case 26890: {
                this.aaa((gej)sFMessageBase);
                break;
            }
            case 11034: {
                gxy gxy2 = (gxy)sFMessageBase;
                if (gxy2.akci == 26889) {
                    this.aaa(gxy2);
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

    private final void aab(gei gei2) {
        if (gei2.aol == 0) {
            nhv.aav(5, "SFObjectInfoManager", "handleObjectInfoManagerUnregisterPlayerMessage(): AccountID is 0");
            return;
        }
        if (gei2.aoo == null) {
            nhv.aav(5, "SFObjectInfoManager", "handleObjectInfoManagerRegisterPlayerMessage(): AccountName is null");
            return;
        }
        if (gei2.aai == null) {
            nhv.aav(5, "SFObjectInfoManager", "handleObjectInfoManagerUnregisterPlayerMessage(): CharacterName is null");
            assert (false);
            return;
        }
        if (gei2.dbz == null) {
            nhv.aav(5, "SFObjectInfoManager", "handleObjectInfoManagerRegisterPlayerMessage(): PSOGUID is null");
            return;
        }
        aml aml2 = new aml();
        aml2.NodeID = 0;
        aml2.fac = null;
        aml2.aol = gei2.aol;
        aml2.aoo = gei2.aoo;
        aml2.aai = gei2.aai;
        aml2.dbz = gei2.dbz;
        this.aaa(aml2);
    }

    private final void aab(gen gen2) {
        if (gen2.dbz == null) {
            nhv.aav(5, "SFObjectInfoManager", "handleObjectInfoManagerUnregisterPlayerMessage(): PSOGUID is null");
            return;
        }
        this.adi(gen2.dbz);
    }

    private final void aaa(geh geh2) {
        if (geh2.dbz == null) {
            nhv.aav(5, "SFObjectInfoManager", "handleObjectInfoManagerLookupPlayerRequestMessage(): PSOGUID is null");
            assert (false);
            return;
        }
        if (geh2.fac != null && geh2.NodeID == 0) {
            nhv.aav(5, "SFObjectInfoManager", "handleObjectInfoManagerPlayerOnlineMessage(): POGUID is set but NodeID is 0");
            assert (false);
            return;
        }
        if (geh2.fac == null && geh2.NodeID != 0) {
            nhv.aav(5, "SFObjectInfoManager", "handleObjectInfoManagerPlayerOnlineMessage(): POGUID is null but NodeID is set");
            assert (false);
            return;
        }
        this.aaa(geh2.dbz, geh2.fac, geh2.NodeID);
    }

    private final void aaa(ged ged2) {
        gee gee2 = (gee)this.MessageDelegator.aap(26885, this.getGUID(), ged2.aej());
        gee2.nhn = ged2.nhn;
        gee2.dpi = ged2.dpi;
        if (ged2.dpi == null) {
            nhv.aav(5, "SFObjectInfoManager", "handleObjectInfoManagerLookupPlayerRequestMessage(): Key is null");
            assert (false);
        } else {
            gee2.aiww = this.aab(ged2.dpi);
        }
        this.MessageDelegator.abc(gee2);
    }

    private final void aaa(gec gec2) {
        if (gec2.dpi == null) {
            nhv.aav(5, "SFObjectInfoManager", "handleObjectInfoManagerForwardMessage(): Key is null");
            assert (false);
            return;
        }
        if (gec2.aiwv == null) {
            nhv.aav(5, "SFObjectInfoManager", "handleObjectInfoManagerForwardMessage(): MessageToForward is null");
            assert (false);
            return;
        }
        aml[] amlArray = this.aab(gec2.dpi);
        if (amlArray == null || amlArray.length == 0) {
            return;
        }
        for (aml aml2 : amlArray) {
            SFMessageBase sFMessageBase = (SFMessageBase)gec2.aiwv.clone();
            sFMessageBase.bfa(aml2.dbz);
            this.MessageDelegator.abc(sFMessageBase);
        }
    }

    private final void aaa(gel gel2) {
        switch (gel2.aixb) {
            case 1: {
                this.aab(gel2);
                break;
            }
            case 2: {
                this.aac(gel2);
                break;
            }
            case 3: {
                this.aad(gel2);
                break;
            }
            default: {
                this.aaa(gel2.aej(), 1, gel2.nhn, null);
                nhv.aav(5, "SFObjectInfoManager", "handleObjectInfoManagerSensorRequestMessage() : Invalid Sensor-Type, " + gel2.aixb + "!");
                assert (false);
                break;
            }
        }
    }

    private final void aab(gel gel2) {
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFObjectInfoManager", "handleObjectInfoManagerCreateSensorRequestMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        if (gel2.aixc == null) {
            this.aaa(gel2.aej(), 2, gel2.nhn, null);
            nhv.aav(5, "SFObjectInfoManager", "handleObjectInfoManagerCreateSensorRequestMessage() : Sensor key is null!");
            assert (false);
            return;
        }
        Set set2 = null;
        ail ail2 = null;
        switch (gel2.aixc.ehv) {
            case 1: 
            case 2: {
                if (gel2.aixc.fah == null || gel2.aixc.fah.length() == 0) {
                    this.aaa(gel2.aej(), 3, gel2.nhn, null);
                    nhv.aav(5, "SFObjectInfoManager", "handleObjectInfoManagerCreateSensorRequestMessage() : Sensor key is invalid - String key-type indicated, but invalid string-data supplied!");
                    assert (false);
                    return;
                }
                if (!this.doy.containsKey(gel2.aixc.fah.toLowerCase())) {
                    this.aaa(gel2.aej(), 3, gel2.nhn, null);
                    return;
                }
                set2 = (Set)this.dpb.get(gel2.aixc.fah.toLowerCase());
                break;
            }
            case 3: {
                if (gel2.aixc.fah == null || gel2.aixc.fah.length() == 0) {
                    this.aaa(gel2.aej(), 3, gel2.nhn, null);
                    nhv.aav(5, "SFObjectInfoManager", "handleObjectInfoManagerCreateSensorRequestMessage() : Sensor key is invalid - String key-type indicated, but invalid string-data supplied!");
                    assert (false);
                    return;
                }
                if (!this.dpa.containsKey(gel2.aixc.fah.toLowerCase())) {
                    this.aaa(gel2.aej(), 3, gel2.nhn, null);
                    return;
                }
                set2 = (Set)this.dpc.get(gel2.aixc.fah.toLowerCase());
                break;
            }
            case 4: {
                if (gel2.aixc.fai < 0) {
                    this.aaa(gel2.aej(), 3, gel2.nhn, null);
                    nhv.aav(5, "SFObjectInfoManager", "handleObjectInfoManagerCreateSensorRequestMessage() : Sensor key is invalid - Integer key-type indicated, but negative integer-data supplied");
                    assert (false);
                    return;
                }
                if (!this.doz.containsKey(gel2.aixc.fai)) {
                    this.aaa(gel2.aej(), 3, gel2.nhn, null);
                    return;
                }
                set2 = (Set)this.dpd.get(gel2.aixc.fai);
            }
        }
        if (set2 != null) {
            for (ail ail3 : set2) {
                if (ail3.dph.compareTo(gel2.aej()) != 0) continue;
                ail2 = ail3;
                break;
            }
            if (ail2 != null) {
                this.aaa(gel2.aej(), 4, gel2.nhn, null);
                return;
            }
        }
        ail2 = new ail(this.MessageDelegator.kbu(), gel2.aej(), gel2.aixc);
        this.dpe.put(ail2.GUID, ail2);
        if (set2 != null) {
            set2.add(ail2);
        } else {
            set2 = ner.rzl();
            set2.add(ail2);
            switch (gel2.aixc.ehv) {
                case 1: 
                case 2: {
                    this.dpb.put(gel2.aixc.fah.toLowerCase(), set2);
                    break;
                }
                case 3: {
                    this.dpc.put(gel2.aixc.fah.toLowerCase(), set2);
                    break;
                }
                case 4: {
                    this.dpd.put(gel2.aixc.fai, set2);
                }
            }
        }
        set2 = (Set)this.dpf.get(gel2.aej());
        if (set2 != null) {
            set2.add(ail2);
        } else {
            set2 = ner.rzl();
            set2.add(ail2);
            this.dpf.put(gel2.aej(), set2);
        }
        this.aaa(gel2.aej(), 0, gel2.nhn, ail2.GUID);
    }

    private final void aac(gel gel2) {
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFObjectInfoManager", "handleObjectInfoManagerRemoveSensorRequestMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        ail ail2 = null;
        Set set2 = null;
        if (gel2.dhk != null) {
            ail2 = (ail)this.dpe.remove(gel2.dhk);
            if (ail2 == null) {
                this.aaa(gel2.aej(), 5, gel2.nhn, null);
                nhv.aav(5, "SFObjectInfoManager", "handleObjectInfoManagerRemoveSensorRequestMessage() : No sensor found matching supplied GUID! GUID: " + gel2.dhk.toString());
                return;
            }
        } else {
            if (gel2.aixc == null) {
                this.aaa(gel2.aej(), 2, gel2.nhn, null);
                nhv.aav(5, "SFObjectInfoManager", "handleObjectInfoManagerRemoveSensorRequestMessage() : No sensor key or GUID supplied!");
                return;
            }
            switch (gel2.aixc.ehv) {
                case 1: 
                case 2: {
                    set2 = (Set)this.dpb.get(gel2.aixc.fah.toLowerCase());
                    break;
                }
                case 3: {
                    set2 = (Set)this.dpc.get(gel2.aixc.fah.toLowerCase());
                    break;
                }
                case 4: {
                    set2 = (Set)this.dpd.get(gel2.aixc.fai);
                }
            }
            if (set2 != null) {
                for (ail ail3 : set2) {
                    if (ail3.dph.compareTo(gel2.aej()) != 0) continue;
                    ail2 = ail3;
                    break;
                }
            }
            if (ail2 == null) {
                this.aaa(gel2.aej(), 5, gel2.nhn, null);
                nhv.aav(5, "SFObjectInfoManager", "handleObjectInfoManagerRemoveSensorRequestMessage() : No sensor found that matches the supplied key and the message sender's GUID! Key: " + gel2.aixc.toString() + ", Sender GUID: " + gel2.aej().toString());
                return;
            }
            this.dpe.remove(ail2.GUID);
        }
        switch (ail2.dpi.ehv) {
            case 1: 
            case 2: {
                set2 = (Set)this.dpb.get(ail2.dpi.fah.toLowerCase());
                if (set2 == null) break;
                set2.remove(ail2);
                if (!set2.isEmpty()) break;
                this.dpb.remove(ail2.dpi.fah.toLowerCase());
                break;
            }
            case 3: {
                set2 = (Set)this.dpc.get(ail2.dpi.fah.toLowerCase());
                if (set2 == null) break;
                set2.remove(ail2);
                if (!set2.isEmpty()) break;
                this.dpc.remove(ail2.dpi.fah.toLowerCase());
                break;
            }
            case 4: {
                set2 = (Set)this.dpd.get(ail2.dpi.fai);
                if (set2 == null) break;
                set2.remove(ail2);
                if (!set2.isEmpty()) break;
                this.dpd.remove(ail2.dpi.fai);
            }
        }
        set2 = (Set)this.dpf.get(ail2.dph);
        set2.remove(ail2);
        if (set2.isEmpty()) {
            this.dpf.remove(ail2.dph);
        }
        this.MessageDelegator.bel(ail2.GUID);
        this.aaa(gel2.aej(), 0, gel2.nhn, null);
    }

    private final void aad(gel gel2) {
        assert (false);
    }

    private final void aaa(gej gej2) {
        if (gej2.dbz == null) {
            nhv.aav(5, "SFObjectInfoManager", "handleObjectInfoManagerRenamePlayerMessage(): PSOGUID is null");
            assert (false);
            return;
        }
        if (gej2.aiwx == null) {
            nhv.aav(5, "SFObjectInfoManager", "handleObjectInfoManagerRenamePlayerMessage(): NewPlayerName is null");
            assert (false);
            return;
        }
        aml aml2 = (aml)this.doz.get(gej2.dbz.getObjectSpaceGUID());
        if (aml2 == null) {
            nhv.aav(5, "SFObjectInfoManager", "handleObjectInfoManagerRenamePlayerMessage(): No player found for " + String.valueOf(gej2.dbz));
            assert (false);
            return;
        }
        aml aml3 = (aml)this.dpa.remove(aml2.aai.toLowerCase());
        if (aml3 == null) {
            nhv.aav(5, "SFObjectInfoManager", "handleObjectInfoManagerRenamePlayerMessage(): Player [" + String.valueOf(aml2) + "] not found in CharName map");
            assert (false);
        }
        aml2.aai = gej2.aiwx;
        this.dpa.put(aml2.aai.toLowerCase(), aml2);
    }

    private final void aaa(SFGUID sFGUID, int n, int n2, SFGUID sFGUID2) {
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFObjectInfoManager", "sendObjectInfoManagerSensorResponseMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        gem gem2 = (gem)this.MessageDelegator.aap(26888, this.GUID, sFGUID);
        gem2.aixi = n;
        gem2.nhn = n2;
        gem2.dhk = sFGUID2;
        this.MessageDelegator.abd(gem2);
    }

    private void aab(aml aml2) {
    }

    private void aac(aml aml2) {
        aml[] amlArray = new aml[]{aml2};
        Set set2 = null;
        set2 = (Set)this.dpb.get(aml2.aoo.toLowerCase());
        if (set2 != null) {
            this.aaa(set2, amlArray);
        }
        set2 = null;
        set2 = (Set)this.dpc.get(aml2.aai.toLowerCase());
        if (set2 != null) {
            this.aaa(set2, amlArray);
        }
        set2 = null;
        set2 = (Set)this.dpd.get(aml2.dbz.getObjectSpaceGUID());
        if (set2 != null) {
            this.aaa(set2, amlArray);
        }
    }

    private void aad(aml aml2) {
        aml[] amlArray = new aml[]{aml2};
        Set set2 = null;
        set2 = (Set)this.dpb.get(aml2.aoo.toLowerCase());
        if (set2 != null) {
            this.aaa(set2, amlArray);
        }
        set2 = null;
        set2 = (Set)this.dpc.get(aml2.aai.toLowerCase());
        if (set2 != null) {
            this.aaa(set2, amlArray);
        }
        set2 = null;
        set2 = (Set)this.dpd.get(aml2.dbz.getObjectSpaceGUID());
        if (set2 != null) {
            this.aaa(set2, amlArray);
        }
    }

    private void aaa(Set set2, aml[] amlArray) {
        for (ail ail2 : set2) {
            this.aaa(ail2.dph, ail2.GUID, ail2.dpi, amlArray);
        }
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, amm amm2, aml[] amlArray) {
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFObjectInfoManager", "sendObjectInfoManagerSensorEventMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        gek gek2 = (gek)this.MessageDelegator.aap(26889, this.GUID, sFGUID);
        gek2.dhk = sFGUID2;
        gek2.dpi = amm2;
        gek2.aiww = amlArray;
        gek2.acom = true;
        this.MessageDelegator.abd(gek2);
    }

    private void aaa(gxy gxy2) {
        Set set2 = (Set)this.dpf.remove(gxy2.akcl);
        if (set2 != null && !set2.isEmpty()) {
            for (ail ail2 : set2) {
                this.dpe.remove(ail2.GUID);
                switch (ail2.dpi.ehv) {
                    case 1: 
                    case 2: {
                        Set set3 = (Set)this.dpb.get(ail2.dpi.fah.toLowerCase());
                        if (set3 == null) break;
                        set3.remove(ail2);
                        if (!set3.isEmpty()) break;
                        this.dpb.remove(ail2.dpi.fah.toLowerCase());
                        break;
                    }
                    case 3: {
                        Set set3 = (Set)this.dpc.get(ail2.dpi.fah.toLowerCase());
                        if (set3 == null) break;
                        set3.remove(ail2);
                        if (!set3.isEmpty()) break;
                        this.dpc.remove(ail2.dpi.fah.toLowerCase());
                        break;
                    }
                    case 4: {
                        Set set3 = (Set)this.dpd.get(ail2.dpi.fai);
                        if (set3 == null) break;
                        set3.remove(ail2);
                        if (!set3.isEmpty()) break;
                        this.dpd.remove(ail2.dpi.fai);
                    }
                }
                this.MessageDelegator.bel(ail2.GUID);
            }
            set2.clear();
        }
    }
}

