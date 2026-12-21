// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class jep
extends lnv {
    private SFGUID ino = null;

    public static jep q(sf sf2, SFGUID sFGUID) {
        jep jep2 = (jep)sf2.bR(11023);
        jep2.hD(sFGUID);
        return jep2;
    }

    jep() {
        super(11023);
    }

    public SFGUID bPf() {
        return this.ino;
    }

    public void kH(SFGUID sFGUID) {
        this.ino = sFGUID;
    }
}

