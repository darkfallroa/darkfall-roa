// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.module.SFModuleBase;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFGameTime;

public class acd
extends SFModuleBase {
    @Override
    public void abj() {
        this.biyf = new maw();
        this.biyf.aji(0, 1);
        this.biyf.setName(this.getClass().getName());
        this.biyf.dmj(5);
        this.biyf.cga(0);
        this.biyf.ajj(1, 14);
    }

    @Override
    public void aaa(List list, int n) {
        this.biyg.addAll(list);
        this.biyf.cga(n);
        this.biye = SFModuleBase$ModuleStates.MODULE_STATE_RUNNING;
        this.biyf.cga(n);
    }

    @Override
    public void aae(SFGameTime sFGameTime) {
        this.abk();
    }

    protected void abk() {
        mea mea22 = null;
        for (mea mea22 : this.biya.values()) {
            while (!mea22.isEmpty()) {
                String string = mea22.qtu().toString();
            }
        }
    }

    @Override
    public void aaa(mcz mcz2, int n) {
        if (mcz2.qtc() == 2) {
            this.biyg.add(mcz2);
        } else {
            this.biya.put(mcz2.qte(), mcz2);
        }
    }

    public void aaa(Object object) {
    }
}

