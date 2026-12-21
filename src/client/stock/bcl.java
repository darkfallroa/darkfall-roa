// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerInfo;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.physicalobject.guardtowers.SFGuardTowerKOSPolicy;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

class bcl
extends bcf {
    protected bcl(SFVector3 sFVector3, SFAIGuardTowerInfo sFAIGuardTowerInfo, SFPhysicalObject sFPhysicalObject) {
        super(sFVector3, sFAIGuardTowerInfo, sFPhysicalObject);
    }

    @Override
    public boolean aag(Set set2) {
        return false;
    }

    @Override
    public boolean aah(Set set2) {
        return false;
    }

    @Override
    public boolean aai(Set set2) {
        return false;
    }

    @Override
    public boolean aja(SFGUID sFGUID) {
        return false;
    }

    @Override
    public boolean ajb(SFGUID sFGUID) {
        return false;
    }

    @Override
    public boolean ajc(SFGUID sFGUID) {
        return false;
    }

    @Override
    public void cra() {
    }

    @Override
    public void crb() {
    }

    @Override
    public void crc() {
    }

    @Override
    public SFGUID auz() {
        return null;
    }

    @Override
    public boolean ajd(SFGUID sFGUID) {
        return false;
    }

    @Override
    public boolean aje(SFGUID sFGUID) {
        return false;
    }

    @Override
    public boolean ajf(SFGUID sFGUID) {
        return false;
    }

    @Override
    public void ahp(SFGUID sFGUID) {
    }

    @Override
    public void aaa(SFGuardTowerKOSPolicy sFGuardTowerKOSPolicy) {
    }

    @Override
    public void aaa(bge bge2) {
        if (bge2 instanceof bft) {
            bft bft2 = (bft)bge2;
            if (bft2.dld()) {
                this.ida.remove(bft2.dkn());
            } else {
                this.ida.add(bft2.dkn());
            }
            return;
        }
        if (bge2 instanceof bfq) {
            bfq bfq2 = (bfq)bge2;
            SFGUID sFGUID = bfq2.dkn();
            bgj bgj2 = (bgj)this.idf.get(sFGUID);
            boolean bl = SFDarkfallAlignmentRules.aaa(bfq2.dkp(), bfq2.aqf(), bfq2.dks());
            if (!bfq2.dkq() && SFDarkfallAlignmentRules.aab(bl, bfq2.dkp()) || bfq2.isGM()) {
                if (this.ida.contains(sFGUID)) {
                    this.ida.remove(sFGUID);
                    if (bgj2 != null) {
                        bgj2.dqd();
                        bgj2.doa();
                    }
                }
                return;
            }
            if (!this.ida.contains(sFGUID)) {
                this.ida.add(sFGUID);
                if (bgj2 != null) {
                    bgj2.dqc();
                    bgj2.dnz();
                }
            }
        }
    }

    @Override
    protected void cqt() {
        this.idi.clear();
        this.idj.clear();
        this.idk.clear();
        for (SFGUID sFGUID : this.ida) {
            this.idi.put(sFGUID, false);
        }
        for (SFGUID sFGUID : this.idi.keySet()) {
            bgn bgn2 = (bgn)this.idf.get(sFGUID);
            if (bgn2 == null) continue;
            this.idi.put(sFGUID, false);
            boolean bl = SFDarkfallAlignmentRules.aab(SFDarkfallAlignmentRules.aaa(bgn2.ayv(), (int)bgn2.dqi(), bgn2.dks()), bgn2.ayv());
            if (bl) {
                this.idj.add(sFGUID);
                continue;
            }
            this.idk.add(sFGUID);
        }
    }

    @Override
    public void afx(boolean bl) {
    }
}

