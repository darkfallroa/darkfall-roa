// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import spenefett.util.instrument.SFMidiInput;

public class smw {
    private static final snf cyll = new smx();
    static final ConcurrentLinkedQueue cylm = new ConcurrentLinkedQueue();
    static final List cyln = new ArrayList();
    private static Executor cylo = null;
    final SFMidiInput cylp = new SFMidiInput();
    final snf cylq;
    private final Executor cylr;
    boolean cyls = false;
    int cylt = 0;
    int cylu = 0;
    List cylv = Collections.emptyList();
    List cylw = null;

    private static synchronized Executor yse() {
        if (cylo == null) {
            cylo = Executors.newSingleThreadExecutor(new smy());
        }
        return cylo;
    }

    public static void ysf() {
        Runnable runnable;
        while ((runnable = (Runnable)cylm.poll()) != null) {
            runnable.run();
        }
        SFMidiInput.yso();
    }

    public static void aaa(sne sne2) {
        smw.aaa(cyll, smw.yse(), sne2);
    }

    public static void aaa(snf snf2, Executor executor, sne sne2) {
        cyln.add(sne2);
        if (cyln.size() > 1) {
            return;
        }
        try {
            smw.aaa(snf2, executor);
        }
        catch (RuntimeException runtimeException) {
            cyln.clear();
            throw runtimeException;
        }
        catch (Error error) {
            cyln.clear();
            throw error;
        }
    }

    private static void aaa(snf snf2, Executor executor) {
        executor.execute(new smz(snf2));
    }

    public smw() {
        this(cyll, null);
    }

    public smw(snf snf2, Executor executor) {
        this.cylq = snf2;
        this.cylr = executor;
    }

    private Executor ysg() {
        return this.cylr != null ? this.cylr : smw.yse();
    }

    public void csb(String string) {
        this.cyls = true;
        int n = ++this.cylt;
        this.cylw = null;
        this.ysg().execute(new snb(this, string, n));
        ++this.cylu;
    }

    public void ysh() {
        this.cyls = false;
        ++this.cylt;
        this.cylw = null;
        this.ysg().execute(new snc(this));
        ++this.cylu;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    void aam(int n, List list) {
        List list2 = Collections.emptyList();
        try {
            list2 = this.cylp.ysj();
        }
        catch (RuntimeException runtimeException) {
            SFMidiInput.brg("postDone() could not read the open devices: " + String.valueOf(runtimeException));
        }
        finally {
            List list3 = list2;
            cylm.offer(new snd(this, list3, list, n));
        }
    }

    public List ysi() {
        List list = this.cylw;
        this.cylw = null;
        return list;
    }

    public boolean isActive() {
        return this.cyls && (this.cylu > 0 || !this.cylv.isEmpty());
    }

    public boolean bii() {
        return !this.cylv.isEmpty();
    }

    public List ysj() {
        return this.cylv;
    }

    public int ajm(List list) {
        return this.cylp.ajm(list);
    }
}

