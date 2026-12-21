// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.darkfall.SFInputRouterForDarkfall;

public class llx
implements ndf {
    static final /* synthetic */ boolean bdjn;
    final /* synthetic */ SFInputRouterForDarkfall bdjo;

    public llx(SFInputRouterForDarkfall sFInputRouterForDarkfall) {
        this.bdjo = sFInputRouterForDarkfall;
    }

    public void aaa(fsu fsu2) {
        if (fsu2.aidh instanceof llm) {
            this.bdjo.bdid.aai(fsu2.aidh);
        } else if (fsu2.aidh instanceof lmr) {
            this.bdjo.bdiy = true;
            this.bdjo.bdic.aai(fsu2.aidh);
            this.bdjo.bdiy = false;
        } else if (!bdjn) {
            throw new AssertionError();
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((fsu)object);
    }

    static {
        bdjn = !SFInputRouterForDarkfall.class.desiredAssertionStatus();
    }
}

