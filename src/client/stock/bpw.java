// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;

public class bpw
extends cgf {
    private final czf mdn;

    public bpw(czf czf2) {
        this.mdn = czf2;
    }

    public void aaa(fei fei2) {
        switch (fei2.kor()) {
            case 16641: {
                this.aaa((fdv)fei2);
                break;
            }
            default: {
                nhv.aav(5, "SFCommandManagerWildlife", "handleCommandMessage() Invalid commandmessage received: " + String.valueOf(fei2));
                return;
            }
        }
    }

    protected void aaa(fdv fdv2) {
        if (fdv2.agur <= 0) {
            nhv.aav(5, "SFCommandManagerWildlife", "handleCommandActionMessage() ActionType is invalid.");
            return;
        }
        switch (fdv2.agur) {
            case 9: {
                fnp fnp2 = (fnp)this.MessageDelegator.aap(9227, this.GUID, this.MessageDelegator.getGUID());
                fnp2.hig = SFFunctionConstants.nia;
                fnp2.SourceObjectGUID = fdv2.hjk;
                fnp2.TargetObjectGUID = this.mdn.getGUID();
                fnp2.hjk = fdv2.hjk;
                fnp2.hjl = SFResourceConstants.uew;
                fnp2.hjm = SFSkillConstants.waa;
                fnp2.xsw = 0.0f;
                fnp2.Magnitude = 15.0f;
                fnp2.Duration = -3.0;
                fnp2.ahui = 0.0f;
                fnp2.aaa(SFSkillConstants$HitLocationTypes.HIT_IN_THE_FRONT);
                fnp2.hjo = this.MessageDelegator.fcs().TickCount;
                fnp2.EffectType = bsb.mqo;
                fnp2.hji = 0;
                fnp2.xku = 1;
                fnp2.EffectDuration = -3.0;
                fnp2.SourcePosition = this.mdn.gdz().gav();
                this.MessageDelegator.abf(fnp2);
                break;
            }
            default: {
                nhv.aav(5, "SFCommandManagerWildlife", "handleCommandActionMessage() Unhandled actiontype provided: " + fdv2.agur);
                return;
            }
        }
    }
}

