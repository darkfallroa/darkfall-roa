// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFOutSocket$OutSocketTypes;
import spenefett.util.jni.SFJNIUtils;

public class akq {
    public akq() {
        this.init();
    }

    public void f(String[] stringArray) {
        new lbk();
        try {
            Thread.sleep(500L);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private void init() {
        dkh.aqz().a(SFOutSocket$OutSocketTypes.SPENETESTER);
        hip.ieO = 2;
        String string = SFJNIUtils.getBasePath();
        if (!string.endsWith("\\")) {
            string = string + "/";
        }
        hip.igT = string + "dfdata" + "/";
        hip.igT = string + "dfdata" + "/";
        dkh.c(0, "SFSpeneTester", "init() " + hip.igT);
        lp.hR().setNodeID(3);
    }

    public static void main(String[] stringArray) {
        akq akq2 = new akq();
        akq2.f(stringArray);
    }
}

