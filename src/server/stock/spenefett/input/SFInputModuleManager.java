// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.input;

import java.util.List;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFGameTime;

public class SFInputModuleManager
extends iex {
    private ewc cso = new ewc();

    @Override
    public void a(kot kot2, int n2) {
        if (kot2.fa() == 22 && kot2.cdG().equals(jtq.jQx)) {
            this.cso.c(kot2);
        } else if (kot2.fa() == 22 && !kot2.cdG().equals(jtq.jQx)) {
            this.cso.b(kot2);
        } else if (kot2.fa() == 2) {
            this.iND.add(kot2);
        } else if (kot2.fa() == 126 && !kot2.cdG().equals(jtq.jQx)) {
            this.cso.c(kot2);
        } else if (kot2.fa() == 221 && !kot2.cdG().equals(jtq.jQx)) {
            this.cso.b(kot2);
        } else {
            this.iNx.put(kot2.cdF(), kot2);
        }
    }

    @Override
    protected void Me() {
        this.iNC = new jcb();
        this.iNC.setVersion(0, 1);
        this.iNC.setName(this.getClass().getName());
        this.iNC.EM(5);
        this.iNC.setLevel(0);
        this.iNC.bK(1, 14);
        this.iNC.bK(1, 22);
        this.iNC.bK(1, 126);
        this.iNC.bK(1, 221);
    }

    @Override
    public void a(List list, int n2) {
        if (n2 == 1) {
            this.H(list);
        }
    }

    protected void H(List list) {
        this.iND.addAll(list);
        this.iNC.setLevel(1);
        this.iNB = SFModuleBase$ModuleStates.MODULE_STATE_RUNNING;
    }

    @Override
    public void cleanUp() {
        if (this.cso.isInitialized()) {
            this.cso.cleanup();
        }
    }

    @Override
    public void n(SFGameTime sFGameTime) {
        if (!this.cso.isInitialized()) {
            this.cso.initialize();
        }
        this.cso.b(sFGameTime.TotalTime, sFGameTime.FrameTime, sFGameTime.TickCount);
    }
}

