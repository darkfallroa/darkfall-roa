// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentQuestView$OutcomeEnum;

class bqe
implements kii {
    static final /* synthetic */ boolean s;
    final /* synthetic */ jee cKK;

    bqe(jee jee2) {
        this.cKK = jee2;
    }

    @Override
    public final boolean cO() {
        if (!s && !jee.a(this.cKK)) {
            throw new AssertionError();
        }
        jee.a(this.cKK, SFComponentQuestView$OutcomeEnum.Declined);
        return true;
    }

    static {
        s = !jee.class.desiredAssertionStatus();
    }
}

