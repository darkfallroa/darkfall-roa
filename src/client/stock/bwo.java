// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bwo
extends bvy {
    public bwo() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.GUARD_TOWER;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        if (foo2 == null) {
            this.fdb();
            return;
        }
        if (foo2.kor() != 9231) {
            this.fdb();
            return;
        }
        fnu fnu2 = (fnu)foo2;
        boolean bl = true;
        if (fnu2.EffectType <= 0) {
            bl = false;
        } else if (fnu2.SpecialEffectType <= 0) {
            bl = false;
        } else if (fnu2.Magnitude == 0.0f) {
            bl = false;
        } else if (fnu2.ahux == null) {
            bl = false;
        } else if (fnu2.SourcePosition == null) {
            bl = false;
        } else if (fnu2.ahvg == null) {
            bl = false;
        } else if (fnu2.ahvh == null) {
            bl = false;
        }
        if (!bl) {
            this.fdb();
            return;
        }
        SFGUID[] sFGUIDArray = fnu2.ahvg;
        boolean[] blArray = fnu2.ahvh;
        int n2 = sFGUIDArray.length;
        for (int i = 0; i < n2; ++i) {
            assert (sFGUIDArray.length == blArray.length);
            if (sFGUIDArray[i] == null || this.aaa(fnu2)) continue;
            this.aaa(sFGUIDArray[i], fnu2);
            float f = fnu2.Magnitude;
            int n3 = fnu2.ahvp & 0x3C00;
            if (blArray[i]) {
                f = 10.0f;
                n3 = 0;
            }
            this.aaa(sFGUIDArray[i], fnu2, f, n3);
        }
        this.fdb();
    }

    private boolean aaa(fnu fnu2) {
        return SFResourceConstants.conw > 0 && fnu2.hjl == SFResourceConstants.conw;
    }

    private void aaa(SFGUID sFGUID, fnu fnu2, float f, int n) {
        fnp fnp2 = (fnp)this.MessageDelegator.aap(9227, this.GUID, this.MessageDelegator.getGUID());
        fnp2.hig = SFFunctionConstants.nia;
        fnp2.SourceObjectGUID = fnu2.SourceObjectGUID;
        fnp2.TargetObjectGUID = sFGUID;
        fnp2.hjk = fnu2.hjk;
        fnp2.hjl = fnu2.hjl;
        fnp2.hjm = fnu2.hjm;
        fnp2.xsw = 0.0f;
        fnp2.Magnitude = f;
        fnp2.ahvp = n;
        fnp2.Duration = 0.0;
        fnp2.ahui = 0.0f;
        fnp2.aaa(SFSkillConstants$HitLocationTypes.HIT_IN_THE_FRONT);
        fnp2.hjo = 1;
        fnp2.EffectType = fnu2.EffectType;
        fnp2.hji = 0;
        fnp2.xku = 1;
        fnp2.EffectDuration = -3.0;
        fnp2.SourcePosition = fnu2.SourcePosition;
        this.MessageDelegator.abf(fnp2);
        if (fnu2.ahuk <= 0) {
            return;
        }
        fnp2 = (fnp)this.MessageDelegator.aap(9227, this.GUID, this.MessageDelegator.getGUID());
        fnp2.hig = SFFunctionConstants.nia;
        fnp2.SourceObjectGUID = fnu2.SourceObjectGUID;
        fnp2.TargetObjectGUID = sFGUID;
        fnp2.hjk = fnu2.hjk;
        fnp2.hjl = fnu2.hjl;
        fnp2.hjm = fnu2.hjm;
        fnp2.xsw = 0.0f;
        fnp2.Magnitude = fnu2.Magnitude;
        fnp2.Duration = 0.0;
        fnp2.ahui = 0.0f;
        fnp2.aaa(SFSkillConstants$HitLocationTypes.HIT_IN_THE_FRONT);
        fnp2.hjo = 1;
        fnp2.EffectType = fnu2.ahuk;
        fnp2.hji = 0;
        fnp2.xku = 1;
        fnp2.EffectDuration = -3.0;
        fnp2.SourcePosition = fnu2.SourcePosition;
        this.MessageDelegator.abf(fnp2);
    }

    private void aaa(SFGUID sFGUID, fnu fnu2) {
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, net.bpfx);
        gsk2.setSpecialEffectType(fnu2.SpecialEffectType);
        SFVector3 sFVector3 = new SFVector3(fnu2.SourcePosition);
        sFVector3.y -= 10.0f;
        gsk2.adm(sFVector3);
        gsk2.setStartTime(0.0);
        gsk2.ays(true);
        gsk2.aix(null);
        gsk2.setTargetObjectGUID(sFGUID);
        gsk2.ctm(2);
        gsk2.adl(fnu2.SourcePosition);
        this.MessageDelegator.abd(gsk2);
    }
}

