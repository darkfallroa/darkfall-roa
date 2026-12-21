// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class cfg
extends jnu {
    public SFGUID Mb = null;
    public String dCj = null;

    cfg() {
        super(7999);
    }

    public static cfg a(sf sf2, SFGUID sFGUID, SFGUID sFGUID2, String string) {
        cfg cfg2 = (cfg)sf2.bR(7999);
        cfg2.hD(sFGUID);
        cfg2.Mb = sFGUID2;
        cfg2.dCj = string;
        return cfg2;
    }
}

