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
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.webgate.Filters$StructureStateFilters;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class bog
extends cgf {
    private bnl lje = null;
    private Map lnc = ner.rzk();
    private float lnd = 0.0f;
    private float lne = 0.0f;
    private Map lnf = ner.rzk();
    private int lng = 0;
    private boolean lnh = true;
    private boolean lni = true;
    static final double lnj = 15.0;
    private double lnk = 0.0;

    public bog(bnl bnl2) {
        this.lje = bnl2;
    }

    public void eib() {
        if (this.MessageDelegator != null) {
            this.lnk = this.MessageDelegator.fcs().TotalTime + 15.0;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 18700: {
                this.aaa((evx)sFMessageBase);
                break;
            }
            case 18699: {
                this.aaa((ewe)sFMessageBase);
                break;
            }
            case 13856: {
                this.aaa((eyz)sFMessageBase);
                break;
            }
            case 18701: {
                this.aaa((ewt)sFMessageBase);
                break;
            }
            case 18702: {
                this.aab((ewl)sFMessageBase);
                break;
            }
            case 18706: {
                this.aaa((evt)sFMessageBase);
                break;
            }
            case 18698: {
                this.aaa((exw)sFMessageBase);
                break;
            }
            case 18713: {
                this.aaa((exs)sFMessageBase);
                break;
            }
            case 18722: {
                this.aaa((exd)sFMessageBase);
                break;
            }
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            case 18721: {
                this.aaa((ewx)sFMessageBase);
                break;
            }
            case 18731: {
                this.aaa((ewf)sFMessageBase);
                break;
            }
            case 18740: {
                this.aaa((ewb)sFMessageBase);
                break;
            }
        }
    }

    private void aab(ewl ewl2) {
        int n;
        String[] stringArray;
        int objectArray5;
        Object[] i;
        Object[] n2;
        Object object;
        Object object2;
        SFGUID[] sFGUIDArray;
        Object[] objectArray322;
        if (this.lnc.isEmpty()) {
            ewm ewm2 = (ewm)this.MessageDelegator.aap(18703, this.lje.getGUID(), ewl2.aej());
            this.MessageDelegator.aab(ewl2, ewm2);
            this.MessageDelegator.abd(ewm2);
            return;
        }
        if (ewl2.agha) {
            SFGUID[] sFGUIDArray2 = new SFGUID[this.lnc.size()];
            String[] stringArray2 = new String[this.lnc.size()];
            String[] stringArray3 = new String[this.lnc.size()];
            float[] fArray = new float[this.lnc.size()];
            float[] fArray2 = new float[this.lnc.size()];
            int[] nArray = new int[this.lnc.size()];
            int[] nArray2 = new int[this.lnc.size()];
            boolean[] blArray = new boolean[this.lnc.size()];
            double[] dArray = new double[this.lnc.size()];
            SFVector3[] sFVector3Array = new SFVector3[this.lnc.size()];
            int[] nArray3 = new int[this.lnc.size()];
            int[] nArray4 = new int[this.lnc.size()];
            int[] nArray5 = new int[this.lnc.size()];
            int n3 = 0;
            for (Map.Entry object32 : this.lnc.entrySet()) {
                SFGUID n4 = (SFGUID)object32.getKey();
                bof arrayList = (bof)object32.getValue();
                sFGUIDArray2[n3] = n4;
                stringArray2[n3] = arrayList.dxa();
                stringArray3[n3] = SFGamelogicInfo.ajs(arrayList.dxc());
                fArray[n3] = arrayList.ehw();
                fArray2[n3] = arrayList.ehu();
                nArray[n3] = arrayList.eht();
                nArray2[n3] = arrayList.ehv();
                blArray[n3] = arrayList.ehz();
                dArray[n3] = arrayList.dzw();
                sFVector3Array[n3] = arrayList.dxc();
                nArray3[n3] = arrayList.dxi().ordinal();
                nArray4[n3] = arrayList.pjk().ordinal();
                nArray5[n3] = arrayList.ebw().ordinal();
                ++n3;
            }
            ewm nArray9 = (ewm)this.MessageDelegator.aap(18703, this.lje.getGUID(), ewl2.aej());
            nArray9.aghe = sFGUIDArray2;
            nArray9.aghc = stringArray2;
            nArray9.aghd = stringArray3;
            nArray9.aghf = fArray;
            nArray9.aghg = fArray2;
            nArray9.aghh = nArray;
            nArray9.aghi = nArray2;
            nArray9.aghj = blArray;
            nArray9.agho = dArray;
            nArray9.aghk = sFVector3Array;
            nArray9.aghl = nArray3;
            nArray9.balm = nArray4;
            nArray9.balp = nArray5;
            nArray9.aghm = this.lnc.size();
            this.MessageDelegator.aab(ewl2, nArray9);
            this.MessageDelegator.abd(nArray9);
            return;
        }
        if (ewl2.lms != null) {
            if (!this.lnc.containsKey(ewl2.lms)) {
                ewm ewm3 = (ewm)this.MessageDelegator.aap(18703, this.lje.getGUID(), ewl2.aej());
                this.MessageDelegator.aab(ewl2, ewm3);
                this.MessageDelegator.abd(ewm3);
                return;
            }
            bof bof3 = (bof)this.lnc.get(ewl2.lms);
            ewm ewm4 = (ewm)this.MessageDelegator.aap(18703, this.lje.getGUID(), ewl2.aej());
            ewm4.aghe = new SFGUID[]{ewl2.lms};
            ewm4.aghc = new String[]{bof3.dxa()};
            ewm4.aghd = new String[]{SFGamelogicInfo.ajs(bof3.dxc())};
            ewm4.aghf = new float[]{bof3.ehw()};
            ewm4.aghg = new float[]{bof3.ehu()};
            ewm4.aghh = new int[]{bof3.eht()};
            ewm4.aghi = new int[]{bof3.ehv()};
            ewm4.aghj = new boolean[]{bof3.ehz()};
            ewm4.agho = new double[]{bof3.dzw()};
            ewm4.aghk = new SFVector3[]{bof3.dxc()};
            ewm4.aghl = new int[]{bof3.dxi().ordinal()};
            ewm4.balm = new int[]{bof3.pjk().ordinal()};
            ewm4.balp = new int[]{bof3.ebw().ordinal()};
            ewm4.aghm = 1;
            this.MessageDelegator.aab(ewl2, ewm4);
            this.MessageDelegator.abd(ewm4);
            return;
        }
        String string = ewl2.gql;
        boolean bl = string != null && !string.equals("");
        Map map2 = ner.rzk();
        for (Object[] objectArray322 : this.lnc.keySet()) {
            sFGUIDArray = (SFGUID[])this.lnc.get(objectArray322);
            object2 = sFGUIDArray.dxa();
            if (bl) {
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
        int[] nArray6 = new int[map2.size()];
        boolean[] blArray = new boolean[map2.size()];
        double[] dArray = new double[map2.size()];
        SFVector3[] sFVector3Array = new SFVector3[map2.size()];
        int[] nArray7 = new int[map2.size()];
        int[] nArray8 = new int[map2.size()];
        int[] nArray2 = new int[map2.size()];
        int n3 = 0;
        for (String n5 : map2.keySet()) {
            SFGUID bl2 = (SFGUID)map2.get(n5);
            object = (bof)this.lnc.get(bl2);
            n2 = ((bof)object).dxc();
            i = SFGamelogicInfo.ajs((SFVector3)n2);
            objectArray4[n3] = n5;
            objectArray322[n3] = i;
            sFGUIDArray[n3] = bl2;
            sFVector3Array[n3] = n2;
            object2[n3] = ((bof)object).ehw();
            fArray[n3] = ((bof)object).ehu();
            nArray[n3] = ((bof)object).eht();
            nArray6[n3] = ((bof)object).ehv();
            blArray[n3] = ((bof)object).ehz();
            dArray[n3] = ((bof)object).dzw();
            nArray7[n3] = ((bof)object).dxi().ordinal();
            nArray8[n3] = ((bof)object).pjk().ordinal();
            nArray2[n3] = ((bof)object).ebw().ordinal();
            ++n3;
        }
        ArrayList arrayList = ner.rzj();
        int n4 = ewl2.aggz;
        boolean bl2 = ewl2.ablp.equals("desc");
        object = SFDarkfallConfig$SortSearchBy.CITY_NAME;
        if (SFDarkfallConfig$SortSearchBy.isValidOrdinal(n4)) {
            object = SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n4);
        }
        switch (boh.lnm[((Enum)object).ordinal()]) {
            case 1: {
                this.aaa(arrayList, objectArray4, sFGUIDArray, bl2);
                break;
            }
            case 2: {
                this.aaa(arrayList, objectArray322, sFGUIDArray, bl2);
                break;
            }
            case 3: {
                n2 = new Boolean[blArray.length];
                for (int bof4 = 0; bof4 < blArray.length; ++bof4) {
                    n2[bof4] = blArray[bof4];
                }
                this.aaa(arrayList, n2, sFGUIDArray, bl2);
                break;
            }
            case 4: {
                i = new Float[nArray6.length];
                for (objectArray5 = 0; objectArray5 < nArray6.length; ++objectArray5) {
                    Float i2 = Float.valueOf((float)nArray[objectArray5] / (float)nArray6[objectArray5]);
                    i[objectArray5] = i2;
                }
                this.aaa(arrayList, i, sFGUIDArray, bl2);
                break;
            }
            case 5: {
                Object[] sFVector3 = new Float[((Object)object2).length];
                for (int string3 = 0; string3 < ((Object)object2).length; ++string3) {
                    stringArray = Float.valueOf(fArray[string3] / object2[string3]);
                    sFVector3[string3] = stringArray;
                }
                this.aaa(arrayList, sFVector3, sFGUIDArray, bl2);
                break;
            }
            default: {
                this.aaa(arrayList, objectArray4, sFGUIDArray, bl2);
            }
        }
        assert (arrayList.size() == map2.size());
        for (n = 0; n < arrayList.size(); ++n) {
            bof n6 = (bof)arrayList.get(n);
            SFVector3 sFVector3 = n6.dxc();
            String sFGUIDArray3 = SFGamelogicInfo.ajs(sFVector3);
            sFGUIDArray[n] = n6.bod();
            objectArray4[n] = n6.dxa();
            objectArray322[n] = sFGUIDArray3;
            object2[n] = n6.ehw();
            fArray[n] = n6.ehu();
            nArray[n] = n6.eht();
            nArray6[n] = n6.ehv();
            blArray[n] = n6.ehz();
            dArray[n] = n6.dzw();
            sFVector3Array[n] = sFVector3;
            nArray7[n] = n6.dxi().ordinal();
            nArray8[n] = n6.pjk().ordinal();
            nArray2[n] = n6.ebw().ordinal();
        }
        n = ewl2.afxe;
        if (n > map2.size() || n < 0) {
            n = 0;
        }
        int n5 = map2.size();
        objectArray5 = 0;
        SFGUID[] sFGUIDArray2 = new SFGUID[n5];
        stringArray = new String[n5];
        String[] stringArray2 = new String[n5];
        float[] fArray2 = new float[n5];
        float[] fArray3 = new float[n5];
        int[] nArray3 = new int[n5];
        int[] nArray4 = new int[n5];
        boolean[] blArray2 = new boolean[n5];
        double[] dArray2 = new double[n5];
        SFVector3[] sFVector3Array2 = new SFVector3[n5];
        int[] nArray5 = new int[n5];
        int[] nArray9 = new int[n5];
        int[] nArray10 = new int[n5];
        try {
            System.arraycopy(sFGUIDArray, n, sFGUIDArray2, 0, sFGUIDArray2.length);
            System.arraycopy(objectArray4, n, stringArray, 0, stringArray.length);
            System.arraycopy(objectArray322, n, stringArray2, 0, stringArray2.length);
            System.arraycopy(object2, n, fArray2, 0, fArray2.length);
            System.arraycopy(fArray, n, fArray3, 0, fArray3.length);
            System.arraycopy(nArray, n, nArray3, 0, nArray3.length);
            System.arraycopy(nArray6, n, nArray4, 0, nArray4.length);
            System.arraycopy(blArray, n, blArray2, 0, blArray2.length);
            System.arraycopy(dArray, n, dArray2, 0, dArray2.length);
            System.arraycopy(sFVector3Array, n, sFVector3Array2, 0, sFVector3Array2.length);
            System.arraycopy(nArray7, n, nArray5, 0, nArray5.length);
            System.arraycopy(nArray8, n, nArray9, 0, nArray9.length);
            System.arraycopy(nArray2, n, nArray10, 0, nArray10.length);
            objectArray5 = map2.size();
        }
        catch (IndexOutOfBoundsException ewm5) {
            assert (false);
            sFGUIDArray2 = null;
            stringArray = null;
            stringArray2 = null;
            fArray2 = null;
            fArray3 = null;
            nArray3 = null;
            nArray4 = null;
            blArray2 = null;
            dArray2 = null;
            sFVector3Array2 = null;
            nArray5 = null;
            nArray9 = null;
            nArray10 = null;
        }
        ewm ewm2 = (ewm)this.MessageDelegator.aap(18703, this.lje.getGUID(), ewl2.aej());
        ewm2.aghe = sFGUIDArray2;
        ewm2.aghc = stringArray;
        ewm2.aghd = stringArray2;
        ewm2.aghf = fArray2;
        ewm2.aghg = fArray3;
        ewm2.aghh = nArray3;
        ewm2.aghi = nArray4;
        ewm2.aghj = blArray2;
        ewm2.agho = dArray2;
        ewm2.aghk = sFVector3Array2;
        ewm2.aghm = objectArray5;
        ewm2.aghl = nArray5;
        ewm2.balm = nArray9;
        ewm2.balp = nArray10;
        this.MessageDelegator.aab(ewl2, ewm2);
        this.MessageDelegator.abd(ewm2);
    }

    private List aaa(List list, Object[] objectArray, SFGUID[] sFGUIDArray, boolean bl) {
        Map map2 = ner.rzk();
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            map2.put(sFGUIDArray[i], objectArray[i]);
        }
        List list2 = ngz.abh(map2);
        for (int i = 0; i < list2.size(); ++i) {
            Map.Entry entry = (Map.Entry)list2.get(i);
            SFGUID sFGUID = (SFGUID)entry.getKey();
            bof bof2 = (bof)this.lnc.get(sFGUID);
            list.add(bof2);
        }
        if (bl) {
            Collections.reverse(list);
        }
        return list;
    }

    private void aaa(eyz eyz2) {
        SFGUID[] sFGUIDArray = new SFGUID[this.lnc.size()];
        SFVector3[] sFVector3Array = new SFVector3[this.lnc.size()];
        int n = 0;
        for (bof bof2 : this.lnc.values()) {
            sFGUIDArray[n] = bof2.bod();
            sFVector3Array[n] = bof2.dxc();
            ++n;
        }
        eza eza2 = (eza)this.MessageDelegator.aap(13857, this.lje.getGUID(), eyz2.aej());
        this.MessageDelegator.aab(eyz2, eza2);
        eza2.agmd = sFGUIDArray;
        eza2.agme = sFVector3Array;
        this.MessageDelegator.abd(eza2);
    }

    private void aaa(evx evx2) {
        SFGUID[] sFGUIDArray;
        ewy ewy2;
        if (this.lnc.containsKey(evx2.bod())) {
            assert (false);
            this.lnc.remove(evx2.bod());
        }
        bof bof2 = new bof(this);
        bof2.alr(evx2.ehs());
        bof2.als(evx2.bod());
        bof2.abs(evx2.dxc());
        bof2.abo(evx2.dxb());
        bof2.aln(evx2.eht());
        bof2.afw(evx2.ehu());
        bof2.avg(evx2.ehv());
        bof2.afx(evx2.ehw());
        bof2.aev(evx2.dxa());
        bof2.aaa(evx2.dxi());
        bof2.initialize();
        this.lnc.put(evx2.bod(), bof2);
        fak fak2 = (fak)this.MessageDelegator.aap(13945, this.GUID, evx2.bod());
        fak2.agoq = this.lje.efj();
        fak2.agor = this.lje.efk();
        this.MessageDelegator.abd(fak2);
        this.aab(bof2);
        this.eid();
        nmc nmc2 = new nmc(this.lje.awc());
        nmc nmc3 = new nmc(evx2.dxa());
        this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NEW_OWNER, nmc2, nmc3);
        this.lje.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NEW_OWNER_GLOBAL, nmc2, nmc3);
        if (!this.lje.efc().eri().isEmpty()) {
            ewy2 = (evv)this.MessageDelegator.aap(18708, this.lje.getGUID(), evx2.bod());
            sFGUIDArray = new SFGUID[this.lje.efc().eri().size()];
            this.lje.efc().eri().toArray(sFGUIDArray);
            ((evv)ewy2).agfv = sFGUIDArray;
            this.MessageDelegator.abd(ewy2);
        }
        if (!this.lje.efc().erj().isEmpty() || !this.lje.efc().erk().isEmpty()) {
            ewy2 = (evy)this.MessageDelegator.aap(18710, this.lje.getGUID(), evx2.bod());
            ((evy)ewy2).agfz = null;
            ((evy)ewy2).agga = null;
            if (!this.lje.efc().erj().isEmpty()) {
                sFGUIDArray = new SFGUID[this.lje.efc().erj().size()];
                this.lje.efc().erj().toArray(sFGUIDArray);
                ((evy)ewy2).agfz = sFGUIDArray;
            } else {
                ((evy)ewy2).agfz = new SFGUID[0];
            }
            if (!this.lje.efc().erk().isEmpty()) {
                sFGUIDArray = new SFGUID[this.lje.efc().erk().size()];
                this.lje.efc().erk().toArray(sFGUIDArray);
                ((evy)ewy2).agga = sFGUIDArray;
            } else {
                ((evy)ewy2).agga = new SFGUID[0];
            }
            this.MessageDelegator.abd(ewy2);
        }
        this.lje.bpx(evx2.bod());
        bof2.aaa(this.lje.bpt(evx2.bod()));
        bof2.aac(this.lje.bpu(evx2.bod()));
        ewy2 = (evu)this.MessageDelegator.aap(18712, this.lje.getGUID(), evx2.bod());
        ((evu)ewy2).cke(this.lje.bpu(evx2.bod()).ordinal());
        this.MessageDelegator.abd(ewy2);
        this.lje.akx(bof2.bod());
    }

    private void aaa(ewe ewe2) {
        bof bof2 = (bof)this.lnc.get(ewe2.bod());
        if (bof2 == null) {
            assert (false);
            return;
        }
        if ((ewe2.ktg() & 4) > 0) {
            bof2.aln(ewe2.eht());
            bof2.avg(ewe2.ehv());
        }
        if ((ewe2.ktg() & 1) > 0) {
            bof2.afw(ewe2.ehu());
            this.eid();
        }
        if ((ewe2.ktg() & 2) > 0) {
            this.lje.efv().aaa(ewe2.bod(), ewe2.kte(), ewe2.ktf());
            bof2.aaa(ewe2.kth(), ewe2.kti(), ewe2.ccqz);
        }
    }

    private void aaa(evt evt2) {
        bof bof2 = (bof)this.lnc.get(evt2.lms);
        if (bof2 == null) {
            return;
        }
        bof2.aaa(evt2);
    }

    private void aaa(exw exw2) {
        bof bof2 = (bof)this.lnc.get(exw2.aej());
        if (bof2 == null) {
            return;
        }
        bof2.aig(exw2.ehz());
        bof2.acu(exw2.dzw());
    }

    private void aaa(exd exd2) {
        if (exd2.dbz == null) {
            return;
        }
        if (exd2.agik <= 0) {
            return;
        }
        nmc nmc2 = this.amb(exd2.aej());
        if (nmc2 == null) {
            return;
        }
        if (this.lje.akm(exd2.dbz)) {
            double d;
            double d2;
            if (this.lnh && (d2 = this.lnk - (d = this.MessageDelegator.fcs().TotalTime)) <= 0.0) {
                bnv bnv2 = this.lje.aks(exd2.dbz);
                assert (bnv2 != null);
                if (SFGamelogicInfo.sby().adz(exd2.agik, SFResourceConstants.uxw)) {
                    this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_RESOURCE_SPAWN_USED_BY_MEMBER, bnv2.egp().getAccessLevelNameUtterance(), bnv2.egu(), bnv2.egv(), nmc2, this.avh(exd2.agik));
                    this.eib();
                } else if (SFGamelogicInfo.sby().adz(exd2.agik, SFResourceConstants.uyb)) {
                    this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_WORKSTATION_USED_BY_MEMBER, bnv2.egp().getAccessLevelNameUtterance(), bnv2.egu(), bnv2.egv(), nmc2, this.avh(exd2.agik));
                    this.eib();
                }
            }
            return;
        }
        if (!this.lni) {
            return;
        }
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), exd2.dbz);
        ery2.blt(this.lng);
        this.MessageDelegator.abd(ery2);
        this.lnf.put(this.lng, exd2);
        ++this.lng;
    }

    private void aaa(ewf ewf2) {
        bof bof2 = this.alz(ewf2.lms);
        if (bof2 == null) {
            return;
        }
        this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_GOLD_INCOME_REPORT, SFResourceConstants.bru(ewf2.vkw), new nmc(Integer.toString(ewf2.gjm)), bof2.eia());
        this.lje.acc(SFResourceConstants.ukv, ewf2.gjm);
        cei[] ceiArray = new cei[]{new cei(SFResourceConstants.ukv, ewf2.gjm, true)};
        gta gta2 = (gta)this.MessageDelegator.aap(3585, this.getGUID(), net.bpgk);
        gta2.esz = this.lje.getGUID();
        gta2.ahx = SFResourceConstants.bru(ewf2.vkw).fjh();
        gta2.ObjectType = 3;
        gta2.zdi = ceiArray;
        this.MessageDelegator.abd(gta2);
    }

    private void aaa(ewx ewx2) {
    }

    private void aaa(erz erz2) {
        double d;
        double d2;
        exd exd2 = (exd)this.lnf.remove(erz2.hqo());
        if (exd2 == null) {
            return;
        }
        if (!this.lni) {
            return;
        }
        if (erz2.avw() == null || erz2.avy() == null) {
            return;
        }
        nmc nmc2 = this.amb(exd2.aej());
        if (nmc2 == null) {
            return;
        }
        nmc nmc3 = new nmc(erz2.avw());
        nmc nmc4 = new nmc(erz2.avy());
        nmc nmc5 = null;
        nmc nmc6 = null;
        if (erz2.awc() != null) {
            nmc5 = new nmc(erz2.awc());
            if (!SFClanAccessLevelType.isValidOrdinal(erz2.ava())) {
                nmc6 = new nmc("Unknown");
            } else {
                SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(erz2.ava());
                nmc6 = sFClanAccessLevelType.getAccessLevelNameUtterance();
            }
        }
        if ((d2 = this.lnk - (d = this.MessageDelegator.fcs().TotalTime)) <= 0.0) {
            if (SFGamelogicInfo.sby().adz(exd2.agik, SFResourceConstants.uxw)) {
                if (nmc5 != null && this.lje.ala(erz2.auz())) {
                    this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_RESOURCE_SPAWN_USED_BY_NONMEMBER, nmc6, nmc3, nmc4, nmc5, nmc2, this.avh(exd2.agik));
                    this.eib();
                }
            } else if (SFGamelogicInfo.sby().adz(exd2.agik, SFResourceConstants.uyb) && nmc5 != null && this.lje.ala(erz2.auz())) {
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_WORKSTATION_USED_BY_NONMEMBER, nmc6, nmc3, nmc4, nmc5, nmc2, this.avh(exd2.agik));
                this.eib();
            }
        }
    }

    private nmc avh(int n) {
        if (n < 0) {
            return null;
        }
        if (n == SFResourceConstants.uyc) {
            return new nmc("Farm");
        }
        if (n == SFResourceConstants.uyj) {
            return new nmc("Stone Quarry");
        }
        if (n == SFResourceConstants.uyk) {
            return new nmc("Timber Quarry");
        }
        if (n == SFResourceConstants.uyd) {
            return new nmc("Basic Mine");
        }
        if (n == SFResourceConstants.uye) {
            return new nmc("Normal Mine");
        }
        if (n == SFResourceConstants.uyf) {
            return new nmc("Advanced Mine");
        }
        return new nmc(SFResourceConstants.brt(n));
    }

    private void aaa(exs exs2) {
        bof bof2 = (bof)this.lnc.get(exs2.aej());
        if (bof2 == null) {
            return;
        }
        if (exs2.getResourceType() < 0) {
            return;
        }
        nmc nmc2 = new nmc(bof2.dxa());
        nmc nmc3 = new nmc(SFResourceConstants.brt(exs2.getResourceType()));
        switch (exs2.krk()) {
            case 3: {
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_STRUCTURE_CREATED, nmc3, nmc2);
                break;
            }
            case 4: {
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_STRUCTURE_DESTROYED, nmc3, nmc2);
                this.aaa(exs2.aej(), nmc2.fjh(), exs2.kxq, exs2.getResourceType(), Filters$StructureStateFilters.Destroyed.ordinal());
                break;
            }
            case 5: {
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_STRUCTURE_UPGRADED, nmc3, nmc2);
                break;
            }
            case 6: {
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_STRUCTURE_DOWNGRADED, nmc3, nmc2);
                break;
            }
            case 1: {
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_STRUCTURE_ENABLED, nmc3, nmc2);
                break;
            }
            case 2: {
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_STRUCTURE_DISABLED, nmc3, nmc2);
                this.aaa(exs2.aej(), nmc2.fjh(), exs2.kxq, exs2.getResourceType(), Filters$StructureStateFilters.Disabled.ordinal());
                break;
            }
        }
    }

    private void aaa(SFGUID sFGUID, String string, int n, int n2, int n3) {
        gtg gtg2 = (gtg)this.MessageDelegator.aap(3602, this.getGUID(), net.bpgk);
        gtg2.ajvd = this.lje.getGUID();
        gtg2.eer = sFGUID;
        gtg2.ahx = string;
        gtg2.kwr = n2;
        gtg2.ajve = n3;
        gtg2.ObjectType = n;
        this.MessageDelegator.abd(gtg2);
    }

    private void aaa(ewt ewt2) {
        bof bof2 = (bof)this.lnc.get(ewt2.bod());
        if (bof2 == null) {
            assert (false);
            return;
        }
        this.lje.aky(ewt2.bod());
        this.lje.bpy(ewt2.bod());
        pzo pzo2 = pzo.uln();
        if (pzo2 != null) {
            pzo2.adq(this.lje.getGUID(), ewt2.bod());
        }
        this.aac(bof2);
        this.eid();
        bof2.ehr();
        bof2.cleanUp();
        this.lnc.remove(ewt2.bod());
    }

    public void aaa(bnv bnv2) {
        for (bof bof2 : this.lnc.values()) {
            if (bnv2.bla()) {
                bof2.alx(bnv2.ego());
                continue;
            }
            bof2.aly(bnv2.ego());
        }
        if (bnv2.bla()) {
            this.aaf(bnv2);
        }
    }

    public void aab(bnv bnv2) {
        this.aag(bnv2);
        if (!bnv2.bla()) {
            return;
        }
        for (bof bof2 : this.lnc.values()) {
            bof2.alm(bnv2.ego());
            bof2.aly(bnv2.ego());
        }
        this.aah(bnv2);
    }

    public void aae(bnv bnv2) {
        if (!bnv2.bla()) {
            return;
        }
        for (bof bof2 : this.lnc.values()) {
            bof2.all(bnv2.ego());
        }
        this.lje.efv().aaa(bnv2);
        this.aaf(bnv2);
    }

    public int eic() {
        return this.lnc.size();
    }

    public boolean eex() {
        return !this.lnc.isEmpty();
    }

    private void eid() {
        this.lnd = 0.0f;
        this.lne = 0.0f;
        Collection collection = this.lnc.values();
        for (bof bof2 : collection) {
            this.lnd += bof2.ehw();
            this.lne += bof2.ehu();
        }
    }

    public boolean akw(SFGUID sFGUID) {
        return this.lnc.containsKey(sFGUID);
    }

    public Set eie() {
        return this.lnc.keySet();
    }

    public Collection eif() {
        return this.lnc.values();
    }

    public bof alz(SFGUID sFGUID) {
        return (bof)this.lnc.get(sFGUID);
    }

    public String ama(SFGUID sFGUID) {
        bof bof2 = (bof)this.lnc.get(sFGUID);
        if (bof2 == null) {
            return null;
        }
        return bof2.dxa();
    }

    public nmc amb(SFGUID sFGUID) {
        bof bof2 = (bof)this.lnc.get(sFGUID);
        if (bof2 == null) {
            return null;
        }
        return bof2.eia();
    }

    public bnl eig() {
        return this.lje;
    }

    public void amc(SFGUID sFGUID) {
    }

    public void amd(SFGUID sFGUID) {
        for (SFGUID sFGUID2 : this.lnc.keySet()) {
            evr evr2 = (evr)this.MessageDelegator.aap(18711, this.lje.getGUID(), sFGUID2);
            evr2.agfs = sFGUID;
            evr2.afsp = 14;
            this.MessageDelegator.abd(evr2);
        }
    }

    public void aab(SFGuardTowerKOSPolicy sFGuardTowerKOSPolicy) {
        for (SFGUID sFGUID : this.lnc.keySet()) {
            evu evu2 = (evu)this.MessageDelegator.aap(18712, this.lje.getGUID(), sFGUID);
            evu2.cke(sFGuardTowerKOSPolicy.ordinal());
            this.MessageDelegator.abd(evu2);
        }
    }

    public void ame(SFGUID sFGUID) {
        for (SFGUID sFGUID2 : this.lnc.keySet()) {
            evw evw2 = (evw)this.MessageDelegator.aap(18707, this.lje.getGUID(), sFGUID2);
            evw2.agfx = true;
            evw2.agfw = sFGUID;
            this.MessageDelegator.abd(evw2);
        }
    }

    public void amf(SFGUID sFGUID) {
        for (SFGUID sFGUID2 : this.lnc.keySet()) {
            evw evw2 = (evw)this.MessageDelegator.aap(18707, this.lje.getGUID(), sFGUID2);
            evw2.agfx = false;
            evw2.agfw = sFGUID;
            this.MessageDelegator.abd(evw2);
        }
    }

    public void amg(SFGUID sFGUID) {
        for (SFGUID sFGUID2 : this.lnc.keySet()) {
            evz evz2 = (evz)this.MessageDelegator.aap(18709, this.lje.getGUID(), sFGUID2);
            evz2.aggb = false;
            evz2.afmu = true;
            evz2.aggc = sFGUID;
            this.MessageDelegator.abd(evz2);
        }
    }

    public void amh(SFGUID sFGUID) {
        for (SFGUID sFGUID2 : this.lnc.keySet()) {
            evz evz2 = (evz)this.MessageDelegator.aap(18709, this.lje.getGUID(), sFGUID2);
            evz2.aggb = true;
            evz2.afmu = true;
            evz2.aggc = sFGUID;
            this.MessageDelegator.abd(evz2);
        }
    }

    public void ami(SFGUID sFGUID) {
        for (SFGUID sFGUID2 : this.lnc.keySet()) {
            evz evz2 = (evz)this.MessageDelegator.aap(18709, this.lje.getGUID(), sFGUID2);
            evz2.aggb = false;
            evz2.afmu = false;
            evz2.aggc = sFGUID;
            this.MessageDelegator.abd(evz2);
        }
    }

    public void amj(SFGUID sFGUID) {
        for (SFGUID sFGUID2 : this.lnc.keySet()) {
            evz evz2 = (evz)this.MessageDelegator.aap(18709, this.lje.getGUID(), sFGUID2);
            evz2.aggb = true;
            evz2.afmu = false;
            evz2.aggc = sFGUID;
            this.MessageDelegator.abd(evz2);
        }
    }

    private void aab(bof bof2) {
        assert (bof2 != null);
        ewg ewg2 = (ewg)this.MessageDelegator.aap(18723, this.lje.getGUID(), net.bpes);
        if (bof2.dxi() == SFCityType.ClanCity) {
            ewg2.lur = new String[1];
            ewg2.lur[0] = bof2.dxa();
            ewg2.lus = new SFVector3[1];
            ewg2.lus[0] = bof2.dxc();
        } else if (bof2.dxi() == SFCityType.ClanHamlet) {
            ewg2.aggv = new String[1];
            ewg2.aggv[0] = bof2.dxa();
            ewg2.aggu = new SFVector3[1];
            ewg2.aggu[0] = bof2.dxc();
        } else assert (false);
        ewg2.aggt = 1;
        this.lje.aam(ewg2);
        this.lje.eeq();
    }

    private void aac(bof bof2) {
        assert (bof2 != null);
        ewg ewg2 = (ewg)this.MessageDelegator.aap(18723, this.lje.getGUID(), net.bpes);
        if (bof2.dxi() == SFCityType.ClanCity) {
            ewg2.lur = new String[1];
            ewg2.lur[0] = bof2.dxa();
            ewg2.lus = new SFVector3[1];
            ewg2.lus[0] = bof2.dxc();
        } else if (bof2.dxi() == SFCityType.ClanHamlet) {
            ewg2.aggv = new String[1];
            ewg2.aggv[0] = bof2.dxa();
            ewg2.aggu = new SFVector3[1];
            ewg2.aggu[0] = bof2.dxc();
        } else assert (false);
        ewg2.aggt = 2;
        this.lje.aam(ewg2);
    }

    private void aaf(bnv bnv2) {
        int n;
        String[] stringArray;
        SFVector3[] sFVector3Array;
        Object object2;
        if (this.lnc.isEmpty()) {
            return;
        }
        ArrayList arrayList = ner.dwb(this.lnc.size());
        ArrayList arrayList2 = ner.dwb(this.lnc.size());
        block4: for (Object object2 : this.lnc.values()) {
            switch (((bof)object2).dxi()) {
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
        ewg ewg2 = (ewg)this.MessageDelegator.aap(18723, this.lje.getGUID(), net.bpes);
        object2 = new SFGUID(bnv2.axt(), ewg2.ess().getObjectSpaceGUID(), ewg2.ess().getObjectGUID());
        ewg2.bfa((SFGUID)object2);
        ewg2.aggt = 1;
        if (!arrayList.isEmpty()) {
            sFVector3Array = new SFVector3[arrayList.size()];
            stringArray = new String[arrayList.size()];
            n = 0;
            for (bof bof2 : arrayList) {
                sFVector3Array[n] = bof2.dxc();
                stringArray[n] = bof2.dxa();
                ++n;
            }
            ewg2.lur = stringArray;
            ewg2.lus = sFVector3Array;
        }
        if (!arrayList2.isEmpty()) {
            sFVector3Array = new SFVector3[arrayList2.size()];
            stringArray = new String[arrayList2.size()];
            n = 0;
            for (bof bof2 : arrayList2) {
                sFVector3Array[n] = bof2.dxc();
                stringArray[n] = bof2.dxa();
                ++n;
            }
            ewg2.aggv = stringArray;
            ewg2.aggu = sFVector3Array;
        }
        this.MessageDelegator.abd(ewg2);
    }

    private void aag(bnv bnv2) {
        for (SFGUID sFGUID : this.lnc.keySet()) {
            eww eww2 = (eww)this.MessageDelegator.aap(18720, this.getGUID(), sFGUID);
            eww2.aft = 1;
            eww2.dbz = bnv2.ego();
            this.MessageDelegator.abd(eww2);
        }
    }

    private void aah(bnv bnv2) {
        ewg ewg2 = (ewg)this.MessageDelegator.aap(18723, this.lje.getGUID(), net.bpes);
        SFGUID sFGUID = new SFGUID(bnv2.axt(), ewg2.ess().getObjectSpaceGUID(), ewg2.ess().getObjectGUID());
        ewg2.bfa(sFGUID);
        ewg2.aggt = 3;
        this.MessageDelegator.abd(ewg2);
    }

    public void ehj() {
        for (bof bof2 : this.lnc.values()) {
            exc exc2 = (exc)this.MessageDelegator.aap(18724, this.getGUID(), bof2.bod());
            exc2.esz = this.lje.getGUID();
            this.MessageDelegator.abd(exc2);
        }
    }

    public void aat(SFGUID sFGUID, int n) {
        for (SFGUID sFGUID2 : this.lnc.keySet()) {
            ewa ewa2 = (ewa)this.MessageDelegator.aap(18739, this.lje.getGUID(), sFGUID2);
            ewa2.aggd = sFGUID;
            ewa2.afsp = n;
            ewa2.aoi = true;
            this.MessageDelegator.abd(ewa2);
        }
    }

    private void aaa(ewb ewb2) {
        if (ewb2.esz == null) {
            nhv.aav(5, "SFClanCityManager", "handleCityClanRemoveClanPlayersFromBindStoneResponseMessage() CLANGUID IS NULL.");
            assert (false);
            return;
        }
    }
}

