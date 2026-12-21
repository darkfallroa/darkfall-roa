// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.ai.monster.manager.SFAIInventoryManager;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public final class awe
extends esw {
    private static final int bmr = 255;
    private jnl bms;
    private final SFGUID bmt;
    private final SFGUID bmu;
    private final SFGUID bmv;
    private Map bmw = kvs.cgz();
    private boolean bmx;
    private final cyh bmy;
    private boolean WV;
    private final Set bmz = kvs.cgA();
    private final Map bmA = kvs.cgz();
    private jnl bmB;

    public awe(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, cyh cyh2) {
        this.bmu = sFGUID;
        this.bmt = sFGUID2;
        this.bmv = sFGUID3;
        this.bmy = cyh2;
    }

    public boolean cb(SFGUID sFGUID) {
        if (!this.bmw.containsKey(sFGUID)) {
            return false;
        }
        jnl jnl2 = (jnl)this.bmw.get(sFGUID);
        if (jnl2 == null) {
            return false;
        }
        if (jnl2.Xa()) {
            return false;
        }
        return jnl2.zt();
    }

    public boolean cc(SFGUID sFGUID) {
        if (!this.bmw.containsKey(sFGUID)) {
            return false;
        }
        jnl jnl2 = (jnl)this.bmw.get(sFGUID);
        if (jnl2 == null) {
            return false;
        }
        return jnl2.Xa();
    }

    public boolean cd(SFGUID sFGUID) {
        if (!this.bmw.containsKey(sFGUID)) {
            return false;
        }
        jnl jnl2 = (jnl)this.bmw.get(sFGUID);
        if (jnl2 == null) {
            return false;
        }
        if (!jnl2.Xa()) {
            return false;
        }
        return !jnl2.WU();
    }

    public boolean ce(SFGUID sFGUID) {
        if (!this.bmw.containsKey(sFGUID)) {
            return false;
        }
        jnl jnl2 = (jnl)this.bmw.get(sFGUID);
        if (jnl2 == null) {
            return false;
        }
        if (!jnl2.Xa()) {
            return false;
        }
        return jnl2.WU();
    }

    public void cleanUp() {
        super.cleanUp();
        this.bmz.clear();
        this.bmA.clear();
        this.bmw.clear();
    }

    public void i(int[] nArray) {
        eyd eyd2 = (eyd)this.MessageDelegator.a(11038, this.GUID, this.bmt);
        eyd2.v(nArray);
        this.MessageDelegator.w((SFMessageBase)eyd2);
        this.bmx = true;
    }

    public jnl cf(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        return (jnl)this.bmw.get(sFGUID);
    }

    public List gi(int n) {
        return (List)this.bmA.get(n);
    }

    public float cR(String string) {
        fmy fmy2 = (fmy)hsj.bwd().get(string);
        if (fmy2 != null) {
            return fmy2.exq;
        }
        return 0.0f;
    }

    public boolean cg(SFGUID sFGUID) {
        return this.bmB != null && this.bmB.getGUID().equals((Object)sFGUID);
    }

    public void initialize() {
        super.initialize();
        baj baj2 = (baj)this.MessageDelegator.a(12289, this.GUID, this.bmv);
        baj2.bsq = 1;
        baj2.iW = 255;
        this.MessageDelegator.w((SFMessageBase)baj2);
        cnm cnm2 = (cnm)this.MessageDelegator.a(7944, this.GUID, this.bmv);
        this.MessageDelegator.w((SFMessageBase)cnm2);
    }

    public boolean a(SFGUID sFGUID, SFAIInventoryManager.SFAIInventoryRequestType sFAIInventoryRequestType) {
        if (!this.bmw.containsKey(sFGUID)) {
            return false;
        }
        jnl jnl2 = (jnl)this.bmw.get(sFGUID);
        gcr gcr2 = new gcr(sFGUID, sFAIInventoryRequestType);
        if (this.bmz.contains(gcr2)) {
            return false;
        }
        switch (kbn.jYN[sFAIInventoryRequestType.ordinal()]) {
            case 1: {
                if (!jnl2.zt()) {
                    return false;
                }
                if (jnl2.Xa()) {
                    return false;
                }
                if (this.ch(sFGUID)) break;
                return false;
            }
            case 2: {
                if (!jnl2.Xa()) {
                    return false;
                }
                if (this.ch(sFGUID)) break;
                return false;
            }
            case 3: 
            case 4: {
                return this.ch(sFGUID);
            }
            case 5: 
            case 6: {
                if (this.bmB == null) {
                    return false;
                }
                if (!SFGUID.equal((SFGUID)sFGUID, (SFGUID)this.bmB.getGUID())) {
                    return false;
                }
                if (this.a(sFAIInventoryRequestType)) break;
                return false;
            }
        }
        this.bmz.add(gcr2);
        return true;
    }

    public boolean px() {
        return this.WV;
    }

    public boolean FK() {
        if (this.bmB == null) {
            return false;
        }
        if (!this.bmB.Xa()) {
            return false;
        }
        return this.bmB.WU();
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7945: {
                this.a((ivz)sFMessageBase);
                break;
            }
            case 12291: {
                this.FL();
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void terminate() {
        this.bmz.clear();
        this.bmw.clear();
        this.bmA.clear();
        csd csd2 = (csd)this.MessageDelegator.a(12290, this.GUID, this.bmv);
        csd2.bsq = 1;
        this.MessageDelegator.w((SFMessageBase)csd2);
        this.selfDestruct();
        this.MessageDelegator.gA(this.GUID);
    }

    private boolean ch(SFGUID sFGUID) {
        if (!this.bmy.lu(arc.aQK)) {
            return false;
        }
        fdz fdz2 = (fdz)this.MessageDelegator.a(7959, this.GUID, this.bmu);
        fdz2.Mb = sFGUID;
        this.MessageDelegator.w((SFMessageBase)fdz2);
        return true;
    }

    private void a(jnl jnl2) {
        if (this.bms != null && jnl2.getGUID().equals((Object)this.bms.getGUID())) {
            if (!this.bmx) {
                this.bms = jnl2;
            }
            if (this.bms.eo() < 5) {
                if (!this.bmx) {
                    return;
                }
                this.a(this.bms, jnl2);
            }
        }
    }

    private void a(ivz ivz2) {
        if (DfPetBrain.emptyInventory(this.bmu, ivz2.jjO)) {
            this.WV = true;
            return;
        }
        if (ivz2.jjO.size() == 0) {
            return;
        }
        this.bmw = ivz2.jjO;
        this.FM();
        ArrayList arrayList = kvs.cgy();
        Iterator iterator = this.bmz.iterator();
        while (iterator.hasNext()) {
            gcr gcr2 = (gcr)iterator.next();
            iterator.remove();
            if (gcr2 == null) continue;
            gcr gcr3 = (jnl)this.bmw.get(gcr2.Mb);
            if (gcr3 == null) {
                return;
            }
            switch (kbn.jYN[gcr2.hdL.ordinal()]) {
                case 1: {
                    if (gcr3.Xa()) {
                        if (hsj.bvJ().isDescendant(gcr3.br(), lft.kZw)) {
                            this.bmB = gcr3;
                            break;
                        }
                        if (!hsj.bvJ().isDescendant(gcr3.br(), lft.kZS)) break;
                        this.bms = gcr3;
                        break;
                    }
                    arrayList.add(gcr2);
                    break;
                }
                case 2: {
                    if (!gcr3.Xa()) {
                        if (hsj.bvJ().isDescendant(gcr3.br(), lft.kZw)) {
                            if (this.bmB == null || !gcr3.c(this.bmB)) break;
                            this.bmB = null;
                            break;
                        }
                        if (!hsj.bvJ().isDescendant(gcr3.br(), lft.kZS) || this.bms == null || !gcr3.c(this.bms)) break;
                        this.bms = null;
                        break;
                    }
                    arrayList.add(gcr2);
                    break;
                }
                case 5: 
                case 6: {
                    if (!gcr3.c(this.bmB)) break;
                    this.bmB = gcr3;
                    break;
                }
            }
        }
        for (gcr gcr3 : arrayList) {
            this.a(gcr3.Mb, gcr3.hdL);
        }
        if (this.bms != null) {
            this.bms = (jnl)this.bmw.get(this.bms.getGUID());
        }
        this.WV = true;
    }

    private void FL() {
        cnm cnm2 = (cnm)this.MessageDelegator.a(7944, this.GUID, this.bmv);
        this.MessageDelegator.w((SFMessageBase)cnm2);
    }

    private void a(jnl jnl2, jnl jnl3) {
        ivt ivt2 = (ivt)this.MessageDelegator.a(7969, this.GUID, jnl3.brV());
        ivt2.FO = 1;
        ivt2.dZf = jnl3.rL();
        ivt2.dZg = jnl3.getGUID();
        ivt2.eKO = jnl2.eo();
        ivt2.dZh = jnl2.brV();
        ivt2.dZi = jnl2.rL();
        ivt2.jjm = jnl2.getGUID();
        this.MessageDelegator.w((SFMessageBase)ivt2);
        this.bmx = false;
    }

    private boolean a(SFAIInventoryManager.SFAIInventoryRequestType sFAIInventoryRequestType) {
        cgs cgs2 = (cgs)this.MessageDelegator.a(4617, this.GUID, this.bmu);
        switch (kbn.jYN[sFAIInventoryRequestType.ordinal()]) {
            case 5: {
                if (this.bmB.WU()) {
                    return false;
                }
                cgs2.SkillType = arc.aQG;
                break;
            }
            case 6: {
                if (!this.bmB.WU()) {
                    return false;
                }
                cgs2.SkillType = arc.aQJ;
                break;
            }
            default: {
                assert (false) : "Wrong request [" + sFAIInventoryRequestType + "] for sheathe/unsheathe";
                return false;
            }
        }
        if (this.bmy.lu(cgs2.SkillType)) {
            this.MessageDelegator.w((SFMessageBase)cgs2);
            return true;
        }
        return false;
    }

    private void FM() {
        this.bmA.clear();
        for (jnl jnl2 : this.bmw.values()) {
            int n;
            int n2 = jnl2.br();
            if (hsj.bvJ().isDescendant(n2, lft.kZo)) {
                n = lft.kZo;
            } else if (hsj.bvJ().isDescendant(n2, lft.kZp)) {
                n = lft.kZp;
            } else if (hsj.bvJ().isDescendant(n2, lft.kZq)) {
                n = lft.kZq;
            } else if (hsj.bvJ().isDescendant(n2, lft.kZm)) {
                n = lft.kZm;
            } else if (hsj.bvJ().isDescendant(n2, lft.laa)) {
                n = lft.laa;
                this.a(jnl2);
            } else if (hsj.bvJ().isDescendant(n2, lft.lay)) {
                n = lft.lay;
                this.a(jnl2);
            } else if (hsj.bvJ().isDescendant(n2, lft.kZn)) {
                n = lft.kZn;
            } else if (hsj.bvJ().isDescendant(n2, lft.kZf)) {
                n = lft.kZf;
            } else if (hsj.bvJ().isDescendant(n2, lft.kZv)) {
                n = lft.kZv;
            } else if (hsj.bvJ().isDescendant(n2, lft.laG)) {
                n = lft.laG;
            } else if (hsj.bvJ().isDescendant(n2, lft.kZU)) {
                n = lft.kZU;
            } else if (hsj.bvJ().isDescendant(n2, lft.lah)) {
                n = lft.lah;
            } else if (hsj.bvJ().isDescendant(n2, lft.lcu)) {
                n = lft.lcu;
            } else if (hsj.bvJ().isDescendant(n2, lft.laA)) {
                n = lft.laA;
            } else {
                if (!hsj.bvJ().isDescendant(n2, lft.lar)) continue;
                n = lft.lar;
            }
            Integer n3 = n;
            if (this.bmA.containsKey(n3)) {
                ((List)this.bmA.get(n3)).add(jnl2);
            } else {
                ArrayList arrayList = kvs.cgy();
                arrayList.add(jnl2);
                this.bmA.put(n3, arrayList);
            }
            if (this.bmB == null || !jnl2.getGUID().equals((Object)this.bmB.getGUID())) continue;
            this.bmB = jnl2;
        }
    }
}

