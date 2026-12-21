// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.framework.action.SFModifierOfAction;

class ker
implements jav {
    static final /* synthetic */ boolean s;
    final /* synthetic */ asp knH;

    ker(asp asp2) {
        this.knH = asp2;
    }

    @Override
    public ill pd(String string) {
        if (!s && !asp.m(this.knH)) {
            throw new AssertionError();
        }
        fsu fsu2 = this.knH.cF(string);
        if (fsu2 == null) {
            return null;
        }
        return fsu2;
    }

    @Override
    public ill bNY() {
        return this.knH.baw;
    }

    @Override
    public ill bNZ() {
        return this.knH.bax;
    }

    @Override
    public ill bOa() {
        return this.knH.bay;
    }

    @Override
    public lgq jD(String string) {
        if (!s && !asp.m(this.knH)) {
            throw new AssertionError();
        }
        String string2 = null;
        int n2 = string.indexOf(58);
        if (n2 != -1) {
            string2 = string.substring(0, n2);
            string = string.substring(n2 + 1);
        } else {
            for (dri dri2 : asp.n(this.knH)) {
                fsu fsu2;
                if (!(dri2 instanceof fsu) || (fsu2 = (fsu)dri2).jD(string) == null) continue;
                string2 = fsu2.Name;
                break;
            }
            if (string2 == null) {
                return null;
            }
        }
        fsu fsu3 = this.knH.cF(string2);
        if (fsu3 == null) {
            return null;
        }
        return fsu3.jD(string);
    }

    @Override
    public lgq a(SFModifierOfAction sFModifierOfAction) {
        ljw ljw2 = this.knH.baw;
        if (ljw2 == null) {
            return null;
        }
        return ljw2.jD(sFModifierOfAction.Name);
    }

    @Override
    public SFModifierOfAction a(lgq lgq2) {
        return (SFModifierOfAction)((Object)asp.o(this.knH).get(lgq2));
    }

    static {
        s = !asp.class.desiredAssertionStatus();
    }
}

