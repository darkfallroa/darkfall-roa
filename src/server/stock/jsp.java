// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFGameTime;

public class jsp
extends esw
implements lct {
    private SFSpecialEffect jPL = null;
    private SFSpecialEffect[] jPM = null;

    public void d(SFSpecialEffect sFSpecialEffect) {
        this.jPL = sFSpecialEffect;
    }

    public SFSpecialEffect[] bUg() {
        return this.jPM;
    }

    public void a(SFSpecialEffect[] sFSpecialEffectArray) {
        this.jPM = sFSpecialEffectArray;
    }

    public boolean bUh() {
        assert (this.jPM != null);
        int n2 = this.jPM.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.jPM[i2].isInheritDuration() || this.jPM[i2].getState() == 6) continue;
            return false;
        }
        return true;
    }

    @Override
    public void cleanUp() {
        assert (this.jPM != null);
        int n2 = this.jPM.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.jPM[i2].getState() == 6) continue;
            this.MessageDelegator.bv(this.jPM[i2].getGUID());
        }
    }

    public jsp bUi() {
        assert (this.jPL != null);
        assert (this.jPM != null);
        jsp jsp2 = new jsp();
        SFSpecialEffect[] sFSpecialEffectArray = new SFSpecialEffect[this.jPM.length];
        int n2 = this.jPM.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            assert (!this.jPM[i2].isMainEffect());
            assert (this.jPM[i2].getEffectInstanceID() > 0);
            sFSpecialEffectArray[i2] = this.jPM[i2].createCopy();
            sFSpecialEffectArray[i2].setEffectInstanceID(this.jPM[i2].getEffectInstanceID());
            sFSpecialEffectArray[i2].setSubEffect(true);
        }
        jsp2.a(sFSpecialEffectArray);
        return jsp2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        int n2;
        assert (this.jPM != null);
        int n3 = this.jPM.length;
        for (n2 = 0; n2 < n3; ++n2) {
            if (this.jPM[n2].getState() == 6) continue;
            if (this.jPM[n2].hasInfiniteDuration()) {
                this.jPM[n2].doTick(sFGameTime);
                continue;
            }
            double d2 = this.jPM[n2].getDuration();
            Float f2 = this.jPM[n2].getAudioDuration();
            if (f2 != null) {
                if (f2.floatValue() != -1.0f) {
                    if ((double)f2.floatValue() > d2) {
                        d2 = f2.floatValue();
                    }
                } else {
                    this.jPM[n2].doTick(sFGameTime);
                    continue;
                }
            }
            if (sFGameTime.TotalTime > this.jPM[n2].getStartTime().TotalTime + d2) {
                if (this.jPM[n2].getState() != 5) {
                    this.jPM[n2].doTick(sFGameTime);
                    continue;
                }
                this.MessageDelegator.bv(this.jPM[n2].getGUID());
                continue;
            }
            this.jPM[n2].doTick(sFGameTime);
        }
        if (this.jPL == null) {
            n3 = this.jPM.length;
            for (n2 = 0; n2 < n3; ++n2) {
                if (this.jPM[n2].getState() == 6) continue;
                return;
            }
            this.MessageDelegator.bv(this.GUID);
        }
    }

    public int bUj() {
        if (this.jPM == null || this.jPM.length == 0) {
            return 1;
        }
        int n2 = 1;
        int n3 = this.jPM.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (this.jPM[i2].getEffectInstanceID() <= n2) continue;
            n2 = this.jPM[i2].getEffectInstanceID();
        }
        return ++n2;
    }

    @Override
    public void initialize() {
        assert (this.jPL != null);
        assert (this.jPM != null);
        this.setActive(false);
        int n2 = this.jPM.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            assert (!this.jPM[i2].isMainEffect());
            assert (this.jPM[i2].isSubEffect());
            this.jPM[i2].setParentEffect(this.jPL);
            this.jPM[i2].setGUID(this.MessageDelegator.DT());
            this.jPM[i2].setServerObject(this.jPL.isServerObject());
            this.jPM[i2].setSourceObjectGUID(this.jPL.getSourceObjectGUID());
            this.jPM[i2].setSourcePosition(this.jPL.getSourcePosition());
            this.jPM[i2].setSourceRotation(this.jPL.getSourceRotation());
            this.jPM[i2].setTargetObjectGUID(this.jPL.getTargetObjectGUID());
            this.jPM[i2].setTargetPosition(this.jPL.getTargetPosition());
            this.jPM[i2].setStartTime(this.jPL.getStartTime());
            if (this.jPM[i2].isInheritDuration()) {
                this.jPM[i2].setDuration(this.jPL.getDuration());
            }
            this.MessageDelegator.a(this.jPM[i2]);
        }
    }

    public void e(SFSpecialEffect sFSpecialEffect) {
        if (sFSpecialEffect == null) {
            return;
        }
        if (sFSpecialEffect.isMainEffect()) {
            return;
        }
        assert (sFSpecialEffect.getEffectInstanceID() > 0);
        if (this.jPM == null) {
            this.jPM = new SFSpecialEffect[]{sFSpecialEffect};
        } else {
            SFSpecialEffect[] sFSpecialEffectArray = new SFSpecialEffect[this.jPM.length + 1];
            for (SFSpecialEffect sFSpecialEffectArray[var3_3] : this.jPM) {
            }
            sFSpecialEffectArray[this.jPM.length] = sFSpecialEffect;
            this.jPM = sFSpecialEffectArray;
            sFSpecialEffect.setParentEffect(this.jPL);
        }
    }

    public void f(SFSpecialEffect sFSpecialEffect) {
        if (sFSpecialEffect == null) {
            return;
        }
        if (sFSpecialEffect.isMainEffect()) {
            return;
        }
        assert (sFSpecialEffect.getEffectInstanceID() > 0);
        if (this.jPM == null) {
            this.jPM = new SFSpecialEffect[]{sFSpecialEffect};
        } else {
            int n2 = -1;
            int n3 = this.jPM.length;
            for (int i2 = 0; i2 < n3; ++i2) {
                if (this.jPM[i2].getEffectInstanceID() != sFSpecialEffect.getEffectInstanceID()) continue;
                n2 = i2;
                break;
            }
            if (n2 < 0) {
                return;
            }
            SFSpecialEffect[] sFSpecialEffectArray = new SFSpecialEffect[this.jPM.length - 1];
            n3 = 0;
            int n4 = this.jPM.length;
            for (int i3 = 0; i3 < n4; ++i3) {
                if (i3 == n2) continue;
                sFSpecialEffectArray[n3] = this.jPM[i3];
                ++n3;
            }
            this.jPM = sFSpecialEffectArray;
        }
    }

    public void bUk() {
        int n2 = this.jPM.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!this.jPM[i2].isInheritDuration()) continue;
            SFSpecialEffect cfr_ignored_0 = this.jPM[i2];
            if (this.jPM[i2].getState() == 1) continue;
            this.MessageDelegator.bv(this.jPM[i2].getGUID());
        }
    }
}

