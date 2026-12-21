// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFClientMonitor$MonitorType;

public class drv {
    public static final /* synthetic */ int[] eCh;

    static {
        eCh = new int[SFClientMonitor$MonitorType.values().length];
        try {
            drv.eCh[SFClientMonitor$MonitorType.MonitorTypeCFUNC.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            drv.eCh[SFClientMonitor$MonitorType.MonitorTypePLOG.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

