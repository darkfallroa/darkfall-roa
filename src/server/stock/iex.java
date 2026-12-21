// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFGameTime;

public abstract class iex
implements egg {
    protected Map iNx = kvs.cgz();
    public static final int iNy = 101;
    public static final int iNz = 103;
    public static final int iNA = 102;
    protected SFModuleBase$ModuleStates iNB = SFModuleBase$ModuleStates.MODULE_STATE_UNITIALIZED;
    protected jcb iNC = null;
    protected jtq aO = null;
    protected List iND = kvs.cgy();
    protected lja ety = null;

    public iex() {
        this.aO = jtq.bUz();
        this.Me();
        this.bCt();
    }

    public int a(ajo ajo2, ajo ajo3) {
        return 0;
    }

    public SFModuleBase$ModuleStates bCr() {
        return this.iNB;
    }

    public int c(SFModuleBase$ModuleStates sFModuleBase$ModuleStates) {
        this.iNB = sFModuleBase$ModuleStates;
        return 101;
    }

    protected boolean a(SFModuleBase$ModuleStates sFModuleBase$ModuleStates) {
        return true;
    }

    public jcb bCs() {
        return this.iNC;
    }

    protected abstract void Me();

    public abstract void a(List var1, int var2);

    private void bCt() {
        this.aO.a(this);
    }

    private void bCu() {
        this.aO.b(this);
    }

    public void a(kot kot2, int n2) {
        if (kot2.fa() == 14) {
            this.ety = (lja)kot2;
        } else if (kot2.fa() == 2) {
            this.iND.add(kot2);
        } else {
            this.iNx.put(kot2.cdF(), kot2);
        }
    }

    protected void d(kot kot2) {
        this.aO.a(this.iNC, kot2);
    }

    public abstract void n(SFGameTime var1);

    public void cleanUp() {
    }

    public String toString() {
        String string = null;
        if (this.iNC != null) {
            string = this.iNC.getName();
        }
        return "Module: " + string;
    }

    protected void e(kot kot2) {
    }
}

