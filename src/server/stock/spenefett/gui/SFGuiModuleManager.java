// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui;

import java.util.List;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFGameTime;

public class SFGuiModuleManager
extends iex {
    private hla jXU;

    public void initialize() {
        this.jXU.initialize();
    }

    @Override
    public void cleanUp() {
        this.jXU.cleanup();
    }

    @Override
    protected void Me() {
        this.iNC = new jcb();
        this.iNC.setVersion(0, 1);
        this.iNC.setName(this.getClass().getName());
        this.iNC.EM(5);
        this.iNC.setLevel(0);
        bzy bzy2 = new bzy();
        bzy2.kA(3);
        bzy2.kB(1);
        bzy2.eW(jtq.jQs);
        hhc hhc2 = new hhc(0, 1);
        bzy2.a(hhc2);
        bzy2.setDirection(2);
        this.iNC.a(1, bzy2);
        bzy2 = new bzy();
        bzy2.kA(3);
        bzy2.kB(1);
        bzy2.eW(jtq.jQx);
        hhc2 = new hhc(0, 1);
        bzy2.a(hhc2);
        bzy2.setDirection(2);
        this.iNC.a(1, bzy2);
        this.iNC.bK(1, 21);
        this.iNC.bK(1, 34);
        this.iNC.bK(1, 12);
        this.iNC.bK(1, 22);
        this.iNC.bK(1, 30);
        this.iNC.bK(1, 38);
        this.iNC.bK(1, 39);
        this.iNC.bK(1, 127);
        this.iNC.bK(1, 222);
    }

    @Override
    public void a(List list, int n2) {
        if (n2 == 1) {
            this.bc(list);
        }
    }

    protected void bc(List list) {
        this.iND.addAll(list);
        this.jXU = new hla();
        this.iNC.setLevel(1);
        this.iNB = SFModuleBase$ModuleStates.MODULE_STATE_RUNNING;
    }

    @Override
    public void n(SFGameTime sFGameTime) {
        assert (this.jXU != null);
        this.jXU.b(sFGameTime.TotalTime, sFGameTime.FrameTime, sFGameTime.TickCount);
    }

    @Override
    public void a(kot kot2, int n2) {
        if (kot2.fa() == 12 && kot2.cdH().equals(jtq.jQu)) {
            this.jXU.b(kot2);
        }
        if (kot2.fa() == 12 && kot2.cdG().equals(jtq.jQu)) {
            this.jXU.c(kot2);
        }
        if (kot2.fa() == 21 && kot2.cdG().equals(jtq.jQu)) {
            this.jXU.c(kot2);
        }
        if (kot2.fa() == 30 && !kot2.cdG().equals(jtq.jQu)) {
            this.jXU.b(kot2);
        }
        if (kot2.fa() == 30 && kot2.cdG().equals(jtq.jQu)) {
            this.jXU.c(kot2);
        }
        if (kot2.fa() == 34 && !kot2.cdG().equals(jtq.jQu)) {
            this.jXU.b(kot2);
        }
        if (kot2.fa() == 38 && kot2.cdG().equals(jtq.jQu)) {
            this.jXU.c(kot2);
        }
        if (kot2.fa() == 39 && !kot2.cdG().equals(jtq.jQu)) {
            this.jXU.b(kot2);
        }
        if (kot2.fa() == 127) {
            this.jXU.c(kot2);
        }
        if (kot2.fa() == 222) {
            this.jXU.b(kot2);
        }
        if (kot2.fa() == 2) {
            this.iND.add(kot2);
        } else {
            this.iNx.put(kot2.cdF(), kot2);
        }
    }

    @Override
    protected int c(SFModuleBase$ModuleStates sFModuleBase$ModuleStates) {
        switch (sFModuleBase$ModuleStates) {
            case MODULE_STATE_PREPARING_FOR_DESTRUCTION: {
                if (this.jXU != null) {
                    this.jXU.bkA();
                }
                this.iNB = sFModuleBase$ModuleStates;
                break;
            }
            case MODULE_STATE_DESTRUCTION: {
                if (this.jXU != null) {
                    this.jXU.shutdown();
                }
                this.iNB = sFModuleBase$ModuleStates;
                break;
            }
            default: {
                return super.c(sFModuleBase$ModuleStates);
            }
        }
        return 101;
    }
}

