// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
class alh
implements Runnable {
    final /* synthetic */ bqa if;

    public alh(bqa bqa2) {
        this.if = bqa2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        while (bqa.e(this.if)) {
            try {
                Thread.sleep(50L);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
            if (bqa.f(this.if) == null) continue;
            Collection collection = bqa.f(this.if);
            synchronized (collection) {
                if (bqa.g(this.if) != bqa.f(this.if).size()) {
                    bqa.a(this.if, bqa.f(this.if).size());
                    bqa.h(this.if);
                }
            }
        }
        System.out.println("Table update thread killed!");
    }
}

