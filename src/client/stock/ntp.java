// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.SFObject;

public class ntp {
    public static String bvqz;
    public static Map bvra;
    public static List bvrb;
    public static int bvrc;
    private static luo bvrd;

    private ntp() {
    }

    public static void swz() {
        bvra = ner.rzk();
        bvrb = ner.rzj();
        bvrc = 0;
    }

    public static void abn(lqo lqo2) {
        Map map2 = bvrd.aac(lqo2, false);
        Collection collection = map2.values();
        for (SFObject sFObject : collection) {
            String string = sFObject.getObjectDescriptionFilename().toLowerCase();
            ntr ntr2 = (ntr)bvra.get(string);
            if (ntr2 == null) {
                ntr2 = new ntr(string, 0);
            }
            ntr2.ebc(ntr2.sxa() + 1);
            bvra.put(string, ntr2);
            ++bvrc;
        }
    }

    static {
        bvra = ner.rzk();
        bvrb = ner.rzj();
        bvrc = 0;
        bvrd = new luo();
    }
}

