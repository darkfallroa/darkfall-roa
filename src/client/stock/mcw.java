// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.darkfall.SFDarkfallConstants$PvpFlag;
import spenefett.gamelogic.framework.clientcontrol.SFGamelogicServerStatus;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFResourceAndQuantity;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class mcw
extends mbb {
    public static final boolean bjdu = false;
    private String dqz;
    private String dra;
    private int dak;
    private int drp;
    private int drx;
    private int dry;
    private int dru;
    private long drg;
    private long drh;
    private long dri;
    private long drj;
    private int drk;
    private long bjdv;
    private long bjdw;
    private long drv;
    private long drw;
    private int drs = 0;
    private mcl bjdx;
    private bil[] dwj;
    private bgw[] dsi;
    private mbc[] bjdy;
    private int[] bjdz = new int[0];
    private mcg[] bjea;
    private mcg[] bjeb;
    private int fyw = -1;
    private int fyx;
    private SFGUID esz;
    private String fjk;
    private int bjec;
    private int afxj;
    private long bjed = 0L;
    private SFGUID[] bjee;
    private int drc = 0;
    private int drd = 0;
    private int[] afyx;
    private int lgd = SFDarkfallConstants$PvpFlag.blue.ordinal();
    public static final int bjef = 1;
    public static final int bjeg = 2;
    public static final int bjeh = 4;
    public static final int bjei = 8;
    public static final int bjej = 16;
    public static final int bjek = 32;
    public static final int bjel = 64;
    public static final int bjem = 128;
    public static final int bjen = 256;
    public static final int bjeo = 512;
    public static final int bjep = 1024;
    public static final int bjeq = 2048;
    public static final int bjer = 4096;
    public static final int bjes = 8192;
    public static final int bjet = 16384;
    public static final int bjeu = 32768;
    public static final int bjev = 65536;
    public static final int bjew = 131072;
    public static final int bjex = 262144;
    public static final int bjey = 524288;
    public static final int bjez = 0x100000;
    public static final int bjfa = 0x200000;
    public static final int bjfb = 0x400000;
    public static final int bjfc = 0x800000;
    public static final int bjfd = 0x1000000;
    public static final int bjfe = 0x2000000;
    private int afnn = 0;

    public mcw() {
        this.ObjectType = 2;
        this.dmk(1);
    }

    public int ktg() {
        return this.afnn;
    }

    public void aaa(mcw mcw2) {
        this.afnn = mcw2.ktg();
        this.dqz = mcw2.avw();
        this.dra = mcw2.avy();
        this.drx = mcw2.aym();
        this.dry = mcw2.ayn();
        this.drp = mcw2.axs();
        this.dru = mcw2.ayy();
        this.drg = mcw2.awp();
        this.drh = mcw2.awg();
        this.dri = mcw2.awh();
        this.drj = mcw2.awi();
        this.drv = mcw2.ayz();
        this.drk = mcw2.awj();
        this.drw = mcw2.azc();
        this.drs = mcw2.azd();
        this.bjdx = mcw2.qst();
        this.dwj = mcw2.bbk();
        this.dsi = mcw2.ays();
        this.dak = mcw2.aqf();
        this.bjdy = mcw2.qsu();
        this.bjdz = mcw2.qsv();
        this.bjea = mcw2.qsw();
        this.bjeb = mcw2.qsx();
        this.fyw = mcw2.qsy();
        this.fyx = mcw2.buh();
        this.bjec = mcw2.ava();
        this.afxj = mcw2.krt();
        this.esz = mcw2.auz();
        this.fjk = mcw2.awc();
        this.bjed = mcw2.azs();
        this.bjee = mcw2.qsq();
        this.drc = mcw2.awd();
        this.drd = mcw2.awq();
        this.afyx = mcw2.awr();
        this.lgd = mcw2.ayu();
    }

    public void aal(aiq aiq2) {
        this.dqz = aiq2.avw();
        this.dra = aiq2.avy();
        this.drx = aiq2.aym();
        this.dry = aiq2.ayn();
        this.drp = aiq2.axs();
        this.dru = aiq2.ayy();
        this.drg = aiq2.awp();
        this.drh = aiq2.awg();
        this.dri = aiq2.awh();
        this.drj = aiq2.awi();
        this.drk = aiq2.awj();
        this.drv = aiq2.ayz();
        this.drw = aiq2.azc();
        this.drs = aiq2.azd();
        this.bjdx = new mcl(aiq2.ayl());
        this.aaa(aiq2.ayr().bbk());
        this.dsi = aiq2.ays();
        this.dak = aiq2.aqf();
        this.aaa(aiq2.ayo());
        this.bjec = aiq2.ava();
        this.afxj = aiq2.avb();
        this.esz = aiq2.auz();
        this.fjk = aiq2.awc();
        this.bjed = aiq2.azs();
        this.bjee = new SFGUID[aiq2.azu().size()];
        for (int i = 0; i < aiq2.azu().size(); ++i) {
            this.bjee[i] = (SFGUID)aiq2.azu().get(i);
        }
        this.afyx = aiq2.awr();
        this.drc = aiq2.awd();
        this.drd = aiq2.awq();
        this.lgd = aiq2.ayu();
    }

    public void qsp() {
        this.afnn = 0;
    }

    /*
     * WARNING - void declaration
     */
    public void aaa(aqw aqw2) {
        Map map2;
        Map.Entry entry4;
        mcg[] mcgArray;
        Map map3;
        assert (aqw2 != null);
        this.ajq(aqw2.buh());
        this.dmm(aqw2.buf());
        int[] nArray = aqw2.btz();
        if (nArray != null && nArray.length > 0) {
            this.act(nArray);
        }
        if (!(map3 = aqw2.bue()).isEmpty()) {
            Object object;
            boolean bl = false;
            boolean bl2 = false;
            mcgArray = map3.keySet().iterator();
            while (mcgArray.hasNext()) {
                int n = (Integer)mcgArray.next();
                SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc(n);
                if (sFComplexQuestDefinitionNew == null) {
                    mcgArray.remove();
                    continue;
                }
                bl2 = false;
                entry4 = sFComplexQuestDefinitionNew.getSimpleQuestDefinitions();
                Iterator iterator = entry4.iterator();
                while (iterator.hasNext()) {
                    object = (SFSimpleQuestDefinitionNew)iterator.next();
                    if (!((SFSimpleQuestDefinitionNew)object).isATimeLimitQuest()) continue;
                    bl2 = true;
                    break;
                }
                if (!bl2) continue;
                if (!bl) {
                    bl = true;
                    continue;
                }
                mcgArray.remove();
            }
            mbc[] mbcArray = new mbc[map3.size()];
            boolean n = false;
            for (Map.Entry entry2 : map3.entrySet()) {
                void entry22;
                Object object2;
                object = new mbc();
                ((mbc)object).ajkl = (Integer)entry2.getKey();
                nhz nhz2 = (nhz)entry2.getValue();
                ((mbc)object).kww = (String)nhz2.bszv;
                ((mbc)object).bjar = (Integer)nhz2.bszw;
                ArrayList arrayList = ner.rzj();
                Map map4 = aqw2.btv();
                int[] nArray2 = null;
                int[] nArray3 = null;
                if (!map4.isEmpty() && (object2 = (List)map4.get(((mbc)object).ajkl)) != null && !object2.isEmpty()) {
                    for (int i = 0; i < object2.size(); ++i) {
                        nhz nhz3 = (nhz)object2.get(i);
                        Integer n2 = (Integer)nhz3.bszv;
                        if (n2 > 0) {
                            arrayList.add(new nhz((Integer)nhz3.bszv, (Integer)nhz3.bszw));
                            continue;
                        }
                        String string = SFGamelogicInfo.sec().cgf(((mbc)object).ajkl);
                        assert (false) : "Invalid ResourceType :" + n2 + " For Quest :" + string + " And Vendor:" + ((mbc)object).kww + " Active Sub:" + ((mbc)object).bjar;
                    }
                }
                if (arrayList.size() > 0) {
                    nArray2 = new int[arrayList.size()];
                    nArray3 = new int[arrayList.size()];
                    for (int i = 0; i < arrayList.size(); ++i) {
                        nhz nhz4 = (nhz)arrayList.get(i);
                        nArray2[i] = (Integer)nhz4.bszv;
                        nArray3[i] = (Integer)nhz4.bszw;
                    }
                }
                if (nArray2 == null) {
                    nArray2 = new int[]{};
                    nArray3 = new int[]{};
                }
                object2 = new int[0];
                arb arb2 = aqw2.btu();
                if (arb2.akc(((mbc)object).ajkl)) {
                    object2 = arb2.bwo();
                }
                ((mbc)object).bjat = nArray3;
                ((mbc)object).bjas = nArray2;
                ((mbc)object).ajlg = (int[])object2;
                mbcArray[entry22] = object;
                ++entry22;
            }
            this.aab(mbcArray);
        } else if (aqw2.bul()) {
            this.aab(new mbc[0]);
        }
        Map map5 = aqw2.bui();
        if (!map5.isEmpty()) {
            mcg[] mcgArray2 = new mcg[map5.size()];
            int n = 0;
            for (Map.Entry entry3 : map5.entrySet()) {
                entry4 = new mcg();
                ((mcg)((Object)entry4)).ajkl = (Integer)entry3.getKey();
                ((mcg)((Object)entry4)).bjdc = (Integer)entry3.getValue();
                mcgArray2[n] = entry4;
                ++n;
            }
            this.aab(mcgArray2);
        }
        if (!(map2 = aqw2.buj()).isEmpty()) {
            mcgArray = new mcg[map2.size()];
            int n = 0;
            for (Map.Entry entry4 : map2.entrySet()) {
                mcg mcg2 = new mcg();
                mcg2.ajkl = (Integer)entry4.getKey();
                mcg2.bjdc = (Integer)entry4.getValue();
                mcgArray[n] = mcg2;
                ++n;
            }
            this.aac(mcgArray);
        }
    }

    public void aam(aiq aiq2) {
        aiq2.acw(this.dqz);
        aiq2.acx(this.dra);
        aiq2.agm(SFDarkfallConstants.aat(this.drp) ? 1 : 2);
        aiq2.agl(SFDarkfallConstants.aaq(SFDarkfallConstants.aap(this.drp)));
        aiq2.ago(this.drx);
        aiq2.ayr().aaa(this.dwj);
        aiq2.aaa(this.dsi);
        aiq2.aaa(this.bjdx.aak(aiq2));
        aiq2.agq(this.dru);
        aiq2.aad(this.drg);
        aiq2.aaa(this.drh);
        aiq2.aab(this.dri);
        aiq2.aac(this.drj);
        aiq2.age(this.drk);
        aiq2.aae(this.drv);
        aiq2.aaf(this.drw);
        aiq2.agr(this.drs);
        if (this.bjee != null) {
            for (int i = 0; i < this.bjee.length; ++i) {
                if (aiq2.adp(this.bjee[i])) continue;
                nhv.aav(0, this.getClass().getSimpleName(), "copyToPSO() Player GUID " + String.valueOf(this.bjee[i]) + " Already in ignored list.");
            }
        }
        aqv aqv2 = new aqv(aiq2);
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.bjec);
        aqv2.aaa(sFClanAccessLevelType);
        if (sFClanAccessLevelType == SFClanAccessLevelType.SupremeGeneral || sFClanAccessLevelType == SFClanAccessLevelType.General) {
            aqv2.aaa(EnumSet.allOf(SFClanRole.class));
        } else {
            EnumSet enumSet = SFClanRole.decode(this.afxj, SFClanRole.class);
            if (this.esz != null && sFClanAccessLevelType != SFClanAccessLevelType.NoMember && SFClanRole.ensureMemberRole(enumSet)) {
                nhv.aav(5, this.getClass().getSimpleName(), "copyToPSO() " + this.dra + " " + this.dqz + " is in clan " + this.fjk + " but was missing the MEMBER role - repaired.");
            }
            aqv2.aaa(enumSet);
        }
        aqv2.ahp(this.esz);
        aqv2.acy(this.fjk);
        aqv2.aao(this.bjed);
        aiq2.aaa(aqv2);
        aiq2.agj(this.drp);
        this.aae(aiq2.ayo());
        this.aaa(aiq2.ayp());
        aiq2.agp(this.dry);
        aiq2.ayw().aao(this.dak, this.lgd);
        aiq2.agd(this.drc);
        aiq2.agg(this.drd);
        aiq2.aab(this.afyx);
    }

    public void aab(aqw aqw2) {
        Map map2 = aqw2.bue();
        if (!map2.isEmpty()) {
            Object object;
            boolean bl = false;
            boolean bl2 = false;
            Iterator iterator = map2.keySet().iterator();
            while (iterator.hasNext()) {
                int n = (Integer)iterator.next();
                SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc(n);
                if (sFComplexQuestDefinitionNew == null) {
                    iterator.remove();
                    continue;
                }
                bl2 = false;
                List list = sFComplexQuestDefinitionNew.getSimpleQuestDefinitions();
                Iterator object2 = list.iterator();
                while (object2.hasNext()) {
                    object = (SFSimpleQuestDefinitionNew)object2.next();
                    if (!((SFSimpleQuestDefinitionNew)object).isATimeLimitQuest()) continue;
                    bl2 = true;
                    break;
                }
                if (!bl2) continue;
                if (!bl) {
                    bl = true;
                    continue;
                }
                iterator.remove();
            }
            mbc[] mbcArray = new mbc[map2.size()];
            int n = 0;
            for (Map.Entry entry : map2.entrySet()) {
                Object object2;
                object = new mbc();
                ((mbc)object).ajkl = (Integer)entry.getKey();
                nhz nhz2 = (nhz)entry.getValue();
                ((mbc)object).kww = (String)nhz2.bszv;
                ((mbc)object).bjar = (Integer)nhz2.bszw;
                ArrayList arrayList = ner.rzj();
                Map map3 = aqw2.btv();
                int[] nArray = null;
                int[] nArray2 = null;
                if (!map3.isEmpty() && (object2 = (List)map3.get(((mbc)object).ajkl)) != null && !object2.isEmpty()) {
                    for (int i = 0; i < object2.size(); ++i) {
                        nhz nhz3 = (nhz)object2.get(i);
                        Integer n2 = (Integer)nhz3.bszv;
                        if (n2 > 0) {
                            arrayList.add(new nhz((Integer)nhz3.bszv, (Integer)nhz3.bszw));
                            continue;
                        }
                        String string = SFGamelogicInfo.sec().cgf(((mbc)object).ajkl);
                        assert (false) : "Invalid ResourceType :" + n2 + " For Quest :" + string + " And Vendor:" + ((mbc)object).kww + " Active Sub:" + ((mbc)object).bjar;
                    }
                }
                if (arrayList.size() > 0) {
                    nArray = new int[arrayList.size()];
                    nArray2 = new int[arrayList.size()];
                    for (int i = 0; i < arrayList.size(); ++i) {
                        nhz nhz4 = (nhz)arrayList.get(i);
                        nArray[i] = (Integer)nhz4.bszv;
                        nArray2[i] = (Integer)nhz4.bszw;
                    }
                }
                if (nArray == null) {
                    nArray = new int[]{};
                    nArray2 = new int[]{};
                }
                object2 = new int[0];
                arb nhz4 = aqw2.btu();
                if (nhz4.akc(((mbc)object).ajkl)) {
                    object2 = nhz4.bwo();
                }
                ((mbc)object).bjat = nArray2;
                ((mbc)object).bjas = nArray;
                ((mbc)object).ajlg = (int[])object2;
                mbcArray[n] = object;
                ++n;
            }
            this.aab(mbcArray);
        }
    }

    public void aac(aqw aqw2) {
        Map map2 = aqw2.bui();
        if (!map2.isEmpty()) {
            mcg[] mcgArray = new mcg[map2.size()];
            int n = 0;
            for (Map.Entry entry : map2.entrySet()) {
                mcg mcg2 = new mcg();
                mcg2.ajkl = (Integer)entry.getKey();
                mcg2.bjdc = (Integer)entry.getValue();
                mcgArray[n] = mcg2;
                ++n;
            }
            this.aab(mcgArray);
        }
    }

    public void aad(aqw aqw2) {
        Map map2 = aqw2.buj();
        if (!map2.isEmpty()) {
            mcg[] mcgArray = new mcg[map2.size()];
            int n = 0;
            for (Map.Entry entry : map2.entrySet()) {
                mcg mcg2 = new mcg();
                mcg2.ajkl = (Integer)entry.getKey();
                mcg2.bjdc = (Integer)entry.getValue();
                mcgArray[n] = mcg2;
                ++n;
            }
            this.aac(mcgArray);
        }
    }

    private void aaa(ara ara2) {
        ara2.bwf();
    }

    private void aae(aqw aqw2) {
        int n;
        Object object;
        aqw2.ajq(this.fyx);
        if (this.fyw != -1) {
            aqw2.aah(this.fyw);
        }
        if (this.bjdz != null && this.bjdz.length > 0) {
            object = aqw2.bug();
            object.clear();
            for (n = 0; n < this.bjdz.length; ++n) {
                int n2 = this.bjdz[n];
                object.add(n2);
            }
        }
        if (this.bjea != null && this.bjea.length > 0) {
            object = aqw2.bui();
            object.clear();
            for (n = 0; n < this.bjea.length; ++n) {
                mcg mcg2 = this.bjea[n];
                if (SFGamelogicInfo.sec().cgb(mcg2.ajkl) == null) continue;
                object.put(mcg2.ajkl, mcg2.bjdc);
            }
        }
        if (this.bjeb != null && this.bjeb.length > 0) {
            object = aqw2.buj();
            object.clear();
            for (n = 0; n < this.bjeb.length; ++n) {
                mcg mcg3 = this.bjeb[n];
                if (SFGamelogicInfo.sec().cgb(mcg3.ajkl) == null) continue;
                object.put(mcg3.ajkl, mcg3.bjdc);
            }
        }
        this.aaf(aqw2);
    }

    private void aaf(aqw aqw2) {
        if (this.bjdy != null && this.bjdy.length > 0) {
            boolean bl = false;
            Map map2 = aqw2.bue();
            map2.clear();
            for (int i = 0; i < this.bjdy.length; ++i) {
                Object object2;
                mbc mbc2 = this.bjdy[i];
                int n = mbc2.ajkl;
                SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc(n);
                if (sFComplexQuestDefinitionNew == null) continue;
                int n2 = mbc2.bjar;
                SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n2);
                if (sFSimpleQuestDefinitionNew == null) {
                    nhv.aav(5, this.getClass().getSimpleName(), "getQuestDataFromStorablePSO() : Complex Quest ID " + n + " is no more valid for player " + this.dra + " " + this.dqz + ". Reason : Sub quest part:" + n2 + " does not exist anymore.");
                    continue;
                }
                boolean bl2 = false;
                List list = sFComplexQuestDefinitionNew.getSimpleQuestDefinitions();
                for (Object object2 : list) {
                    if (!((SFSimpleQuestDefinitionNew)object2).isATimeLimitQuest()) continue;
                    bl2 = true;
                    break;
                }
                if (bl2) {
                    if (!bl) {
                        bl = true;
                    } else {
                        nhv.aav(5, this.getClass().getSimpleName(), "getQuestDataFromStorablePSO() : Quest ID " + n + " is another time limit quest for player " + this.dra + " " + this.dqz);
                        continue;
                    }
                }
                map2.put(n, new nhz(mbc2.kww, mbc2.bjar));
                ArrayList arrayList = ner.rzj();
                object2 = ner.rzj();
                if (mbc2.bjas != null && mbc2.bjat != null && mbc2.bjas.length == mbc2.bjat.length && sFSimpleQuestDefinitionNew.TargetedResources != null) {
                    int n3;
                    int n4;
                    for (int j = 0; j < mbc2.bjas.length; ++j) {
                        n4 = mbc2.bjas[j];
                        arrayList.add(n4);
                        object2.add(mbc2.bjat[j]);
                    }
                    ArrayList arrayList2 = ner.rzj();
                    for (n4 = 0; n4 < arrayList.size(); ++n4) {
                        n3 = (Integer)arrayList.get(n4);
                        ngx ngx2 = SFGamelogicInfo.sby().dxj(n3);
                        if (ngx2 != null) continue;
                        arrayList2.add(n4);
                        arrayList.remove(n4);
                        object2.remove(n4);
                    }
                    if (arrayList.size() == 0 && sFSimpleQuestDefinitionNew.TargetedResources.length != 0) {
                        nhv.aav(5, this.getClass().getSimpleName(), "getQuestDataFromStorablePSO() Current Active SubQuest :" + sFSimpleQuestDefinitionNew.Name + " Has Invalid Saved Targets In Persistence For Quest ID " + n + " and for player " + this.dra + " " + this.dqz);
                    } else if (arrayList.size() == 1 && sFSimpleQuestDefinitionNew.TargetedResources.length == 1) {
                        SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = sFSimpleQuestDefinitionNew.TargetedResources[0];
                        String string = sFQuestDefinition$SFResourceAndQuantity.ResourceName;
                        int n5 = SFGamelogicInfo.sby().arm(string);
                        if (n5 != -1) {
                            arrayList.clear();
                            arrayList.add(n5);
                        } else {
                            nhv.aav(5, this.getClass().getSimpleName(), "getQuestDataFromStorablePSO() 00000 Invalid target in simple quest :" + sFSimpleQuestDefinitionNew.Name);
                            assert (false);
                        }
                    } else if (arrayList.size() > 1 && sFSimpleQuestDefinitionNew.TargetedResources.length == 1) {
                        SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = sFSimpleQuestDefinitionNew.TargetedResources[0];
                        String string = sFQuestDefinition$SFResourceAndQuantity.ResourceName;
                        int n6 = SFGamelogicInfo.sby().arm(string);
                        if (n6 != -1) {
                            arrayList.clear();
                            arrayList.add(SFGamelogicInfo.sby().arm(sFSimpleQuestDefinitionNew.TargetedResources[0].ResourceName));
                            var18_31 = 0;
                            Iterator iterator = object2.iterator();
                            while (iterator.hasNext()) {
                                int n7 = (Integer)iterator.next();
                                var18_31 += n7;
                            }
                            object2.clear();
                            object2.add(var18_31);
                        } else {
                            nhv.aav(5, this.getClass().getSimpleName(), "getQuestDataFromStorablePSO() 11111 Invalid target in simple quest :" + sFSimpleQuestDefinitionNew.Name);
                            assert (false);
                        }
                    } else {
                        SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray = sFSimpleQuestDefinitionNew.TargetedResources;
                        for (n3 = 0; n3 < arrayList.size(); ++n3) {
                            boolean bl3 = false;
                            var18_31 = (Integer)arrayList.get(n3);
                            for (SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity : sFQuestDefinition$SFResourceAndQuantityArray) {
                                int n8 = SFGamelogicInfo.sby().arm(sFQuestDefinition$SFResourceAndQuantity.ResourceName);
                                if (n8 != var18_31) continue;
                                bl3 = true;
                                break;
                            }
                            if (bl3) continue;
                            arrayList.remove(n3);
                            object2.remove(n3);
                        }
                    }
                }
                for (int j = 0; j < arrayList.size(); ++j) {
                    int n9 = (Integer)arrayList.get(j);
                    int n10 = (Integer)object2.get(j);
                    aqw2.aaa(n, n9, n10);
                }
                if (mbc2.ajlg == null || mbc2.ajlg.length <= 0) continue;
                arb arb2 = aqw2.btu();
                arb2.aaa(n, mbc2.ajlg, mbc2.bjar);
            }
        }
    }

    public void aaa(bil[] bilArray) {
        if (bilArray == null) {
            this.dwj = new bil[0];
        } else {
            this.dwj = new bil[bilArray.length];
            int n = bilArray.length;
            for (int i = 0; i < n; ++i) {
                this.dwj[i] = bilArray[i].dsv();
            }
        }
        if (SFGamelogicServerStatus.atr().ats()) {
            this.afnn |= 0x80;
        }
    }

    public SFGUID[] qsq() {
        return this.bjee;
    }

    public int aqf() {
        return this.dak;
    }

    public SFGUID auz() {
        return this.esz;
    }

    public String awc() {
        return this.fjk;
    }

    public int ava() {
        return this.bjec;
    }

    public int krt() {
        return this.afxj;
    }

    public long azs() {
        return this.bjed;
    }

    public String avw() {
        return this.dqz;
    }

    public int ayy() {
        return this.dru;
    }

    public void agq(int n) {
        this.dru = n;
    }

    public long awp() {
        return this.drg;
    }

    public void aad(long l) {
        this.drg = l;
    }

    public long awh() {
        return this.dri;
    }

    public void aab(long l) {
        this.dri = l;
    }

    public long awi() {
        return this.drj;
    }

    public int awj() {
        return this.drk;
    }

    public void age(int n) {
        this.drk = n;
    }

    public void aac(long l) {
        this.drj = l;
    }

    public long awg() {
        return this.drh;
    }

    public void aaa(long l) {
        this.drh = l;
    }

    public long qsr() {
        return this.bjdv;
    }

    public void abv(long l) {
        this.bjdv = l;
    }

    public long qss() {
        return this.bjdw;
    }

    public void abw(long l) {
        this.bjdw = l;
    }

    public long ayz() {
        return this.drv;
    }

    public void aae(long l) {
        this.drv = l;
    }

    public long azc() {
        return this.drw;
    }

    public void aaf(long l) {
        this.drw = l;
    }

    public int azd() {
        return this.drs;
    }

    public void agr(int n) {
        this.drs = n;
        if (SFGamelogicServerStatus.atr().ats()) {
            this.afnn |= 0x800000;
        }
    }

    public String avy() {
        return this.dra;
    }

    public int axs() {
        return this.drp;
    }

    public mcl qst() {
        return this.bjdx;
    }

    public bgw[] ays() {
        return this.dsi;
    }

    public mbc[] qsu() {
        return this.bjdy;
    }

    public int[] qsv() {
        return this.bjdz;
    }

    public mcg[] qsw() {
        return this.bjea;
    }

    public mcg[] qsx() {
        return this.bjeb;
    }

    public int qsy() {
        return this.fyw;
    }

    public int buh() {
        return this.fyx;
    }

    public int aym() {
        return this.drx;
    }

    public int awd() {
        return this.drc;
    }

    public int awq() {
        return this.drd;
    }

    public int[] awr() {
        return this.afyx;
    }

    public int ayu() {
        return this.lgd;
    }

    public void ago(int n) {
        this.drx = n;
        if (SFGamelogicServerStatus.atr().ats()) {
            this.afnn |= 0x10;
        }
    }

    public int ayn() {
        return this.dry;
    }

    public void agp(int n) {
        this.dry = n;
        if (SFGamelogicServerStatus.atr().ats()) {
            this.afnn |= 0x20;
        }
    }

    public bil[] bbk() {
        return this.dwj;
    }

    public void acw(String string) {
        this.dqz = string;
        if (SFGamelogicServerStatus.atr().ats()) {
            this.afnn |= 1;
        }
    }

    public void acx(String string) {
        this.dra = string;
        if (SFGamelogicServerStatus.atr().ats()) {
            this.afnn |= 2;
        }
    }

    public void afb(int n) {
        this.dak = n;
        if (SFGamelogicServerStatus.atr().ats()) {
            this.afnn |= 4;
        }
    }

    public void ahp(SFGUID sFGUID) {
        this.esz = sFGUID;
        if (SFGamelogicServerStatus.atr().ats()) {
            this.afnn |= 0x8000;
        }
    }

    public void acy(String string) {
        this.fjk = string;
        if (SFGamelogicServerStatus.atr().ats()) {
            this.afnn |= 0x10000;
        }
    }

    public void bln(String string) {
        this.fjk = string;
        if (SFGamelogicServerStatus.atr().ats()) {
            this.afnn |= 0x1000000;
        }
    }

    public void dml(int n) {
        this.bjec = n;
        if (SFGamelogicServerStatus.atr().ats()) {
            this.afnn |= 0x20000;
        }
    }

    public void avd(int n) {
        this.afxj = n;
        if (SFGamelogicServerStatus.atr().ats()) {
            this.afnn |= 0x20000;
        }
    }

    public void aag(long l) {
        this.bjed = l;
        if (SFGamelogicServerStatus.atr().ats()) {
            this.afnn |= 0x40000;
        }
    }

    public void agj(int n) {
        this.drp = n;
        if (SFGamelogicServerStatus.atr().ats()) {
            this.afnn |= 8;
        }
    }

    public void aaa(mcl mcl2) {
        this.bjdx = mcl2;
        if (SFGamelogicServerStatus.atr().ats()) {
            this.afnn |= 0x40;
        }
    }

    public void aaa(bgw[] bgwArray) {
        this.dsi = bgwArray;
        if (SFGamelogicServerStatus.atr().ats()) {
            this.afnn |= 0x100;
        }
    }

    public void aab(mbc[] mbcArray) {
        this.bjdy = mbcArray;
        if (SFGamelogicServerStatus.atr().ats()) {
            this.afnn |= 0x200;
        }
    }

    public void act(int[] nArray) {
        this.bjdz = nArray;
        if (SFGamelogicServerStatus.atr().ats()) {
            this.afnn |= 0x400;
        }
    }

    public void aab(mcg[] mcgArray) {
        this.bjea = mcgArray;
        if (SFGamelogicServerStatus.atr().ats()) {
            this.afnn |= 0x800;
        }
    }

    public void aac(mcg[] mcgArray) {
        this.bjeb = mcgArray;
        if (SFGamelogicServerStatus.atr().ats()) {
            this.afnn |= 0x1000;
        }
    }

    public void dmm(int n) {
        this.fyw = n;
        if (SFGamelogicServerStatus.atr().ats()) {
            this.afnn |= 0x2000;
        }
    }

    public void ajq(int n) {
        this.fyx = n;
        if (SFGamelogicServerStatus.atr().ats()) {
            this.afnn |= 0x4000;
        }
    }

    public void aax(SFGUID[] sFGUIDArray) {
        this.bjee = sFGUIDArray;
        if (SFGamelogicServerStatus.atr().ats()) {
            this.afnn |= 0x80000;
        }
    }

    public void agd(int n) {
        this.drc = n;
        if (SFGamelogicServerStatus.atr().ats()) {
            this.afnn |= 0x100000;
        }
    }

    public void agg(int n) {
        this.drd = n;
        if (SFGamelogicServerStatus.atr().ats()) {
            this.afnn |= 0x200000;
        }
    }

    public void aab(int[] nArray) {
        this.afyx = nArray;
        if (SFGamelogicServerStatus.atr().ats()) {
            this.afnn |= 0x400000;
        }
    }

    public void ave(int n) {
        this.lgd = n;
        if (SFGamelogicServerStatus.atr().ats()) {
            this.afnn |= 0x2000000;
        }
    }
}

