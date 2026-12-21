// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.io.Serializable;
import java.util.Arrays;

public abstract class pwo
implements Transferable,
Serializable {
    public static final DataFlavor cbqw = new DataFlavor("application/x-java-jvm-local-objectref", "SFWorldObject");
    public static final DataFlavor cbqx = new DataFlavor("application/x-java-jvm-local-objectref", "SFLogicObject");
    public static final DataFlavor cbqy = new DataFlavor("application/x-java-jvm-local-objectref", "SFObject");
    public static final DataFlavor cbqz = new DataFlavor("application/x-java-jvm-local-objectref", "SFObject[]");
    public static final DataFlavor cbra = new DataFlavor("application/x-java-jvm-local-objectref", "SFObjectSpace");
    protected DataFlavor[] cbrb = null;

    public DataFlavor[] ufr() {
        return this.cbrb;
    }

    public boolean aaa(DataFlavor dataFlavor) {
        return Arrays.asList(this.cbrb).contains(dataFlavor);
    }
}

