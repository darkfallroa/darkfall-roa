// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;

public class bqf
extends epa {
    private static final float cLi = 25.0f;

    public bqf() {
        this.fuB = SFFunctionConstants.FunctionObjectTypes.CONSUME_FOOD;
    }

    public final void a(int n, ayz ayz2) {
        if (DfRoa64Food.handle(this, n, ayz2)) {
            return;
        }
        if (ayz2 == null) {
            this.aAC();
            return;
        }
        jya jya2 = (jya)ayz2;
        boolean bl = true;
        if (jya2.hQ <= 0) {
            bl = false;
        } else if (jya2.jUk <= 0.0f) {
            bl = false;
        }
        if (!bl) {
            if (ayz2.Cq()) {
                this.a(ayz2, false);
            }
            this.aAC();
            return;
        }
        gcu gcu2 = (gcu)this.MessageDelegator.br(ayz2.TargetObjectGUID);
        if (gcu2 == null) {
            if (ayz2.Cq()) {
                this.a(ayz2, false);
            }
            this.aAC();
            return;
        }
        bei bei2 = (bei)hsj.bvG().pi(mk.uw);
        if (bei2 == null) {
            if (ayz2.Cq()) {
                this.a(ayz2, false);
            }
            this.aAC();
            return;
        }
        abm[] abmArray = bei2.Kl();
        int n2 = abmArray.length;
        for (int i = 0; i < n2; ++i) {
            dsr dsr2 = this.a(abmArray[i].AttributeType, jya2);
            this.a(jya2.SourceObjectGUID, dsr2, null);
        }
        Map map2 = gcu2.baZ().getAttributeMap();
        for (dsr dsr2 : map2.values()) {
            if (dsr2.getDataType() != 2 || !nc.aZ(dsr2.getType()) || dsr2.getType() == 1104 || dsr2.getType() == 9856) continue;
            switch (dsr2.getType()) {
                case 160: 
                case 176: 
                case 192: 
                case 208: 
                case 224: 
                case 240: {
                    dsr dsr3 = this.d((efr)dsr2, jya2);
                    this.a(ayz2.SourceObjectGUID, (bxz)dsr3);
                    break;
                }
            }
        }
        if (ayz2.Cq()) {
            this.a(ayz2, true);
        }
        this.aAC();
    }

    private dsr a(int n, jya jya2) {
        assert (n > 0);
        assert (jya2 != null);
        dsr dsr2 = new dsr();
        dsr2.setGUID(this.MessageDelegator.DT());
        dsr2.bm((double)jya2.jUk);
        dsr2.Cb(4);
        dsr2.kF(0);
        dsr2.jU(jya2.IW);
        dsr2.Cd(jya2.NG);
        dsr2.Ce(jya2.IY);
        dsr2.ab(mk.uw);
        dsr2.lR(jya2.hQ);
        dsr2.g(this.GUID);
        dsr2.fU(n);
        dsr2.Cc(0);
        dsr2.fe(0.0f);
        dsr2.fd(25.0f);
        dsr2.ff(25.0f);
        return dsr2;
    }

    private dsr d(efr efr2, jya jya2) {
        assert (efr2 != null);
        assert (jya2 != null);
        int n = this.h(efr2);
        if (n <= 0) {
            dkh.c((int)5, (String)"SFConsumeFoodFO", (String)("createTimedModifier() EffectType is invalid for attribute '" + efr2.getName() + "'"));
            return null;
        }
        dsr dsr2 = new dsr();
        dsr2.setGUID(this.MessageDelegator.DT());
        dsr2.bm((double)jya2.jUk);
        dsr2.Cb(2);
        dsr2.kF(0);
        dsr2.jU(jya2.IW);
        dsr2.Cd(jya2.NG);
        dsr2.Ce(jya2.IY);
        dsr2.ab(n);
        dsr2.lR(jya2.hQ);
        dsr2.g(this.GUID);
        dsr2.fU(efr2.getType());
        dsr2.Cc(0);
        dsr2.fe(0.0f);
        dsr2.fd(efr2.OX());
        dsr2.ff(efr2.OX());
        return dsr2;
    }

    private int h(efr efr2) {
        String string = efr2.getName() + " Bonus";
        int n = hsj.bvG().getType(string);
        if (n <= 0) {
            dkh.c((int)5, (String)"SFConsumeFoodFO", (String)("getEffectType() Could not find effect '" + string + "'"));
            assert (false);
        }
        return n;
    }
}

