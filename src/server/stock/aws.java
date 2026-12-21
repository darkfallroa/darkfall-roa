// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class aws
extends lni {
    public String Title;
    public final String Caption;
    public final String[] bng;
    public int bnh = 1;
    public String bni = null;

    public aws(SFGUID sFGUID, double d2, String string, String[] stringArray) {
        super(sFGUID, d2);
        this.Caption = string;
        this.bng = stringArray;
    }

    private aws() {
        this.Caption = null;
        this.bng = null;
    }
}

