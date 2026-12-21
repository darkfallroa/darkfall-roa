// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class lol
implements ndf {
    static final /* synthetic */ boolean beco;
    final /* synthetic */ lok becp;

    lol(lok lok2) {
        this.becp = lok2;
    }

    public final void aaa(fsr fsr2) {
        SFGUID sFGUID = fsr2.aej();
        if (fsr2.aida instanceof lml) {
            this.becp.aaa(fsr2.afsn, (lml)fsr2.aida, sFGUID);
        } else if (fsr2.aida instanceof lmk) {
            this.becp.aaa(fsr2.afsn, (lmk)fsr2.aida, sFGUID);
        } else if (!beco) {
            throw new AssertionError();
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((fsr)object);
    }

    static {
        beco = !lok.class.desiredAssertionStatus();
    }
}

