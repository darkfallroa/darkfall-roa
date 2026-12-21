// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.module.SFModuleBase$ModuleStates;

public abstract class mav {
    protected Map biys = ner.rzk();
    protected Map biyt = ner.rzk();
    protected List biyu = ner.rzj();
    protected List biyv = ner.rzj();
    protected Map biyw = ner.rzk();
    protected SFModuleBase$ModuleStates biyx = SFModuleBase$ModuleStates.MODULE_STATE_UNITIALIZED;

    public int aaa(ngg ngg2, ngg ngg3) {
        mcz mcz2 = (mcz)this.biys.get(ngg2);
        mcz mcz3 = (mcz)this.biyt.get(ngg3);
        if (mcz2 != null && mcz3 != null) {
            List list = (List)this.biyw.get(ngg2);
            if (list != null) {
                list.add(ngg3);
            } else {
                list = ner.rzj();
                list.add(ngg3);
                this.biyw.put(ngg2, list);
            }
        } else {
            nhv.aav(5, this.getClass().getName(), "Pipe Coupling failed for Module" + String.valueOf(this.getClass()) + ", PipeFrom = " + String.valueOf(mcz2) + ", PipeTo = " + String.valueOf(mcz3));
            return -1;
        }
        return 0;
    }

    public void aaa(mcz mcz2) {
        this.biys.put(mcz2.qte(), mcz2);
        this.biyu.add(mcz2);
    }

    public void aab(mcz mcz2) {
        this.biyt.put(mcz2.qte(), mcz2);
        this.biyv.add(mcz2);
    }

    public void aae(ngg ngg2) {
        mcz mcz2 = (mcz)this.biys.get(ngg2);
        if (mcz2 != null) {
            this.biyu.remove(mcz2);
            this.biyw.remove(ngg2);
            this.biys.remove(ngg2);
        } else {
            nhv.aav(5, this.getClass().getName(), "Could not remove Incoming Pipe with key [" + String.valueOf(ngg2) + "]. Pipe not Found!");
        }
    }

    public void aaf(ngg ngg2) {
        mcz mcz2 = (mcz)this.biyt.get(ngg2);
        if (mcz2 != null) {
            this.biyv.remove(mcz2);
            this.biyt.remove(ngg2);
        } else {
            nhv.aav(5, this.getClass().getName(), "Could not remove Outgoing Pipe with key [" + String.valueOf(ngg2) + "]. Pipe not Found!");
        }
    }

    public void aab(SFModuleBase$ModuleStates sFModuleBase$ModuleStates) {
        this.biyx = sFModuleBase$ModuleStates;
    }

    public boolean aaa(SFModuleBase$ModuleStates sFModuleBase$ModuleStates) {
        return true;
    }

    public SFModuleBase$ModuleStates qro() {
        return this.biyx;
    }
}

