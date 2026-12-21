// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

class rgt
implements sne {
    final /* synthetic */ int cmqy;
    final /* synthetic */ String cmqz;
    final /* synthetic */ rgs cmra;

    rgt(rgs rgs2, int n, String string) {
        this.cmra = rgs2;
        this.cmqy = n;
        this.cmqz = string;
    }

    @Override
    public void ail(List list) {
        if (!this.cmra.Initialized) {
            return;
        }
        if (this.cmqy > list.size()) {
            this.cmra.aac(new nhl("chat_midi_no_such_device", 1).aad(new nly(this.cmqz.trim())));
            return;
        }
        String string = (String)list.get(this.cmqy - 1);
        snn.cyny.csd(string);
        this.cmra.aab(new nhl("chat_midi_use_device", 1).aad(new nly(string)));
    }
}

