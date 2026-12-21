// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui;

import java.util.List;
import spenefett.module.SFModuleBase;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFGameTime;

public class SFGuiModuleManager
extends SFModuleBase {
    private hhd akxk;

    public void initialize() {
        this.akxk.lwc();
    }

    @Override
    public void cleanUp() {
        hjm.alib = true;
        this.akxk.lwd();
    }

    @Override
    public void abj() {
        this.biyf = new maw();
        this.biyf.aji(0, 1);
        this.biyf.setName(this.getClass().getName());
        this.biyf.dmj(5);
        this.biyf.cga(0);
        mau mau2 = new mau();
        mau2.dmg(3);
        mau2.dmh(1);
        mau2.blj(max.bize);
        nmk nmk2 = new nmk(0, 1);
        mau2.aaa(nmk2);
        mau2.dmi(2);
        this.biyf.aaa(1, mau2);
        mau2 = new mau();
        mau2.dmg(3);
        mau2.dmh(1);
        mau2.blj(max.bizj);
        nmk2 = new nmk(0, 1);
        mau2.aaa(nmk2);
        mau2.dmi(2);
        this.biyf.aaa(1, mau2);
        this.biyf.ajj(1, 21);
        this.biyf.ajj(1, 34);
        this.biyf.ajj(1, 12);
        this.biyf.ajj(1, 22);
        this.biyf.ajj(1, 30);
        this.biyf.ajj(1, 38);
        this.biyf.ajj(1, 39);
        this.biyf.ajj(1, 127);
        this.biyf.ajj(1, 222);
    }

    @Override
    public void aaa(List list, int n) {
        if (n == 1) {
            this.adi(list);
        }
    }

    protected void adi(List list) {
        this.biyg.addAll(list);
        this.akxk = new hhd();
        this.biyf.cga(1);
        this.biye = SFModuleBase$ModuleStates.MODULE_STATE_RUNNING;
    }

    @Override
    public void aae(SFGameTime sFGameTime) {
        assert (this.akxk != null);
        this.akxk.aab(sFGameTime.TotalTime, sFGameTime.FrameTime, sFGameTime.TickCount);
    }

    @Override
    public void aaa(mcz mcz2, int n) {
        if (mcz2.qtc() == 12 && mcz2.qtg().equals(max.bizg)) {
            this.akxk.aaa(mcz2);
        }
        if (mcz2.qtc() == 12 && mcz2.qtf().equals(max.bizg)) {
            this.akxk.aab(mcz2);
        }
        if (mcz2.qtc() == 21 && mcz2.qtf().equals(max.bizg)) {
            this.akxk.aab(mcz2);
        }
        if (mcz2.qtc() == 30 && !mcz2.qtf().equals(max.bizg)) {
            this.akxk.aaa(mcz2);
        }
        if (mcz2.qtc() == 30 && mcz2.qtf().equals(max.bizg)) {
            this.akxk.aab(mcz2);
        }
        if (mcz2.qtc() == 34 && !mcz2.qtf().equals(max.bizg)) {
            this.akxk.aaa(mcz2);
        }
        if (mcz2.qtc() == 38 && mcz2.qtf().equals(max.bizg)) {
            this.akxk.aab(mcz2);
        }
        if (mcz2.qtc() == 39 && !mcz2.qtf().equals(max.bizg)) {
            this.akxk.aaa(mcz2);
        }
        if (mcz2.qtc() == 127) {
            this.akxk.aab(mcz2);
        }
        if (mcz2.qtc() == 222) {
            this.akxk.aaa(mcz2);
        }
        if (mcz2.qtc() == 2) {
            this.biyg.add(mcz2);
        } else {
            this.biya.put(mcz2.qte(), mcz2);
        }
    }

    @Override
    public int aac(SFModuleBase$ModuleStates sFModuleBase$ModuleStates) {
        switch (sFModuleBase$ModuleStates) {
            case MODULE_STATE_PREPARING_FOR_DESTRUCTION: {
                if (this.akxk != null) {
                    this.akxk.lwe();
                }
                this.biye = sFModuleBase$ModuleStates;
                break;
            }
            case MODULE_STATE_DESTRUCTION: {
                if (this.akxk != null) {
                    this.akxk.lwf();
                }
                this.biye = sFModuleBase$ModuleStates;
                break;
            }
            default: {
                return super.aac(sFModuleBase$ModuleStates);
            }
        }
        return 101;
    }
}

