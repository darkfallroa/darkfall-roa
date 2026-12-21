// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public abstract class afo {
    protected Map car = ner.rzk();
    private Map cas = ner.rzk();
    protected List cat = null;
    protected final SFPhysicalObject cau;
    private Set cav = ner.rzl();
    private static SFListItemTree caw = SFGamelogicInfo.sbv();
    public float cax = 0.0f;

    public afo(SFPhysicalObject sFPhysicalObject) {
        this.cau = sFPhysicalObject;
    }

    public final SFPhysicalObject ann() {
        return this.cau;
    }

    public final void aab(afo afo2) {
        for (afm afm2 : this.car.values()) {
            afo2.aab(afm2.anj());
        }
    }

    public void doTick(SFGameTime sFGameTime) {
    }

    public final boolean isInitialized() {
        return this.cau.isInitialized();
    }

    public abstract boolean ano();

    public final boolean acq(int n) {
        if (n <= 0 || this.cat == null || this.cat.isEmpty()) {
            return false;
        }
        int n2 = this.cat.size();
        for (int i = 0; i < n2; ++i) {
            if (((bab)this.cat.get(i)).cff() != n) continue;
            return true;
        }
        return false;
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 8193: {
                this.aaa((hfo)sFMessageBase);
                return;
            }
            case 8194: {
                this.aaa((hfs)sFMessageBase);
                return;
            }
            case 8198: {
                this.aaa((hfx)sFMessageBase);
                return;
            }
            case 10759: {
                this.aaa((eog)sFMessageBase);
                return;
            }
        }
        nhv.aav(5, "SFAttributeManager", "receiveMessage() Unhandled message received: " + sFMessageBase.getClass().getName());
        assert (false);
    }

    public final boolean anp() {
        aga aga2 = this.adh(352);
        if (!aga2.aou()) {
            return false;
        }
        aga2 = this.adh(384);
        if (!aga2.aou()) {
            return false;
        }
        aga2 = this.adh(400);
        return aga2.aou();
    }

    private void aaa(eog eog2) {
        eoh eoh2 = (eoh)this.cau.getMessageDelegator().aap(10760, this.cau.getGUID(), eog2.aej());
        eoh2.nhn = eog2.nhn;
        afm afm2 = this.acx(eog2.AttributeType);
        if (afm2 != null) {
            eoh2.gqd = afm2.ank();
        }
        this.cau.getMessageDelegator().abd(eoh2);
    }

    public final boolean acr(int n) {
        afx afx2 = this.adi(4097);
        if (afx2 == null) {
            return false;
        }
        return (afx2.aop() & n) == n;
    }

    public final boolean acs(int n) {
        if (this.acr(n)) {
            afx afx2 = this.adi(4098);
            if (afx2 == null) {
                return false;
            }
            return (afx2.aop() & n) == n;
        }
        return false;
    }

    public final void act(int n) {
        if (!this.acr(n)) {
            return;
        }
        afx afx2 = this.adi(4098);
        if (afx2 == null) {
            afx2 = new afx();
            afx2.setType(4098);
            afx2.aet(0);
            this.aab(afx2);
        }
        if (!this.acs(n)) {
            return;
        }
        afx2.aet(afx2.aop() & ~n);
    }

    public final void acu(int n) {
        if (!this.acr(n)) {
            return;
        }
        afx afx2 = this.adi(4098);
        if (afx2 == null) {
            afx2 = new afx();
            afx2.setType(4098);
            afx2.aet(0);
            this.aab(afx2);
        }
        if (this.acs(n)) {
            return;
        }
        afx2.aet(afx2.aop() | n);
    }

    public final boolean acv(int n) {
        afx afx2 = this.adi(4097);
        if (afx2 == null) {
            afx2 = new afx();
            afx2.setType(4097);
            afx2.aet(0);
            this.aab(afx2);
        }
        if (!this.acr(n)) {
            afx2.aet(afx2.aop() | n);
            this.acu(n);
            return true;
        }
        return false;
    }

    public final void aab(afm afm2) {
        if (afm2 == null) {
            nhv.aav(5, "SFAttributeManager", "addAttribute() Attribute is null.");
            return;
        }
        if (this.acw(afm2.getType())) {
            nhv.aav(5, "SFAttributeManager", "addAttribute() Attribute '" + afm2.anh() + "' already exists for object " + String.valueOf(this.cau.getGUID()));
            return;
        }
        assert (this.cau != null);
        assert (afm2.anf() == null);
        afm2.aaa(this);
        this.car.put(afm2.getType(), afm2);
        if (afm2.ane() == 5) {
            agg agg2 = (agg)afm2;
            agg2.aaa(this.cau);
        } else if (afm2 instanceof afz) {
            ((afz)afm2).apg();
        }
        this.aac(afm2);
    }

    public final boolean acw(int n) {
        return this.car.containsKey(n);
    }

    public final afm acx(int n) {
        return (afm)this.car.get(n);
    }

    public final afm aad(Integer n) {
        return (afm)this.car.get(n);
    }

    public final Map anq() {
        return this.car;
    }

    public final void acy(int n) {
        assert (this.isInitialized());
        if (n <= 0) {
            nhv.aav(5, "SFAttributeManager", "removeAttribute() AttributeType is invalid.");
            return;
        }
        afm afm2 = (afm)this.car.remove(n);
        if (afm2 == null) {
            nhv.aav(5, "SFAttributeManager", "removeAttribute() Attribute '" + SFAttributeTypes.adx(n) + "' was not found in object " + String.valueOf(this.cau.getGUID()));
            return;
        }
        afm2.aaa((afo)null);
        this.aad(afm2);
    }

    protected void aac(afm afm2) {
        assert (afm2 != null);
        if (this.cas.isEmpty()) {
            return;
        }
        ArrayList arrayList = null;
        List list = null;
        if (afm2 instanceof aft) {
            for (List list2 : this.cas.values()) {
                int n = list2.size();
                for (int i = 0; i < n; ++i) {
                    dun dun2 = (dun)list2.get(i);
                    if (!dun2.jos() || list != null && list.contains(dun2.getGUID())) continue;
                    if (arrayList == null || list == null) {
                        arrayList = ner.dwb(1);
                        list = ner.dwb(1);
                    }
                    this.aaa(dun2, afm2);
                    arrayList.add(dun2);
                    list.add(dun2.getGUID());
                }
            }
        } else if (SFAttributeTypes.aeh(afm2.getType())) {
            for (List list3 : this.cas.values()) {
                int n = list3.size();
                for (int i = 0; i < n; ++i) {
                    dun dun3 = (dun)list3.get(i);
                    if (!dun3.jot() || list != null && list.contains(dun3.getGUID())) continue;
                    if (arrayList == null || list == null) {
                        arrayList = ner.dwb(1);
                        list = ner.dwb(1);
                    }
                    this.aaa(dun3, afm2);
                    arrayList.add(dun3);
                    list.add(dun3.getGUID());
                }
            }
        } else if (afm2.getType() == 1360) {
            for (List list4 : this.cas.values()) {
                int n = list4.size();
                for (int i = 0; i < n; ++i) {
                    dun dun4 = (dun)list4.get(i);
                    if (!dun4.jou() || list != null && list.contains(dun4.getGUID())) continue;
                    if (arrayList == null || list == null) {
                        arrayList = ner.dwb(1);
                        list = ner.dwb(1);
                    }
                    this.aaa(dun4, afm2);
                    arrayList.add(dun4);
                    list.add(dun4.getGUID());
                }
            }
        } else if (afm2.getType() == 12592) {
            for (List list5 : this.cas.values()) {
                int n = list5.size();
                for (int i = 0; i < n; ++i) {
                    dun dun5 = (dun)list5.get(i);
                    if (list != null && list.contains(dun5.getGUID())) continue;
                    if (arrayList == null || list == null) {
                        arrayList = ner.dwb(1);
                        list = ner.dwb(1);
                    }
                    this.aaa(dun5, afm2);
                    arrayList.add(dun5);
                    list.add(dun5.getGUID());
                }
            }
        } else if (afm2.getType() == 12544 || afm2.getType() == 12688 || afm2.getType() == 12672 || afm2.getType() == 12704) {
            for (List list6 : this.cas.values()) {
                int n = list6.size();
                for (int i = 0; i < n; ++i) {
                    dun dun6 = (dun)list6.get(i);
                    if (list != null && list.contains(dun6.getGUID())) continue;
                    if (arrayList == null || list == null) {
                        arrayList = ner.dwb(1);
                        list = ner.dwb(1);
                    }
                    this.aaa(dun6, afm2);
                    arrayList.add(dun6);
                    list.add(dun6.getGUID());
                }
            }
        }
        if (arrayList != null) {
            this.cas.put(afm2.getType(), arrayList);
        }
    }

    protected void aad(afm afm2) {
        assert (afm2 != null);
        if (this.cas.isEmpty()) {
            return;
        }
        List list = (List)this.cas.remove(afm2.getType());
        if (list != null) {
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                dun dun2 = (dun)list.get(i);
                this.aab(dun2, afm2);
            }
        }
    }

    public abstract void aae(afm var1);

    protected abstract void aaa(afs var1, boolean var2);

    protected abstract void aaa(afu var1, float var2);

    protected abstract void aaa(afx var1, int var2);

    public final afs acz(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFAttributeManager", "getBooleanAttribute() AttributeType is invalid.");
            return null;
        }
        if (SFAttributeTypes.adw(n) != 0) {
            nhv.aav(5, "SFAttributeManager", "getBooleanAttribute() Attribute '" + SFAttributeTypes.adx(n) + "' is not a booleanattribute.");
            return null;
        }
        return (afs)this.acx(n);
    }

    public final boolean ada(int n) {
        afs afs2 = this.acz(n);
        if (afs2 == null) {
            return false;
        }
        return afs2.aoa();
    }

    public final void aab(int n, boolean bl) {
        afs afs2 = this.acz(n);
        if (afs2 == null) {
            nhv.aav(5, "SFAttributeManager", "setBooleanAttributeValue() Attribute '" + SFAttributeTypes.adx(n) + "' was not found.");
            return;
        }
        afs2.acc(bl);
    }

    public final void aab(int n, SFGUID sFGUID) {
        afw afw2 = this.adk(n);
        if (afw2 == null) {
            return;
        }
        afw2.abk(sFGUID);
    }

    public final afu adb(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFAttributeManager", "getFloatAttribute() AttributeType is invalid.");
            return null;
        }
        if (SFAttributeTypes.adw(n) != 2) {
            nhv.aav(5, "SFAttributeManager", "getFloatAttribute() Attribute '" + SFAttributeTypes.adx(n) + "' is not a floatattribute.");
            return null;
        }
        return (afu)this.acx(n);
    }

    public final float adc(int n) {
        int n2 = SFAttributeTypes.aan(n, 2);
        return this.adf(n2);
    }

    public final float add(int n) {
        int n2 = SFAttributeTypes.aan(n, 4);
        return this.adf(n2);
    }

    public final float ade(int n) {
        int n2 = SFAttributeTypes.aan(n, 1);
        return this.adf(n2);
    }

    public final float adf(int n) {
        afu afu2 = this.adb(n);
        if (afu2 == null) {
            return 0.0f;
        }
        return afu2.aom();
    }

    public final float adg(int n) {
        afu afu2 = this.adb(n);
        if (afu2 == null) {
            return 0.0f;
        }
        return afu2.aon();
    }

    public final aga adh(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFAttributeManager", "getFloatAttribute() AttributeType is invalid.");
            return null;
        }
        if (SFAttributeTypes.adw(n) != 2) {
            nhv.aav(5, "SFAttributeManager", "getFloatAttribute() Attribute '" + SFAttributeTypes.adx(n) + "' is not a floatattribute.");
            return null;
        }
        if (!SFAttributeTypes.aen((int)n).cbi) {
            nhv.aav(5, "SFAttributeManager", "getFloatAttribute() Attribute '" + SFAttributeTypes.adx(n) + "' does not have related types.");
            return null;
        }
        return (aga)this.acx(n);
    }

    public final void aaa(int n, float f) {
        afu afu2 = this.adb(n);
        if (afu2 == null) {
            nhv.aav(5, "SFAttributeManager", "modifyFloatAttributeValue() Attribute '" + SFAttributeTypes.adx(n) + "' was not found in object " + String.valueOf(this.cau.getGUID()));
            return;
        }
        afu2.aaj(f);
    }

    public final void aab(int n, float f) {
        assert (this.isInitialized());
        assert (this.ano());
        if (n <= 0) {
            nhv.aav(5, "SFAttributeManager", "resetFloatAttribute() AttributeTypes array is null.");
            return;
        }
        if (f <= 0.0f || f > 1.0f) {
            nhv.aav(5, "SFAttributeManager", "resetFloatAttribute() PercentageOfMaxValue is invalid.");
            return;
        }
        afu afu2 = this.adb(n);
        if (afu2 == null) {
            nhv.aav(5, "SFAttributeManager", "resetFloatAttribute() Attribute '" + SFAttributeTypes.adx(n) + "' was not found.");
            return;
        }
        if (afu2 instanceof afy) {
            ((afy)afu2).aal(f);
        } else {
            afu2.reset();
        }
    }

    public final void aac(int n, float f) {
        afu afu2 = this.adb(n);
        if (afu2 == null) {
            nhv.aav(5, "SFAttributeManager", "setFloatAttributeValue() Attribute '" + SFAttributeTypes.adx(n) + "' was not found.");
            return;
        }
        afu2.aak(f);
    }

    public final afx adi(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFAttributeManager", "getIntegerAttribute() AttributeType is invalid.");
            return null;
        }
        if (SFAttributeTypes.adw(n) != 3) {
            nhv.aav(5, "SFAttributeManager", "getIntegerAttribute() Attribute '" + SFAttributeTypes.adx(n) + "' is not an integerattribute.");
            return null;
        }
        return (afx)this.acx(n);
    }

    public final int adj(int n) {
        afx afx2 = this.adi(n);
        if (afx2 == null) {
            return 0;
        }
        return afx2.aop();
    }

    public final void aal(int n, int n2) {
        afx afx2 = this.adi(n);
        if (afx2 == null) {
            nhv.aav(5, "SFAttributeManager", "modifyIntegerAttributeValue() Attribute '" + SFAttributeTypes.adx(n) + "' was not found in object " + String.valueOf(this.cau.getGUID()));
            return;
        }
        afx2.aes(n2);
    }

    public final void aam(int n, int n2) {
        afx afx2 = this.adi(n);
        if (afx2 == null) {
            nhv.aav(5, "SFAttributeManager", "setIntegerAttributeValue() Attribute '" + SFAttributeTypes.adx(n) + "' was not found.");
            return;
        }
        afx2.aet(n2);
    }

    public final afw adk(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFAttributeManager", "getSFGUIDAttribute() attribute type is invalid.");
            return null;
        }
        if (SFAttributeTypes.adw(n) != 4) {
            nhv.aav(5, "SFAttributeManager", "getSFGUIDAttribute() attribute has wrong datatype.");
            return null;
        }
        return (afw)this.acx(n);
    }

    public final agi adl(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFAttributeManager", "getStringAttribute() AttributeType is invalid.");
            return null;
        }
        if (SFAttributeTypes.adw(n) != 7) {
            nhv.aav(5, "SFAttributeManager", "getStringAttribute() Attribute '" + SFAttributeTypes.adx(n) + "' is not a stringattribute.");
            return null;
        }
        return (agi)this.acx(n);
    }

    public final void aaa(int n, String string) {
        agi agi2 = this.adl(n);
        if (agi2 == null) {
            nhv.aav(5, "SFAttributeManager", "setBooleanAttributeValue() Attribute '" + SFAttributeTypes.adx(n) + "' was not found.");
            return;
        }
        agi2.ach(string);
    }

    public final String adm(int n) {
        agi agi2 = this.adl(n);
        if (agi2 == null) {
            return null;
        }
        return agi2.aqc();
    }

    public final void aaa(int n, afm afm2) {
        assert (n > 0);
        assert (afm2 != null);
        if (this.cas.isEmpty()) {
            return;
        }
        List list = (List)this.cas.get(afm2.getType());
        if (list != null) {
            int n2 = list.size();
            for (int i = 0; i < n2; ++i) {
                dun dun2 = (dun)list.get(i);
                if (!dun2.ceb(afm2.getType())) {
                    nhv.aav(5, "SFAttributeManager", "issueWiretapEvent() Wiretap " + String.valueOf(dun2.getGUID()) + " does not listen to attribute '" + afm2.anh() + "'");
                    continue;
                }
                dun2.aae(n, afm2.ank());
            }
        }
    }

    private void aaa(dun dun2, afm afm2) {
        assert (dun2 != null);
        assert (afm2 != null);
        dun2.cea(afm2.getType());
        dun2.aaj(new afm[]{afm2.ank()});
    }

    private void aab(dun dun2, afm afm2) {
        assert (dun2 != null);
        assert (dun2.jos() || dun2.jot() || dun2.jou());
        assert (afm2 != null);
        dun2.cee(afm2.getType());
        dun2.ced(afm2.getType());
        if (dun2.jor().length == 0) {
            dun2.jov();
        }
    }

    private int[] aaa(int[] nArray, boolean bl, boolean bl2, boolean bl3) {
        int n;
        assert (nArray != null);
        assert (nArray.length > 0);
        Set set2 = ner.rzl();
        int n2 = nArray.length;
        for (n = 0; n < n2; ++n) {
            set2.add(nArray[n]);
        }
        n = 0;
        if (bl) {
            if (this.acw(1440)) {
                set2.add(1440);
                n = 1;
            }
            if (this.acw(1456)) {
                set2.add(1456);
                n = 1;
            }
            if (this.acw(1467)) {
                set2.add(1467);
                n = 1;
            }
            if (this.acw(1450)) {
                set2.add(1450);
                n = 1;
            }
            if (this.acw(1451)) {
                set2.add(1451);
                n = 1;
            }
            if (this.acw(1468)) {
                set2.add(1468);
                n = 1;
            }
            if (this.acw(1482)) {
                set2.add(1482);
                n = 1;
            }
            if (this.acw(1483)) {
                set2.add(1483);
                n = 1;
            }
            if (this.acw(1568)) {
                set2.add(1568);
                n = 1;
            }
            if (this.acw(1584)) {
                set2.add(1584);
                n = 1;
            }
            if (this.acw(1600)) {
                set2.add(1600);
                n = 1;
            }
            if (this.acw(1616)) {
                set2.add(1616);
                n = 1;
            }
        }
        if (bl2) {
            for (Object object : this.car.values()) {
                if (((afm)object).ane() != 2 || !SFAttributeTypes.adq(((afm)object).getType()) || !SFAttributeTypes.aeh(((afm)object).getType())) continue;
                set2.add(((afm)object).getType());
                n = 1;
            }
        }
        if (this.acw(12592)) {
            set2.add(12592);
            n = 1;
        }
        if (bl3 && this.acw(1360)) {
            set2.add(1360);
            n = 1;
        }
        if (n != 0) {
            Object object;
            nArray = new int[set2.size()];
            n2 = 0;
            object = set2.iterator();
            while (object.hasNext()) {
                nArray[n2] = (Integer)object.next();
                ++n2;
            }
        }
        return nArray;
    }

    private dun abg(SFGUID sFGUID) {
        assert (sFGUID != null);
        for (List list : this.cas.values()) {
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                dun dun2 = (dun)list.get(i);
                if (!dun2.getGUID().equals(sFGUID)) continue;
                return dun2;
            }
        }
        return null;
    }

    private void aaa(hfo hfo2) {
        if (hfo2.akmv == null) {
            nhv.aav(5, "SFAttributeManager", "handleWiretapAttachMessage() Wiretap is null.");
            return;
        }
        if (this.cau.getMessageDelegator() == null) {
            nhv.aav(5, "SFAttributeManager", "handleWiretapAttachMessage() AttributeOwner's MessageDelegator is null.");
            return;
        }
        dun dun2 = hfo2.akmv;
        if (dun2.jor() == null) {
            if (dun2.jos() || dun2.jot()) {
                nhv.aav(5, "SFAttributeManager", "handleWiretapAttachMessage() Unhandled condition when attaching a wiretap.");
            }
            nhv.aav(5, "SFAttributeManager", "handleWiretapAttachMessage() AttributeTypes array is null.");
            return;
        }
        int[] nArray = dun2.jor();
        dun2.aac(this.cau.getMessageDelegator());
        dun2.bde(this.cau.getGUID());
        nArray = this.aaa(nArray, dun2.jos(), dun2.jot(), dun2.jou());
        if (nArray != null) {
            dun2.abi(nArray);
        }
        ArrayList arrayList = ner.rzj();
        boolean bl = false;
        int n = nArray.length;
        for (int i = 0; i < n; ++i) {
            afm afm2 = this.acx(nArray[i]);
            if (afm2 == null) {
                dun2.cec(nArray[i]);
                continue;
            }
            Integer n2 = new Integer(nArray[i]);
            List list = (List)this.cas.get(n2);
            if (list == null) {
                list = ner.dwb(1);
                this.cas.put(n2, list);
            }
            list.add(dun2);
            arrayList.add(afm2.ank());
            bl = true;
        }
        if (bl) {
            // empty if block
        }
        dun2.aaj(arrayList.toArray(new afm[arrayList.size()]));
    }

    private void aaa(hfs hfs2) {
        SFGUID sFGUID = hfs2.jih;
        if (this.cas.isEmpty()) {
            return;
        }
        dun dun2 = null;
        int n = 0;
        int n2 = 0;
        Iterator iterator = this.cas.values().iterator();
        while (iterator.hasNext()) {
            List list = (List)iterator.next();
            Iterator iterator2 = list.iterator();
            while (iterator2.hasNext()) {
                dun2 = (dun)iterator2.next();
                if (!dun2.getGUID().equals(sFGUID)) continue;
                if (n == 0) {
                    n = dun2.jor().length;
                }
                iterator2.remove();
                ++n2;
            }
            if (!list.isEmpty()) continue;
            iterator.remove();
        }
        if (n2 > 0) {
            if (dun2 != null) {
                dun2.jov();
            }
        } else {
            nhv.aav(5, "SFAttributeManager", "handleWiretapDetachMessage() Could not find wiretap " + String.valueOf(sFGUID));
        }
    }

    private void aaa(hfx hfx2) {
        if (hfx2.jih == null) {
            nhv.aav(5, "SFAttributeManager", "handleWiretapUpdateMessage() WiretapGUID is null.");
            return;
        }
        dun dun2 = this.abg(hfx2.jih);
        if (dun2 == null) {
            nhv.aav(5, "SFAttributeManager", "handleWiretapUpdateMessage() Wiretap " + String.valueOf(hfx2.jih) + " was not found.");
            nhv.aav(5, "SFAttributeManager", "handleWiretapUpdateMessage() GUID=" + String.valueOf(this.cau.getGUID()) + " ResourceType='" + this.cau.gwa() + "'");
            return;
        }
        switch (hfx2.afnn) {
            case 1: {
                afm afm2 = this.acx(hfx2.AttributeType);
                if (afm2 == null) {
                    dun2.cec(hfx2.AttributeType);
                    return;
                }
                dun2.cea(afm2.getType());
                Integer n = new Integer(afm2.getType());
                List list = (List)this.cas.get(n);
                if (list == null) {
                    list = ner.dwb(1);
                    this.cas.put(n, list);
                }
                list.add(dun2);
                dun2.aaj(new afm[]{afm2.ank()});
                break;
            }
            case 2: {
                afm afm3 = this.acx(hfx2.AttributeType);
                if (afm3 == null) {
                    return;
                }
                dun2.cee(afm3.getType());
                Integer n = new Integer(afm3.getType());
                List list = (List)this.cas.get(n);
                if (list == null) {
                    nhv.aav(5, "SFAttributeManager", "handleWiretapUpdateMessage(REMOVE) Wiretap " + String.valueOf(dun2.getGUID()) + " isn't attached to attribute '" + afm3.anh() + "'");
                    return;
                }
                list.remove(dun2);
                if (list.isEmpty()) {
                    this.cas.remove(n);
                }
                if (dun2.jor().length != 0) break;
                dun2.jov();
                break;
            }
            default: {
                nhv.aav(5, "SFAttributeManager", "handleWiretapUpdateMessage() Invalid updatetype provided: " + hfx2.afnn);
                nhv.aav(5, "SFAttributeManager", "handleWiretapUpdateMessage() FromGUID=" + String.valueOf(hfx2.aej()) + " WiretapGUID=" + String.valueOf(hfx2.jih));
                return;
            }
        }
    }

    public final afm[] aaa(int n, int[] nArray) {
        int n2;
        int n3;
        if (n <= 0) {
            nhv.aav(5, "SFAttributeManager", "getAttributes() ObjectInfoType is invalid.");
            return null;
        }
        if ((n & 2) > 0 && (nArray == null || nArray.length == 0)) {
            nhv.aav(5, "SFAttributeManager", "getAttributes() AttributeTypes is null or empty.");
            return null;
        }
        ArrayList arrayList = ner.dwb(5);
        afm[] afmArray = null;
        if ((n & 4) > 0) {
            if (this.car.isEmpty()) {
                return null;
            }
            afmArray = this.car.values().toArray(new afm[this.car.size()]);
            int n4 = afmArray.length;
            for (int i = 0; i < n4; ++i) {
                afm afm2 = afmArray[i].ank();
                if (afmArray[i] instanceof afu) {
                    ((afu)afm2).aak(((afu)afmArray[i]).aon());
                } else if (afmArray[i] instanceof afz) {
                    ((afs)afm2).acc(((afz)afmArray[i]).apf());
                }
                afmArray[i] = afm2;
            }
            return afmArray;
        }
        if ((n & 1) > 0) {
            this.aar(arrayList);
            if ((n & 2) == 0) {
                return arrayList.toArray(new afm[arrayList.size()]);
            }
        }
        if ((n & 2) > 0) {
            afmArray = arrayList.isEmpty() ? new afm[nArray.length] : new afm[nArray.length + arrayList.size()];
            n3 = nArray.length;
            for (n2 = 0; n2 < n3; ++n2) {
                afm afm3 = this.acx(nArray[n2]);
                afmArray[n2] = afm3 != null ? afm3.ank() : null;
            }
        }
        if (!arrayList.isEmpty()) {
            assert (afmArray != null);
            n2 = nArray.length;
            int n5 = arrayList.size();
            for (n3 = 0; n3 < n5; ++n3) {
                afmArray[n2] = (afm)arrayList.get(n3);
            }
        }
        return afmArray;
    }

    public final float adn(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFAttributeManager", "getTotalProtectionAgainstEffect() EffectType is invalid.");
            return 0.0f;
        }
        nfl nfl2 = (nfl)caw.dxj(n);
        if (nfl2 == null) {
            nhv.aav(5, "SFAttributeManager", "getTotalProtectionAgainstEffect() No effect listitem mapped to effecttype " + n);
            return 0.0f;
        }
        this.cav.clear();
        float f = this.aaa(nfl2);
        if (this.cau instanceof cuu) {
            f += cuq.aaa((cuu)this.cau, n);
        }
        return f;
    }

    public final float aht(int n, int n2) {
        nfl nfl2;
        nfl nfl3 = n > 0 ? (nfl)caw.dxj(n) : null;
        nfl nfl4 = nfl2 = n2 > 0 ? (nfl)caw.dxj(n2) : null;
        if (nfl3 == null || nfl2 == null || n == n2) {
            return this.adn(n);
        }
        this.cav.clear();
        float f = this.aaa(nfl3);
        f += this.aaa(nfl2);
        if (this.cau instanceof cuu) {
            f += cuq.aaa((cuu)this.cau, n);
            f += cuq.aaa((cuu)this.cau, n2);
        }
        return f;
    }

    private float aaa(nfl nfl2) {
        float f = 0.0f;
        while (nfl2 != null) {
            int n = nfl2.sat();
            if (!this.cav.contains(n)) {
                float f2 = this.ado(n);
                if (f2 != 0.0f) {
                    f += f2;
                }
                this.cav.add(n);
            }
            nfl2 = (nfl)caw.aai(nfl2);
            if (!caw.sgl().equals(nfl2)) continue;
            break;
        }
        return f;
    }

    private void aar(List list) {
        if (this.car.isEmpty()) {
            return;
        }
        for (afm afm2 : this.car.values()) {
            if (afm2.ane() != 2 || !SFAttributeTypes.aeh(afm2.getType())) continue;
            list.add(afm2.ank());
        }
    }

    private float ado(int n) {
        css css2;
        float f;
        assert (n > 0);
        float f2 = 0.0f;
        if (this.acw(n)) {
            f2 += this.adf(n);
        }
        if (this.cau instanceof css && (f = (css2 = (css)this.cau).hag().fgb().bbo(n)) != 0.0f) {
            f2 += f;
        }
        return f2;
    }
}

