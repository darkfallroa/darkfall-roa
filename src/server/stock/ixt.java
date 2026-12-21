// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.util.SFGUID;

public class ixt
extends epa {
    private static final float jlJ = 10.0f;
    private static final float jlK = 25.0f;
    private static final float jlL = 40.0f;

    public ixt() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.CONSUME_DRINK;
    }

    @Override
    public final void a(int n2, ayz ayz2) {
        if (ayz2 == null) {
            dkh.c(5, "SFConsumeDrinkFO", "doFunction() FunctionMessage is null.");
            this.aAC();
            return;
        }
        jya jya2 = (jya)ayz2;
        if (jya2.hQ <= 0) {
            dkh.c(5, "SFConsumeDrinkFO", "doFunction() SessionID is invalid.");
            if (ayz2.Cq()) {
                this.a(ayz2, false);
            }
            this.aAC();
            return;
        }
        gcu gcu2 = (gcu)this.MessageDelegator.br(ayz2.TargetObjectGUID);
        if (gcu2 == null) {
            dkh.c(5, "SFConsumeDrinkFO", "doFunction() Could not find targetobject " + ayz2.TargetObjectGUID);
            if (ayz2.Cq()) {
                this.a(ayz2, false);
            }
            this.aAC();
            return;
        }
        if (!lft.Kr(gcu2.br())) {
            dkh.c(5, "SFConsumeDrinkFO", "doFunction() Resource '" + gcu2.getResourceName() + "' is not stackable.");
            if (ayz2.Cq()) {
                this.a(ayz2, false);
            }
            this.aAC();
            return;
        }
        boolean bl2 = ResourceTree.isDescendant(gcu2.br(), lft.lam);
        if (bl2 && jya2.jUl == null) {
            dkh.c(5, "SFConsumeDrinkFO", "doFunction() BaseAttributes array is null.");
            if (ayz2.Cq()) {
                this.a(ayz2, false);
            }
            this.aAC();
            return;
        }
        Map map2 = gcu2.baZ().getAttributeMap();
        block4: for (dsy dsy2 : map2.values()) {
            dsr dsr2;
            if (dsy2.getDataType() != 2 || !nc.aZ(dsy2.getType()) || dsy2.getType() == 1104) continue;
            switch (dsy2.getType()) {
                case 160: 
                case 176: 
                case 192: 
                case 208: 
                case 224: 
                case 240: {
                    if (bl2 && this.a(dsy2.getType(), jya2.jUl)) {
                        if (ayz2.Cq()) {
                            this.a(ayz2, false);
                        }
                        this.aAC();
                        return;
                    }
                    dsr2 = this.a((efr)dsy2, jya2);
                    this.a(ayz2.SourceObjectGUID, dsr2);
                    continue block4;
                }
                case 352: 
                case 384: 
                case 400: {
                    dsr2 = this.c((efr)dsy2, jya2);
                    this.a(ayz2.SourceObjectGUID, dsr2);
                    continue block4;
                }
            }
            if (!hsj.bvG().contains(dsy2.getType())) {
                dkh.c(5, "SFConsumeDrinkFO", "doFunction() Attribute '" + dsy2.getName() + "' is not an effect.");
                assert (false);
                continue;
            }
            if (mk.aU(dsy2.getType())) {
                this.H(ayz2.SourceObjectGUID, dsy2.getType());
                continue;
            }
            dsr2 = this.b((efr)dsy2, jya2);
            this.a(ayz2.SourceObjectGUID, dsr2);
        }
        if (ayz2.Cq()) {
            this.a(ayz2, true);
        }
        this.aAC();
    }

    private dsr a(efr efr2, jya jya2) {
        assert (efr2 != null);
        assert (jya2 != null);
        int n2 = this.h(efr2);
        if (n2 <= 0) {
            dkh.c(5, "SFConsumeDrinkFO", "createImmediateModifier() EffectType is invalid for attribute '" + efr2.getName() + "'");
            return null;
        }
        dsr dsr2 = new dsr();
        dsr2.setGUID(this.MessageDelegator.DT());
        dsr2.bm(-3.0);
        dsr2.Cb(2);
        dsr2.kF(0);
        dsr2.jU(jya2.IW);
        dsr2.Cd(jya2.NG);
        dsr2.Ce(jya2.IY);
        dsr2.ab(n2);
        dsr2.lR(jya2.hQ);
        dsr2.g(this.GUID);
        dsr2.fU(efr2.getType());
        dsr2.Cc(0);
        dsr2.fe(0.0f);
        dsr2.fd(efr2.OX());
        dsr2.ff(efr2.OX());
        return dsr2;
    }

    private dsr b(efr efr2, jya jya2) {
        assert (efr2 != null);
        assert (jya2 != null);
        dsr dsr2 = new dsr();
        dsr2.setGUID(this.MessageDelegator.DT());
        dsr2.bm(efr2.OX());
        dsr2.Cb(2);
        dsr2.kF(5);
        dsr2.jU(jya2.IW);
        dsr2.Cd(jya2.NG);
        dsr2.Ce(jya2.IY);
        dsr2.ab(efr2.getType());
        dsr2.lR(jya2.hQ);
        dsr2.g(this.GUID);
        dsr2.fU(efr2.getType());
        int n2 = (int)dsr2.bDA() * 1;
        float f2 = 25.0f / (float)n2;
        dsr2.Cc(n2);
        dsr2.fe(f2);
        dsr2.fd(0.0f);
        dsr2.ff(25.0f);
        return dsr2;
    }

    private dsr c(efr efr2, jya jya2) {
        assert (efr2 != null);
        assert (jya2 != null);
        int n2 = this.h(efr2);
        if (n2 <= 0) {
            dkh.c(5, "SFConsumeDrinkFO", "createTimedModifier() EffectType is invalid for attribute '" + efr2.getName() + "'");
            return null;
        }
        dsr dsr2 = new dsr();
        dsr2.setGUID(this.MessageDelegator.DT());
        dsr2.bm(10.0);
        dsr2.Cb(2);
        dsr2.kF(5);
        dsr2.jU(jya2.IW);
        dsr2.Cd(jya2.NG);
        dsr2.Ce(jya2.IY);
        dsr2.ab(n2);
        dsr2.lR(jya2.hQ);
        dsr2.g(this.GUID);
        dsr2.fU(efr2.getType());
        int n3 = (int)dsr2.bDA() * 1;
        float f2 = efr2.OX() / (float)n3;
        dsr2.Cc(n3);
        dsr2.fe(f2);
        dsr2.fd(0.0f);
        dsr2.ff(efr2.OX());
        return dsr2;
    }

    private int h(efr efr2) {
        String string = efr2.getName() + " Bonus";
        int n2 = hsj.bvG().getType(string);
        if (n2 <= 0) {
            dkh.c(5, "SFConsumeDrinkFO", "getEffectType() Could not find effect '" + string + "'");
            assert (false);
        }
        return n2;
    }

    private boolean a(int n2, efr[] efrArray) {
        assert (n2 > 0);
        assert (efrArray != null);
        int n3 = efrArray.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (efrArray[i2].getType() != n2) continue;
            return efrArray[i2].OX() >= 40.0f;
        }
        dkh.c(5, "SFConsumeDrinkFO", "isPlayerAttributeToLarge() Could not find attribute '" + nc.bg(n2) + "'");
        return false;
    }

    private void H(SFGUID sFGUID, int n2) {
        fwk fwk2 = (fwk)this.MessageDelegator.a(5378, this.GUID, sFGUID);
        fwk2.EffectType = n2;
        this.MessageDelegator.w(fwk2);
    }
}

