// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class agc {
    private final afq cyj;
    private final boolean cyk;
    private Map cyl = ner.rzk();
    private nkt cym = new nkt();
    private List cyn = ner.dwb(5);
    private int cyo = 1;
    private static SFListItemTree caw = SFGamelogicInfo.sbv();
    private boolean cyp = false;

    public agc(afq afq2) {
        this.cyj = afq2;
        this.cyk = this.cyj.ann() instanceof css;
    }

    public float aev(int n) {
        if (n < 0) {
            nhv.aav(5, "SFModifierManager", "getFloatAttributeModifierValue() AttributeType is invalid.");
            return 0.0f;
        }
        if (this.cyl.isEmpty()) {
            return 0.0f;
        }
        if (n > 0) {
            // empty if block
        }
        float f = 0.0f;
        for (agd agd2 : this.cyl.values()) {
            if (!(agd2.cyv instanceof azx)) {
                nhv.aav(5, "SFModifierManager", "getFloatAttributeModifierValue() Modifier is not an attributemodifier: " + agd2.cyv.getClass().getName());
                continue;
            }
            azx azx2 = (azx)agd2.cyv;
            if (n > 0 && azx2.cif() != n || !(azx2 instanceof azz)) continue;
            azz azz2 = (azz)azx2;
            f += azz2.cij();
        }
        return f;
    }

    public boolean aew(int n) {
        for (agd agd2 : this.cym.slf()) {
            if (agd2.cyv.cit() != n) continue;
            return true;
        }
        return false;
    }

    public boolean app() {
        if (this.cym == null) {
            return false;
        }
        return this.cym.size() > 0;
    }

    public boolean abq(SFGUID sFGUID) {
        return this.cyl.containsKey(sFGUID);
    }

    public boolean abr(SFGUID sFGUID) {
        agd agd2 = (agd)this.cyl.get(sFGUID);
        if (agd2 == null) {
            return false;
        }
        return agd2.cyv.cjg();
    }

    public void doTick(SFGameTime sFGameTime) {
        css css2;
        if (this.cyk && !(css2 = (css)this.cyj.ann()).hah().goy().fnf()) {
            return;
        }
        this.aap(sFGameTime);
        this.cyp = false;
    }

    public agd abs(SFGUID sFGUID) {
        return (agd)this.cyl.get(sFGUID);
    }

    public boolean aaf(baa baa2) {
        if (baa2 == null) {
            nhv.aav(5, "SFModifierManager", "registerModifier() Modifier to register is null.");
            return false;
        }
        if (baa2.cil() <= 0.0 && !baa2.cjg()) {
            nhv.aav(5, "SFModifierManager", "registerModifier() ExpirationTime of modifier is invalid.");
            return false;
        }
        if (baa2.cjf() && baa2.cio() <= 0) {
            nhv.aav(5, "SFModifierManager", "registerModifier() NumberOfTicks of modifier is invalid.");
            return false;
        }
        if (this.cyl.containsKey(baa2.cik())) {
            nhv.aav(5, "SFModifierManager", "registerModifier() Modifier with GUID=" + String.valueOf(baa2.cik()) + " is already registered.");
            baa baa3 = ((agd)this.cyl.get((Object)baa2.cik())).cyv;
            nhv.aav(5, "SFModifierManager", "registerModifier() Current: " + String.valueOf(baa3));
            nhv.aav(5, "SFModifierManager", "registerModifier() New: " + String.valueOf(baa2));
            return false;
        }
        agd agd2 = new agd();
        agd2.cyr = this.apt();
        agd2.cyv = baa2;
        agd2.StartTime = this.cyj.ann().getMessageDelegator().fcs().TotalTime;
        if (baa2 instanceof azz) {
            azz azz2 = (azz)baa2;
            if (azz2.cio() > 0) {
                if (azz2.cjg()) {
                    agd2.cys = 0;
                    agd2.cyt = 1.0f / (float)(azz2.cio() + 1);
                    agd2.cyu = agd2.StartTime + agd2.cyt;
                } else {
                    agd2.cys = baa2.cio();
                    agd2.cyt = baa2.cil() / (double)(agd2.cys + 1);
                    agd2.cyu = agd2.StartTime + agd2.cyt;
                }
            } else if (azz2.cjg()) {
                agd2.cys = 0;
                agd2.cyt = 0.0;
                agd2.cyu = -2.0;
            } else {
                agd2.cys = 0;
                agd2.cyt = baa2.cil();
                agd2.cyu = agd2.StartTime + agd2.cyt;
            }
        } else if (baa2.cjg()) {
            agd2.cys = 0;
            agd2.cyt = 0.0;
            agd2.cyu = -2.0;
        } else {
            agd2.cys = 0;
            agd2.cyt = baa2.cil();
            agd2.cyu = agd2.StartTime + agd2.cyt;
        }
        this.cyl.put(baa2.cik(), agd2);
        if (!agd2.apv()) {
            this.cym.aaa(agd2.cyu, agd2);
        }
        this.cyj.aaa(baa2, agd2.cyr);
        return true;
    }

    public void aaa(SFGUID sFGUID, int n) {
        if (sFGUID == null) {
            nhv.aav(5, "SFModifierManager", "removeMeleePowerEffect() CauseObjectGUID is null.");
            return;
        }
        if (n <= 0) {
            nhv.aav(5, "SFModifierManager", "removeMeleePowerEffect() SessionID is invalid.");
            return;
        }
        if (this.cyl.isEmpty()) {
            return;
        }
        Iterator iterator = this.cyl.values().iterator();
        while (iterator.hasNext()) {
            azx azx2;
            agd agd2 = (agd)iterator.next();
            if (agd2.cyv.cjd() || !(agd2.cyv instanceof azx) || !caw.adz((azx2 = (azx)agd2.cyv).cit(), bsb.mqi) || azx2.cip().equals(sFGUID) && azx2.ciu() == n) continue;
            iterator.remove();
            if (!agd2.apv()) {
                assert (agd2.cyu > 0.0);
                agd agd3 = (agd)this.cym.aab(agd2.cyu, agd2);
                if (agd3 == null) {
                    nhv.aav(5, "SFModifierManager", "removeMeleePowerEffect() Could not find timer for modifier " + String.valueOf(azx2.cik()));
                    assert (false);
                }
            }
            this.cyj.aab((baa)azx2, agd2.cyr);
            if (!(azx2 instanceof azz)) continue;
            this.cyj.aaa((azz)azx2, azx2.cif());
        }
    }

    public void apq() {
        this.aex(0);
    }

    public void aex(int n) {
        if (n < 0) {
            nhv.aav(5, "SFModifierManager", "removeModifiersFromAttribute() AttributeType is invalid.");
            return;
        }
        if (this.cyl.isEmpty()) {
            return;
        }
        if (n > 0) {
            // empty if block
        }
        Iterator iterator = this.cyl.values().iterator();
        while (iterator.hasNext()) {
            agd agd2 = (agd)iterator.next();
            if (agd2.cyv.cjd()) continue;
            if (!(agd2.cyv instanceof azx)) {
                nhv.aav(5, "SFModifierManager", "removeModifiersFromAttribute() Modifier is not an attributemodifier: " + agd2.cyv.getClass().getName());
                continue;
            }
            azx azx2 = (azx)agd2.cyv;
            if (n > 0 && azx2.cif() != n || azx2.ciy().equals("Nourishment")) continue;
            iterator.remove();
            if (!agd2.apv()) {
                assert (agd2.cyu > 0.0);
                agd agd3 = (agd)this.cym.aab(agd2.cyu, agd2);
                if (agd3 == null) {
                    this.cyp = true;
                }
            }
            this.cyj.aab((baa)azx2, agd2.cyr);
            if (azx2 instanceof azy) {
                this.cyj.aaa((azy)azx2, azx2.cif());
                continue;
            }
            if (azx2 instanceof azz) {
                this.cyj.aaa((azz)azx2, azx2.cif());
                continue;
            }
            nhv.aav(5, "SFModifierManager", "removeModifiersFromAttribute() Unhandled modifiertype: " + azx2.getClass().getName());
        }
    }

    public void apr() {
        if (this.cyl.isEmpty()) {
            return;
        }
        Iterator iterator = this.cyl.values().iterator();
        while (iterator.hasNext()) {
            azx azx2;
            agd agd2 = (agd)iterator.next();
            if (agd2.cyv.cjd() || (azx2 = (azx)agd2.cyv).ciy().equals("Nourishment")) continue;
            iterator.remove();
            if (!agd2.apv()) {
                assert (agd2.cyu > 0.0);
                agd agd3 = (agd)this.cym.aab(agd2.cyu, agd2);
                if (agd3 == null) {
                    nhv.aav(5, "SFModifierManager", "removeModifiersOnDeath() Could not find timer for modifier " + String.valueOf(agd2.cyv.cik()));
                    assert (false);
                }
            }
            this.cyj.aab(agd2.cyv, agd2.cyr);
            if (azx2 instanceof azy) {
                this.cyj.aaa((azy)azx2, azx2.cif());
                continue;
            }
            if (!(azx2 instanceof azz)) continue;
            this.cyj.aaa((azz)azx2, azx2.cif());
        }
    }

    public int aae(int[] nArray, int n) {
        return this.aaa(nArray, n, null);
    }

    public int aaa(int[] nArray, int n, List list) {
        return this.aaa(nArray, n, list, false);
    }

    public int aaa(int[] nArray, int n, List list, boolean bl) {
        Object object22;
        if (nArray == null || nArray.length == 0 || n <= 0 || this.cyl.isEmpty()) {
            return 0;
        }
        ArrayList<Object> arrayList = new ArrayList<Object>();
        block0: for (Object object22 : this.cyl.values()) {
            if (!this.aai(((agd)object22).cyv) || bl && !SFResourceConstants.emt(((agd)object22).cyv.ciq())) continue;
            azx azx2 = (azx)((agd)object22).cyv;
            for (int i = 0; i < nArray.length; ++i) {
                if (nArray[i] <= 0 || !caw.adz(azx2.cit(), nArray[i])) continue;
                arrayList.add(object22);
                continue block0;
            }
        }
        if (arrayList.isEmpty()) {
            return 0;
        }
        Collections.sort(arrayList, new rea(this));
        int n2 = 0;
        object22 = new HashSet();
        for (agd agd2 : arrayList) {
            boolean bl2;
            azx azx3 = (azx)agd2.cyv;
            int n3 = azx3.ciu();
            boolean bl3 = bl2 = n3 != 0 && ((HashSet)object22).contains(n3);
            if (!bl2 && n2 >= n || this.cyl.remove(azx3.cik()) == null) continue;
            this.aaa(agd2, azx3);
            if (!bl2) {
                ++n2;
                if (n3 != 0) {
                    ((HashSet)object22).add(n3);
                }
            }
            if (list == null) continue;
            list.add(azx3.cit());
        }
        return n2;
    }

    private boolean aai(baa baa2) {
        if (baa2 == null || baa2.cjd() || !(baa2 instanceof azx)) {
            return false;
        }
        azx azx2 = (azx)baa2;
        if (azx2.cif() == 10448) {
            return false;
        }
        if (qsz.etq(azx2.cit())) {
            return false;
        }
        return azx2.cir() != SFSkillConstants.wgt;
    }

    private void aaa(agd agd2, azx azx2) {
        if (!agd2.apv()) {
            assert (agd2.cyu > 0.0);
            agd agd3 = (agd)this.cym.aab(agd2.cyu, agd2);
            if (agd3 == null) {
                nhv.aav(5, "SFModifierManager", "detachModifierTimer() Could not find timer for modifier " + String.valueOf(azx2.cik()));
                assert (false);
            }
        }
        this.cyj.aab((baa)azx2, agd2.cyr);
        if (azx2 instanceof azz) {
            this.cyj.aaa((azz)azx2, azx2.cif());
        }
    }

    public void aey(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFModifierManager", "removeModifiersWithEffect() EffectType is invalid.");
            return;
        }
        if (this.cyl.isEmpty()) {
            return;
        }
        Iterator iterator = this.cyl.values().iterator();
        while (iterator.hasNext()) {
            azx azx2;
            agd agd2 = (agd)iterator.next();
            if (!this.aai(agd2.cyv) || !caw.adz((azx2 = (azx)agd2.cyv).cit(), n)) continue;
            iterator.remove();
            this.aaa(agd2, azx2);
        }
    }

    public void aps() {
        if (this.cyl.isEmpty()) {
            return;
        }
        for (agd agd2 : this.cyl.values()) {
            azz azz2;
            if (!(agd2.cyv instanceof azz) || (azz2 = (azz)agd2.cyv).cif() != 352 || azz2.cjd() || caw.adz(azz2.cit(), bsb.mpp)) continue;
            azz2.ack(0.0f);
            if (azz2.cjf()) continue;
            azz2.acm(0.0f);
        }
    }

    public azx abt(SFGUID sFGUID) {
        agd agd2 = (agd)this.cyl.remove(sFGUID);
        if (agd2 == null) {
            nhv.aav(5, "SFModifierManager", "unregisterModifier() No timer mapped to ModifierGUID " + String.valueOf(sFGUID));
            return null;
        }
        if (!agd2.apv()) {
            assert (agd2.cyu > 0.0);
            agd agd3 = (agd)this.cym.aab(agd2.cyu, agd2);
            if (agd3 == null) {
                nhv.aav(5, "SFModifierManager", "unregisterModifier() Could not find timer for modifier " + String.valueOf(sFGUID));
                assert (false);
            }
        }
        this.cyj.aab(agd2.cyv, agd2.cyr);
        return (azx)agd2.cyv;
    }

    private void aap(SFGameTime sFGameTime) {
        List list = this.cym.aiz(sFGameTime.TotalTime);
        if (list == null) {
            return;
        }
        this.cyn.clear();
        for (agd agd2 : list) {
            if (agd2.cyv instanceof azz) {
                azz azz2 = (azz)agd2.cyv;
                azz2.bgf();
                if (azz2.cjg()) {
                    agd2.cyu = sFGameTime.TotalTime + agd2.cyt;
                    this.cym.aaa(agd2.cyu, agd2);
                    this.cyj.aaa(azz2);
                } else if (agd2.cys == 0) {
                    this.cyn.add(azz2);
                } else {
                    --agd2.cys;
                    agd2.cyu = sFGameTime.TotalTime + agd2.cyt;
                    this.cym.aaa(agd2.cyu, agd2);
                    this.cyj.aaa(azz2);
                }
                if (!this.cyp) continue;
                return;
            }
            this.cyn.add(agd2.cyv);
        }
        int n = this.cyn.size();
        for (int i = 0; i < n; ++i) {
            this.aaa((baa)this.cyn.get(i));
            if (!this.cyp) continue;
            return;
        }
    }

    private void aaa(baa baa2) {
        agd agd2 = (agd)this.cyl.remove(baa2.cik());
        if (agd2 == null) {
            nhv.aav(5, "SFModifierManager", "handleModifierTimedOut() Could not find modifier " + String.valueOf(baa2.cik()));
            assert (false);
            return;
        }
        if (baa2 instanceof azz && baa2.cjf()) {
            azz azz2 = (azz)baa2;
            azz2.ack(azz2.cih() - azz2.cii());
        }
        this.cyj.aaa(baa2);
        this.cyj.aab(agd2.cyv, agd2.cyr);
    }

    private int apt() {
        int n = this.cyo++;
        return n;
    }

    public void apu() {
        nhv.aav(1, "SFModifierManager", "dumpContent() Dumps the content for object " + String.valueOf(this.cyj.ann().getGUID()));
        nhv.aav(1, "SFModifierManager", "dumpContent() ModifierGUIDToTimerMap:");
        for (Map.Entry entry : this.cyl.entrySet()) {
            nhv.aav(0, "SFModifierManager", "dumpContent() Modifier=" + String.valueOf(entry.getKey()));
            nhv.aav(0, "SFModifierManager", "dumpContent() Timer=" + String.valueOf(entry.getValue()));
        }
        nhv.aav(1, "SFModifierManager", "dumpContent() ");
        nhv.aav(1, "SFModifierManager", "dumpContent() TimeToTimerMap:");
        this.cym.apu();
    }
}

