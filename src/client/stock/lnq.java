// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

class lnq
implements snj {
    final /* synthetic */ lnp bdys;

    lnq(lnp lnp2) {
        this.bdys = lnp2;
    }

    @Override
    public void crr(String string) {
        this.bdys.aas(new nhl("chat_midi_device_busy", 1).aad(new nly(string)));
    }

    @Override
    public void ajk(List list) {
        this.bdys.aas(new nhl("chat_midi_listening", 1).aad(new nly(lnp.ajj(list))));
    }
}

