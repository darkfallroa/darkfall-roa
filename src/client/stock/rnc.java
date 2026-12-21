// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$DropTypes;

public final class rnc {
    private final rnd comr;
    private final Map coms = new ConcurrentHashMap();

    public rnc(rnd rnd2) {
        this.comr = rnd2;
    }

    public boolean fcy(int n) {
        if (n <= 0 || this.comr == null) {
            return false;
        }
        Integer n2 = n;
        Boolean bl = (Boolean)this.coms.get(n2);
        if (bl != null) {
            return bl;
        }
        String string = this.comr.fcz(n);
        if (string == null) {
            return false;
        }
        boolean bl2 = rnc.clx(string);
        this.coms.put(n2, bl2);
        return bl2;
    }

    public static boolean clx(String string) {
        return string != null && SFAttributeTypes$DropTypes.NO_DROP_NO_TRADE.name().equalsIgnoreCase(string.trim());
    }
}

