// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;

public final class sjk {
    private sjk() {
    }

    public static void aaa(SFComponent sFComponent, SFColorRGBA sFColorRGBA) {
        Object object;
        Object object22;
        if (sFComponent instanceof lff || sFComponent instanceof let || sFComponent instanceof kxb) {
            return;
        }
        if (sFComponent instanceof SFComponentText && (object22 = ((SFComponentText)(object = (SFComponentText)sFComponent)).pqp()) != null && sjk.adm(((kwy)object22).baqa)) {
            ((SFComponentText)object).aab(sjk.aaa((kwy)object22, sFColorRGBA));
        }
        if (sFComponent instanceof kay) {
            for (Object object22 : ((kay)sFComponent).oxp()) {
                sjk.aaa((SFComponent)object22, sFColorRGBA);
            }
        }
    }

    private static boolean adm(SFColorRGBA sFColorRGBA) {
        return sFColorRGBA != null && 0.299f * sFColorRGBA.r + 0.587f * sFColorRGBA.g + 0.114f * sFColorRGBA.b > 0.55f;
    }

    private static kwy aaa(kwy kwy2, SFColorRGBA sFColorRGBA) {
        if (kwy2 instanceof kwz) {
            kwz kwz2 = (kwz)kwy2;
            return new kwz(kwz2.bapz, sFColorRGBA, kwz2.baqd, kwz2.baqe, kwz2.baqc);
        }
        if (kwy2 instanceof kxa) {
            kxa kxa2 = (kxa)kwy2;
            return new kxa(kxa2.bapz, sFColorRGBA, kxa2.baqd, kxa2.baqe);
        }
        return kwy2;
    }
}

