// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect;

import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class SFSpecialEffectConfig {
    public int SpecialEffectType = 0;
    public SFGUID TargetObjectGUID = null;
    public SFVector3 TargetPosition = null;
    public double StartTime = 0.0;
    public int targetObjectPvpFlag = 0;
    public boolean CauseObjectLawful = false;
    public boolean CauseObjectAlignmentSuspicious = false;
    public int CauseObjectRaceAlliance = SFRaceAlliance.UNKNOWN.ordinal();
    public azk CauseObjectDuelData = null;
    public int ConfigType = 0;
    public SFGUID SourceObjectGUID = null;
    public SFVector3 SourcePosition = null;
    public nir SourceRotation = null;
    public double Duration = 0.0;
    public float Power = 0.0f;
    public float PowerRadius = 0.0f;
    public boolean TargetObjectExistsInEngineOnly = false;
    public SFGUID IgnoreSubscriberGUID = null;
    public int InstrumentId = 0;
    public int NoteIndex = 0;

    public final int getEffectiveSpecialEffectType() {
        if ((this.ConfigType & 0x10) > 0) {
            assert (this.Power > 0.0f || this.Power <= 1.0f);
            return SFSpecialEffectConstants.abd(this.SpecialEffectType, this.Power);
        }
        return this.SpecialEffectType;
    }

    public final String getSpecialEffectName() {
        return SFSpecialEffectConstants.cch(this.SpecialEffectType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSpecialEffectConfig: SpecialEffect='");
        stringBuilder.append(this.getSpecialEffectName());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

