// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

class rgu
implements sne {
    final /* synthetic */ rgs cmrb;

    rgu(rgs rgs2) {
        this.cmrb = rgs2;
    }

    @Override
    public void ail(List list) {
        if (!this.cmrb.Initialized) {
            return;
        }
        if (list.isEmpty()) {
            this.cmrb.aab(new nmc("chat_midi_no_devices"));
            return;
        }
        for (int i = 0; i < list.size(); ++i) {
            this.cmrb.aab(new nhl("chat_midi_device_entry", 2).aad(new nly(Integer.toString(i + 1)), new nly((String)list.get(i))));
        }
    }
}

