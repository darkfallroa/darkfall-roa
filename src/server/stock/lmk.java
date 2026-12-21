// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;

public class lmk
extends esw {
    private final bdp ekS;

    public lmk(bdp bdp2) {
        this.ekS = bdp2;
    }

    public void a(dfi dfi2) {
        switch (dfi2.caC()) {
            case 16641: {
                this.a((lgn)dfi2);
                break;
            }
            default: {
                dkh.c(5, "SFCommandManagerWildlife", "handleCommandMessage() Invalid commandmessage received: " + dfi2);
                return;
            }
        }
    }

    protected void a(lgn lgn2) {
        if (lgn2.mL <= 0) {
            dkh.c(5, "SFCommandManagerWildlife", "handleCommandActionMessage() ActionType is invalid.");
            return;
        }
        switch (lgn2.mL) {
            case 9: {
                gsx gsx2 = (gsx)this.MessageDelegator.a(9227, this.GUID, this.MessageDelegator.getGUID());
                gsx2.bt = lmr.lnF;
                gsx2.SourceObjectGUID = lgn2.IW;
                gsx2.TargetObjectGUID = this.ekS.getGUID();
                gsx2.IW = lgn2.IW;
                gsx2.NG = lft.kYQ;
                gsx2.IY = arc.aRB;
                gsx2.IZ = 0.0f;
                gsx2.Magnitude = 15.0f;
                gsx2.Duration = -3.0;
                gsx2.hFe = 0.0f;
                gsx2.a(SFSkillConstants$HitLocationTypes.HIT_IN_THE_FRONT);
                gsx2.hQ = this.MessageDelegator.yx().TickCount;
                gsx2.EffectType = mk.uA;
                gsx2.dva = 0;
                gsx2.dvb = 1;
                gsx2.EffectDuration = -3.0;
                gsx2.SourcePosition = this.ekS.bu().getPosition();
                this.MessageDelegator.x(gsx2);
                break;
            }
            default: {
                dkh.c(5, "SFCommandManagerWildlife", "handleCommandActionMessage() Unhandled actiontype provided: " + lgn2.mL);
                return;
            }
        }
    }
}

