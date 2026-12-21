// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class ntd {
    public static final boolean bvpp = false;
    private final ekm bvpq;
    private boolean bvpr = false;
    private int bvps;
    private static SFListItemTree ResourceTree = SFGamelogicInfo.sby();
    private static dep ewf = new dep(true);
    public static final String bvpt = "paperdoll_container";
    public static final String bvpu = "dynamic_container";
    public static final String bvpv = "enchantment_container";
    public static final String bvpw = "research_container";
    public static final String bvpx = "root_container";
    private static final String[] bvpy = new String[]{"paperdoll_container", "dynamic_container", "enchantment_container", "root_container"};

    public static boolean bun(String string) {
        for (String string2 : bvpy) {
            if (!string2.equals(string)) continue;
            return true;
        }
        return false;
    }

    public ntd(ekm ekm2) {
        this.bvpq = ekm2;
    }

    public void aaa(mcc mcc2, cxj cxj2) {
        if (cxj2 == null || mcc2 == null) {
            return;
        }
        mcc2.aaa(null);
        cec cec2 = (cec)cxj2.hag().fgb();
        this.aaa(cec2.fmi().fri().frw(), mcc2, cec2);
    }

    public void aaa(mcc mcc2, cdb cdb2) {
        if (cdb2 == null || mcc2 == null) {
            return;
        }
        this.aaa(cdb2.fmi().fri().frw(), mcc2, cdb2);
    }

    private void aaa(ceh ceh2, mcc mcc2, cdb cdb2) {
        mcc[] mccArray = mcc2.bjda;
        if (mccArray == null) {
            return;
        }
        for (mcc mcc3 : mccArray) {
            boolean bl;
            Object object;
            if (mcc3.bjcx != null && mcc3.bjcx.equals(bvpt)) {
                this.aaa(cdb2.fmi().frg(), mcc3, cdb2);
                continue;
            }
            if (mcc3.bjcx != null && mcc3.bjcx.equals(bvpv)) {
                this.aaa(cdb2.fmi().fri().frw(), mcc3, cdb2);
                continue;
            }
            if (mcc3.bjcx != null && mcc3.bjcx.equals(bvpu)) {
                this.aaa(cdb2.fmi().fri().frw(), mcc3, cdb2);
                continue;
            }
            cdi cdi2 = new cdi();
            cdi2.amj(mcc3.gpe);
            cdi2.akx(mcc3.gjm);
            cdi2.aai(ResourceTree.arm(mcc3.bjcx));
            cdi2.alw(mcc3.onu);
            cdi2.afc(true);
            cdi2.ami(mcc3.gpd);
            cdi2.ath(this.bvpq.kbu());
            njb njb2 = (njb)SFGamelogicInfo.sby().dxj(cdi2.getResourceType());
            if (njb2 == null) {
                if (cdb2 instanceof cdv) {
                    object = ((cdx)cdb2).fmi().frg().fqo().frw();
                    this.aaa((ceh)object, mcc3, cdb2);
                    continue;
                }
                nhv.aav(5, this.getClass().getSimpleName(), "addItemToInventory() : Inventory is not SFInventoryPlayer. *NOT SUPPORTED*");
                continue;
            }
            cdi2.aac(njb2.fnn());
            object = ewf.aas(cdi2.getResourceType(), true);
            ((SFObject)object).setGUID(cdi2.getGUID());
            Integer n = (Integer)SFGamelogicInfo.scg().get(cdi2.getResourceType());
            boolean bl2 = bl = n != null;
            if (!SFResourceConstants.buf(njb2.getType())) {
                Object object2;
                Map map2 = ((SFPhysicalObject)object).gvx().anq();
                int n2 = 0;
                if (mcc3.hij > 0) {
                    object2 = new afx();
                    ((afm)object2).setType(12608);
                    ((afx)object2).aet(mcc3.hij);
                    ((afm)object2).aaa(((SFPhysicalObject)object).gvx());
                    map2.put(((afm)object2).getType(), object2);
                    n2 = ((afx)object2).aop();
                    ((SFPhysicalObject)object).gvx().aab((afm)object2);
                }
                if (mcc3.ont != null && !mcc3.ont.equals("")) {
                    object2 = new agi();
                    ((agi)object2).ach(mcc3.ont);
                    ((afm)object2).setType(1360);
                    ((afm)object2).aaa(((SFPhysicalObject)object).gvx());
                    map2.put(((afm)object2).getType(), object2);
                }
                if (mcc3.onu != null && !mcc3.onu.equals("")) {
                    object2 = new agi();
                    ((agi)object2).ach(mcc3.onu);
                    ((afm)object2).setType(10368);
                    ((afm)object2).aaa(((SFPhysicalObject)object).gvx());
                    map2.put(((afm)object2).getType(), object2);
                }
                if ((object2 = mcc3.caq) != null && ((afm[])object2).length > 0) {
                    for (Object object3 : object2) {
                        afm afm2 = (afm)map2.get(((afm)object3).getType());
                        if (afm2 == null) {
                            ((afm)object3).aaa((afo)null);
                            ((SFPhysicalObject)object).gvx().aab((afm)object3);
                            continue;
                        }
                        if (this.aaa(cdi2, (afm)object3, map2)) continue;
                        afm2.aae(((afm)object3).anl());
                    }
                }
            }
            if (cdi2.byd() > 1) {
                ((SFPhysicalObject)object).bho(cdi2.byd());
                ((SFPhysicalObject)object).gwj();
            }
            this.bvpq.aaa((SFObject)object);
            boolean bl3 = cdb2.aaa(cdi2, ceh2.fqo());
            this.aaa((ceh)cdi2, mcc3, cdb2);
        }
    }

    private boolean aaa(cdi cdi2, afm afm2, Map map2) {
        if (afm2.getType() != 1234) {
            return false;
        }
        if (!(afm2 instanceof afu)) {
            return false;
        }
        String string = cdi2 == null ? "<unknown>" : cdi2.getResourceName();
        float f = ((afu)afm2).aon();
        if (f <= 0.0f) {
            nhv.aav(5, this.getClass().getSimpleName(), "isStoredDurabilityMaxRejected() : Ignoring stored DURABILITY_MAX " + f + " for resource '" + string + "', keeping the template default.");
            return true;
        }
        return false;
    }

    public mcc aaa(cdb cdb2, int n, boolean bl) {
        return this.aaa(cdb2, n, 55, bl);
    }

    public mcc aaa(cxj cxj2, int n, int n2, boolean bl) {
        return this.aab(cxj2, n, n2, bl);
    }

    public mcc aaa(cxj cxj2, int n, boolean bl, int n2) {
        return this.aab(cxj2, n, n2, bl);
    }

    public mcc aaa(cxj cxj2, int n, boolean bl) {
        return this.aab(cxj2, n, 69, bl);
    }

    private mcc aab(cxj cxj2, int n, int n2, boolean bl) {
        if (cxj2 == null) {
            return null;
        }
        cdb cdb2 = cxj2.hag().fgb();
        mcc mcc2 = this.aaa(cdb2, n, n2, bl);
        return mcc2;
    }

    private mcc aaa(cdb cdb2, int n, int n2, boolean bl) {
        this.bvps = 0;
        cem cem2 = cdb2.fmi().fri();
        ceh ceh2 = cem2.frw();
        if (!(ceh2 instanceof cez)) {
            // empty if block
        }
        assert (ceh2 instanceof cez);
        cez cez2 = (cez)ceh2;
        mcc mcc2 = new mcc();
        mcc2.ili = cez2.getGUID();
        mcc2.bjcx = bvpx;
        if (cem2.frv() == null) {
            return null;
        }
        this.aaa(cem2, mcc2, n, n2, bl);
        return mcc2;
    }

    private void aaa(cem cem2, mcc mcc2, int n, int n2, boolean bl) {
        int n3;
        Object object;
        Object object2;
        Object object3;
        List list = cem2.frv();
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = ner.dwb(list.size());
        Map map2 = ner.rzk();
        for (Object object4 : list) {
            object3 = ((cem)object4).frw();
            if (((ceh)object3).getGUID() == null) continue;
            if (!(object3 instanceof cdi)) {
                if (object3 instanceof cew) {
                    object2 = new mcc();
                    ((mcc)object2).ili = ((ceh)object3).getGUID();
                    ((mcc)object2).bjcx = bvpt;
                    this.aaa((cem)object4, (mcc)object2, n, n2, bl);
                    arrayList.add(object2);
                    continue;
                }
                if (object3 instanceof ccu) {
                    object2 = new mcc();
                    ((mcc)object2).ili = ((ceh)object3).getGUID();
                    ((mcc)object2).bjcx = bvpv;
                    this.aaa((cem)object4, (mcc)object2, n, n2, bl);
                    arrayList.add(object2);
                    continue;
                }
                if (object3 instanceof cex) {
                    object2 = new mcc();
                    ((mcc)object2).ili = ((ceh)object3).getGUID();
                    ((mcc)object2).bjcx = bvpw;
                    this.aaa((cem)object4, (mcc)object2, n, n2, bl);
                    arrayList.add(object2);
                    continue;
                }
                if (object3 instanceof cct) {
                    object2 = new mcc();
                    ((mcc)object2).ili = ((ceh)object3).getGUID();
                    ((mcc)object2).bjcx = bvpu;
                    this.aaa((cem)object4, (mcc)object2, n, n2, bl);
                    arrayList.add(object2);
                    continue;
                }
                assert (false);
                continue;
            }
            object2 = (cdi)object3;
            object = new mcc();
            ((mcc)object).ili = ((ceh)object2).getGUID();
            ((mcc)object).gpe = ((cdi)object2).cbj();
            ((mcc)object).gpd = ((cdi)object2).cbi();
            ((mcc)object).gjm = ((cdi)object2).byd();
            ((mcc)object).bjcx = ((cdi)object2).getResourceName();
            ((mcc)object).hij = ((cdi)object2).adj(12608);
            ((mcc)object).hik = ((cdi)object2).fns();
            ((mcc)object).gph = true;
            this.aaa((cem)object4, (mcc)object, n, n2, bl);
            arrayList.add(object);
            if (((cdi)object2).fnz()) {
                int n4 = n3 = ((cdi)object2).acx(12592) != null ? 1 : 0;
                if (n3 == 0) {
                    ((mcc)object).caq = new afm[0];
                    continue;
                }
            }
            if (bl && ((ceh)object2).getGUID().getNodeID() != net.boqm) {
                List list2 = (List)map2.get(((ceh)object2).getGUID().getNodeID());
                if (list2 == null) {
                    list2 = ner.rzj();
                    map2.put(((ceh)object2).getGUID().getNodeID(), list2);
                }
                list2.add(((ceh)object2).getGUID());
                continue;
            }
            SFObject sFObject = ((dxg)this.bvpq).kbs().aad(((ceh)object2).getGUID());
            if (sFObject == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "getInventoryItemChildNodes() : Could not find resource for Item [" + ((cdi)object2).getResourceName() + "], with GUID = " + String.valueOf(((ceh)object2).getGUID()));
                continue;
            }
            ((mcc)object).caq = ntd.aat(sFObject);
        }
        if (!map2.isEmpty() && n != 0) {
            for (Object object4 : map2.keySet()) {
                object2 = (List)map2.get(object4);
                object3 = net.acu(net.tzr, (Integer)object4);
                object = (giy)this.bvpq.aap(7197, net.tzr, (SFGUID)object3);
                ((giy)object).ajev = object2.toArray(new SFGUID[object2.size()]);
                ((giy)object).ajew = new SFGUID[object2.size()];
                int n5 = object2.size();
                for (n3 = 0; n3 < n5; ++n3) {
                    ((giy)object).ajew[n3] = new SFGUID(n2, n, this.bvps);
                    ++this.bvps;
                }
                this.bvpq.abc((SFMessageBase)object);
            }
        }
        mcc2.bjda = arrayList.toArray(new mcc[arrayList.size()]);
    }

    public static afm[] aat(SFObject sFObject) {
        assert (sFObject instanceof SFPhysicalObject) : "Obj is not SFPhysicalObject! Classname = " + sFObject.getClass().getName();
        SFPhysicalObject sFPhysicalObject = (SFPhysicalObject)sFObject;
        Map map2 = sFPhysicalObject.gvx().anq();
        ArrayList arrayList = ner.dwb(map2.size());
        deo deo2 = SFResourceConstants.viu[0];
        afx afx2 = (afx)sFPhysicalObject.gvx().acx(12608);
        if (afx2 != null) {
            int n = afx2.aop();
            deo2 = SFResourceConstants.bqm(n);
        }
        for (afm afm2 : map2.values()) {
            if (!SFAttributeTypes.aaa(afm2.getType(), sFPhysicalObject.getResourceType(), deo2)) continue;
            arrayList.add(afm2);
        }
        return arrayList.toArray(new afm[arrayList.size()]);
    }

    public void aaa(int n, aiq aiq2) {
        ddr[] ddrArray = null;
        if (ntd.aaz(aiq2)) {
            nhv.aav(2, this.getClass().getSimpleName(), "createDefaultInventoryForPlayer() : " + aiq2.awb() + " finished the Dawnshore line - starter weapons only, the completion kit (SFTutorialCompletionReward) is the rest.");
            this.aax(aiq2);
            return;
        }
        if (aiq2.azx() != null) {
            switch (aiq2.azx()) {
                case ADMIN: 
                case GAME_MASTER_01: 
                case GAME_MASTER_02: 
                case GAME_MASTER_03: 
                case GAME_MASTER_04: 
                case GAME_MASTER_05: 
                case GAME_MASTER_06: 
                case GAME_MASTER_07: 
                case GAME_MASTER_08: 
                case GAME_MASTER_09: 
                case GAME_MASTER_10: 
                case GAME_MASTER_11: 
                case GAME_MASTER_12: 
                case GAME_MASTER_13: 
                case GAME_MASTER_14: 
                case GAME_MASTER_15: {
                    break;
                }
            }
            ddrArray = this.aay(aiq2);
        } else {
            ddrArray = this.aay(aiq2);
        }
        if (ddrArray == null || ddrArray.length <= 0) {
            return;
        }
        ajr ajr2 = aiq2.axi().has();
        ajr2.aaa(ddrArray);
    }

    public void aax(aiq aiq2) {
        ddr[] ddrArray;
        Map map2 = SFGamelogicInfo.sdc();
        ddr[] ddrArray2 = ddrArray = map2 != null ? (ddr[])map2.get("new_char_tutorial") : null;
        if (ddrArray == null || ddrArray.length == 0) {
            nhv.aav(5, this.getClass().getSimpleName(), "createStarterWeaponsForPlayer() : No 'new_char_tutorial' equipment is configured - " + aiq2.awb() + " gets no starter weapons.");
            return;
        }
        ddr[] ddrArray3 = new ddr[ddrArray.length];
        for (int i = 0; i < ddrArray.length; ++i) {
            ddrArray3[i] = ddrArray[i].ifo();
        }
        aiq2.axi().has().aaa(ddrArray3);
    }

    private ddr[] aay(aiq aiq2) {
        Map map2 = SFGamelogicInfo.sdc();
        if (this.aba(aiq2)) {
            ddr[] ddrArray = (ddr[])map2.get("new_char_tutorial");
            if (ddrArray != null && ddrArray.length > 0) {
                return ddrArray;
            }
            nhv.aav(5, this.getClass().getSimpleName(), "getStartingEquipment() : No 'new_char_tutorial' equipment is configured - falling back to 'new_char'.");
        }
        return (ddr[])map2.get("new_char");
    }

    private static boolean aaz(aiq aiq2) {
        return ntd.aaf(aiq2, 21039) && ntd.aaf(aiq2, 21420);
    }

    private static boolean aaf(aiq aiq2, int n) {
        int[] nArray;
        if (aiq2.ayo() != null && aiq2.ayo().eva(n)) {
            return true;
        }
        int[] nArray2 = nArray = aiq2.dqj != null ? aiq2.dqj.qsv() : null;
        if (nArray != null) {
            for (int n2 : nArray) {
                if (n2 != n) continue;
                return true;
            }
        }
        return false;
    }

    private boolean aba(aiq aiq2) {
        aqz aqz2 = aiq2.ayl();
        if (aqz2 == null) {
            return false;
        }
        return "Dawnshore".equals(aqz2.bvv());
    }

    public void bqi(boolean bl) {
        this.bvpr = bl;
    }
}

