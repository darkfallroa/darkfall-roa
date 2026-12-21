// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerInfo;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.physicalobject.guardtowers.SFGuardTowerKOSPolicy;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

class bco
extends bcf {
    protected bco(SFVector3 sFVector3, SFAIGuardTowerInfo sFAIGuardTowerInfo, SFPhysicalObject sFPhysicalObject) {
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
            boolean bl;
            bfq bfq2 = (bfq)bge2;
            SFGUID sFGUID = bfq2.dkn();
            bgj bgj2 = (bgj)this.idf.get(sFGUID);
            int n = 0;
            if (this.crf()) {
                n = 0;
            }
            boolean bl2 = bl = !bfq2.dkp() && bfq2.aqf() >= n;
            if (!bfq2.dkq() && bl || bfq2.isGM()) {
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

    private boolean crd() {
        String string = SFDarkfallConfig.ajj(this.ide);
        return string != null && idl.contains(string.toLowerCase());
    }

    private boolean cre() {
        String string = SFDarkfallConfig.ajj(this.ide);
        return string != null && idm.contains(string.toLowerCase());
    }

    private boolean crf() {
        String string = SFDarkfallConfig.ajj(this.ide);
        return string != null && idn.contains(string.toLowerCase());
    }

    @Override
    protected void cqt() {
        this.idi.clear();
        for (SFGUID sFGUID : this.ida) {
            this.idi.put(sFGUID, false);
        }
        for (SFGUID sFGUID : this.idi.keySet()) {
            bgn bgn2 = (bgn)this.idf.get(sFGUID);
            if (bgn2 == null) continue;
            SFVector3 sFVector3 = new SFVector3();
            float f = bgn2.aai(this.ide, sFVector3);
            float f2 = this.icz.getRadius();
            boolean bl = false;
            if (f > f2 || f < 0.0f) {
                bl = true;
            } else if (f2 - f <= 10.0f) {
                bl = true;
            }
            this.idi.put(sFGUID, bl);
        }
    }

    @Override
    public void afx(boolean bl) {
    }
}

