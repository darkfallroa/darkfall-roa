// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFGUID;

public class SFSpecialEffectStartRandomSFX
extends SFSpecialEffect {
    private String SFXName_1 = null;
    private String SFXName_2 = null;
    private String SFXName_3 = null;
    private String SFXName_4 = null;
    private String SFXName_5 = null;
    private String SFXName_6 = null;
    private String SFXName_7 = null;
    private String SFXName_8 = null;
    private boolean RemoveSFXOnCleanUp = false;
    private SFGUID SFXGUID = null;

    SFSpecialEffectStartRandomSFX() {
        this.EffectClassType = 82;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        if (this.RemoveSFXOnCleanUp) {
            if (this.SFXGUID == null) {
                return;
            }
            cvu cvu2 = (cvu)this.MessageDelegator.a(13058, this.getGUID(), bvd.cZb);
            cvu2.eer = 1;
            cvu2.kl = this.SFXGUID;
            this.MessageDelegator.w(cvu2);
        }
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 6;
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.startTheSFX();
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectStartRandomSFX sFSpecialEffectStartRandomSFX = (SFSpecialEffectStartRandomSFX)sFSpecialEffect;
        sFSpecialEffectStartRandomSFX.SFXName_1 = this.SFXName_1;
        sFSpecialEffectStartRandomSFX.SFXName_2 = this.SFXName_2;
        sFSpecialEffectStartRandomSFX.SFXName_3 = this.SFXName_3;
        sFSpecialEffectStartRandomSFX.SFXName_4 = this.SFXName_4;
        sFSpecialEffectStartRandomSFX.SFXName_5 = this.SFXName_5;
        sFSpecialEffectStartRandomSFX.SFXName_6 = this.SFXName_6;
        sFSpecialEffectStartRandomSFX.SFXName_7 = this.SFXName_7;
        sFSpecialEffectStartRandomSFX.SFXName_8 = this.SFXName_8;
        sFSpecialEffectStartRandomSFX.RemoveSFXOnCleanUp = this.RemoveSFXOnCleanUp;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.SFXName_1 = null;
        this.SFXName_2 = null;
        this.SFXName_3 = null;
        this.SFXName_4 = null;
        this.SFXName_5 = null;
        this.SFXName_6 = null;
        this.SFXName_7 = null;
        this.SFXName_8 = null;
        this.RemoveSFXOnCleanUp = false;
    }

    private void startTheSFX() {
        int n2;
        int n3;
        String[] stringArray = new String[]{this.SFXName_1, this.SFXName_2, this.SFXName_3, this.SFXName_4, this.SFXName_5, this.SFXName_6, this.SFXName_7, this.SFXName_8};
        int n4 = 0;
        for (n3 = 0; n3 < 8 && stringArray[n3] != null && !stringArray[n3].equals("") && (n2 = lut.Q(stringArray[n3])) > 0; ++n3) {
            ++n4;
        }
        if (n4 <= 0) {
            return;
        }
        n3 = izc.bJ(0, n4);
        assert (n3 < n4);
        String string = stringArray[n3];
        this.startTheSFX(string);
    }

    private void startTheSFX(String string) {
        if (this.RemoveSFXOnCleanUp) {
            this.SFXGUID = !this.isRelationEffect() ? this.startGenericMainEffectReturnGUID(string, this.getTargetPosition()) : this.startGenericRelationEffectReturnGUID(string, this.getTargetPosition(), this.getTargetObjectGUID());
        } else if (!this.isRelationEffect()) {
            this.startGenericMainEffect(string, this.getTargetPosition());
        } else {
            this.startGenericRelationEffect(string, this.getTargetPosition(), this.getTargetObjectGUID());
        }
    }

    public String getSFXName_1() {
        return this.SFXName_1;
    }

    public void setSFXName_1(String string) {
        this.SFXName_1 = string;
    }

    public String getSFXName_2() {
        return this.SFXName_2;
    }

    public void setSFXName_2(String string) {
        this.SFXName_2 = string;
    }

    public String getSFXName_3() {
        return this.SFXName_3;
    }

    public void setSFXName_3(String string) {
        this.SFXName_3 = string;
    }

    public String getSFXName_4() {
        return this.SFXName_4;
    }

    public void setSFXName_4(String string) {
        this.SFXName_4 = string;
    }

    public String getSFXName_5() {
        return this.SFXName_5;
    }

    public void setSFXName_5(String string) {
        this.SFXName_5 = string;
    }

    public String getSFXName_6() {
        return this.SFXName_6;
    }

    public void setSFXName_6(String string) {
        this.SFXName_6 = string;
    }

    public String getSFXName_7() {
        return this.SFXName_7;
    }

    public void setSFXName_7(String string) {
        this.SFXName_7 = string;
    }

    public String getSFXName_8() {
        return this.SFXName_8;
    }

    public void setSFXName_8(String string) {
        this.SFXName_8 = string;
    }

    public boolean isRemoveSFXOnCleanUp() {
        return this.RemoveSFXOnCleanUp;
    }

    public void setRemoveSFXOnCleanUp(boolean bl2) {
        this.RemoveSFXOnCleanUp = bl2;
    }
}

