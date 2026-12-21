// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.io.Serializable;
import java.util.Arrays;

public abstract class bmk
implements Transferable,
Serializable {
    public static final DataFlavor cEz = new DataFlavor("application/x-java-jvm-local-objectref", "SFWorldObject");
    public static final DataFlavor cEA = new DataFlavor("application/x-java-jvm-local-objectref", "SFLogicObject");
    public static final DataFlavor cEB = new DataFlavor("application/x-java-jvm-local-objectref", "SFObject");
    public static final DataFlavor cEC = new DataFlavor("application/x-java-jvm-local-objectref", "SFObject[]");
    public static final DataFlavor cED = new DataFlavor("application/x-java-jvm-local-objectref", "SFObjectSpace");
    protected DataFlavor[] cEE = null;

    @Override
    public DataFlavor[] getTransferDataFlavors() {
        return this.cEE;
    }

    @Override
    public boolean isDataFlavorSupported(DataFlavor dataFlavor) {
        return Arrays.asList(this.cEE).contains(dataFlavor);
    }
}

