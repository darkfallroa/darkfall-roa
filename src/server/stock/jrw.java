// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyType;

public class jrw
extends hxy {
    public Boolean jOQ;

    public String toString() {
        return "SFChatFilterPropertyBoolean[Name=" + (Object)((Object)this.iFz.fY) + ", Value=" + (this.jOQ == null ? "null" : this.jOQ) + ", ReadOnly=" + this.iFz.ga + "]";
    }

    public jrw(dq dq2, Boolean bl2) {
        super(dq2);
        assert (dq2.fZ == SFChatFilterPropertyType.Boolean);
        this.jOQ = bl2;
    }

    @Override
    public boolean iA() {
        return this.jOQ != null;
    }

    @Override
    public void set(Object object) {
        assert (object instanceof Boolean);
        this.jOQ = (Boolean)object;
    }

    @Override
    public Object get() {
        return this.jOQ;
    }
}

