// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jjz
implements ndf {
    static final /* synthetic */ boolean aukf;
    final /* synthetic */ jjx aukg;

    jjz(jjx jjx2) {
        this.aukg = jjx2;
    }

    public void aaa(esi esi2) {
        switch (esi2.afxq) {
            case 0: {
                this.aukg.auka.aljc = (float)esi2.afye;
                break;
            }
            default: {
                if (!aukf) {
                    throw new AssertionError(esi2.afxq);
                }
                return;
            }
        }
        this.aukg.aujz.say();
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((esi)object);
    }

    static {
        aukf = !jjx.class.desiredAssertionStatus();
    }
}

