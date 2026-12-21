// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFVector3;

public class dqt
extends izr {
    private boolean db = false;
    private int bqp = -1;
    private List eAf = null;

    public dqt() {
        super(true);
    }

    public boolean asO() {
        return this.db;
    }

    public void fz(boolean bl2) {
        this.db = bl2;
    }

    public int asP() {
        return this.bqp;
    }

    public void oz(int n2) {
        this.bqp = n2;
    }

    public List asQ() {
        return this.eAf;
    }

    public void Y(List list) {
        this.eAf = list;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 23044: {
                this.a((dpa)sFMessageBase);
                break;
            }
            case 23046: {
                this.a((aby)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private SFVector3 asR() {
        assert (!this.eAf.isEmpty());
        int n2 = (int)((double)this.eAf.size() * Math.random());
        if (n2 >= this.eAf.size()) {
            n2 = this.eAf.size() - 1;
        } else if (n2 < 0) {
            n2 = 0;
        }
        return new SFVector3((SFVector3)this.eAf.get(n2));
    }

    private void a(dpa dpa2) {
        ayn ayn2 = (ayn)this.MessageDelegator.a(23045, this.getGUID(), dpa2.cC());
        this.MessageDelegator.a(dpa2, ayn2);
        ayn2.bqp = this.db ? this.bqp : 0;
        this.MessageDelegator.w(ayn2);
    }

    private void a(aby aby2) {
        nt nt2 = (nt)this.MessageDelegator.a(23047, this.getGUID(), aby2.cC());
        this.MessageDelegator.a(aby2, nt2);
        nt2.HL = this.asR();
        this.MessageDelegator.w(nt2);
    }
}

