// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.middlewaremessage.SFMiddlewareMessage;

public abstract class amt
extends cgf {
    public static final boolean ffr = true;
    private boolean ffs = false;
    private boolean fft = false;
    boolean ffu = false;
    private String ffv = null;
    amn ffw = null;
    public final SFPersistenceWorkerType ffx;

    amt(SFPersistenceWorkerType sFPersistenceWorkerType) {
        this.ffx = sFPersistenceWorkerType;
    }

    public final void bmb() {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorker(" + this.getClass().getSimpleName() + ")", "start: Already working");
            assert (false);
            return;
        }
        this.bmk();
        this.ffs = true;
        this.fft = false;
        this.ffv = null;
        this.ffu = true;
        this.bmj();
        this.ffu = false;
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        if (sFMiddlewareMessage.log() == 270 && nju.cjmg && this.bmc()) {
            nhv.aav(3, "SFPersistenceWorker", "receiveMiddlewareMessage() " + this.getClass().getSimpleName() + " " + String.valueOf(this.getGUID()) + ": request undeliverable (target node not hosted on this instance) - skipping this object.");
            this.adx(null);
            return;
        }
        super.receiveMiddlewareMessage(sFMiddlewareMessage);
    }

    public final boolean bmc() {
        return this.ffs;
    }

    public final boolean bmd() {
        return this.fft;
    }

    public final boolean bme() {
        return this.ffv != null;
    }

    public final String bmf() {
        return this.ffv;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": Type ");
        stringBuilder.append((Object)this.ffx);
        stringBuilder.append(" Working ");
        stringBuilder.append(this.ffs);
        stringBuilder.append(" Completed ");
        stringBuilder.append(this.fft);
        if (this.ffv != null) {
            stringBuilder.append(" Error '");
            stringBuilder.append(this.ffv);
            stringBuilder.append("'");
        }
        if (this.ffw != null) {
            stringBuilder.append(" ParentWorker.Type ");
            stringBuilder.append((Object)this.ffw.ffx);
        }
        return stringBuilder.toString();
    }

    protected void adx(String string) {
        if (!this.bmc()) {
            nhv.aav(5, "SFPersistenceWorker(" + this.getClass().getSimpleName() + ")", "workCompleted: Not working");
            assert (false);
            return;
        }
        if (this.ffu) {
            ams ams2 = this.bmh();
            if (ams2 == null) {
                nhv.aav(5, "SFPersistenceWorker", "workCompleted(): Could not find PersistenceManager");
                assert (false);
            } else {
                ams2.aaa(this, string);
                return;
            }
        }
        this.ffs = false;
        this.fft = true;
        this.ffv = string;
        this.bmi();
        if (this.ffv != null) {
            nhv.aav(5, "SFPersistenceWorker(" + this.getClass().getSimpleName() + ")", "workCompleted: Error " + this.ffv);
        }
        if (this.ffw != null) {
            this.ffw.aab(this);
        }
    }

    protected final void aai(amt amt2) {
        if (amt2 != null && amt2.isInitialized()) {
            this.MessageDelegator.aoi(amt2.getGUID());
            this.bmh().agu(amt2.getGUID());
        }
    }

    protected final amt aaj(amt amt2) {
        if (!amt2.isInitialized()) {
            amt2.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(amt2);
        }
        return amt2;
    }

    protected void bmg() {
        if (!this.ffu) {
            nhv.aav(5, "SFPersistenceWorker", "postponeStartWork(): Can only be called within startWork()");
            assert (false);
            return;
        }
        ams ams2 = this.bmh();
        if (ams2 == null) {
            nhv.aav(5, "SFPersistenceWorker", "postponeStartWork(): Could not get persistence manager instance");
            this.adx("Could not postpone worker " + String.valueOf(this));
            assert (false);
            return;
        }
        ams2.aad(this);
    }

    protected ams bmh() {
        if (this.MessageDelegator == null) {
            return null;
        }
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(net.tzr);
        if (sFObject == null) {
            return null;
        }
        if (!(sFObject instanceof ams)) {
            return null;
        }
        return (ams)sFObject;
    }

    protected void bmi() {
    }

    protected abstract void bmj();

    protected abstract void bmk();
}

