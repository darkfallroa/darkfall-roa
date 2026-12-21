// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import spenefett.gui.framework.components.SFComponentViewport;
import spenefett.gui.framework.components.SFComponentViewport$TypeOfBackgroundEnum;
import spenefett.util.SFDimension;

public class lap {
    public final SFComponentViewport$TypeOfBackgroundEnum bbbk;
    public final lbb bbbl;
    public final List bbbm;
    public final nkh bbbn;
    static final /* synthetic */ boolean bbbo;

    public lap(SFComponentViewport$TypeOfBackgroundEnum sFComponentViewport$TypeOfBackgroundEnum, lbb lbb2, nkh nkh2, ldn[] ldnArray) {
        if (!bbbo && sFComponentViewport$TypeOfBackgroundEnum == null) {
            throw new AssertionError();
        }
        if (!bbbo && sFComponentViewport$TypeOfBackgroundEnum != SFComponentViewport$TypeOfBackgroundEnum.None && lbb2 == null) {
            throw new AssertionError();
        }
        if (!bbbo && nkh2 == null) {
            throw new AssertionError();
        }
        if (!bbbo && ldnArray.length != SFDimension.ListOfValue.size()) {
            throw new AssertionError();
        }
        if (!bbbo && ldnArray[0] == null) {
            throw new AssertionError();
        }
        if (!bbbo && ldnArray[1] == null) {
            throw new AssertionError();
        }
        this.bbbk = sFComponentViewport$TypeOfBackgroundEnum;
        this.bbbl = lbb2;
        this.bbbm = Collections.unmodifiableList(Arrays.asList(ldnArray));
        this.bbbn = nkh2;
    }

    static {
        bbbo = !SFComponentViewport.class.desiredAssertionStatus();
    }
}

