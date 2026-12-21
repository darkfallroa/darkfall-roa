// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jzp
extends kdw {
    private final jzr axds;
    private final boolean axdt;
    private boolean Initialized;

    public jzp(jzh jzh2, String string, SFPoint sFPoint, SFSize sFSize, jzr jzr2, kea ... keaArray) {
        this(jzh2, string, sFPoint, sFSize, jzr2, true, new ArrayList<kea>(Arrays.asList(keaArray)));
    }

    private jzp(jzh jzh2, String string, SFPoint sFPoint, SFSize sFSize, jzr jzr2, boolean bl, List list) {
        this(jzh2, string, sFPoint, sFSize, jzr2, list);
        assert (nfe.bpc(bl));
        assert (list.size() == 0);
    }

    public jzp(jzh jzh2, String string, SFPoint sFPoint, SFSize sFSize, jzr jzr2, List list) {
        super((kbr)jzh2, string, sFPoint, sFSize, jzr2.axdw, list);
        boolean bl = false;
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            kea kea2 = (kea)iterator.next();
            if (!(kea2 instanceof jzq)) continue;
            bl = ((jzq)kea2).axdv;
            iterator.remove();
        }
        this.axds = jzr2;
        this.axdt = bl;
    }

    public final jzr oth() {
        return this.axds;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected SFColorRGBA mph() {
        SFColorRGBA sFColorRGBA = super.mph();
        float f = this.mpk();
        if (!nfu.abs(f, 1.0f)) {
            sFColorRGBA = new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, sFColorRGBA.a * f);
        }
        return sFColorRGBA;
    }

    protected float mpk() {
        return 1.0f;
    }

    protected boolean oti() {
        return this.axdt || this.owp();
    }

    protected jzh mky() {
        return (jzh)this.axfv;
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

