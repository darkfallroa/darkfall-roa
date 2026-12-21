// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.message.input;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class SFMessageInputBindResponse$Result
extends Enum {
    public static final /* enum */ SFMessageInputBindResponse$Result Ok = new SFMessageInputBindResponse$Result("Ok", 0);
    public static final /* enum */ SFMessageInputBindResponse$Result UnparsableBinding = new SFMessageInputBindResponse$Result("UnparsableBinding", 1);
    public static final /* enum */ SFMessageInputBindResponse$Result ExpectedLinearBinding = new SFMessageInputBindResponse$Result("ExpectedLinearBinding", 2);
    public static final /* enum */ SFMessageInputBindResponse$Result ExpectedSwitchBinding = new SFMessageInputBindResponse$Result("ExpectedSwitchBinding", 3);
    public static final /* enum */ SFMessageInputBindResponse$Result NotBound = new SFMessageInputBindResponse$Result("NotBound", 4);
    public static final List ListOfValue;
    private static final /* synthetic */ SFMessageInputBindResponse$Result[] aidg;

    public static SFMessageInputBindResponse$Result[] values() {
        return (SFMessageInputBindResponse$Result[])aidg.clone();
    }

    public static SFMessageInputBindResponse$Result valueOf(String string) {
        return Enum.valueOf(SFMessageInputBindResponse$Result.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFMessageInputBindResponse$Result() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFMessageInputBindResponse$Result[] ldx() {
        return new SFMessageInputBindResponse$Result[]{Ok, UnparsableBinding, ExpectedLinearBinding, ExpectedSwitchBinding, NotBound};
    }

    static {
        aidg = SFMessageInputBindResponse$Result.ldx();
        ListOfValue = Collections.unmodifiableList(Arrays.asList((SFMessageInputBindResponse$Result[])SFMessageInputBindResponse$Result.class.getEnumConstants()));
    }
}

