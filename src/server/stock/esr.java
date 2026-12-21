// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistentStore$Direction;

class esr
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ amh fzL;

    esr(amh amh2) {
        this.fzL = amh2;
    }

    public void a(ekr ekr2) {
        SFPersistentStore$Direction sFPersistentStore$Direction;
        switch (ekr2.fqv) {
            case LOAD: {
                sFPersistentStore$Direction = SFPersistentStore$Direction.INPUT;
                break;
            }
            case SAVE: {
                sFPersistentStore$Direction = SFPersistentStore$Direction.OUTPUT;
                break;
            }
            default: {
                if (!s) {
                    throw new AssertionError();
                }
                return;
            }
        }
        amh.a(this.fzL, sFPersistentStore$Direction);
        if (amh.e(this.fzL) != null) {
            amh.e(this.fzL).a(sFPersistentStore$Direction);
        }
    }

    static {
        s = !amh.class.desiredAssertionStatus();
    }
}

