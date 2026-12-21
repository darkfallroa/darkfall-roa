// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.module.SFModuleBase$ModuleStates;

public abstract class lbc {
    protected Map kTB = kvs.cgz();
    protected Map kTC = kvs.cgz();
    protected List kTD = kvs.cgy();
    protected List kTE = kvs.cgy();
    protected Map kTF = kvs.cgz();
    protected SFModuleBase$ModuleStates kTG = SFModuleBase$ModuleStates.MODULE_STATE_UNITIALIZED;

    public int a(ajo ajo2, ajo ajo3) {
        kot kot2 = (kot)this.kTB.get(ajo2);
        kot kot3 = (kot)this.kTC.get(ajo3);
        if (kot2 != null && kot3 != null) {
            List list = (List)this.kTF.get(ajo2);
            if (list != null) {
                list.add(ajo3);
            } else {
                list = kvs.cgy();
                list.add(ajo3);
                this.kTF.put(ajo2, list);
            }
        } else {
            dkh.c(5, this.getClass().getName(), "Pipe Coupling failed for Module" + this.getClass() + ", PipeFrom = " + kot2 + ", PipeTo = " + kot3);
            return -1;
        }
        return 0;
    }

    public void b(kot kot2) {
        this.kTB.put(kot2.cdF(), kot2);
        this.kTD.add(kot2);
    }

    public void c(kot kot2) {
        this.kTC.put(kot2.cdF(), kot2);
        this.kTE.add(kot2);
    }

    public void d(ajo ajo2) {
        kot kot2 = (kot)this.kTB.get(ajo2);
        if (kot2 != null) {
            this.kTD.remove(kot2);
            this.kTF.remove(ajo2);
            this.kTB.remove(ajo2);
        } else {
            dkh.c(5, this.getClass().getName(), "Could not remove Incoming Pipe with key [" + ajo2 + "]. Pipe not Found!");
        }
    }

    public void e(ajo ajo2) {
        kot kot2 = (kot)this.kTC.get(ajo2);
        if (kot2 != null) {
            this.kTE.remove(kot2);
            this.kTC.remove(ajo2);
        } else {
            dkh.c(5, this.getClass().getName(), "Could not remove Outgoing Pipe with key [" + ajo2 + "]. Pipe not Found!");
        }
    }

    public void b(SFModuleBase$ModuleStates sFModuleBase$ModuleStates) {
        this.kTG = sFModuleBase$ModuleStates;
    }

    public boolean a(SFModuleBase$ModuleStates sFModuleBase$ModuleStates) {
        return true;
    }

    public SFModuleBase$ModuleStates cjP() {
        return this.kTG;
    }
}

