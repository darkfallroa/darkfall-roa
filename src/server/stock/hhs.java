// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.util.SFGUID;

public class hhs
extends epa {
    private gsx eHw = null;
    private SFGUID[] apW = null;

    public hhs() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.PERFORM_SIMPLE_EFFECT;
    }

    @Override
    public final void a(int n2, ayz ayz2) {
        assert (ayz2 != null);
        if (ayz2.caC() != 9227) {
            dkh.c(5, "SFPerformSimpleEffectFO", "doFunction() FunctionMessage is not SFFunctionEffectMessage.");
            dkh.c(5, "SFPerformSimpleEffectFO", "doFunction() FromGUID=" + ayz2.cC() + " Message is: " + ayz2.getClass().getName());
            this.aAC();
            return;
        }
        this.eHw = (gsx)ayz2;
        if (this.eHw.Magnitude == 0.0f) {
            dkh.c(5, "SFPerformSimpleEffectFO", "doFunction() Magnitude is 0.");
            this.aAC();
            return;
        }
        gcu gcu2 = (gcu)this.br(ayz2.TargetObjectGUID);
        if (gcu2 == null) {
            dkh.c(5, "SFPerformSimpleEffectFO", "doFunction() TargetObject " + ayz2.TargetObjectGUID + " was not found.");
            return;
        }
        this.a(this.eHw, gcu2);
        if (this.eHw.Cp()) {
            return;
        }
        this.aAC();
    }

    @Override
    protected void aec() {
        assert (this.apW != null);
        this.a(this.eHw.TargetObjectGUID, this.apW);
        this.aAC();
    }

    private void a(gsx gsx2, gcu gcu2) {
        assert (gsx2 != null);
        assert (gcu2 != null);
        bei bei2 = (bei)hsj.bvG().pi(gsx2.EffectType);
        if (bei2 == null) {
            dkh.c(5, "SFPerformSimpleEffectFO", "performEffect() ListItem is null for effecttype=" + gsx2.EffectType);
            return;
        }
        if (!bei2.Kn()) {
            dkh.c(5, "SFPerformSimpleEffectFO", "performEffect() Effect '" + bei2.getName() + "' contains no AttributeAlterations.");
            return;
        }
        if (Xl.isDescendant(gsx2.IY, arc.aSL)) {
            if (gsx2.Magnitude > 65.0f) {
                gsx2.Magnitude = 65.0f;
            }
        } else if (gsx2.Magnitude > 55.0f) {
            gsx2.Magnitude = 55.0f;
        }
        boolean bl2 = false;
        abm[] abmArray = bei2.Kl();
        this.apW = new SFGUID[abmArray.length];
        int n2 = abmArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            float f2 = gsx2.Magnitude;
            if (abmArray[i2].ado < 0.0f) {
                f2 *= -1.0f;
            }
            dsr dsr2 = new dsr();
            dsr2.setGUID(this.MessageDelegator.DT());
            dsr2.bm(gsx2.EffectDuration);
            dsr2.Cb(gsx2.dvb);
            dsr2.kF(gsx2.dva);
            dsr2.fU(abmArray[i2].AttributeType);
            if (dsr2.bDA() > 0.0 && dsr2.bDJ()) {
                int n3 = (int)dsr2.bDA() * 1;
                float f3 = f2 / (float)n3;
                dsr2.Cc(n3);
                dsr2.fe(f3);
                dsr2.fd(0.0f);
                dsr2.ff(f2);
            } else if (dsr2.btN() && dsr2.bDJ()) {
                dsr2.Cc(1);
                dsr2.fe(f2);
                dsr2.fd(0.0f);
                dsr2.ff(0.0f);
            } else {
                dsr2.Cc(0);
                dsr2.fe(0.0f);
                dsr2.fd(f2);
                dsr2.ff(f2);
            }
            dsr2.jU(gsx2.IW);
            dsr2.Cd(gsx2.NG);
            dsr2.Ce(gsx2.IY);
            dsr2.ab(gsx2.EffectType);
            dsr2.lR(gsx2.hQ);
            dsr2.g(this.GUID);
            this.apW[i2] = dsr2.getGUID();
            if (!gcu2.a(dsr2, gsx2.SourcePosition)) continue;
            bl2 = true;
        }
        if (bl2 && gsx2.Co()) {
            assert (gcu2.bu() != null);
            afs afs2 = (afs)this.MessageDelegator.a(9220, this.GUID, gsx2.cC());
            afs2.bu = gsx2.bu;
            afs2.apV = gcu2.getGUID();
            afs2.IU = gcu2.bu().getGUID();
            afs2.apW = this.apW;
            afs2.apX = gsx2.Magnitude;
            this.MessageDelegator.w(afs2);
        }
        if (gsx2.Cq()) {
            this.a(gsx2, bl2, gsx2.TargetObjectGUID);
        }
    }

    private void a(SFGUID sFGUID, SFGUID[] sFGUIDArray) {
        assert (sFGUID != null);
        assert (sFGUIDArray != null);
        assert (sFGUIDArray.length > 0);
        hgs hgs2 = (hgs)this.MessageDelegator.a(5379, this.GUID, sFGUID);
        hgs2.mP(false);
        hgs2.hXf = true;
        hgs2.apW = sFGUIDArray;
        this.MessageDelegator.w(hgs2);
    }
}

