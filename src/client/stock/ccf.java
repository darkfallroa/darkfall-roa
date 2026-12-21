// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.task.SFSimpleTaskDefinition;
import spenefett.gamelogic.framework.task.SFTaskDefinition$TaskTypes;

public abstract class ccf
extends cck {
    private List ofy = ner.rzj();
    private boolean nwv = false;
    private boolean RestartIfFailed = false;
    private boolean nww = false;
    private boolean OneTimeOnly = false;
    private boolean nwx = false;
    private boolean nwy = false;

    public int fko() {
        return this.ofy.size();
    }

    public List fkp() {
        return this.ofy;
    }

    public void acd(List list) {
        this.ofy = list;
    }

    public cck bbf(int n) {
        if (this.ofy.size() <= n) {
            return null;
        }
        return (cck)this.ofy.get(n);
    }

    public boolean fhf() {
        return this.nwv;
    }

    public void aju(boolean bl) {
        this.nwv = bl;
    }

    public boolean fhg() {
        return this.nwx;
    }

    public void aaa(boolean bl, List list) {
        if (list.size() > 1) {
            this.nwx = false;
            return;
        }
        SFSimpleTaskDefinition sFSimpleTaskDefinition = (SFSimpleTaskDefinition)list.get(0);
        if (sFSimpleTaskDefinition.Type != SFTaskDefinition$TaskTypes.KILL_TASK) {
            this.nwx = false;
            return;
        }
        this.nwx = bl;
    }

    public boolean fhh() {
        return this.nww;
    }

    public void ajv(boolean bl) {
        this.nww = bl;
    }

    public boolean bws() {
        return this.RestartIfFailed;
    }

    public void ajw(boolean bl) {
        this.RestartIfFailed = bl;
    }

    public boolean fhi() {
        return this.nwy;
    }

    public void ajx(boolean bl) {
        this.nwy = bl;
    }

    public boolean fhj() {
        return this.OneTimeOnly;
    }

    public void ajy(boolean bl) {
        this.OneTimeOnly = bl;
    }
}

