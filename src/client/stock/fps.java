// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFItemInteractionDispatcher$InteractionType;
import spenefett.util.SFGUID;

public class fps
extends fpu {
    public SFGUID ahxo = null;
    public int ahxp = -1;
    public SFItemInteractionDispatcher$InteractionType ahxq = null;

    public fps() {
        super(2581);
    }

    @Override
    public String toString() {
        return "SFGuiItemInteractionRequestMessage{SourceItemGUID=" + String.valueOf(this.ahxo) + ", SourceItemType=" + this.ahxp + ", InteractionType=" + String.valueOf((Object)this.ahxq) + "}";
    }
}

