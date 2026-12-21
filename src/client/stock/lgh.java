// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.util.SFDimension;

public class lgh
extends lfz {
    private final List bbwb = new ArrayList();
    private final lgn bbwc;

    public lgh(int n) {
        this(n, new lgn());
    }

    private lgh(int n, lgn lgn2) {
        super(n, lgn2);
        this.bbwc = lgn2;
    }

    public final void pwf() {
        this.bbwb.clear();
        this.pwg();
        this.pwh();
    }

    public final void abs(String[] stringArray) {
        assert (stringArray.length == this.aas(SFDimension.HORIZONTAL).getSize()) : stringArray.length;
        this.bbwb.add(stringArray);
        this.pwg();
        this.pwh();
    }

    public final void aab(int n, String[] stringArray) {
        assert (stringArray.length == this.aas(SFDimension.HORIZONTAL).getSize()) : stringArray.length;
        assert (n >= 0) : n;
        assert (n <= this.bbwb.size()) : n;
        assert (false);
        this.bbwb.add(n, stringArray);
        this.pwg();
        this.pwh();
    }

    public final void diu(int n) {
        assert (n >= 0) : n;
        assert (n < this.bbwb.size()) : n;
        this.bbwb.remove(n);
        this.pwg();
        this.pwh();
    }

    public final String[] div(int n) {
        assert (n >= 0) : n;
        assert (n < this.bbwb.size()) : n;
        return (String[])this.bbwb.get(n);
    }

    public String[] diw(int n) {
        return (String[])this.bbwb.get(n);
    }

    public boolean aac(int n, String[] stringArray) {
        assert (nfe.ahn(stringArray[n]));
        return false;
    }

    public String aaa(String[] stringArray, int n) {
        return stringArray[n];
    }

    private void pwg() {
        this.bbwc.diz(this.bbwb.size());
    }

    private void pwh() {
        this.bbvo.say();
    }

    @Override
    public /* synthetic */ boolean aae(int n, Object object) {
        return this.aac(n, (String[])object);
    }

    @Override
    public /* synthetic */ Object cxb(int n) {
        return this.diw(n);
    }
}

