// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.audio;

import java.util.List;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFGameTime;

public class SFAudioModuleManager
extends iex {
    private cze axp = cze.ams();
    private int jXY = 0;
    private String drW = "SFAudioModule";
    private kot jXZ = null;
    private kot jYa = null;
    private kot jYb = null;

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
        if (n2 == 1) {
            this.H(list);
        }
    }

    private void H(List list) {
        this.iND.addAll(list);
        this.jXY = this.axp.gi(this.drW);
        this.iNC.setLevel(1);
        this.iNB = SFModuleBase$ModuleStates.MODULE_STATE_RUNNING;
    }

    @Override
    public void n(SFGameTime sFGameTime) {
    }
}

