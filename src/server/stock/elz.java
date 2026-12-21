// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFGameTime;

public class elz
extends iex {
    @Override
    protected void Me() {
        this.iNC = new jcb();
        this.iNC.setVersion(0, 1);
        this.iNC.setName(this.getClass().getName());
        this.iNC.EM(5);
        this.iNC.setLevel(0);
        this.iNC.bK(1, 14);
    }

    @Override
    public void a(List list, int n2) {
        this.iND.addAll(list);
        this.iNC.setLevel(n2);
        this.iNB = SFModuleBase$ModuleStates.MODULE_STATE_RUNNING;
        this.iNC.setLevel(n2);
    }

    @Override
    public void n(SFGameTime sFGameTime) {
        this.yE();
    }

    protected void yE() {
        lja lja22 = null;
        for (lja lja22 : this.iNx.values()) {
            while (!lja22.isEmpty()) {
                String string = lja22.cmv().toString();
            }
        }
    }

    @Override
    public void a(kot kot2, int n2) {
        if (kot2.fa() == 2) {
            this.iND.add(kot2);
        } else {
            this.iNx.put(kot2.cdF(), kot2);
        }
    }

    public void U(Object object) {
    }
}

