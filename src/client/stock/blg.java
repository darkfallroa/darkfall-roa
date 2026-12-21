// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyType;

public class blg
extends blc {
    public Integer kuk;

    public String toString() {
        return "SFChatFilterPropertyInteger[Name=" + String.valueOf((Object)this.kty.kuc) + ", Value=" + String.valueOf(this.kuk == null ? "null" : this.kuk) + ", ReadOnly=" + this.kty.kue + "]";
    }

    public blg(ble ble2, Integer n) {
        super(ble2);
        assert (ble2.kud == SFChatFilterPropertyType.Integer);
        this.kuk = n;
    }

    @Override
    public boolean dws() {
        return this.kuk != null;
    }

    @Override
    public void set(Object object) {
        assert (object instanceof Integer);
        this.kuk = (Integer)object;
    }

    @Override
    public Object dwt() {
        return this.kuk;
    }
}

