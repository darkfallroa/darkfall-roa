// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

public abstract class jqk
extends esw {
    public static final boolean bX = true;
    private boolean jNZ = false;
    private boolean fTY = false;
    boolean jOa = false;
    private String jOb = null;
    liu jOc = null;
    public final SFPersistenceWorkerType jOd;

    jqk(SFPersistenceWorkerType sFPersistenceWorkerType) {
        this.jOd = sFPersistenceWorkerType;
    }

    public final void start() {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorker(" + this.getClass().getSimpleName() + ")", "start: Already working");
            assert (false);
            return;
        }
        this.x();
        this.jNZ = true;
        this.fTY = false;
        this.jOb = null;
        this.jOa = true;
        this.y();
        this.jOa = false;
    }

    public final boolean bTA() {
        return this.jNZ;
    }

    public final boolean bTB() {
        return this.fTY;
    }

    public final boolean bTC() {
        return this.jOb != null;
    }

    public final String bTD() {
        return this.jOb;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": Type ");
        stringBuilder.append((Object)this.jOd);
        stringBuilder.append(" Working ");
        stringBuilder.append(this.jNZ);
        stringBuilder.append(" Completed ");
        stringBuilder.append(this.fTY);
        if (this.jOb != null) {
            stringBuilder.append(" Error '");
            stringBuilder.append(this.jOb);
            stringBuilder.append("'");
        }
        if (this.jOc != null) {
            stringBuilder.append(" ParentWorker.Type ");
            stringBuilder.append((Object)this.jOc.jOd);
        }
        return stringBuilder.toString();
    }

    protected void pI(String string) {
        if (!this.bTA()) {
            dkh.c(5, "SFPersistenceWorker(" + this.getClass().getSimpleName() + ")", "workCompleted: Not working");
            assert (false);
            return;
        }
        if (this.jOa) {
            crn crn2 = this.bTF();
            if (crn2 == null) {
                dkh.c(5, "SFPersistenceWorker", "workCompleted(): Could not find PersistenceManager");
                assert (false);
            } else {
                crn2.a(this, string);
                return;
            }
        }
        this.jNZ = false;
        this.fTY = true;
        this.jOb = string;
        this.bTG();
        if (this.jOb != null) {
            dkh.c(5, "SFPersistenceWorker(" + this.getClass().getSimpleName() + ")", "workCompleted: Error " + this.jOb);
        }
        if (this.jOc != null) {
            this.jOc.g(this);
        }
    }

    protected final void b(jqk jqk2) {
        if (jqk2 != null && jqk2.isInitialized()) {
            this.MessageDelegator.bv(jqk2.getGUID());
            this.bTF().eN(jqk2.getGUID());
        }
    }

    protected final jqk c(jqk jqk2) {
        if (!jqk2.isInitialized()) {
            jqk2.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(jqk2);
        }
        return jqk2;
    }

    protected void bTE() {
        if (!this.jOa) {
            dkh.c(5, "SFPersistenceWorker", "postponeStartWork(): Can only be called within startWork()");
            assert (false);
            return;
        }
        crn crn2 = this.bTF();
        if (crn2 == null) {
            dkh.c(5, "SFPersistenceWorker", "postponeStartWork(): Could not get persistence manager instance");
            this.pI("Could not postpone worker " + this);
            assert (false);
            return;
        }
        crn2.a(this);
    }

    protected crn bTF() {
        if (this.MessageDelegator == null) {
            return null;
        }
        kof kof2 = this.MessageDelegator.aKm().bkz().br(bvd.cEh);
        if (kof2 == null) {
            return null;
        }
        if (!(kof2 instanceof crn)) {
            return null;
        }
        return (crn)kof2;
    }

    protected void bTG() {
    }

    protected abstract void y();

    protected abstract void x();
}

