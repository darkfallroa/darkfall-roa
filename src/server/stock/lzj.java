// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import spenefett.gamelogic.framework.object.ai.util.timer.SFAITimer$SFAITimerType;

public class lzj {
    private static final WeakHashMap lEm = kvs.cgM();

    public static hkg a(SFAITimer$SFAITimerType sFAITimer$SFAITimerType, boolean bl2) {
        hkg hkg2 = new hkg(bl2, sFAITimer$SFAITimerType);
        if (!lEm.containsKey(hkg2)) {
            lEm.put(hkg2, new WeakReference<hkg>(hkg2));
        }
        return hkg2;
    }

    public static hkg a(SFAITimer$SFAITimerType sFAITimer$SFAITimerType, int n2) {
        hkg hkg2 = new hkg(n2, sFAITimer$SFAITimerType);
        if (!lEm.containsKey(hkg2)) {
            lEm.put(hkg2, new WeakReference<hkg>(hkg2));
        }
        return hkg2;
    }
}

