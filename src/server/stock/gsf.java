// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class gsf
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bjy hCF;

    gsf(bjy bjy2) {
        this.hCF = bjy2;
    }

    @Override
    public final void w() {
        if (!s && !bjy.a(this.hCF)) {
            throw new AssertionError();
        }
        String string = "";
        switch (ehz.a(this.hCF.OR(), this.hCF.OS(), hip.acL, null)) {
            case AlreadyInUse: {
                string = imk.iWY.h();
                break;
            }
            case ContainsReservedWord: {
                string = imk.iWX.h();
                break;
            }
            case InvalidCharacters: {
                string = imk.iWU.h();
                break;
            }
            case NotLongEnough: {
                string = imk.iWV.h();
                break;
            }
            case ServerError: {
                string = imk.iXa.h();
                break;
            }
            case TooLong: {
                string = imk.iWW.h();
                break;
            }
            case TooManyDigits: {
                string = imk.iWZ.h();
                break;
            }
            case NameOK: {
                string = imk.iXb.h();
            }
        }
        bjy.b(this.hCF).jj(string);
    }

    static {
        s = !bjy.class.desiredAssertionStatus();
    }
}

