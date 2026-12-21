// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.hid.gui.event.SFGUIEventType;

public class ljy
extends lin {
    public final lkm bcki;
    public final SFGUIEventType bckj;

    protected ljy(lkm lkm2, SFGUIEventType sFGUIEventType) {
        this.bcki = lkm2;
        this.bckj = sFGUIEventType;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(" Type=");
        stringBuilder.append((Object)this.bckj);
        stringBuilder.append(", Source=[");
        stringBuilder.append(this.bcki);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

