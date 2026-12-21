// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;

public class lgi
extends lfz {
    private final List bbwe = new ArrayList();
    private final lgn bbwf;

    public lgi() {
        this(new lgn());
    }

    private lgi(lgn lgn2) {
        super(1, lgn2);
        this.bbwf = lgn2;
    }

    public final void pwi() {
        this.bbwe.clear();
        this.pwg();
        this.pwh();
    }

    public int bee(String string) {
        for (int i = 0; i < this.bbwe.size(); ++i) {
            if (!string.equals(this.bbwe.get(i))) continue;
            return i;
        }
        return -1;
    }

    public final void bef(String string) {
        this.bbwe.add(string);
        this.pwg();
        this.pwh();
    }

    public final void abb(int n, String string) {
        assert (n >= 0) : n;
        assert (n <= this.bbwe.size()) : n;
        assert (false);
        this.bbwe.add(n, string);
        this.pwg();
        this.pwh();
    }

    public final void dix(int n) {
        assert (n >= 0) : n;
        assert (n < this.bbwe.size()) : n;
        this.bbwe.remove(n);
        this.pwg();
        this.pwh();
    }

    public final String diy(int n) {
        assert (n >= 0) : n;
        assert (n < this.bbwe.size()) : n;
        return (String)this.bbwe.get(n);
    }

    public String dgb(int n) {
        return (String)this.bbwe.get(n);
    }

    public boolean abc(int n, String string) {
        assert (nfe.ahn(string, new Integer(n)));
        return false;
    }

    public String abb(String string, int n) {
        assert (n == 0);
        return string;
    }

    private void pwg() {
        this.bbwf.diz(this.bbwe.size());
    }

    private void pwh() {
        this.bbvo.say();
    }

    @Override
    public /* synthetic */ boolean aae(int n, Object object) {
        return this.abc(n, (String)object);
    }

    @Override
    public /* synthetic */ Object aaa(Object object, int n) {
        return this.abb((String)object, n);
    }

    @Override
    public /* synthetic */ Object cxb(int n) {
        return this.dgb(n);
    }
}

