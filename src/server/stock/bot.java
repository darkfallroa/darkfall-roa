// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;

public class bot {
    private gmu cJg = null;
    private Map cJh = kvs.cgz();

    public bot(gmu gmu2) {
        this.cJg = gmu2;
    }

    public boolean a(fzq fzq2) {
        assert (fzq2 != null);
        return this.cJh.containsKey(new Integer(fzq2.getPortNumber()));
    }

    public void b(fzq fzq2) {
        assert (fzq2 != null);
        Integer n2 = new Integer(fzq2.getPortNumber());
        if (this.cJh.containsKey(n2)) {
            this.n(5, "createSocket() A socket is already bound to port " + fzq2.getPortNumber());
            return;
        }
        bko bko2 = new bko(fzq2, fzq2.getPortNumber());
        bko2.start();
        this.cJh.put(n2, bko2);
    }

    public void Uh() {
        if (this.cJh.isEmpty()) {
            return;
        }
        for (bko bko2 : this.cJh.values()) {
            bko2.stopListening();
        }
    }

    public void iK(int n2) {
        Integer n3 = new Integer(n2);
        bko bko2 = (bko)this.cJh.get(n3);
        if (bko2 == null) {
            this.n(5, "removeSocket() No socket was bound to port " + n2);
            return;
        }
        this.cJh.remove(n3);
        bko2.stopListening();
    }

    private void n(int n2, String string) {
        System.out.println("SFLogViewSocketManager: " + string);
    }
}

