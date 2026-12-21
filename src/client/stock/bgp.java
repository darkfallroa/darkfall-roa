// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import spenefett.gamelogic.framework.object.ai.util.timer.SFAITimer;
import spenefett.gamelogic.framework.object.ai.util.timer.SFAITimer$SFAITimerType;

public class bgp {
    private static final WeakHashMap jjp = ner.rzw();

    public static SFAITimer aaa(SFAITimer$SFAITimerType sFAITimer$SFAITimerType, boolean bl) {
        SFAITimer sFAITimer = new SFAITimer(bl, sFAITimer$SFAITimerType);
        if (!jjp.containsKey(sFAITimer)) {
            jjp.put(sFAITimer, new WeakReference<SFAITimer>(sFAITimer));
        }
        return sFAITimer;
    }

    public static SFAITimer aaa(SFAITimer$SFAITimerType sFAITimer$SFAITimerType, int n) {
        SFAITimer sFAITimer = new SFAITimer(n, sFAITimer$SFAITimerType);
        if (!jjp.containsKey(sFAITimer)) {
            jjp.put(sFAITimer, new WeakReference<SFAITimer>(sFAITimer));
        }
        return sFAITimer;
    }
}

