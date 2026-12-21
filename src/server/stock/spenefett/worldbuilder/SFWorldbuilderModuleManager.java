// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.worldbuilder;

import java.util.List;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFGameTime;

public class SFWorldbuilderModuleManager
extends iex {
    protected ljk imb = null;
    jgi gPM = null;

    @Override
    protected void Me() {
        this.iNC = new jcb();
        this.iNC.setVersion(0, 1);
        this.iNC.setName(this.getClass().getName());
        this.iNC.EM(5);
        this.iNC.setLevel(0);
        this.iNC.bK(1, 14);
        this.iNC.bK(1, 301);
        this.iNC.bK(1, 12);
        this.iNC.bK(1, 28);
    }

    @Override
    public void a(List list, int n2) {
        if (n2 == 1) {
            this.H(list);
        }
    }

    private void H(List list) {
        this.iND.addAll(list);
        this.gPM = new jgi();
        this.iNC.setLevel(1);
        this.iNB = SFModuleBase$ModuleStates.MODULE_STATE_RUNNING;
    }

    @Override
    public void n(SFGameTime sFGameTime) {
        this.gPM.doTick(sFGameTime);
    }

    @Override
    public void a(kot kot2, int n2) {
        super.a(kot2, n2);
        if (kot2.fa() == 301 && kot2.cdG().equals("spenefett.worldbuilder.SFWorldbuilderModuleManager")) {
            this.gPM.c(kot2);
        }
        if (kot2.fa() == 301 && !kot2.cdG().equals("spenefett.worldbuilder.SFWorldbuilderModuleManager")) {
            this.gPM.b(kot2);
        }
        if (kot2.fa() == 28 && !kot2.cdG().equals("spenefett.worldbuilder.SFWorldbuilderModuleManager")) {
            this.gPM.b(kot2);
        }
        if (kot2.fa() == 12 && kot2.cdG().equals("spenefett.worldbuilder.SFWorldbuilderModuleManager")) {
            this.gPM.c(kot2);
        }
    }
}

