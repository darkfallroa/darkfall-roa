// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.task.SFTaskDefinition;
import spenefett.util.SFGamelogicInfo;

public class pve {
    public static void ufd() {
        ltf ltf2 = new ltf();
        List list = ltf2.qnu();
        for (SFTaskDefinition sFTaskDefinition : list) {
            SFGamelogicInfo.sed().aaa(sFTaskDefinition);
        }
    }
}

