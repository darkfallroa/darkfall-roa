// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public abstract class dxl {
    protected Map eJy = kvs.cgz();
    private Map eJz = kvs.cgz();
    protected List eJA = null;
    protected final gcu eJB;
    private Set eJC = kvs.cgA();
    private static dux si = hsj.bvG();
    public float lFI = 0.0f;

    public dxl(gcu gcu2) {
        this.eJB = gcu2;
    }

    public final gcu axn() {
        return this.eJB;
    }

    public final void b(dxl dxl2) {
        for (dsy dsy2 : this.eJy.values()) {
            dxl2.d(dsy2.FE());
        }
    }

    public void doTick(SFGameTime sFGameTime) {
    }

    public final boolean isInitialized() {
        return this.eJB.isInitialized();
    }

    public abstract boolean isServerObject();

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 8193: {
                this.a((ebv)sFMessageBase);
                return;
            }
            case 8194: {
                this.a((cik)sFMessageBase);
                return;
            }
            case 8198: {
                this.a((jvc)sFMessageBase);
                return;
            }
            case 10759: {
                this.a((bqi)sFMessageBase);
                return;
            }
        }
        dkh.c(5, "SFAttributeManager", "receiveMessage() Unhandled message received: " + sFMessageBase.getClass().getName());
        assert (false);
    }

    public final boolean axo() {
        bka bka2 = this.pw(352);
        if (!bka2.abm()) {
            return false;
        }
        bka2 = this.pw(384);
        if (!bka2.abm()) {
            return false;
        }
        bka2 = this.pw(400);
        return bka2.abm();
    }

    private void a(bqi bqi2) {
        nv nv2 = (nv)this.eJB.getMessageDelegator().a(10760, this.eJB.getGUID(), bqi2.cC());
        nv2.bu = bqi2.bu;
        dsy dsy2 = this.js(bqi2.AttributeType);
        if (dsy2 != null) {
            nv2.dF = dsy2.FF();
        }
        this.eJB.getMessageDelegator().w(nv2);
    }

    public final void d(dsy dsy2) {
        if (dsy2 == null) {
            dkh.c(5, "SFAttributeManager", "addAttribute() Attribute is null.");
            return;
        }
        if (this.jr(dsy2.getType())) {
            dkh.c(5, "SFAttributeManager", "addAttribute() Attribute '" + dsy2.getName() + "' already exists for object " + this.eJB.getGUID());
            return;
        }
        assert (this.eJB != null);
        assert (dsy2.aup() == null);
        dsy2.a(this);
        this.eJy.put(dsy2.getType(), dsy2);
        if (dsy2.getDataType() == 5) {
            bkh bkh2 = (bkh)dsy2;
            bkh2.e(this.eJB);
        } else if (dsy2 instanceof kmt) {
            ((kmt)dsy2).initialize();
        }
        this.f(dsy2);
    }

    public final boolean jr(int n2) {
        return this.eJy.containsKey(n2);
    }

    public final dsy js(int n2) {
        return (dsy)this.eJy.get(n2);
    }

    public final dsy b(Integer n2) {
        return (dsy)this.eJy.get(n2);
    }

    public final Map getAttributeMap() {
        return this.eJy;
    }

    public final void removeAttribute(int n2) {
        assert (this.isInitialized());
        if (n2 <= 0) {
            dkh.c(5, "SFAttributeManager", "removeAttribute() AttributeType is invalid.");
            return;
        }
        dsy dsy2 = (dsy)this.eJy.remove(n2);
        if (dsy2 == null) {
            dkh.c(5, "SFAttributeManager", "removeAttribute() Attribute '" + nc.bg(n2) + "' was not found in object " + this.eJB.getGUID());
            return;
        }
        dsy2.a(null);
        this.g(dsy2);
    }

    protected void f(dsy dsy2) {
        assert (dsy2 != null);
        if (this.eJz.isEmpty()) {
            return;
        }
        ArrayList arrayList = null;
        List list = null;
        if (dsy2 instanceof bee) {
            for (List list2 : this.eJz.values()) {
                int n2 = list2.size();
                for (int i2 = 0; i2 < n2; ++i2) {
                    fdm fdm2 = (fdm)list2.get(i2);
                    if (!fdm2.aNt() || list != null && list.contains(fdm2.getGUID())) continue;
                    if (arrayList == null || list == null) {
                        arrayList = kvs.Il(1);
                        list = kvs.Il(1);
                    }
                    this.a(fdm2, dsy2);
                    arrayList.add(fdm2);
                    list.add(fdm2.getGUID());
                }
            }
        } else if (nc.bq(dsy2.getType())) {
            for (List list3 : this.eJz.values()) {
                int n3 = list3.size();
                for (int i3 = 0; i3 < n3; ++i3) {
                    fdm fdm3 = (fdm)list3.get(i3);
                    if (!fdm3.aNu() || list != null && list.contains(fdm3.getGUID())) continue;
                    if (arrayList == null || list == null) {
                        arrayList = kvs.Il(1);
                        list = kvs.Il(1);
                    }
                    this.a(fdm3, dsy2);
                    arrayList.add(fdm3);
                    list.add(fdm3.getGUID());
                }
            }
        } else if (dsy2.getType() == 1360) {
            for (List list4 : this.eJz.values()) {
                int n4 = list4.size();
                for (int i4 = 0; i4 < n4; ++i4) {
                    fdm fdm4 = (fdm)list4.get(i4);
                    if (!fdm4.aNv() || list != null && list.contains(fdm4.getGUID())) continue;
                    if (arrayList == null || list == null) {
                        arrayList = kvs.Il(1);
                        list = kvs.Il(1);
                    }
                    this.a(fdm4, dsy2);
                    arrayList.add(fdm4);
                    list.add(fdm4.getGUID());
                }
            }
        }
        if (arrayList != null) {
            this.eJz.put(dsy2.getType(), arrayList);
        }
    }

    protected void g(dsy dsy2) {
        assert (dsy2 != null);
        if (this.eJz.isEmpty()) {
            return;
        }
        List list = (List)this.eJz.remove(dsy2.getType());
        if (list != null) {
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                fdm fdm2 = (fdm)list.get(i2);
                this.b(fdm2, dsy2);
            }
        }
    }

    protected abstract void e(dsy var1);

    protected abstract void b(exf var1, boolean var2);

    protected abstract void d(efr var1, float var2);

    protected abstract void c(biu var1, int var2);

    public final exf pq(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFAttributeManager", "getBooleanAttribute() AttributeType is invalid.");
            return null;
        }
        if (nc.bf(n2) != 0) {
            dkh.c(5, "SFAttributeManager", "getBooleanAttribute() Attribute '" + nc.bg(n2) + "' is not a booleanattribute.");
            return null;
        }
        return (exf)this.js(n2);
    }

    public final boolean pr(int n2) {
        exf exf2 = this.pq(n2);
        if (exf2 == null) {
            return false;
        }
        return exf2.getBooleanValue();
    }

    public final void o(int n2, boolean bl2) {
        exf exf2 = this.pq(n2);
        if (exf2 == null) {
            dkh.c(5, "SFAttributeManager", "setBooleanAttributeValue() Attribute '" + nc.bg(n2) + "' was not found.");
            return;
        }
        exf2.hL(bl2);
    }

    public final efr jt(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFAttributeManager", "getFloatAttribute() AttributeType is invalid.");
            return null;
        }
        if (nc.bf(n2) != 2) {
            dkh.c(5, "SFAttributeManager", "getFloatAttribute() Attribute '" + nc.bg(n2) + "' is not a floatattribute.");
            return null;
        }
        return (efr)this.js(n2);
    }

    public final float ps(int n2) {
        int n3 = nc.k(n2, 2);
        return this.q(n3);
    }

    public final float pt(int n2) {
        int n3 = nc.k(n2, 4);
        return this.q(n3);
    }

    public final float pu(int n2) {
        int n3 = nc.k(n2, 1);
        return this.q(n3);
    }

    public final float q(int n2) {
        efr efr2 = this.jt(n2);
        if (efr2 == null) {
            return 0.0f;
        }
        return efr2.OX();
    }

    public final float pv(int n2) {
        efr efr2 = this.jt(n2);
        if (efr2 == null) {
            return 0.0f;
        }
        return efr2.aBS();
    }

    public final bka pw(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFAttributeManager", "getFloatAttribute() AttributeType is invalid.");
            return null;
        }
        if (nc.bf(n2) != 2) {
            dkh.c(5, "SFAttributeManager", "getFloatAttribute() Attribute '" + nc.bg(n2) + "' is not a floatattribute.");
            return null;
        }
        if (!nc.bt((int)n2).fsM) {
            dkh.c(5, "SFAttributeManager", "getFloatAttribute() Attribute '" + nc.bg(n2) + "' does not have related types.");
            return null;
        }
        return (bka)this.js(n2);
    }

    public final void j(int n2, float f2) {
        efr efr2 = this.jt(n2);
        if (efr2 == null) {
            dkh.c(5, "SFAttributeManager", "modifyFloatAttributeValue() Attribute '" + nc.bg(n2) + "' was not found in object " + this.eJB.getGUID());
            return;
        }
        efr2.fw(f2);
    }

    public final void k(int n2, float f2) {
        assert (this.isInitialized());
        assert (this.isServerObject());
        if (n2 <= 0) {
            dkh.c(5, "SFAttributeManager", "resetFloatAttribute() AttributeTypes array is null.");
            return;
        }
        if (f2 <= 0.0f || f2 > 1.0f) {
            dkh.c(5, "SFAttributeManager", "resetFloatAttribute() PercentageOfMaxValue is invalid.");
            return;
        }
        efr efr2 = this.jt(n2);
        if (efr2 == null) {
            dkh.c(5, "SFAttributeManager", "resetFloatAttribute() Attribute '" + nc.bg(n2) + "' was not found.");
            return;
        }
        if (efr2 instanceof cbw) {
            ((cbw)efr2).cK(f2);
        } else {
            efr2.reset();
        }
    }

    public final void l(int n2, float f2) {
        efr efr2 = this.jt(n2);
        if (efr2 == null) {
            dkh.c(5, "SFAttributeManager", "setFloatAttributeValue() Attribute '" + nc.bg(n2) + "' was not found.");
            return;
        }
        efr2.cL(f2);
    }

    public final biu ju(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFAttributeManager", "getIntegerAttribute() AttributeType is invalid.");
            return null;
        }
        if (nc.bf(n2) != 3) {
            dkh.c(5, "SFAttributeManager", "getIntegerAttribute() Attribute '" + nc.bg(n2) + "' is not an integerattribute.");
            return null;
        }
        return (biu)this.js(n2);
    }

    public final int jv(int n2) {
        biu biu2 = this.ju(n2);
        if (biu2 == null) {
            return 0;
        }
        return biu2.NS();
    }

    public final void ay(int n2, int n3) {
        biu biu2 = this.ju(n2);
        if (biu2 == null) {
            dkh.c(5, "SFAttributeManager", "modifyIntegerAttributeValue() Attribute '" + nc.bg(n2) + "' was not found in object " + this.eJB.getGUID());
            return;
        }
        biu2.hS(n3);
    }

    public final void az(int n2, int n3) {
        biu biu2 = this.ju(n2);
        if (biu2 == null) {
            dkh.c(5, "SFAttributeManager", "setIntegerAttributeValue() Attribute '" + nc.bg(n2) + "' was not found.");
            return;
        }
        biu2.hT(n3);
    }

    public final eme lE(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFAttributeManager", "getStringAttribute() AttributeType is invalid.");
            return null;
        }
        if (nc.bf(n2) != 7) {
            dkh.c(5, "SFAttributeManager", "getStringAttribute() Attribute '" + nc.bg(n2) + "' is not a stringattribute.");
            return null;
        }
        return (eme)this.js(n2);
    }

    public final String px(int n2) {
        eme eme2 = this.lE(n2);
        if (eme2 == null) {
            return null;
        }
        return eme2.getStringValue();
    }

    public final void b(int n2, dsy dsy2) {
        assert (n2 > 0);
        assert (dsy2 != null);
        if (this.eJz.isEmpty()) {
            return;
        }
        List list = (List)this.eJz.get(dsy2.getType());
        if (list != null) {
            int n3 = list.size();
            for (int i2 = 0; i2 < n3; ++i2) {
                fdm fdm2 = (fdm)list.get(i2);
                if (!fdm2.jr(dsy2.getType())) {
                    dkh.c(5, "SFAttributeManager", "issueWiretapEvent() Wiretap " + fdm2.getGUID() + " does not listen to attribute '" + dsy2.getName() + "'");
                    continue;
                }
                fdm2.d(n2, dsy2.FF());
            }
        }
    }

    private void a(fdm fdm2, dsy dsy2) {
        assert (fdm2 != null);
        assert (fdm2.aNt() || fdm2.aNu() || fdm2.aNv());
        assert (dsy2 != null);
        fdm2.sE(dsy2.getType());
        fdm2.e(new dsy[]{dsy2.FF()});
    }

    private void b(fdm fdm2, dsy dsy2) {
        assert (fdm2 != null);
        assert (fdm2.aNt() || fdm2.aNu() || fdm2.aNv());
        assert (dsy2 != null);
        fdm2.sH(dsy2.getType());
        fdm2.sG(dsy2.getType());
        if (fdm2.aNs().length == 0) {
            fdm2.aNw();
        }
    }

    private int[] a(int[] nArray, boolean bl2, boolean bl3, boolean bl4) {
        int n2;
        assert (nArray != null);
        assert (nArray.length > 0);
        Set set = kvs.cgA();
        int n3 = nArray.length;
        for (n2 = 0; n2 < n3; ++n2) {
            set.add(nArray[n2]);
        }
        n2 = 0;
        if (bl2) {
            if (this.jr(1440)) {
                set.add(1440);
                n2 = 1;
            }
            if (this.jr(1456)) {
                set.add(1456);
                n2 = 1;
            }
            if (this.jr(1568)) {
                set.add(1568);
                n2 = 1;
            }
            if (this.jr(1584)) {
                set.add(1584);
                n2 = 1;
            }
            if (this.jr(1600)) {
                set.add(1600);
                n2 = 1;
            }
            if (this.jr(1616)) {
                set.add(1616);
                n2 = 1;
            }
        }
        if (bl3) {
            for (Object object : this.eJy.values()) {
                if (((dsy)object).getDataType() != 2 || !nc.aZ(((dsy)object).getType()) || !nc.bq(((dsy)object).getType())) continue;
                set.add(((dsy)object).getType());
                n2 = 1;
            }
        }
        if (bl4 && this.jr(1360)) {
            set.add(1360);
            n2 = 1;
        }
        if (n2 != 0) {
            Object object;
            nArray = new int[set.size()];
            n3 = 0;
            object = set.iterator();
            while (object.hasNext()) {
                nArray[n3] = (Integer)object.next();
                ++n3;
            }
        }
        return nArray;
    }

    private fdm fJ(SFGUID sFGUID) {
        assert (sFGUID != null);
        for (List list : this.eJz.values()) {
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                fdm fdm2 = (fdm)list.get(i2);
                if (!fdm2.getGUID().equals(sFGUID)) continue;
                return fdm2;
            }
        }
        return null;
    }

    private void a(ebv ebv2) {
        if (ebv2.fdJ == null) {
            dkh.c(5, "SFAttributeManager", "handleWiretapAttachMessage() Wiretap is null.");
            return;
        }
        if (this.eJB.getMessageDelegator() == null) {
            dkh.c(5, "SFAttributeManager", "handleWiretapAttachMessage() AttributeOwner's MessageDelegator is null.");
            return;
        }
        fdm fdm2 = ebv2.fdJ;
        if (fdm2.aNs() == null) {
            if (fdm2.aNt() || fdm2.aNu()) {
                dkh.c(5, "SFAttributeManager", "handleWiretapAttachMessage() Unhandled condition when attaching a wiretap.");
            }
            dkh.c(5, "SFAttributeManager", "handleWiretapAttachMessage() AttributeTypes array is null.");
            return;
        }
        int[] nArray = fdm2.aNs();
        fdm2.setMessageDelegator(this.eJB.getMessageDelegator());
        fdm2.gJ(this.eJB.getGUID());
        if (fdm2.aNt() || fdm2.aNu() || fdm2.aNv()) {
            if (fdm2.aNv() && this.isServerObject()) {
                dkh.c(5, "SFAttributeManager", "handleWiretapAttachMessage() One can only listen to the maker attribute on the client.");
                return;
            }
            nArray = this.a(nArray, fdm2.aNt(), fdm2.aNu(), fdm2.aNv());
            fdm2.x(nArray);
        }
        ArrayList arrayList = kvs.cgy();
        boolean bl2 = false;
        int n2 = nArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            dsy dsy2 = this.js(nArray[i2]);
            if (dsy2 == null) {
                fdm2.sF(nArray[i2]);
                continue;
            }
            Integer n3 = new Integer(nArray[i2]);
            List list = (List)this.eJz.get(n3);
            if (list == null) {
                list = kvs.Il(1);
                this.eJz.put(n3, list);
            }
            list.add(fdm2);
            arrayList.add(dsy2.FF());
            bl2 = true;
        }
        if (bl2) {
            // empty if block
        }
        fdm2.e(arrayList.toArray(new dsy[arrayList.size()]));
    }

    private void a(cik cik2) {
        SFGUID sFGUID = cik2.bcr;
        if (this.eJz.isEmpty()) {
            return;
        }
        fdm fdm2 = null;
        int n2 = 0;
        int n3 = 0;
        Iterator iterator = this.eJz.values().iterator();
        while (iterator.hasNext()) {
            List list = (List)iterator.next();
            Iterator iterator2 = list.iterator();
            while (iterator2.hasNext()) {
                fdm2 = (fdm)iterator2.next();
                if (!fdm2.getGUID().equals(sFGUID)) continue;
                if (n2 == 0) {
                    n2 = fdm2.aNs().length;
                }
                iterator2.remove();
                ++n3;
            }
            if (!list.isEmpty()) continue;
            iterator.remove();
        }
        if (n3 > 0) {
            if (fdm2 != null) {
                fdm2.aNw();
            }
        } else {
            dkh.c(5, "SFAttributeManager", "handleWiretapDetachMessage() Could not find wiretap " + sFGUID);
        }
    }

    private void a(jvc jvc2) {
        if (jvc2.bcr == null) {
            dkh.c(5, "SFAttributeManager", "handleWiretapUpdateMessage() WiretapGUID is null.");
            return;
        }
        fdm fdm2 = this.fJ(jvc2.bcr);
        if (fdm2 == null) {
            dkh.c(5, "SFAttributeManager", "handleWiretapUpdateMessage() Wiretap " + jvc2.bcr + " was not found.");
            dkh.c(5, "SFAttributeManager", "handleWiretapUpdateMessage() GUID=" + this.eJB.getGUID() + " ResourceType='" + this.eJB.getResourceName() + "'");
            return;
        }
        switch (jvc2.RV) {
            case 1: {
                dsy dsy2 = this.js(jvc2.AttributeType);
                if (dsy2 == null) {
                    fdm2.sF(jvc2.AttributeType);
                    return;
                }
                fdm2.sE(dsy2.getType());
                Integer n2 = new Integer(dsy2.getType());
                List list = (List)this.eJz.get(n2);
                if (list == null) {
                    list = kvs.Il(1);
                    this.eJz.put(n2, list);
                }
                list.add(fdm2);
                fdm2.e(new dsy[]{dsy2.FF()});
                break;
            }
            case 2: {
                dsy dsy3 = this.js(jvc2.AttributeType);
                if (dsy3 == null) {
                    return;
                }
                fdm2.sH(dsy3.getType());
                Integer n3 = new Integer(dsy3.getType());
                List list = (List)this.eJz.get(n3);
                if (list == null) {
                    dkh.c(5, "SFAttributeManager", "handleWiretapUpdateMessage(REMOVE) Wiretap " + fdm2.getGUID() + " isn't attached to attribute '" + dsy3.getName() + "'");
                    return;
                }
                list.remove(fdm2);
                if (list.isEmpty()) {
                    this.eJz.remove(n3);
                }
                if (fdm2.aNs().length != 0) break;
                fdm2.aNw();
                break;
            }
            default: {
                dkh.c(5, "SFAttributeManager", "handleWiretapUpdateMessage() Invalid updatetype provided: " + jvc2.RV);
                dkh.c(5, "SFAttributeManager", "handleWiretapUpdateMessage() FromGUID=" + jvc2.cC() + " WiretapGUID=" + jvc2.bcr);
                return;
            }
        }
    }

    public final dsy[] b(int n2, int[] nArray) {
        int n3;
        int n4;
        if (n2 <= 0) {
            dkh.c(5, "SFAttributeManager", "getAttributes() ObjectInfoType is invalid.");
            return null;
        }
        if ((n2 & 2) > 0 && (nArray == null || nArray.length == 0)) {
            dkh.c(5, "SFAttributeManager", "getAttributes() AttributeTypes is null or empty.");
            return null;
        }
        ArrayList arrayList = kvs.Il(5);
        dsy[] dsyArray = null;
        if ((n2 & 4) > 0) {
            if (this.eJy.isEmpty()) {
                return null;
            }
            dsyArray = this.eJy.values().toArray(new dsy[this.eJy.size()]);
            int n5 = dsyArray.length;
            for (int i2 = 0; i2 < n5; ++i2) {
                dsy dsy2 = dsyArray[i2].FF();
                if (dsyArray[i2] instanceof efr) {
                    ((efr)dsy2).cL(((efr)dsyArray[i2]).aBS());
                } else if (dsyArray[i2] instanceof kmt) {
                    ((exf)dsy2).hL(((kmt)dsyArray[i2]).ccR());
                }
                dsyArray[i2] = dsy2;
            }
            return dsyArray;
        }
        if ((n2 & 1) > 0) {
            this.ac(arrayList);
            if ((n2 & 2) == 0) {
                return arrayList.toArray(new dsy[arrayList.size()]);
            }
        }
        if ((n2 & 2) > 0) {
            dsyArray = arrayList.isEmpty() ? new dsy[nArray.length] : new dsy[nArray.length + arrayList.size()];
            n4 = nArray.length;
            for (n3 = 0; n3 < n4; ++n3) {
                dsy dsy3 = this.js(nArray[n3]);
                dsyArray[n3] = dsy3 != null ? dsy3.FF() : null;
            }
        }
        if (!arrayList.isEmpty()) {
            assert (dsyArray != null);
            n3 = nArray.length;
            int n6 = arrayList.size();
            for (n4 = 0; n4 < n6; ++n4) {
                dsyArray[n3] = (dsy)arrayList.get(n4);
            }
        }
        return dsyArray;
    }

    public final float py(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFAttributeManager", "getTotalProtectionAgainstEffect() EffectType is invalid.");
            return 0.0f;
        }
        bei bei2 = (bei)si.pi(n2);
        if (bei2 == null) {
            dkh.c(5, "SFAttributeManager", "getTotalProtectionAgainstEffect() No effect listitem mapped to effecttype " + n2);
            return 0.0f;
        }
        this.eJC.clear();
        float f2 = 0.0f;
        while (bei2 != null) {
            int n3 = bei2.Kk();
            if (!this.eJC.contains(n3)) {
                float f3 = this.pz(n3);
                if (f3 != 0.0f) {
                    f2 += f3;
                }
                this.eJC.add(n3);
            }
            bei2 = (bei)si.f(bei2);
            if (!si.awh().equals(bei2)) continue;
            break;
        }
        if (this.eJB instanceof knc) {
            f2 += lgv.a((knc)this.eJB, n2);
        }
        return f2;
    }

    private void ac(List list) {
        if (this.eJy.isEmpty()) {
            return;
        }
        for (dsy dsy2 : this.eJy.values()) {
            if (dsy2.getDataType() != 2 || !nc.bq(dsy2.getType())) continue;
            list.add(dsy2.FF());
        }
    }

    private float pz(int n2) {
        drx drx2;
        float f2;
        assert (n2 > 0);
        float f3 = 0.0f;
        if (this.jr(n2)) {
            f3 += this.q(n2);
        }
        if (this.eJB instanceof drx && (f2 = (drx2 = (drx)this.eJB).eR().rK().nD(n2)) != 0.0f) {
            f3 += f2;
        }
        return f3;
    }
}

