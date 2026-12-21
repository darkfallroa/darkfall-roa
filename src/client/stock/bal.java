// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Node;

public class bal {
    public static final String hlw = "SFValueCalculatorParser";
    private static final String hlx = "EffectModifierValueCalculator";
    private static final String hly = "Min";
    private static final String hlz = "Max";
    private static final String hma = "Type";
    private static final String hmb = "Multiply";
    private static final String hmc = "FlatValueIfInputGreaterOrEqualsX";
    private static final String hmd = "Multiplier";
    private static final String hme = "Threshold";
    private static final String hmf = "TrueOutput";
    private static final String hmg = "FalseOutput";

    public static bai aac(Node node) {
        List list = lrq.aac(hlx, node);
        if (list.size() != 1) {
            nhv.acy(hlw, "Invalid effect modifier value calculator node count.");
            return null;
        }
        Node node2 = (Node)list.get(0);
        float f = lrq.aac(node2, hly);
        float f2 = lrq.aac(node2, hlz);
        String string = lrq.aaa(node2, hma);
        if (string.equals(hmb)) {
            float f3 = lrq.aac(node2, hmd);
            return new bak(f, f2, f3);
        }
        if (string.equals(hmc)) {
            float f4 = lrq.aac(node2, hme);
            float f5 = lrq.aac(node2, hmf);
            float f6 = lrq.aac(node2, hmg);
            return new baj(f, f2, f4, f5, f6);
        }
        nhv.acy(hlw, "Invalid effect modifier value calculator type.");
        return null;
    }
}

