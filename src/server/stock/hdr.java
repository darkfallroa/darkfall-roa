// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;

public class hdr
extends hhv {
    private static final imh hUR = new imh(1.0E-5, 0.01);
    private static final imh hUS = new imh(1.0E-4, 0.2);
    private static final imh hUT = new imh(1.0E-5, 0.01);
    public static final hdr hUU = new hdr();

    public hdr() {
        super(gyt.class, Arrays.asList(new byl(hUR, "MouseXSensitivity", new cgt(0.0025)), new byl(hUR, "MouseYSensitivity", new cgt(0.0025)), new byl(cvd.eaF, "MouseYInvert", new dvq(false)), new byl(cvd.eaF, "MouseSmoothingEnabled", new dvq(true)), new byl(hUS, "MouseSmoothingAmount", new cgt(0.05)), new byl(hUT, "JoystickXSensitivity", new cgt(5.0E-5)), new byl(hUT, "JoystickYSensitivity", new cgt(5.0E-5)), new byl(hUT, "JoystickZSensitivity", new cgt(5.0E-5))));
    }

    @Override
    protected String BT() {
        return "Input Options";
    }
}

