// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;

final class kzi
extends lgj {
    static final /* synthetic */ boolean bawc;

    public kzi(nky nky2) {
        super(nky2);
    }

    @Override
    public int nqw() {
        return 2;
    }

    public String aad(SFComponent sFComponent, int n) {
        switch (n) {
            case 0: {
                return sFComponent.amkn;
            }
            case 1: {
                return sFComponent.aah(sFComponent.ovw()).toString();
            }
        }
        if (!bawc) {
            throw new AssertionError();
        }
        return "";
    }

    @Override
    public /* synthetic */ Object aaa(Object object, int n) {
        return this.aad((SFComponent)object, n);
    }

    static {
        bawc = !kzh.class.desiredAssertionStatus();
    }
}

