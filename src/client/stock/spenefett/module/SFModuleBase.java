// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.module;

import java.util.List;
import java.util.Map;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFGameTime;

public abstract class SFModuleBase
implements may {
    protected Map biya = ner.rzk();
    public static final int biyb = 101;
    public static final int biyc = 103;
    public static final int biyd = 102;
    protected SFModuleBase$ModuleStates biye = SFModuleBase$ModuleStates.MODULE_STATE_UNITIALIZED;
    protected maw biyf = null;
    protected max adi = null;
    protected List biyg = ner.rzj();
    protected mea biyh = null;

    public SFModuleBase() {
        this.adi = max.qrt();
        this.abj();
        this.qrg();
    }

    public int aaa(ngg ngg2, ngg ngg3) {
        return 0;
    }

    public SFModuleBase$ModuleStates qre() {
        return this.biye;
    }

    public int aac(SFModuleBase$ModuleStates sFModuleBase$ModuleStates) {
        this.biye = sFModuleBase$ModuleStates;
        return 101;
    }

    public boolean aaa(SFModuleBase$ModuleStates sFModuleBase$ModuleStates) {
        return true;
    }

    public maw qrf() {
        return this.biyf;
    }

    protected abstract void abj();

    public abstract void aaa(List var1, int var2);

    private void qrg() {
        this.adi.aaa(this);
    }

    private void qrh() {
        this.adi.aab(this);
    }

    public void aaa(mcz mcz2, int n) {
        if (mcz2.qtc() == 14) {
            this.biyh = (mea)mcz2;
        } else if (mcz2.qtc() == 2) {
            this.biyg.add(mcz2);
        } else {
            this.biya.put(mcz2.qte(), mcz2);
        }
    }

    protected void aac(mcz mcz2) {
        this.adi.aaa(this.biyf, mcz2);
    }

    public abstract void aae(SFGameTime var1);

    public void cleanUp() {
    }

    public String toString() {
        String string = null;
        if (this.biyf != null) {
            string = this.biyf.getName();
        }
        return "Module: " + string;
    }

    public void aad(mcz mcz2) {
    }
}

