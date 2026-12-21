// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.darkfall.SFDarkfallConstants$PvpFlag;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class bhi
extends cgf
implements cgj {
    private Map jml = ner.rzk();
    private Map jmm = ner.rzk();
    private Map jmn = ner.rzk();
    private Map jmo = ner.rzk();
    private Map jmp = ner.rzk();
    private Map jmq = ner.rzk();
    private Map jmr = ner.rzk();
    private Map jms = ner.rzk();
    private Map jmt = ner.rzk();
    private Map jmu = ner.rzk();

    @Override
    public void doTick(SFGameTime sFGameTime) {
    }

    @Override
    public void initialize() {
        super.initialize();
        if (this.getGUID().getNodeID() == 102) {
            // empty if block
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 17413: {
                this.aaa((epa)sFMessageBase);
                break;
            }
            case 17418: {
                this.aaa((eou)sFMessageBase);
                break;
            }
            case 17420: {
                this.aaa((eow)sFMessageBase);
                break;
            }
            case 17426: {
                this.aaa((eoy)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(epa epa2) {
        switch (epa2.bvu()) {
            case 2: 
            case 8: {
                String string;
                Map map2;
                Map map3;
                if (epa2.bvu() == 2) {
                    map3 = this.jmo;
                    map2 = this.jmt;
                    string = "ChaosStone";
                } else {
                    map3 = this.jmp;
                    map2 = this.jmu;
                    string = "ChaosCityStone";
                }
                if (epa2.kqj()) {
                    Object object;
                    String string2;
                    nhv.acv("SFBindStoneGlobalManager", "handleGlobalRegisterMessage() Registering " + string + "with name: " + epa2.bvv());
                    assert (epa2.ehs() != null);
                    assert (epa2.bvv() != null);
                    assert (epa2.gwv() != null);
                    bhj bhj2 = (bhj)map3.remove(epa2.ehs());
                    if (bhj2 != null) {
                        string2 = bhj2.gao;
                        map2.remove(string2);
                    }
                    string2 = null;
                    if (epa2.gao.contains("::owner::")) {
                        object = epa2.gao.split("::owner::");
                        epa2.gao = object[0];
                        if (((String[])object).length > 1 && !object[1].isEmpty()) {
                            string2 = object[1];
                        }
                    }
                    object = new bhj(this);
                    object.jmw = epa2.jmw;
                    object.gao = epa2.gao;
                    object.jmx = epa2.jmx;
                    object.jmy = epa2.jmy;
                    object.jmz = epa2.jmz;
                    object.gan = epa2.gan;
                    map3.put(epa2.ehs(), object);
                    map2.put(epa2.bvv(), object);
                    if (SFDarkfallConfig.cbl(object.gao)) break;
                    gwz gwz2 = (gwz)this.MessageDelegator.aap(11119, this.GUID, net.bpgu);
                    gwz2.pjv = object.jmw;
                    if (string2 != null) {
                        gwz2.dnm = string2;
                    }
                    gwz2.DisplayName = object.gao;
                    gwz2.Position = object.jmx;
                    gwz2.ResourceType = SFResourceConstants.upv;
                    gwz2.ajwp = 0;
                    this.MessageDelegator.abd(gwz2);
                    break;
                }
                bhj bhj3 = (bhj)map3.remove(epa2.ehs());
                if (bhj3 == null) {
                    nhv.acy("SFBindStoneGlobalManager", "handleGlobalRegisterMessage() Could not find " + string + " For Removal: " + String.valueOf(epa2.ehs()));
                    assert (false);
                    return;
                }
                String string3 = bhj3.gao;
                assert (string3 != null);
                if (map2.remove(string3) != null) break;
                assert (false);
                return;
            }
            case 6: {
                if (epa2.kqj()) {
                    assert (epa2.ehs() != null);
                    assert (epa2.bvv() != null);
                    assert (epa2.gwv() != null);
                    bhj bhj4 = new bhj(this);
                    bhj4.jmw = epa2.jmw;
                    bhj4.gao = epa2.gao;
                    bhj4.jmx = epa2.jmx;
                    bhj4.jmy = epa2.jmy;
                    bhj4.jmz = epa2.jmz;
                    bhj4.gan = epa2.gan;
                    this.jml.put(epa2.ehs(), bhj4);
                    this.jmq.put(epa2.bvv(), bhj4);
                    break;
                }
                bhj bhj5 = (bhj)this.jml.remove(epa2.ehs());
                if (bhj5 == null) {
                    assert (false);
                    return;
                }
                if (this.jmq.remove(bhj5.gao) != null) break;
                assert (false);
                return;
            }
            case 1: {
                if (epa2.kqj()) {
                    assert (epa2.ehs() != null);
                    assert (epa2.bvv() != null);
                    assert (epa2.gwv() != null);
                    bhj bhj6 = new bhj(this);
                    bhj6.jmw = epa2.jmw;
                    bhj6.gao = epa2.gao;
                    bhj6.jmx = epa2.jmx;
                    bhj6.jmy = epa2.jmy;
                    bhj6.jmz = epa2.jmz;
                    bhj6.gan = epa2.gan;
                    this.jmm.put(epa2.ehs(), bhj6);
                    this.jmr.put(epa2.bvv(), bhj6);
                    break;
                }
                bhj bhj7 = (bhj)this.jmm.remove(epa2.ehs());
                if (bhj7 == null) {
                    assert (false);
                    return;
                }
                if (this.jmr.remove(bhj7.gao) != null) break;
                assert (false);
                return;
            }
            case 5: {
                if (epa2.kqj()) {
                    assert (epa2.ehs() != null);
                    assert (epa2.bvv() != null);
                    assert (epa2.gwv() != null);
                    bhj bhj8 = new bhj(this);
                    bhj8.jmw = epa2.jmw;
                    bhj8.gao = epa2.gao;
                    bhj8.jmx = epa2.jmx;
                    bhj8.jmy = epa2.jmy;
                    bhj8.jmz = epa2.jmz;
                    bhj8.gan = epa2.gan;
                    this.jmn.put(epa2.ehs(), bhj8);
                    this.jms.put(epa2.bvv(), bhj8);
                    break;
                }
                bhj bhj9 = (bhj)this.jmn.remove(epa2.ehs());
                if (bhj9 == null) {
                    assert (false);
                    return;
                }
                if (this.jms.remove(bhj9.gao) != null) break;
                assert (false);
                return;
            }
            case 3: {
                assert (false);
                break;
            }
            default: {
                assert (false) : "Unknown bindstonetype";
                break;
            }
        }
    }

    private void aaa(eou eou2) {
        eov eov2 = (eov)this.MessageDelegator.aap(17419, this.getGUID(), eou2.aej());
        bhj bhj2 = (bhj)this.jmr.get(eou2.gao);
        if (bhj2 == null) {
            bhj2 = (bhj)this.jmq.get(eou2.gao);
        }
        if (bhj2 == null) {
            bhj2 = (bhj)this.jmt.get(eou2.gao);
        }
        if (bhj2 == null) {
            bhj2 = (bhj)this.jmu.get(eou2.gao);
        }
        if (bhj2 == null) {
            bhj2 = (bhj)this.jms.get(eou2.gao);
        }
        eov2.jmw = bhj2 == null ? null : bhj2.jmw;
        this.MessageDelegator.aab(eou2, eov2);
        this.MessageDelegator.abd(eov2);
    }

    private void aaa(eoy eoy2) {
        eoz eoz2 = (eoz)this.MessageDelegator.aap(17427, this.getGUID(), eoy2.aej());
        eoz2.gao = eoy2.gao;
        bhj bhj2 = (bhj)this.jmr.get(eoy2.gao);
        if (bhj2 == null) {
            bhj2 = (bhj)this.jmq.get(eoy2.gao);
        }
        if (bhj2 == null) {
            bhj2 = (bhj)this.jmt.get(eoy2.gao);
        }
        if (bhj2 == null) {
            bhj2 = (bhj)this.jmu.get(eoy2.gao);
        }
        if (bhj2 == null) {
            bhj2 = (bhj)this.jms.get(eoy2.gao);
        }
        eoz2.Position = bhj2 == null ? null : bhj2.jmx;
        this.MessageDelegator.abd(eoz2);
    }

    private void aaa(eow eow2) {
        Object object;
        if (eow2.afsi != null) {
            this.aab(eow2);
            return;
        }
        SFGUID[] sFGUIDArray = null;
        SFVector3[] sFVector3Array = null;
        int n = 0;
        switch (eow2.gan) {
            case 8: {
                object = ner.rzj();
                ArrayList arrayList = ner.rzj();
                for (bhj bhj2 : this.jmp.values()) {
                    if ("Dawnshore".equals(bhj2.gao)) continue;
                    object.add(bhj2.jmw);
                    arrayList.add(bhj2.jmx);
                }
                sFGUIDArray = new SFGUID[object.size()];
                sFGUIDArray = object.toArray(sFGUIDArray);
                sFVector3Array = new SFVector3[arrayList.size()];
                sFVector3Array = arrayList.toArray(sFVector3Array);
                break;
            }
            case 2: {
                sFGUIDArray = new SFGUID[this.jmo.size()];
                sFVector3Array = new SFVector3[this.jmo.size()];
                for (bhj bhj3 : this.jmo.values()) {
                    sFGUIDArray[n] = bhj3.jmw;
                    sFVector3Array[n] = bhj3.jmx;
                    ++n;
                }
                break;
            }
            case 6: {
                object = ner.rzj();
                ArrayList arrayList = ner.rzj();
                sFGUIDArray = new SFGUID[object.size()];
                sFGUIDArray = object.toArray(sFGUIDArray);
                sFVector3Array = new SFVector3[arrayList.size()];
                sFVector3Array = arrayList.toArray(sFVector3Array);
                break;
            }
            case 1: {
                object = ner.rzj();
                ArrayList arrayList = ner.rzj();
                sFGUIDArray = new SFGUID[object.size()];
                sFGUIDArray = object.toArray(sFGUIDArray);
                sFVector3Array = new SFVector3[arrayList.size()];
                sFVector3Array = arrayList.toArray(sFVector3Array);
                break;
            }
            case 5: {
                object = ner.rzj();
                ArrayList arrayList = ner.rzj();
                sFGUIDArray = new SFGUID[object.size()];
                sFGUIDArray = object.toArray(sFGUIDArray);
                sFVector3Array = new SFVector3[arrayList.size()];
                sFVector3Array = arrayList.toArray(sFVector3Array);
                break;
            }
            default: {
                assert (false) : "UNknown bindstonetype!";
                break;
            }
        }
        object = (eox)this.MessageDelegator.aap(17421, this.getGUID(), eow2.aej());
        this.MessageDelegator.aab(eow2, (SFMessageBase)object);
        ((eox)object).afsl = sFGUIDArray;
        ((eox)object).afsm = sFVector3Array;
        ((eox)object).gan = eow2.gan;
        this.MessageDelegator.abd((SFMessageBase)object);
    }

    private void aab(eow eow2) {
        ArrayList<SFGUID> arrayList = new ArrayList<SFGUID>();
        ArrayList<SFVector3> arrayList2 = new ArrayList<SFVector3>();
        for (bhj bhj2 : this.jmo.values()) {
            arrayList.add(bhj2.jmw);
            arrayList2.add(this.aai(bhj2.jmx, bhj2.jmy));
        }
        for (bhj bhj2 : this.jmp.values()) {
            if ("Dawnshore".equals(bhj2.gao)) continue;
            arrayList.add(bhj2.jmw);
            arrayList2.add(this.aai(bhj2.jmx, bhj2.jmy));
        }
        if (eow2.afsk >= 0 && !SFDarkfallConstants$PvpFlag.getFlag(eow2.afsj).isLawless()) {
            for (bhj bhj2 : this.jml.values()) {
                arrayList.add(bhj2.jmw);
                arrayList2.add(this.aai(bhj2.jmx, bhj2.jmy));
            }
            for (bhj bhj2 : this.jmm.values()) {
                arrayList.add(bhj2.jmw);
                arrayList2.add(this.aai(bhj2.jmx, bhj2.jmy));
            }
            for (bhj bhj2 : this.jmn.values()) {
                arrayList.add(bhj2.jmw);
                arrayList2.add(this.aai(bhj2.jmx, bhj2.jmy));
            }
        }
        Iterator iterator = (eox)this.MessageDelegator.aap(17421, this.getGUID(), eow2.aej());
        this.MessageDelegator.aab(eow2, (SFMessageBase)((Object)iterator));
        ((eox)((Object)iterator)).afsl = arrayList.toArray(new SFGUID[0]);
        ((eox)((Object)iterator)).afsm = arrayList2.toArray(new SFVector3[0]);
        ((eox)((Object)iterator)).gan = eow2.gan;
        this.MessageDelegator.abd((SFMessageBase)((Object)iterator));
    }

    private SFVector3 aai(SFVector3 sFVector3, nir nir2) {
        if (nir2 == null) {
            nhv.aav(5, "SFBindStoneGlobalManager", "getSpawnPosition() rotation is null for bindstone.");
            return sFVector3;
        }
        String string = SFResourceConstants.bsc(SFResourceConstants.ury);
        if (string == null) {
            nhv.aav(5, "SFBindStoneGlobalManager", "getSpawnPosition() meshFileName is null for bindstone.");
            return sFVector3;
        }
        Map map2 = afl.acb(string);
        if (map2 == null) {
            nhv.aav(5, "SFBindStoneGlobalManager", "getSpawnPosition() attMap is null for bindstone.");
            return sFVector3;
        }
        afk afk2 = (afk)map2.get("AttachPoint_Player_Spawn_Location");
        if (afk2 != null) {
            SFVector3 sFVector32 = nir2.akc(afk2.amy());
            sFVector3.add(sFVector32);
        } else {
            nhv.aav(5, "SFBindStoneGlobalManager", "handleMeshObjectPosition(CHAOS STONE) ap is null for bindstone.");
        }
        return sFVector3;
    }
}

