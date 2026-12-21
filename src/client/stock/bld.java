// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyType;

public class bld
extends blc {
    public Boolean ktz;

    public String toString() {
        return "SFChatFilterPropertyBoolean[Name=" + String.valueOf((Object)this.kty.kuc) + ", Value=" + String.valueOf(this.ktz == null ? "null" : this.ktz) + ", ReadOnly=" + this.kty.kue + "]";
    }

    public bld(ble ble2, Boolean bl) {
        super(ble2);
        assert (ble2.kud == SFChatFilterPropertyType.Boolean);
        this.ktz = bl;
    }

    @Override
    public boolean dws() {
        return this.ktz != null;
    }

    @Override
    public void set(Object object) {
        assert (object instanceof Boolean);
        this.ktz = (Boolean)object;
    }

    @Override
    public Object dwt() {
        return this.ktz;
    }
}

