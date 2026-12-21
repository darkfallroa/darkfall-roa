// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCharacter;

public class jlo
implements ndf {
    static final /* synthetic */ boolean cvjq;
    final /* synthetic */ SFManagerForCharacter autg;

    public jlo(SFManagerForCharacter sFManagerForCharacter) {
        this.autg = sFManagerForCharacter;
    }

    public void aad(hfq hfq2) {
        if (!cvjq && hfq2.goz != 1 && hfq2.goz != 2) {
            throw new AssertionError();
        }
        this.autg.aaa(hfq2.aej(), hfq2.gqd);
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aad((hfq)object);
    }

    static {
        cvjq = !SFManagerForCharacter.class.desiredAssertionStatus();
    }
}

