// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.physicalobject.guardtowers.SFGuardTowerKOSPolicy;
import spenefett.gamelogic.framework.webgate.Filters$StructureStateFilters;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class bkq
extends esw {
    private asd jM = null;
    private Map cAo = kvs.cgz();
    private float cAp = 0.0f;
    private float cAq = 0.0f;
    private Map cAr = kvs.cgz();
    private int cAs = 0;
    private boolean cAt = true;
    private boolean cAu = true;

    public bkq(asd asd2) {
        this.jM = asd2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 18700: {
                this.a((krh)sFMessageBase);
                break;
            }
            case 18699: {
                this.a((iew)sFMessageBase);
                break;
            }
            case 13856: {
                this.a((equ)sFMessageBase);
                break;
            }
            case 18701: {
                this.a((bjv)sFMessageBase);
                break;
            }
            case 18702: {
                this.a((gqv)sFMessageBase);
                break;
            }
            case 18706: {
                this.a((hr)sFMessageBase);
                break;
            }
            case 18698: {
                this.a((iki)sFMessageBase);
                break;
            }
            case 18713: {
                this.a((fj)sFMessageBase);
                break;
            }
            case 18722: {
                this.a((hlc)sFMessageBase);
                break;
            }
            case 12812: {
                this.a((aem)sFMessageBase);
                break;
            }
            case 18721: {
                this.a((dpf)sFMessageBase);
                break;
            }
            case 18731: {
                this.a((eux)sFMessageBase);
                break;
            }
            case 18740: {
                this.a((mbe)sFMessageBase);
                break;
            }
        }
    }

    private void a(gqv gqv2) {
        int n2;
        String[] stringArray;
        int objectArray5;
        Object[] i2;
        Object[] n22;
        Object object;
        Object object2;
        SFGUID[] sFGUIDArray;
        Object[] objectArray322;
        if (this.cAo.isEmpty()) {
            hms hms2 = (hms)this.MessageDelegator.a(18703, this.jM.getGUID(), gqv2.cC());
            this.MessageDelegator.a(gqv2, hms2);
            this.MessageDelegator.w(hms2);
            return;
        }
        if (gqv2.hBr) {
            SFGUID[] sFGUIDArray2 = new SFGUID[this.cAo.size()];
            String[] stringArray2 = new String[this.cAo.size()];
            String[] stringArray3 = new String[this.cAo.size()];
            float[] fArray = new float[this.cAo.size()];
            float[] fArray2 = new float[this.cAo.size()];
            int[] nArray = new int[this.cAo.size()];
            int[] nArray2 = new int[this.cAo.size()];
            boolean[] blArray = new boolean[this.cAo.size()];
            SFVector3[] sFVector3Array = new SFVector3[this.cAo.size()];
            int n4 = 0;
            for (Map.Entry object32 : this.cAo.entrySet()) {
                SFGUID n5 = (SFGUID)object32.getKey();
                bbv arrayList = (bbv)object32.getValue();
                sFGUIDArray2[n4] = n5;
                stringArray2[n4] = arrayList.pe();
                stringArray3[n4] = hsj.ch(arrayList.zl());
                fArray[n4] = arrayList.Im();
                fArray2[n4] = arrayList.Ik();
                nArray[n4] = arrayList.Ij();
                nArray2[n4] = arrayList.Il();
                blArray[n4] = arrayList.Io();
                sFVector3Array[n4] = arrayList.zl();
                ++n4;
            }
            hms sFVector3Array3 = (hms)this.MessageDelegator.a(18703, this.jM.getGUID(), gqv2.cC());
            sFVector3Array3.fGE = sFGUIDArray2;
            sFVector3Array3.fGF = stringArray2;
            sFVector3Array3.ipu = stringArray3;
            sFVector3Array3.ipv = fArray;
            sFVector3Array3.ipw = fArray2;
            sFVector3Array3.ipx = nArray;
            sFVector3Array3.ipy = nArray2;
            sFVector3Array3.ipz = blArray;
            sFVector3Array3.fGG = sFVector3Array;
            sFVector3Array3.ipA = this.cAo.size();
            this.MessageDelegator.a(gqv2, sFVector3Array3);
            this.MessageDelegator.w(sFVector3Array3);
            return;
        }
        if (gqv2.kb != null) {
            if (!this.cAo.containsKey(gqv2.kb)) {
                hms hms3 = (hms)this.MessageDelegator.a(18703, this.jM.getGUID(), gqv2.cC());
                this.MessageDelegator.a(gqv2, hms3);
                this.MessageDelegator.w(hms3);
                return;
            }
            bbv bbv3 = (bbv)this.cAo.get(gqv2.kb);
            hms hms4 = (hms)this.MessageDelegator.a(18703, this.jM.getGUID(), gqv2.cC());
            hms4.fGE = new SFGUID[]{gqv2.kb};
            hms4.fGF = new String[]{bbv3.pe()};
            hms4.ipu = new String[]{hsj.ch(bbv3.zl())};
            hms4.ipv = new float[]{bbv3.Im()};
            hms4.ipw = new float[]{bbv3.Ik()};
            hms4.ipx = new int[]{bbv3.Ij()};
            hms4.ipy = new int[]{bbv3.Il()};
            hms4.ipz = new boolean[]{bbv3.Io()};
            hms4.fGG = new SFVector3[]{bbv3.zl()};
            hms4.ipA = 1;
            this.MessageDelegator.a(gqv2, hms4);
            this.MessageDelegator.w(hms4);
            return;
        }
        String string = gqv2.fG;
        boolean bl2 = string != null;
        Map map2 = kvs.cgz();
        for (Object[] objectArray322 : this.cAo.keySet()) {
            sFGUIDArray = (SFGUID[])this.cAo.get(objectArray322);
            object2 = sFGUIDArray.pe();
            if (bl2) {
                if (string == null || !((String)object2).toLowerCase().contains(string.toLowerCase())) continue;
                map2.put(object2, objectArray322);
                continue;
            }
            map2.put(object2, objectArray322);
        }
        Object[] objectArray4 = new String[map2.size()];
        objectArray322 = new String[map2.size()];
        sFGUIDArray = new SFGUID[map2.size()];
        object2 = new float[map2.size()];
        float[] fArray = new float[map2.size()];
        int[] nArray = new int[map2.size()];
        int[] nArray3 = new int[map2.size()];
        boolean[] blArray = new boolean[map2.size()];
        SFVector3[] sFVector3Array = new SFVector3[map2.size()];
        int n3 = 0;
        for (String n6 : map2.keySet()) {
            SFGUID bl3 = (SFGUID)map2.get(n6);
            object = (bbv)this.cAo.get(bl3);
            n22 = ((bbv)object).zl();
            i2 = hsj.ch((SFVector3)n22);
            objectArray4[n3] = n6;
            objectArray322[n3] = i2;
            sFGUIDArray[n3] = bl3;
            object2[n3] = ((bbv)object).Im();
            fArray[n3] = ((bbv)object).Ik();
            nArray[n3] = ((bbv)object).Ij();
            nArray3[n3] = ((bbv)object).Il();
            blArray[n3] = ((bbv)object).Io();
            ++n3;
        }
        ArrayList arrayList = kvs.cgy();
        int n4 = gqv2.hBq;
        boolean bl3 = gqv2.hBp.equals("desc");
        object = SFDarkfallConfig$SortSearchBy.CITY_NAME;
        if (SFDarkfallConfig$SortSearchBy.isValidOrdinal(n4)) {
            object = SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n4);
        }
        switch (kuv.cQb[((Enum)object).ordinal()]) {
            case 1: {
                this.a(arrayList, objectArray4, sFGUIDArray, bl3);
                break;
            }
            case 2: {
                this.a(arrayList, objectArray322, sFGUIDArray, bl3);
                break;
            }
            case 3: {
                n22 = new Boolean[blArray.length];
                for (int bbv4 = 0; bbv4 < blArray.length; ++bbv4) {
                    n22[bbv4] = blArray[bbv4];
                }
                this.a(arrayList, n22, sFGUIDArray, bl3);
                break;
            }
            case 4: {
                i2 = new Float[nArray3.length];
                for (objectArray5 = 0; objectArray5 < nArray3.length; ++objectArray5) {
                    Float i3 = Float.valueOf((float)nArray[objectArray5] / (float)nArray3[objectArray5]);
                    i2[objectArray5] = i3;
                }
                this.a(arrayList, i2, sFGUIDArray, bl3);
                break;
            }
            case 5: {
                Object[] sFVector3 = new Float[((Object)object2).length];
                for (int string3 = 0; string3 < ((Object)object2).length; ++string3) {
                    stringArray = Float.valueOf(fArray[string3] / object2[string3]);
                    sFVector3[string3] = stringArray;
                }
                this.a(arrayList, sFVector3, sFGUIDArray, bl3);
                break;
            }
            default: {
                this.a(arrayList, objectArray4, sFGUIDArray, bl3);
            }
        }
        assert (arrayList.size() == map2.size());
        for (n2 = 0; n2 < arrayList.size(); ++n2) {
            bbv n7 = (bbv)arrayList.get(n2);
            SFVector3 sFVector3 = n7.zl();
            String sFGUIDArray3 = hsj.ch(sFVector3);
            sFGUIDArray[n2] = n7.el();
            objectArray4[n2] = n7.pe();
            objectArray322[n2] = sFGUIDArray3;
            object2[n2] = n7.Im();
            fArray[n2] = n7.Ik();
            nArray[n2] = n7.Ij();
            nArray3[n2] = n7.Il();
            blArray[n2] = n7.Io();
            sFVector3Array[n2] = sFVector3;
        }
        n2 = gqv2.SU;
        if (n2 > map2.size() || n2 < 0) {
            n2 = 0;
        }
        int n5 = 0;
        n5 = gqv2.SV + n2 <= map2.size() ? gqv2.SV : gqv2.SV - (gqv2.SV - (map2.size() - n2));
        if (n5 == 0) {
            n5 = map2.size() <= 20 ? map2.size() : 20;
        }
        objectArray5 = 0;
        SFGUID[] sFGUIDArray2 = new SFGUID[n5];
        stringArray = new String[n5];
        String[] stringArray2 = new String[n5];
        float[] fArray2 = new float[n5];
        float[] fArray3 = new float[n5];
        int[] nArray2 = new int[n5];
        int[] nArray4 = new int[n5];
        boolean[] blArray2 = new boolean[n5];
        SFVector3[] sFVector3Array2 = new SFVector3[n5];
        try {
            System.arraycopy(sFGUIDArray, n2, sFGUIDArray2, 0, sFGUIDArray2.length);
            System.arraycopy(objectArray4, n2, stringArray, 0, stringArray.length);
            System.arraycopy(objectArray322, n2, stringArray2, 0, stringArray2.length);
            System.arraycopy(object2, n2, fArray2, 0, fArray2.length);
            System.arraycopy(fArray, n2, fArray3, 0, fArray3.length);
            System.arraycopy(nArray, n2, nArray2, 0, nArray2.length);
            System.arraycopy(nArray3, n2, nArray4, 0, nArray4.length);
            System.arraycopy(blArray, n2, blArray2, 0, blArray2.length);
            System.arraycopy(sFVector3Array, n2, sFVector3Array2, 0, sFVector3Array2.length);
            objectArray5 = map2.size();
        }
        catch (IndexOutOfBoundsException hms5) {
            assert (false);
            sFGUIDArray2 = null;
            stringArray = null;
            stringArray2 = null;
            fArray2 = null;
            fArray3 = null;
            nArray2 = null;
            nArray4 = null;
            blArray2 = null;
            sFVector3Array2 = null;
        }
        hms hms2 = (hms)this.MessageDelegator.a(18703, this.jM.getGUID(), gqv2.cC());
        hms2.fGE = sFGUIDArray2;
        hms2.fGF = stringArray;
        hms2.ipu = stringArray2;
        hms2.ipv = fArray2;
        hms2.ipw = fArray3;
        hms2.ipx = nArray2;
        hms2.ipy = nArray4;
        hms2.ipz = blArray2;
        hms2.fGG = sFVector3Array2;
        hms2.ipA = objectArray5;
        this.MessageDelegator.a(gqv2, hms2);
        this.MessageDelegator.w(hms2);
    }

    private List a(List list, Object[] objectArray, SFGUID[] sFGUIDArray, boolean bl2) {
        Map map2 = kvs.cgz();
        for (int i2 = 0; i2 < sFGUIDArray.length; ++i2) {
            map2.put(sFGUIDArray[i2], objectArray[i2]);
        }
        List list2 = bdr.d(map2);
        for (int i3 = 0; i3 < list2.size(); ++i3) {
            Map.Entry entry = (Map.Entry)list2.get(i3);
            SFGUID sFGUID = (SFGUID)entry.getKey();
            bbv bbv2 = (bbv)this.cAo.get(sFGUID);
            list.add(bbv2);
        }
        if (bl2) {
            Collections.reverse(list);
        }
        return list;
    }

    private void a(equ equ2) {
        SFGUID[] sFGUIDArray = new SFGUID[this.cAo.size()];
        SFVector3[] sFVector3Array = new SFVector3[this.cAo.size()];
        int n2 = 0;
        for (bbv bbv2 : this.cAo.values()) {
            sFGUIDArray[n2] = bbv2.el();
            sFVector3Array[n2] = bbv2.zl();
            ++n2;
        }
        gcf gcf2 = (gcf)this.MessageDelegator.a(13857, this.jM.getGUID(), equ2.cC());
        this.MessageDelegator.a(equ2, gcf2);
        gcf2.hdl = sFGUIDArray;
        gcf2.hdm = sFVector3Array;
        this.MessageDelegator.w(gcf2);
    }

    private void a(krh krh2) {
        SFGUID[] sFGUIDArray;
        lxm lxm2;
        if (this.cAo.containsKey(krh2.el())) {
            assert (false);
            this.cAo.remove(krh2.el());
        }
        bbv bbv2 = new bbv(this);
        bbv2.bB(krh2.AY());
        bbv2.r(krh2.el());
        bbv2.E(krh2.zl());
        bbv2.bp(krh2.zn());
        bbv2.gR(krh2.Ij());
        bbv2.bW(krh2.Ik());
        bbv2.gU(krh2.Il());
        bbv2.bX(krh2.Im());
        bbv2.bp(krh2.pe());
        bbv2.initialize();
        this.cAo.put(krh2.el(), bbv2);
        this.a(bbv2);
        this.Qo();
        fsj fsj2 = new fsj(this.jM.oP());
        fsj fsj3 = new fsj(krh2.pe());
        this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NEW_OWNER, fsj2, fsj3);
        this.jM.b(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NEW_OWNER_GLOBAL, fsj2, fsj3);
        if (!this.jM.Dd().dZ().isEmpty()) {
            lxm2 = (ifz)this.MessageDelegator.a(18708, this.jM.getGUID(), krh2.el());
            sFGUIDArray = new SFGUID[this.jM.Dd().dZ().size()];
            this.jM.Dd().dZ().toArray(sFGUIDArray);
            ((ifz)lxm2).iOI = sFGUIDArray;
            this.MessageDelegator.w(lxm2);
        }
        if (!this.jM.Dd().ea().isEmpty() || !this.jM.Dd().eb().isEmpty()) {
            lxm2 = (bih)this.MessageDelegator.a(18710, this.jM.getGUID(), krh2.el());
            ((bih)lxm2).cue = null;
            ((bih)lxm2).cuf = null;
            if (!this.jM.Dd().ea().isEmpty()) {
                sFGUIDArray = new SFGUID[this.jM.Dd().ea().size()];
                this.jM.Dd().ea().toArray(sFGUIDArray);
                ((bih)lxm2).cue = sFGUIDArray;
            } else {
                ((bih)lxm2).cue = new SFGUID[0];
            }
            if (!this.jM.Dd().eb().isEmpty()) {
                sFGUIDArray = new SFGUID[this.jM.Dd().eb().size()];
                this.jM.Dd().eb().toArray(sFGUIDArray);
                ((bih)lxm2).cuf = sFGUIDArray;
            } else {
                ((bih)lxm2).cuf = new SFGUID[0];
            }
            this.MessageDelegator.w(lxm2);
        }
        lxm2 = (glk)this.MessageDelegator.a(18712, this.jM.getGUID(), krh2.el());
        ((glk)lxm2).qE(this.jM.Dd().ec().ordinal());
        this.MessageDelegator.w(lxm2);
        this.jM.bd(bbv2.el());
    }

    private void a(iew iew2) {
        bbv bbv2 = (bbv)this.cAo.get(iew2.el());
        if (bbv2 == null) {
            assert (false);
            return;
        }
        if ((iew2.bCo() & 4) > 0) {
            bbv2.gR(iew2.Ij());
            bbv2.gU(iew2.Il());
        }
        if ((iew2.bCo() & 1) > 0) {
            bbv2.bW(iew2.Ik());
            this.Qo();
        }
        if ((iew2.bCo() & 2) > 0) {
            bbv2.b(iew2.bCm(), iew2.bCn());
            bbv2.d(iew2.bCp(), iew2.bCq());
        }
    }

    private void a(hr hr2) {
        bbv bbv2 = (bbv)this.cAo.get(hr2.kb);
        if (bbv2 == null) {
            return;
        }
        bbv2.a(hr2);
    }

    private void a(iki iki2) {
        bbv bbv2 = (bbv)this.cAo.get(iki2.cC());
        if (bbv2 == null) {
            return;
        }
        bbv2.cb(iki2.Io());
    }

    private void a(hlc hlc2) {
        if (hlc2.kT == null) {
            return;
        }
        if (hlc2.iot <= 0) {
            return;
        }
        fsj fsj2 = this.dk(hlc2.cC());
        if (fsj2 == null) {
            return;
        }
        if (this.jM.bL(hlc2.kT)) {
            if (this.cAt) {
                bxt bxt2 = this.jM.bQ(hlc2.kT);
                assert (bxt2 != null);
                if (hsj.bvJ().isDescendant(hlc2.iot, lft.leA)) {
                    this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_RESOURCE_SPAWN_USED_BY_MEMBER, bxt2.YP().getAccessLevelNameUtterance(), bxt2.YS(), bxt2.YT(), fsj2, this.il(hlc2.iot));
                } else if (hsj.bvJ().isDescendant(hlc2.iot, lft.leF)) {
                    this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_WORKSTATION_USED_BY_MEMBER, bxt2.YP().getAccessLevelNameUtterance(), bxt2.YS(), bxt2.YT(), fsj2, this.il(hlc2.iot));
                }
            }
            return;
        }
        if (!this.cAu) {
            return;
        }
        gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), hlc2.kT);
        gmi2.j(this.cAs);
        this.MessageDelegator.w(gmi2);
        this.cAr.put(this.cAs, hlc2);
        ++this.cAs;
    }

    private void a(eux eux2) {
        bbv bbv2 = this.di(eux2.kb);
        if (bbv2 == null) {
            return;
        }
        this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_GOLD_INCOME_REPORT, lft.Jo(eux2.akl), new fsj(Integer.toString(eux2.jW)), bbv2.Ip());
        this.jM.y(lft.las, eux2.jW);
        jot[] jotArray = new jot[]{new jot(lft.las, eux2.jW, true)};
        aaa aaa2 = (aaa)this.MessageDelegator.a(3585, this.getGUID(), bvd.cZm);
        aaa2.L = this.jM.getGUID();
        aaa2.dT = lft.Jo(eux2.akl).h();
        aaa2.ObjectType = 3;
        aaa2.abF = jotArray;
        this.MessageDelegator.w(aaa2);
    }

    private void a(dpf dpf2) {
    }

    private void a(aem aem2) {
        hlc hlc2 = (hlc)this.cAr.remove(aem2.ac());
        if (hlc2 == null) {
            return;
        }
        if (!this.cAu) {
            return;
        }
        if (aem2.us() == null || aem2.ut() == null) {
            return;
        }
        fsj fsj2 = this.dk(hlc2.cC());
        if (fsj2 == null) {
            return;
        }
        fsj fsj3 = new fsj(aem2.us());
        fsj fsj4 = new fsj(aem2.ut());
        fsj fsj5 = null;
        fsj fsj6 = null;
        if (aem2.oP() != null) {
            fsj5 = new fsj(aem2.oP());
            if (!SFClanAccessLevelType.isValidOrdinal(aem2.uB())) {
                fsj6 = new fsj("Unknown");
            } else {
                SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(aem2.uB());
                fsj6 = sFClanAccessLevelType.getAccessLevelNameUtterance();
            }
        }
        if (hsj.bvJ().isDescendant(hlc2.iot, lft.leA)) {
            if (fsj5 == null) {
                this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_RESOURCE_SPAWN_USED_BY_NONMEMBER_CLANLESS, fsj3, fsj4, fsj2, this.il(hlc2.iot));
            } else {
                this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_RESOURCE_SPAWN_USED_BY_NONMEMBER, fsj6, fsj3, fsj4, fsj5, fsj2, this.il(hlc2.iot));
            }
        } else if (hsj.bvJ().isDescendant(hlc2.iot, lft.leF)) {
            if (fsj5 == null) {
                this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_WORKSTATION_USED_BY_NONMEMBER_CLANLESS, fsj3, fsj4, fsj2, this.il(hlc2.iot));
            } else {
                this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_WORKSTATION_USED_BY_NONMEMBER, fsj6, fsj3, fsj4, fsj5, fsj2, this.il(hlc2.iot));
            }
        }
    }

    private fsj il(int n2) {
        if (n2 < 0) {
            return null;
        }
        if (n2 == lft.leG) {
            return new fsj("Farm");
        }
        if (n2 == lft.leK) {
            return new fsj("Stone Quarry");
        }
        if (n2 == lft.leL) {
            return new fsj("Timber Quarry");
        }
        if (n2 == lft.leH) {
            return new fsj("Basic Mine");
        }
        if (n2 == lft.leI) {
            return new fsj("Normal Mine");
        }
        if (n2 == lft.leJ) {
            return new fsj("Advanced Mine");
        }
        return new fsj(lft.Jn(n2));
    }

    private void a(fj fj2) {
        bbv bbv2 = (bbv)this.cAo.get(fj2.cC());
        if (bbv2 == null) {
            return;
        }
        if (fj2.br() < 0) {
            return;
        }
        fsj fsj2 = new fsj(bbv2.pe());
        fsj fsj3 = new fsj(lft.Jn(fj2.br()));
        switch (fj2.dx()) {
            case 3: {
                this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_STRUCTURE_CREATED, fsj3, fsj2);
                break;
            }
            case 4: {
                this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_STRUCTURE_DESTROYED, fsj3, fsj2);
                this.a(fj2.cC(), fsj2.h(), fj2.iF, fj2.br(), Filters$StructureStateFilters.Destroyed.ordinal());
                break;
            }
            case 5: {
                this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_STRUCTURE_UPGRADED, fsj3, fsj2);
                break;
            }
            case 6: {
                this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_STRUCTURE_DOWNGRADED, fsj3, fsj2);
                break;
            }
            case 1: {
                this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_STRUCTURE_ENABLED, fsj3, fsj2);
                break;
            }
            case 2: {
                this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_STRUCTURE_DISABLED, fsj3, fsj2);
                this.a(fj2.cC(), fsj2.h(), fj2.iF, fj2.br(), Filters$StructureStateFilters.Disabled.ordinal());
                break;
            }
        }
    }

    private void a(SFGUID sFGUID, String string, int n2, int n3, int n4) {
        jjf jjf2 = (jjf)this.MessageDelegator.a(3602, this.getGUID(), bvd.cZm);
        jjf2.jCU = this.jM.getGUID();
        jjf2.bT = sFGUID;
        jjf2.dT = string;
        jjf2.dvk = n3;
        jjf2.jCV = n4;
        jjf2.ObjectType = n2;
        this.MessageDelegator.w(jjf2);
    }

    private void a(bjv bjv2) {
        bbv bbv2 = (bbv)this.cAo.get(bjv2.el());
        if (bbv2 == null) {
            assert (false);
            return;
        }
        this.jM.bU(bjv2.el());
        this.b(bbv2);
        this.Qo();
        bbv2.Ii();
        bbv2.cleanUp();
        this.cAo.remove(bjv2.el());
    }

    public void c(bxt bxt2) {
        for (bbv bbv2 : this.cAo.values()) {
            if (bxt2.uC()) {
                bbv2.cC(bxt2.YO());
                continue;
            }
            bbv2.cD(bxt2.YO());
        }
        if (bxt2.uC()) {
            this.i(bxt2);
        }
    }

    public void d(bxt bxt2) {
        this.j(bxt2);
        if (!bxt2.uC()) {
            return;
        }
        for (bbv bbv2 : this.cAo.values()) {
            bbv2.cB(bxt2.YO());
            bbv2.cD(bxt2.YO());
        }
        this.k(bxt2);
    }

    public void a(bxt bxt2) {
        if (!bxt2.uC()) {
            return;
        }
        for (bbv bbv2 : this.cAo.values()) {
            bbv2.cE(bxt2.YO());
        }
        this.i(bxt2);
    }

    public int Qm() {
        return this.cAo.size();
    }

    public boolean Qn() {
        return !this.cAo.isEmpty();
    }

    private void Qo() {
        this.cAp = 0.0f;
        this.cAq = 0.0f;
        Collection collection = this.cAo.values();
        for (bbv bbv2 : collection) {
            this.cAp += bbv2.Im();
            this.cAq += bbv2.Ik();
        }
    }

    public boolean bT(SFGUID sFGUID) {
        return this.cAo.containsKey(sFGUID);
    }

    public Set Qp() {
        return this.cAo.keySet();
    }

    public Collection Qq() {
        return this.cAo.values();
    }

    public bbv di(SFGUID sFGUID) {
        return (bbv)this.cAo.get(sFGUID);
    }

    public String dj(SFGUID sFGUID) {
        bbv bbv2 = (bbv)this.cAo.get(sFGUID);
        if (bbv2 == null) {
            return null;
        }
        return bbv2.pe();
    }

    public fsj dk(SFGUID sFGUID) {
        bbv bbv2 = (bbv)this.cAo.get(sFGUID);
        if (bbv2 == null) {
            return null;
        }
        return bbv2.Ip();
    }

    public asd Lz() {
        return this.jM;
    }

    public void dl(SFGUID sFGUID) {
    }

    public void dm(SFGUID sFGUID) {
        for (SFGUID sFGUID2 : this.cAo.keySet()) {
            bej bej2 = (bej)this.MessageDelegator.a(18711, this.jM.getGUID(), sFGUID2);
            bej2.cml = sFGUID;
            bej2.cmm = 14;
            this.MessageDelegator.w(bej2);
        }
    }

    public void c(SFGuardTowerKOSPolicy sFGuardTowerKOSPolicy) {
        for (SFGUID sFGUID : this.cAo.keySet()) {
            glk glk2 = (glk)this.MessageDelegator.a(18712, this.jM.getGUID(), sFGUID);
            glk2.qE(sFGuardTowerKOSPolicy.ordinal());
            this.MessageDelegator.w(glk2);
        }
    }

    public void dn(SFGUID sFGUID) {
        for (SFGUID sFGUID2 : this.cAo.keySet()) {
            ljn ljn2 = (ljn)this.MessageDelegator.a(18707, this.jM.getGUID(), sFGUID2);
            ljn2.llO = true;
            ljn2.llN = sFGUID;
            this.MessageDelegator.w(ljn2);
        }
    }

    public void do(SFGUID sFGUID) {
        for (SFGUID sFGUID2 : this.cAo.keySet()) {
            ljn ljn2 = (ljn)this.MessageDelegator.a(18707, this.jM.getGUID(), sFGUID2);
            ljn2.llO = false;
            ljn2.llN = sFGUID;
            this.MessageDelegator.w(ljn2);
        }
    }

    public void dp(SFGUID sFGUID) {
        for (SFGUID sFGUID2 : this.cAo.keySet()) {
            hdd hdd2 = (hdd)this.MessageDelegator.a(18709, this.jM.getGUID(), sFGUID2);
            hdd2.hUn = false;
            hdd2.hUm = true;
            hdd2.hUo = sFGUID;
            this.MessageDelegator.w(hdd2);
        }
    }

    public void dq(SFGUID sFGUID) {
        for (SFGUID sFGUID2 : this.cAo.keySet()) {
            hdd hdd2 = (hdd)this.MessageDelegator.a(18709, this.jM.getGUID(), sFGUID2);
            hdd2.hUn = true;
            hdd2.hUm = true;
            hdd2.hUo = sFGUID;
            this.MessageDelegator.w(hdd2);
        }
    }

    public void dr(SFGUID sFGUID) {
        for (SFGUID sFGUID2 : this.cAo.keySet()) {
            hdd hdd2 = (hdd)this.MessageDelegator.a(18709, this.jM.getGUID(), sFGUID2);
            hdd2.hUn = false;
            hdd2.hUm = false;
            hdd2.hUo = sFGUID;
            this.MessageDelegator.w(hdd2);
        }
    }

    public void ds(SFGUID sFGUID) {
        for (SFGUID sFGUID2 : this.cAo.keySet()) {
            hdd hdd2 = (hdd)this.MessageDelegator.a(18709, this.jM.getGUID(), sFGUID2);
            hdd2.hUn = true;
            hdd2.hUm = false;
            hdd2.hUo = sFGUID;
            this.MessageDelegator.w(hdd2);
        }
    }

    private void a(bbv bbv2) {
        assert (bbv2 != null);
        apw apw2 = (apw)this.MessageDelegator.a(18723, this.jM.getGUID(), bvd.cYA);
        if (bbv2.Iq() == SFCityType.ClanCity) {
            apw2.aOm = new String[1];
            apw2.aOm[0] = bbv2.pe();
            apw2.aOl = new SFVector3[1];
            apw2.aOl[0] = bbv2.zl();
        } else if (bbv2.Iq() == SFCityType.ClanHamlet) {
            apw2.aOo = new String[1];
            apw2.aOo[0] = bbv2.pe();
            apw2.aOn = new SFVector3[1];
            apw2.aOn[0] = bbv2.zl();
        } else assert (false);
        apw2.aOk = 1;
        this.jM.n(apw2);
    }

    private void b(bbv bbv2) {
        assert (bbv2 != null);
        apw apw2 = (apw)this.MessageDelegator.a(18723, this.jM.getGUID(), bvd.cYA);
        if (bbv2.Iq() == SFCityType.ClanCity) {
            apw2.aOm = new String[1];
            apw2.aOm[0] = bbv2.pe();
            apw2.aOl = new SFVector3[1];
            apw2.aOl[0] = bbv2.zl();
        } else if (bbv2.Iq() == SFCityType.ClanHamlet) {
            apw2.aOo = new String[1];
            apw2.aOo[0] = bbv2.pe();
            apw2.aOn = new SFVector3[1];
            apw2.aOn[0] = bbv2.zl();
        } else assert (false);
        apw2.aOk = 2;
        this.jM.n(apw2);
    }

    private void i(bxt bxt2) {
        int n2;
        String[] stringArray;
        SFVector3[] sFVector3Array;
        Object object2;
        if (this.cAo.isEmpty()) {
            return;
        }
        ArrayList arrayList = kvs.Il(this.cAo.size());
        ArrayList arrayList2 = kvs.Il(this.cAo.size());
        block4: for (Object object2 : this.cAo.values()) {
            switch (((bbv)object2).Iq()) {
                case ClanCity: {
                    arrayList.add(object2);
                    continue block4;
                }
                case ClanHamlet: {
                    arrayList2.add(object2);
                    continue block4;
                }
            }
            assert (false);
        }
        apw apw2 = (apw)this.MessageDelegator.a(18723, this.jM.getGUID(), bvd.cYA);
        object2 = new SFGUID(bxt2.uD(), apw2.alC().getObjectSpaceGUID(), apw2.alC().getObjectGUID());
        apw2.hD((SFGUID)object2);
        apw2.aOk = 1;
        if (!arrayList.isEmpty()) {
            sFVector3Array = new SFVector3[arrayList.size()];
            stringArray = new String[arrayList.size()];
            n2 = 0;
            for (bbv bbv2 : arrayList) {
                sFVector3Array[n2] = bbv2.zl();
                stringArray[n2] = bbv2.pe();
                ++n2;
            }
            apw2.aOm = stringArray;
            apw2.aOl = sFVector3Array;
        }
        if (!arrayList2.isEmpty()) {
            sFVector3Array = new SFVector3[arrayList2.size()];
            stringArray = new String[arrayList2.size()];
            n2 = 0;
            for (bbv bbv2 : arrayList2) {
                sFVector3Array[n2] = bbv2.zl();
                stringArray[n2] = bbv2.pe();
                ++n2;
            }
            apw2.aOo = stringArray;
            apw2.aOn = sFVector3Array;
        }
        this.MessageDelegator.w(apw2);
    }

    private void j(bxt bxt2) {
        for (SFGUID sFGUID : this.cAo.keySet()) {
            kpk kpk2 = (kpk)this.MessageDelegator.a(18720, this.getGUID(), sFGUID);
            kpk2.ia = 1;
            kpk2.kT = bxt2.YO();
            this.MessageDelegator.w(kpk2);
        }
    }

    private void k(bxt bxt2) {
        apw apw2 = (apw)this.MessageDelegator.a(18723, this.jM.getGUID(), bvd.cYA);
        SFGUID sFGUID = new SFGUID(bxt2.uD(), apw2.alC().getObjectSpaceGUID(), apw2.alC().getObjectGUID());
        apw2.hD(sFGUID);
        apw2.aOk = 3;
        this.MessageDelegator.w(apw2);
    }

    public void ee() {
        for (bbv bbv2 : this.cAo.values()) {
            ixd ixd2 = (ixd)this.MessageDelegator.a(18724, this.getGUID(), bbv2.el());
            ixd2.L = this.jM.getGUID();
            this.MessageDelegator.w(ixd2);
        }
    }

    public void Z(SFGUID sFGUID, int n2) {
        for (SFGUID sFGUID2 : this.cAo.keySet()) {
            mbi mbi2 = (mbi)this.MessageDelegator.a(18739, this.jM.getGUID(), sFGUID2);
            mbi2.lGT = sFGUID;
            mbi2.cmm = n2;
            mbi2.cmn = true;
            this.MessageDelegator.w(mbi2);
        }
    }

    private void a(mbe mbe2) {
        if (mbe2.L == null) {
            dkh.c(5, "SFClanCityManager", "handleCityClanRemoveClanPlayersFromBindStoneResponseMessage() CLANGUID IS NULL.");
            assert (false);
            return;
        }
    }
}

