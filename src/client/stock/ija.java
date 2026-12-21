// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class ija
extends ahh {
    public static final float cfja = 90.0f;
    private static final int cfka = 192;
    private static final Map cfkb = ner.rzk();

    public ija(SFGUID sFGUID) {
        super(sFGUID, 90.0f, 192, 192);
    }

    @Override
    protected boolean emk(int n) {
        Boolean bl = (Boolean)cfkb.get(n);
        if (bl == null) {
            bl = SFGamelogicInfo.sby().adz(n, SFResourceConstants.ucs);
            cfkb.put(n, bl);
        }
        return bl;
    }

    @Override
    protected boolean gxn() {
        return false;
    }

    @Override
    public boolean jdg() {
        return false;
    }
}

