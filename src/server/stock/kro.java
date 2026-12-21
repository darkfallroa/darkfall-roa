// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFResourceAndQuantity;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.util.SFGUID;

public class kro
extends dox {
    public static final boolean bX = false;
    private String kV;
    private String kW;
    private int kS;
    private int ecW;
    private int aZh;
    private int aZi;
    private eql kIU;
    private hph[] deX;
    private igf[] gjr;
    private ajz[] kIV;
    private int[] kIW = new int[0];
    private dzm[] kIX;
    private dzm[] kIY;
    private int gen = -1;
    private int geo;
    private SFGUID L;
    private String K;
    private int kIZ;
    private long kJa = 0L;
    private SFGUID[] kJb;

    public kro() {
        this.ObjectType = 2;
        this.setVersion(1);
    }

    public void e(jis jis2) {
        this.kV = jis2.us();
        this.kW = jis2.ut();
        this.aZh = jis2.bRe();
        this.aZi = jis2.bRf();
        this.ecW = jis2.bQU();
        this.kIU = new eql(jis2.bRd());
        this.aZh = jis2.bRe();
        this.aZi = jis2.bRf();
        this.a(jis2.bRh().Zb());
        this.gjr = jis2.bRi();
        this.kS = jis2.getAlignment();
        this.a(jis2.bRg());
        this.kIZ = jis2.uB();
        this.L = jis2.nu();
        this.K = jis2.oP();
        this.kJa = jis2.bRs();
        this.kJb = new SFGUID[jis2.bRu().size()];
        for (int i2 = 0; i2 < jis2.bRu().size(); ++i2) {
            this.kJb[i2] = (SFGUID)jis2.bRu().get(i2);
        }
    }

    /*
     * WARNING - void declaration
     */
    private void a(fiu fiu2) {
        Map map2;
        Map map3;
        Map.Entry entry4;
        dzm[] dzmArray;
        Map map4;
        assert (fiu2 != null);
        this.geo = fiu2.aPR();
        this.gen = fiu2.aPP();
        int[] nArray = fiu2.aPJ();
        if (nArray != null && nArray.length > 0) {
            this.kIW = nArray;
        }
        if (!(map4 = fiu2.aPO()).isEmpty()) {
            Object object;
            boolean bl2 = false;
            boolean bl3 = false;
            dzmArray = map4.keySet().iterator();
            while (dzmArray.hasNext()) {
                int n2 = (Integer)dzmArray.next();
                SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = hsj.bwE().ql(n2);
                if (sFComplexQuestDefinitionNew == null) {
                    dzmArray.remove();
                    continue;
                }
                bl3 = false;
                entry4 = sFComplexQuestDefinitionNew.getSimpleQuestDefinitions();
                Iterator iterator = entry4.iterator();
                while (iterator.hasNext()) {
                    object = (SFSimpleQuestDefinitionNew)iterator.next();
                    if (!((SFSimpleQuestDefinitionNew)object).isATimeLimitQuest()) continue;
                    bl3 = true;
                    break;
                }
                if (!bl3) continue;
                if (!bl2) {
                    bl2 = true;
                    continue;
                }
                dzmArray.remove();
            }
            ajz[] ajzArray = new ajz[map4.size()];
            boolean n3 = false;
            for (Map.Entry entry2 : map4.entrySet()) {
                void entry22;
                Object object2;
                object = new ajz();
                ((ajz)object).rk = (Integer)entry2.getKey();
                gms gms2 = (gms)entry2.getValue();
                ((ajz)object).aDH = (String)gms2.fGI;
                ((ajz)object).aDI = (Integer)gms2.fGJ;
                ArrayList arrayList = kvs.cgy();
                Map map5 = fiu2.aPF();
                int[] nArray2 = null;
                int[] nArray3 = null;
                if (!map5.isEmpty() && (object2 = (List)map5.get(((ajz)object).rk)) != null && !object2.isEmpty()) {
                    for (int i2 = 0; i2 < object2.size(); ++i2) {
                        gms gms3 = (gms)object2.get(i2);
                        Integer n2 = (Integer)gms3.fGI;
                        if (n2 > 0) {
                            arrayList.add(new gms(gms3.fGI, gms3.fGJ));
                            continue;
                        }
                        String string = hsj.bwE().qo(((ajz)object).rk);
                        assert (false) : "Invalid ResourceType :" + n2 + " For Quest :" + string + " And Vendor:" + ((ajz)object).aDH + " Active Sub:" + ((ajz)object).aDI;
                    }
                }
                if (arrayList.size() > 0) {
                    nArray2 = new int[arrayList.size()];
                    nArray3 = new int[arrayList.size()];
                    for (int i3 = 0; i3 < arrayList.size(); ++i3) {
                        gms gms4 = (gms)arrayList.get(i3);
                        nArray2[i3] = (Integer)gms4.fGI;
                        nArray3[i3] = (Integer)gms4.fGJ;
                    }
                }
                if (nArray2 == null) {
                    nArray2 = new int[]{};
                    nArray3 = new int[]{};
                }
                object2 = new int[0];
                avt avt2 = fiu2.aPE();
                if (avt2.gh(((ajz)object).rk)) {
                    object2 = avt2.Fx();
                }
                ((ajz)object).aDK = nArray3;
                ((ajz)object).aDJ = nArray2;
                ((ajz)object).aAO = (int[])object2;
                ajzArray[entry22] = object;
                ++entry22;
            }
            this.kIV = ajzArray;
        }
        if (!(map3 = fiu2.aPS()).isEmpty()) {
            dzm[] dzmArray2 = new dzm[map3.size()];
            int n5 = 0;
            for (Map.Entry entry3 : map3.entrySet()) {
                entry4 = new dzm();
                ((dzm)((Object)entry4)).rk = (Integer)entry3.getKey();
                ((dzm)((Object)entry4)).dNz = (Integer)entry3.getValue();
                dzmArray2[n5] = entry4;
                ++n5;
            }
            this.kIX = dzmArray2;
        }
        if (!(map2 = fiu2.aPT()).isEmpty()) {
            dzmArray = new dzm[map2.size()];
            int n6 = 0;
            for (Map.Entry entry4 : map2.entrySet()) {
                dzm dzm2 = new dzm();
                dzm2.rk = (Integer)entry4.getKey();
                dzm2.dNz = (Integer)entry4.getValue();
                dzmArray[n6] = dzm2;
                ++n6;
            }
            this.kIY = dzmArray;
        }
    }

    public void f(jis jis2) {
        jis2.bK(this.kV);
        jis2.bL(this.kW);
        jis2.dr(igs.Cx(this.ecW) ? 1 : 2);
        jis2.dp(igs.nz(igs.Ct(this.ecW)));
        jis2.fz(this.aZh);
        jis2.bRh().a(this.deX);
        jis2.b(this.gjr);
        jis2.a(this.kIU.c(jis2));
        if (this.kJb != null) {
            for (int i2 = 0; i2 < this.kJb.length; ++i2) {
                if (jis2.kV(this.kJb[i2])) continue;
                dkh.c(0, this.getClass().getSimpleName(), "copyToPSO() Player GUID " + this.kJb[i2] + " Already in ignored list.");
            }
        }
        euk euk2 = new euk(jis2);
        euk2.b(SFClanAccessLevelType.getValueByOrdinal(this.kIZ));
        euk2.ai(this.L);
        euk2.bM(this.K);
        euk2.m(this.kJa);
        jis2.a(euk2);
        jis2.Fm(this.ecW);
        this.b(jis2.bRg());
        jis2.fA(this.aZi);
        if (this.kS != 0) {
            jis2.bRl().Lp(this.kS);
        }
    }

    private void b(fiu fiu2) {
        int n2;
        Object object;
        fiu2.tq(this.geo);
        if (this.gen != -1) {
            fiu2.c(this.gen);
        }
        if (this.kIW != null && this.kIW.length > 0) {
            object = fiu2.aPQ();
            object.clear();
            for (n2 = 0; n2 < this.kIW.length; ++n2) {
                int n3 = this.kIW[n2];
                object.add(n3);
            }
        }
        if (this.kIX != null && this.kIX.length > 0) {
            object = fiu2.aPS();
            object.clear();
            for (n2 = 0; n2 < this.kIX.length; ++n2) {
                dzm dzm2 = this.kIX[n2];
                if (hsj.bwE().qk(dzm2.rk) == null) continue;
                object.put(dzm2.rk, dzm2.dNz);
            }
        }
        if (this.kIY != null && this.kIY.length > 0) {
            object = fiu2.aPS();
            object.clear();
            for (n2 = 0; n2 < this.kIY.length; ++n2) {
                dzm dzm3 = this.kIY[n2];
                if (hsj.bwE().qk(dzm3.rk) == null) continue;
                object.put(dzm3.rk, dzm3.dNz);
            }
        }
        this.c(fiu2);
    }

    private void c(fiu fiu2) {
        if (this.kIV != null && this.kIV.length > 0) {
            boolean bl2 = false;
            Map map2 = fiu2.aPO();
            map2.clear();
            for (int i2 = 0; i2 < this.kIV.length; ++i2) {
                Object object2;
                ajz ajz2 = this.kIV[i2];
                int n2 = ajz2.rk;
                SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = hsj.bwE().ql(n2);
                if (sFComplexQuestDefinitionNew == null) continue;
                int n3 = ajz2.aDI;
                SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n3);
                if (sFSimpleQuestDefinitionNew == null) {
                    dkh.c(5, this.getClass().getSimpleName(), "getQuestDataFromStorablePSO() : Complex Quest ID " + n2 + " is no more valid for player " + this.kW + " " + this.kV + ". Reason : Sub quest part:" + n3 + " does not exist anymore.");
                    continue;
                }
                boolean bl3 = false;
                List list = sFComplexQuestDefinitionNew.getSimpleQuestDefinitions();
                for (Object object2 : list) {
                    if (!((SFSimpleQuestDefinitionNew)object2).isATimeLimitQuest()) continue;
                    bl3 = true;
                    break;
                }
                if (bl3) {
                    if (!bl2) {
                        bl2 = true;
                    } else {
                        dkh.c(5, this.getClass().getSimpleName(), "getQuestDataFromStorablePSO() : Quest ID " + n2 + " is another time limit quest for player " + this.kW + " " + this.kV);
                        continue;
                    }
                }
                map2.put(n2, new gms(ajz2.aDH, ajz2.aDI));
                ArrayList arrayList = kvs.cgy();
                object2 = kvs.cgy();
                if (ajz2.aDJ != null && ajz2.aDK != null && ajz2.aDJ.length == ajz2.aDK.length && sFSimpleQuestDefinitionNew.TargetedResources != null) {
                    int n4;
                    int n5;
                    int n6;
                    for (int i3 = 0; i3 < ajz2.aDJ.length; ++i3) {
                        n6 = ajz2.aDJ[i3];
                        arrayList.add(n6);
                        object2.add(ajz2.aDK[i3]);
                    }
                    ArrayList arrayList2 = kvs.cgy();
                    for (n6 = 0; n6 < arrayList.size(); ++n6) {
                        n5 = (Integer)arrayList.get(n6);
                        fcv fcv2 = hsj.bvJ().pi(n5);
                        if (fcv2 != null) continue;
                        arrayList2.add(n6);
                        arrayList.remove(n6);
                        object2.remove(n6);
                    }
                    if (arrayList.size() == 0 && sFSimpleQuestDefinitionNew.TargetedResources.length != 0) {
                        dkh.c(5, this.getClass().getSimpleName(), "getQuestDataFromStorablePSO() Current Active SubQuest :" + sFSimpleQuestDefinitionNew.Name + " Has Invalid Saved Targets In Persistence For Quest ID " + n2 + " and for player " + this.kW + " " + this.kV);
                    } else if (arrayList.size() == 1 && sFSimpleQuestDefinitionNew.TargetedResources.length == 1) {
                        SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = sFSimpleQuestDefinitionNew.TargetedResources[0];
                        String string = sFQuestDefinition$SFResourceAndQuantity.ResourceName;
                        int n7 = hsj.bvJ().getType(string);
                        if (n7 != -1) {
                            arrayList.clear();
                            arrayList.add(n7);
                        } else {
                            dkh.c(5, this.getClass().getSimpleName(), "getQuestDataFromStorablePSO() 00000 Invalid target in simple quest :" + sFSimpleQuestDefinitionNew.Name);
                            assert (false);
                        }
                    } else if (arrayList.size() > 1 && sFSimpleQuestDefinitionNew.TargetedResources.length == 1) {
                        SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = sFSimpleQuestDefinitionNew.TargetedResources[0];
                        String string = sFQuestDefinition$SFResourceAndQuantity.ResourceName;
                        int n8 = hsj.bvJ().getType(string);
                        if (n8 != -1) {
                            arrayList.clear();
                            arrayList.add(hsj.bvJ().getType(sFSimpleQuestDefinitionNew.TargetedResources[0].ResourceName));
                            n4 = 0;
                            Iterator iterator = object2.iterator();
                            while (iterator.hasNext()) {
                                int n9 = (Integer)iterator.next();
                                n4 += n9;
                            }
                            object2.clear();
                            object2.add(n4);
                        } else {
                            dkh.c(5, this.getClass().getSimpleName(), "getQuestDataFromStorablePSO() 11111 Invalid target in simple quest :" + sFSimpleQuestDefinitionNew.Name);
                            assert (false);
                        }
                    } else {
                        SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray = sFSimpleQuestDefinitionNew.TargetedResources;
                        for (n5 = 0; n5 < arrayList.size(); ++n5) {
                            boolean bl4 = false;
                            n4 = (Integer)arrayList.get(n5);
                            for (SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity : sFQuestDefinition$SFResourceAndQuantityArray) {
                                int n10 = hsj.bvJ().getType(sFQuestDefinition$SFResourceAndQuantity.ResourceName);
                                if (n10 != n4) continue;
                                bl4 = true;
                                break;
                            }
                            if (bl4) continue;
                            arrayList.remove(n5);
                            object2.remove(n5);
                        }
                    }
                }
                for (int i4 = 0; i4 < arrayList.size(); ++i4) {
                    int n11 = (Integer)arrayList.get(i4);
                    int n12 = (Integer)object2.get(i4);
                    fiu2.o(n2, n11, n12);
                }
                if (ajz2.aAO == null || ajz2.aAO.length <= 0) continue;
                avt avt2 = fiu2.aPE();
                avt2.a(n2, ajz2.aAO, ajz2.aDI);
            }
        }
    }

    public void a(hph[] hphArray) {
        if (hphArray == null) {
            this.deX = new hph[0];
            return;
        }
        this.deX = new hph[hphArray.length];
        int n2 = hphArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            this.deX[i2] = hphArray[i2].bua();
        }
    }

    public SFGUID[] cfw() {
        return this.kJb;
    }

    public int getAlignment() {
        return this.kS;
    }

    public SFGUID nu() {
        return this.L;
    }

    public String oP() {
        return this.K;
    }

    public int cfx() {
        return this.kIZ;
    }

    public String us() {
        return this.kV;
    }

    public String ut() {
        return this.kW;
    }

    public int bQU() {
        return this.ecW;
    }

    public eql cfy() {
        return this.kIU;
    }

    public igf[] bRi() {
        return this.gjr;
    }

    public ajz[] cfz() {
        return this.kIV;
    }

    public int[] cfA() {
        return this.kIW;
    }

    public dzm[] cfB() {
        return this.kIX;
    }

    public dzm[] cfC() {
        return this.kIY;
    }

    public int cfD() {
        return this.gen;
    }

    public int aPR() {
        return this.geo;
    }

    public int bRe() {
        return this.aZh;
    }

    public void fz(int n2) {
        this.aZh = n2;
    }

    public int bRf() {
        return this.aZi;
    }

    public void fA(int n2) {
        this.aZi = n2;
    }

    public hph[] Zb() {
        return this.deX;
    }

    public void bK(String string) {
        this.kV = string;
    }

    public void bL(String string) {
        this.kW = string;
    }

    public void setAlignment(int n2) {
        this.kS = n2;
    }

    public void Fm(int n2) {
        this.ecW = n2;
    }

    public void a(eql eql2) {
        this.kIU = eql2;
    }

    public void b(igf[] igfArray) {
        this.gjr = igfArray;
    }

    public void b(ajz[] ajzArray) {
        this.kIV = ajzArray;
    }

    public void ab(int[] nArray) {
        this.kIW = nArray;
    }

    public void b(dzm[] dzmArray) {
        this.kIX = dzmArray;
    }

    public void c(dzm[] dzmArray) {
        this.kIY = dzmArray;
    }

    public void HS(int n2) {
        this.gen = n2;
    }

    public void tq(int n2) {
        this.geo = n2;
    }

    public void p(SFGUID[] sFGUIDArray) {
        this.kJb = sFGUIDArray;
    }
}

