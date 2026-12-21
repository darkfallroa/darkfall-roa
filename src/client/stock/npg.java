// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class npg
extends npb {
    public static final npg bvfg;
    private final nph bvfh = new nph();
    private final npi bvfi = new npi();
    protected final String bvfj;
    static final /* synthetic */ boolean bvfk;

    private npg() {
        super(npb.bver);
        this.bvfj = null;
    }

    public npg(String string) {
        this(string, npg.srs());
    }

    public npg(String string, List list) {
        this(string, new ArrayList(list));
    }

    private npg(String string, ArrayList arrayList) {
        super(bvfg, npd.class, arrayList);
        this.bvfj = string;
    }

    ndi sro() {
        return this.bvfh;
    }

    ndi srp() {
        return this.bvfi;
    }

    public final npd srq() {
        return this.srr();
    }

    @Override
    protected final npa srk() {
        return this.srq();
    }

    protected npd srr() {
        return new npd(this);
    }

    public final int aaa(String string, nov nov2, now now2) {
        if (!bvfk && nov2 == null) {
            throw new AssertionError();
        }
        if (!bvfk && this.bua(string) != -1) {
            throw new AssertionError();
        }
        npc npc2 = new npc(nov2, string, now2);
        int n = this.bvet.size();
        this.bvet.add(n, npc2);
        this.bvfh.dzy(n);
        return n;
    }

    public final int aac(String string, now now2) {
        return this.aaa(string, now2.sqv(), now2);
    }

    public final void bub(String string) {
        int n = this.bua(string);
        if (!bvfk && n == -1) {
            throw new AssertionError();
        }
        this.bvet.remove(n);
        this.bvfi.dzz(n);
    }

    @Override
    protected String mcv() {
        return this.bvfj;
    }

    private static List srs() {
        return Collections.emptyList();
    }

    static {
        bvfk = !npd.class.desiredAssertionStatus();
        bvfg = new npg();
    }
}

