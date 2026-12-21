// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class hbi
implements aps {
    final /* synthetic */ kwk hQY;

    hbi(kwk kwk2) {
        this.hQY = kwk2;
    }

    public void c(bii bii2) {
        dsy[] dsyArray = bii2.jZ;
        SFGUID sFGUID = bii2.cC();
        for (int i2 = 0; i2 < dsyArray.length; ++i2) {
            kwk.a(this.hQY, sFGUID, dsyArray[i2]);
        }
    }
}

