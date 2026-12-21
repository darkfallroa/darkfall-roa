// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFGUID;

public abstract class cck {
    private String ogh = null;
    private SFGUID dqd = null;
    private int[] RequiredTasks = new int[0];
    private SFGUID nwr = null;
    private SFGUID ogi = null;
    private int ogj = -1;
    private int CurrentStage = 1;
    private boolean Repeatable = false;
    protected Map nxj = ner.rzk();

    public void fkw() {
        this.nxj.clear();
    }

    public abstract int fkq();

    public SFGUID fkx() {
        return this.dqd;
    }

    public void aru(SFGUID sFGUID) {
        this.dqd = sFGUID;
    }

    public String fky() {
        return this.ogh;
    }

    public void alr(String string) {
        this.ogh = string;
    }

    public int[] fkr() {
        return this.RequiredTasks;
    }

    public void aba(int[] nArray) {
        this.RequiredTasks = nArray;
    }

    public SFGUID fkz() {
        return this.ogi;
    }

    public void arv(SFGUID sFGUID) {
        this.ogi = sFGUID;
    }

    public SFGUID fgz() {
        return this.nwr;
    }

    public void aqn(SFGUID sFGUID) {
        this.nwr = sFGUID;
    }

    public int fla() {
        return this.ogj;
    }

    public void bbh(int n) {
        this.ogj = n;
    }

    public int flb() {
        return this.CurrentStage;
    }

    public void dgh() {
    }

    public int bbi(int n) {
        this.CurrentStage = n;
        return this.CurrentStage;
    }

    public boolean flc() {
        return this.Repeatable;
    }

    public void akm(boolean bl) {
        this.Repeatable = bl;
    }
}

