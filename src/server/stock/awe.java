// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.ai.monster.manager.SFAIInventoryManager$SFAIInventoryRequestType;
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

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.bmz.clear();
        this.bmA.clear();
        this.bmw.clear();
    }

    public void i(int[] nArray) {
        eyd eyd2 = (eyd)this.MessageDelegator.a(11038, this.GUID, this.bmt);
        eyd2.v(nArray);
        this.MessageDelegator.w(eyd2);
        this.bmx = true;
    }

    public jnl cf(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        return (jnl)this.bmw.get(sFGUID);
    }

    public List gi(int n2) {
        return (List)this.bmA.get(n2);
    }

    public float cR(String string) {
        fmy fmy2 = (fmy)hsj.bwd().get(string);
        if (fmy2 != null) {
            return fmy2.exq;
        }
        return 0.0f;
    }

    public boolean cg(SFGUID sFGUID) {
        return this.bmB != null && this.bmB.getGUID().equals(sFGUID);
    }

    @Override
    public void initialize() {
        super.initialize();
        baj baj2 = (baj)this.MessageDelegator.a(12289, this.GUID, this.bmv);
        baj2.bsq = 1;
        baj2.iW = 255;
        this.MessageDelegator.w(baj2);
        cnm cnm2 = (cnm)this.MessageDelegator.a(7944, this.GUID, this.bmv);
        this.MessageDelegator.w(cnm2);
    }

    public boolean a(SFGUID sFGUID, SFAIInventoryManager$SFAIInventoryRequestType sFAIInventoryManager$SFAIInventoryRequestType) {
        if (!this.bmw.containsKey(sFGUID)) {
            return false;
        }
        jnl jnl2 = (jnl)this.bmw.get(sFGUID);
        gcr gcr2 = new gcr(sFGUID, sFAIInventoryManager$SFAIInventoryRequestType);
        if (this.bmz.contains(gcr2)) {
            return false;
        }
        switch (sFAIInventoryManager$SFAIInventoryRequestType) {
            case ATTACH: {
                if (!jnl2.zt()) {
                    return false;
                }
                if (jnl2.Xa()) {
                    return false;
                }
                if (this.ch(sFGUID)) break;
                return false;
            }
            case DETACH: {
                if (!jnl2.Xa()) {
                    return false;
                }
                if (this.ch(sFGUID)) break;
                return false;
            }
            case USE: 
            case CONSUME: {
                return this.ch(sFGUID);
            }
            case SHEATHE: 
            case UNSHEATHE: {
                if (this.bmB == null) {
                    return false;
                }
                if (!SFGUID.equal(sFGUID, this.bmB.getGUID())) {
                    return false;
                }
                if (this.a(sFAIInventoryManager$SFAIInventoryRequestType)) break;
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

    @Override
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
        this.MessageDelegator.w(csd2);
        this.selfDestruct();
        this.MessageDelegator.gA(this.GUID);
    }

    private boolean ch(SFGUID sFGUID) {
        if (!this.bmy.lu(arc.aQK)) {
            return false;
        }
        fdz fdz2 = (fdz)this.MessageDelegator.a(7959, this.GUID, this.bmu);
        fdz2.Mb = sFGUID;
        this.MessageDelegator.w(fdz2);
        return true;
    }

    private void a(jnl jnl2) {
        if (this.bms != null && jnl2.getGUID().equals(this.bms.getGUID())) {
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
            Object object = (jnl)this.bmw.get(gcr2.Mb);
            if (object == null) {
                return;
            }
            switch (gcr2.hdL) {
                case ATTACH: {
                    if (((jnl)object).Xa()) {
                        if (hsj.bvJ().isDescendant(((jnl)object).br(), lft.kZw)) {
                            this.bmB = object;
                            break;
                        }
                        if (!hsj.bvJ().isDescendant(((jnl)object).br(), lft.kZS)) break;
                        this.bms = object;
                        break;
                    }
                    arrayList.add(gcr2);
                    break;
                }
                case DETACH: {
                    if (!((jnl)object).Xa()) {
                        if (hsj.bvJ().isDescendant(((jnl)object).br(), lft.kZw)) {
                            if (this.bmB == null || !((jnl)object).c(this.bmB)) break;
                            this.bmB = null;
                            break;
                        }
                        if (!hsj.bvJ().isDescendant(((jnl)object).br(), lft.kZS) || this.bms == null || !((jnl)object).c(this.bms)) break;
                        this.bms = null;
                        break;
                    }
                    arrayList.add(gcr2);
                    break;
                }
                case SHEATHE: 
                case UNSHEATHE: {
                    if (!((jnl)object).c(this.bmB)) break;
                    this.bmB = object;
                    break;
                }
            }
        }
        for (Object object : arrayList) {
            this.a(((gcr)object).Mb, ((gcr)object).hdL);
        }
        if (this.bms != null) {
            this.bms = (jnl)this.bmw.get(this.bms.getGUID());
        }
        this.WV = true;
    }

    private void FL() {
        cnm cnm2 = (cnm)this.MessageDelegator.a(7944, this.GUID, this.bmv);
        this.MessageDelegator.w(cnm2);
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
        this.MessageDelegator.w(ivt2);
        this.bmx = false;
    }

    private boolean a(SFAIInventoryManager$SFAIInventoryRequestType sFAIInventoryManager$SFAIInventoryRequestType) {
        cgs cgs2 = (cgs)this.MessageDelegator.a(4617, this.GUID, this.bmu);
        switch (sFAIInventoryManager$SFAIInventoryRequestType) {
            case SHEATHE: {
                if (this.bmB.WU()) {
                    return false;
                }
                cgs2.SkillType = arc.aQG;
                break;
            }
            case UNSHEATHE: {
                if (!this.bmB.WU()) {
                    return false;
                }
                cgs2.SkillType = arc.aQJ;
                break;
            }
            default: {
                assert (false) : "Wrong request [" + (Object)((Object)sFAIInventoryManager$SFAIInventoryRequestType) + "] for sheathe/unsheathe";
                return false;
            }
        }
        if (this.bmy.lu(cgs2.SkillType)) {
            this.MessageDelegator.w(cgs2);
            return true;
        }
        return false;
    }

    private void FM() {
        this.bmA.clear();
        for (jnl jnl2 : this.bmw.values()) {
            int n2;
            int n3 = jnl2.br();
            if (hsj.bvJ().isDescendant(n3, lft.kZo)) {
                n2 = lft.kZo;
            } else if (hsj.bvJ().isDescendant(n3, lft.kZp)) {
                n2 = lft.kZp;
            } else if (hsj.bvJ().isDescendant(n3, lft.kZq)) {
                n2 = lft.kZq;
            } else if (hsj.bvJ().isDescendant(n3, lft.kZm)) {
                n2 = lft.kZm;
            } else if (hsj.bvJ().isDescendant(n3, lft.laa)) {
                n2 = lft.laa;
                this.a(jnl2);
            } else if (hsj.bvJ().isDescendant(n3, lft.lay)) {
                n2 = lft.lay;
                this.a(jnl2);
            } else if (hsj.bvJ().isDescendant(n3, lft.kZn)) {
                n2 = lft.kZn;
            } else if (hsj.bvJ().isDescendant(n3, lft.kZf)) {
                n2 = lft.kZf;
            } else if (hsj.bvJ().isDescendant(n3, lft.kZv)) {
                n2 = lft.kZv;
            } else if (hsj.bvJ().isDescendant(n3, lft.laG)) {
                n2 = lft.laG;
            } else if (hsj.bvJ().isDescendant(n3, lft.kZU)) {
                n2 = lft.kZU;
            } else if (hsj.bvJ().isDescendant(n3, lft.lah)) {
                n2 = lft.lah;
            } else if (hsj.bvJ().isDescendant(n3, lft.lcu)) {
                n2 = lft.lcu;
            } else if (hsj.bvJ().isDescendant(n3, lft.laA)) {
                n2 = lft.laA;
            } else {
                if (!hsj.bvJ().isDescendant(n3, lft.lar)) continue;
                n2 = lft.lar;
            }
            Integer n4 = n2;
            if (this.bmA.containsKey(n4)) {
                ((List)this.bmA.get(n4)).add(jnl2);
            } else {
                ArrayList arrayList = kvs.cgy();
                arrayList.add(jnl2);
                this.bmA.put(n4, arrayList);
            }
            if (this.bmB == null || !jnl2.getGUID().equals(this.bmB.getGUID())) continue;
            this.bmB = jnl2;
        }
    }
}

