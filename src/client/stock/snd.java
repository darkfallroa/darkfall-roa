// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

class snd
implements Runnable {
    final /* synthetic */ List cymd;
    final /* synthetic */ List cyme;
    final /* synthetic */ int cymf;
    final /* synthetic */ smw cymg;

    snd(smw smw2, List list, List list2, int n) {
        this.cymg = smw2;
        this.cymd = list;
        this.cyme = list2;
        this.cymf = n;
    }

    @Override
    public void run() {
        --this.cymg.cylu;
        this.cymg.cylv = this.cymd;
        if (this.cyme != null && this.cymf == this.cymg.cylt && this.cymg.cyls) {
            this.cymg.cylw = this.cyme;
        }
    }
}

