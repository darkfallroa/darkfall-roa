// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFOutSocket$OutSocketTypes;
import spenefett.util.jni.SFJNIUtils;

public class mwf {
    public mwf() {
        this.ack();
    }

    public void abw(String[] stringArray) {
        new mwd();
        try {
            Thread.sleep(500L);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private void ack() {
        nhv.sgx().aaa(SFOutSocket$OutSocketTypes.SPENETESTER);
        SFDarkfallConfig.bpmh = 2;
        Object object = SFJNIUtils.getBasePath();
        if (!((String)object).endsWith("\\")) {
            object = (String)object + "/";
        }
        SFDarkfallConfig.bprh = (String)object + "dfdata/";
        SFDarkfallConfig.bprh = (String)object + "dfdata/";
        nhv.aav(0, "SFSpeneTester", "init() " + SFDarkfallConfig.bprh);
        ngb.sbn().dwz(3);
    }

    public static void main(String[] stringArray) {
        mwf mwf2 = new mwf();
        mwf2.abw(stringArray);
    }
}

