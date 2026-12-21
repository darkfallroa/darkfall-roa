// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import spenefett.gui.framework.components.SFComponentViewport$TypeOfBackgroundEnum;
import spenefett.util.SFDimension;

public class ffd {
    public final SFComponentViewport$TypeOfBackgroundEnum fZU;
    public final bsp fZV;
    public final List fZW;
    public final lzk fZX;
    static final /* synthetic */ boolean s;

    public ffd(SFComponentViewport$TypeOfBackgroundEnum sFComponentViewport$TypeOfBackgroundEnum, bsp bsp2, lzk lzk2, djo[] djoArray) {
        if (!s && sFComponentViewport$TypeOfBackgroundEnum == null) {
            throw new AssertionError();
        }
        if (!s && sFComponentViewport$TypeOfBackgroundEnum != SFComponentViewport$TypeOfBackgroundEnum.None && bsp2 == null) {
            throw new AssertionError();
        }
        if (!s && lzk2 == null) {
            throw new AssertionError();
        }
        if (!s && djoArray.length != SFDimension.ListOfValue.size()) {
            throw new AssertionError();
        }
        if (!s && djoArray[0] == null) {
            throw new AssertionError();
        }
        if (!s && djoArray[1] == null) {
            throw new AssertionError();
        }
        this.fZU = sFComponentViewport$TypeOfBackgroundEnum;
        this.fZV = bsp2;
        this.fZW = Collections.unmodifiableList(Arrays.asList(djoArray));
        this.fZX = lzk2;
    }

    static {
        s = !lyh.class.desiredAssertionStatus();
    }
}

