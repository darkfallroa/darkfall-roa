// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyType;

public class hqq
extends hxy {
    public Integer ivb;

    public String toString() {
        return "SFChatFilterPropertyInteger[Name=" + (Object)((Object)this.iFz.fY) + ", Value=" + (this.ivb == null ? "null" : this.ivb) + ", ReadOnly=" + this.iFz.ga + "]";
    }

    public hqq(dq dq2, Integer n2) {
        super(dq2);
        assert (dq2.fZ == SFChatFilterPropertyType.Integer);
        this.ivb = n2;
    }

    @Override
    public boolean iA() {
        return this.ivb != null;
    }

    @Override
    public void set(Object object) {
        assert (object instanceof Integer);
        this.ivb = (Integer)object;
    }

    @Override
    public Object get() {
        return this.ivb;
    }
}

