// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class fhm
extends qq {
    np gcB;
    np gcC;
    final /* synthetic */ lvd LC;

    public fhm(lvd lvd2) {
        this.LC = lvd2;
        super(lvd2, null);
        this.gcB = new np(this, null);
        this.gcC = new np(this, null);
        this.gcB.saveState();
    }

    @Override
    public void perform() {
        this.gcC.restoreState();
    }

    @Override
    void mm() {
        this.gcB.restoreState();
    }

    @Override
    void mn() {
        this.gcC.saveState();
    }

    @Override
    boolean Y(SFGUID sFGUID) {
        return false;
    }
}

