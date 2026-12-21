// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFGameTime;

public class dpo
extends cgf
implements cgj {
    private SFSpecialEffect ynw = null;
    private SFSpecialEffect[] ynx = null;
    private static final double aoqd = 10.0;

    public void aab(SFSpecialEffect sFSpecialEffect) {
        this.ynw = sFSpecialEffect;
    }

    public SFSpecialEffect[] jfl() {
        return this.ynx;
    }

    public void aaa(SFSpecialEffect[] sFSpecialEffectArray) {
        this.ynx = sFSpecialEffectArray;
    }

    public boolean jfm() {
        assert (this.ynx != null);
        int n = this.ynx.length;
        for (int i = 0; i < n; ++i) {
            if (this.ynx[i].isInheritDuration() || this.ynx[i].getState() == 6) continue;
            return false;
        }
        return true;
    }

    @Override
    public void cleanUp() {
        assert (this.ynx != null);
        int n = this.ynx.length;
        for (int i = 0; i < n; ++i) {
            if (this.ynx[i].getState() == 6) continue;
            this.MessageDelegator.aoi(this.ynx[i].getGUID());
        }
    }

    public dpo jfn() {
        assert (this.ynw != null);
        assert (this.ynx != null);
        dpo dpo2 = new dpo();
        SFSpecialEffect[] sFSpecialEffectArray = new SFSpecialEffect[this.ynx.length];
        int n = this.ynx.length;
        for (int i = 0; i < n; ++i) {
            assert (!this.ynx[i].isMainEffect());
            assert (this.ynx[i].getEffectInstanceID() > 0);
            sFSpecialEffectArray[i] = this.ynx[i].createCopy();
            sFSpecialEffectArray[i].setEffectInstanceID(this.ynx[i].getEffectInstanceID());
            sFSpecialEffectArray[i].setSubEffect(true);
            sFSpecialEffectArray[i].setCanBeParried(this.ccn(this.ynw.getSpecialEffectType()));
        }
        dpo2.aaa(sFSpecialEffectArray);
        return dpo2;
    }

    public boolean ccn(int n) {
        String string = SFSpecialEffectConstants.cch(n);
        String string2 = rcr.cgs(string);
        if (string2 != null && !string2.equals(string)) {
            n = SFSpecialEffectConstants.ago(string2);
        }
        return n == SFSpecialEffectConstants.ago("se_air_come_hither_impact") || n == SFSpecialEffectConstants.ago("se_air_come_hither_impact_2") || n == SFSpecialEffectConstants.ago("se_air_come_hither_impact_3") || n == SFSpecialEffectConstants.ago("se_air_come_hither_impact_4") || n == SFSpecialEffectConstants.ago("se_air_come_hither_impact_5");
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        int n;
        assert (this.ynx != null);
        int n2 = this.ynx.length;
        for (n = 0; n < n2; ++n) {
            if (this.ynx[n].getState() == 6) continue;
            if (this.ynx[n].hasInfiniteDuration()) {
                this.ynx[n].doTick(sFGameTime);
                continue;
            }
            double d = this.ynx[n].getDuration();
            Float f = this.ynx[n].getAudioDuration();
            if (f != null) {
                if (f.floatValue() != -1.0f) {
                    if ((double)f.floatValue() > d) {
                        d = f.floatValue();
                    }
                } else if (sFGameTime.TotalTime - this.ynx[n].getStartTime().TotalTime < 10.0) {
                    this.ynx[n].doTick(sFGameTime);
                    continue;
                }
            }
            if (sFGameTime.TotalTime > this.ynx[n].getStartTime().TotalTime + d) {
                if (this.ynx[n].getState() != 5) {
                    this.ynx[n].doTick(sFGameTime);
                    continue;
                }
                this.MessageDelegator.aoi(this.ynx[n].getGUID());
                continue;
            }
            this.ynx[n].doTick(sFGameTime);
        }
        if (this.ynw == null) {
            n2 = this.ynx.length;
            for (n = 0; n < n2; ++n) {
                if (this.ynx[n].getState() == 6) continue;
                return;
            }
            this.MessageDelegator.aoi(this.GUID);
        }
    }

    public int jfo() {
        if (this.ynx == null || this.ynx.length == 0) {
            return 1;
        }
        int n = 1;
        int n2 = this.ynx.length;
        for (int i = 0; i < n2; ++i) {
            if (this.ynx[i].getEffectInstanceID() <= n) continue;
            n = this.ynx[i].getEffectInstanceID();
        }
        return ++n;
    }

    @Override
    public void initialize() {
        assert (this.ynw != null);
        assert (this.ynx != null);
        this.setActive(false);
        int n = this.ynx.length;
        for (int i = 0; i < n; ++i) {
            assert (!this.ynx[i].isMainEffect());
            assert (this.ynx[i].isSubEffect());
            this.ynx[i].setParentEffect(this.ynw);
            this.ynx[i].setGUID(this.MessageDelegator.kbu());
            this.ynx[i].setServerObject(this.ynw.isServerObject());
            this.ynx[i].setSourceObjectGUID(this.ynw.getSourceObjectGUID());
            this.ynx[i].setSourcePosition(this.ynw.getSourcePosition());
            this.ynx[i].setSourceRotation(this.ynw.getSourceRotation());
            this.ynx[i].setTargetObjectGUID(this.ynw.getTargetObjectGUID());
            this.ynx[i].setTargetPosition(this.ynw.getTargetPosition());
            this.ynx[i].setShipAnchor(this.ynw.getShipAnchor());
            this.ynx[i].setTargetObjectPvpFlag(this.ynw.getTargetObjectPvpFlag());
            this.ynx[i].setCauseObjectLawful(this.ynw.isCauseObjectLawful());
            this.ynx[i].setCauseObjectRaceAlliance(this.ynw.getCauseObjectRaceAlliance());
            this.ynx[i].setCauseObjectAlignmentSuspicious(this.ynw.isCauseObjectAlignmentSuspicious());
            this.ynx[i].setCauseObjectDuelData(this.ynw.getCauseObjectDuelData());
            this.ynx[i].setStartTime(this.ynw.getStartTime());
            this.ynx[i].setPowerRadius(this.ynw.getPowerRadius());
            if (this.ynx[i].isInheritDuration()) {
                this.ynx[i].setDuration(this.ynw.getDuration());
            }
            this.MessageDelegator.aaa(this.ynx[i]);
        }
    }

    public void aac(SFSpecialEffect sFSpecialEffect) {
        if (sFSpecialEffect == null) {
            return;
        }
        if (sFSpecialEffect.isMainEffect()) {
            return;
        }
        assert (sFSpecialEffect.getEffectInstanceID() > 0);
        if (this.ynx == null) {
            this.ynx = new SFSpecialEffect[]{sFSpecialEffect};
        } else {
            SFSpecialEffect[] sFSpecialEffectArray = new SFSpecialEffect[this.ynx.length + 1];
            for (SFSpecialEffect sFSpecialEffectArray[var3_3] : this.ynx) {
            }
            sFSpecialEffectArray[this.ynx.length] = sFSpecialEffect;
            this.ynx = sFSpecialEffectArray;
            sFSpecialEffect.setParentEffect(this.ynw);
        }
    }

    public void aad(SFSpecialEffect sFSpecialEffect) {
        if (sFSpecialEffect == null) {
            return;
        }
        if (sFSpecialEffect.isMainEffect()) {
            return;
        }
        assert (sFSpecialEffect.getEffectInstanceID() > 0);
        if (this.ynx == null) {
            this.ynx = new SFSpecialEffect[]{sFSpecialEffect};
        } else {
            int n = -1;
            int n2 = this.ynx.length;
            for (int i = 0; i < n2; ++i) {
                if (this.ynx[i].getEffectInstanceID() != sFSpecialEffect.getEffectInstanceID()) continue;
                n = i;
                break;
            }
            if (n < 0) {
                return;
            }
            SFSpecialEffect[] sFSpecialEffectArray = new SFSpecialEffect[this.ynx.length - 1];
            n2 = 0;
            int n3 = this.ynx.length;
            for (int i = 0; i < n3; ++i) {
                if (i == n) continue;
                sFSpecialEffectArray[n2] = this.ynx[i];
                ++n2;
            }
            this.ynx = sFSpecialEffectArray;
        }
    }

    public void jfp() {
        int n = this.ynx.length;
        for (int i = 0; i < n; ++i) {
            if (!this.ynx[i].isInheritDuration()) continue;
            SFSpecialEffect cfr_ignored_0 = this.ynx[i];
            if (this.ynx[i].getState() == 1) continue;
            this.MessageDelegator.aoi(this.ynx[i].getGUID());
        }
    }
}

