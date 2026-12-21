// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.framework.action.SFModifierOfAction;
import spenefett.input.spenefett.SFDeviceDirectInput;

class lph
implements lnd {
    static final /* synthetic */ boolean begs;
    final /* synthetic */ lpe begt;

    lph(lpe lpe2) {
        this.begt = lpe2;
    }

    @Override
    public lnc beq(String string) {
        if (!begs && !this.begt.amkw) {
            throw new AssertionError();
        }
        SFDeviceDirectInput sFDeviceDirectInput = this.begt.beu(string);
        if (sFDeviceDirectInput == null) {
            return null;
        }
        return sFDeviceDirectInput;
    }

    @Override
    public lnc qhk() {
        return this.begt.befv;
    }

    @Override
    public lnc qhl() {
        return this.begt.befw;
    }

    @Override
    public lnc qhm() {
        return this.begt.befx;
    }

    @Override
    public lmz bep(String string) {
        if (!begs && !this.begt.amkw) {
            throw new AssertionError();
        }
        String string2 = null;
        int n = string.indexOf(58);
        if (n != -1) {
            string2 = string.substring(0, n);
            string = string.substring(n + 1);
        } else {
            for (lop lop2 : this.begt.befs) {
                SFDeviceDirectInput sFDeviceDirectInput;
                if (!(lop2 instanceof SFDeviceDirectInput) || (sFDeviceDirectInput = (SFDeviceDirectInput)lop2).bep(string) == null) continue;
                string2 = sFDeviceDirectInput.becy;
                break;
            }
            if (string2 == null) {
                return null;
            }
        }
        SFDeviceDirectInput sFDeviceDirectInput = this.begt.beu(string2);
        if (sFDeviceDirectInput == null) {
            return null;
        }
        return sFDeviceDirectInput.bep(string);
    }

    @Override
    public lmz aaa(SFModifierOfAction sFModifierOfAction) {
        lor lor2 = this.begt.befv;
        if (lor2 == null) {
            return null;
        }
        return lor2.bep(sFModifierOfAction.Name);
    }

    @Override
    public SFModifierOfAction aab(lmz lmz2) {
        return (SFModifierOfAction)((Object)this.begt.befq.get(lmz2));
    }

    static {
        begs = !lpe.class.desiredAssertionStatus();
    }
}

