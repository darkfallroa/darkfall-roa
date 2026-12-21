// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFGUID;

public class nhg {
    private List btie = ner.dwb(2);

    public void aaa(nhe nhe2) {
        if (this.btie.contains(nhe2)) {
            nhv.aav(5, "SFMultiMessageEventSink", "addEventSink() MessageEventSink was already added: " + String.valueOf(nhe2));
            return;
        }
        this.btie.add(nhe2);
    }

    public boolean aab(nhe nhe2) {
        return this.btie.contains(nhe2);
    }

    public boolean bnh(SFGUID sFGUID) {
        int n = this.btie.size();
        for (int i = 0; i < n; ++i) {
            nhe nhe2 = (nhe)this.btie.get(i);
            if (!nhe2.bng(sFGUID)) continue;
            return true;
        }
        return false;
    }

    public List sgs() {
        return this.btie;
    }

    public void bni(SFGUID sFGUID) {
        int n = this.btie.size();
        for (int i = 0; i < n; ++i) {
            nhe nhe2 = (nhe)this.btie.get(i);
            if (!nhe2.bng(sFGUID)) continue;
            this.btie.remove(i);
            return;
        }
        nhv.aav(5, "SFMultiMessageEventSink", "removeEventSink() Could not find eventsink with EventListenerGUID=" + String.valueOf(sFGUID));
    }
}

