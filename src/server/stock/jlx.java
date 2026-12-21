// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.hid.gui.event.SFGUIEventType;

public class jlx
extends csn {
    public final hqr jKi;
    public final SFGUIEventType jKj;

    protected jlx(hqr hqr2, SFGUIEventType sFGUIEventType) {
        this.jKi = hqr2;
        this.jKj = sFGUIEventType;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(" Type=");
        stringBuilder.append((Object)this.jKj);
        stringBuilder.append(", Source=[");
        stringBuilder.append(this.jKi);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

