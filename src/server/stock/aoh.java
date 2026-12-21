// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class aoh
extends dbx {
    public aoh() {
        super(false);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }

    @Override
    protected void q() {
        super.q();
        this.AA();
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.AC();
    }

    @Override
    public void a(exf exf2, boolean bl2) {
        super.a(exf2, bl2);
        if (exf2.getType() == 1408 && this.emU != null) {
            this.emU.at(exf2.getBooleanValue());
        }
    }

    private void AA() {
        dsy dsy2 = this.aup().js(1424);
        if (dsy2 != null) {
            if (!(dsy2 instanceof biu)) {
                return;
            }
            biu biu2 = (biu)dsy2;
            if ((biu2.NS() & 1) > 0) {
                this.AB();
            }
        }
    }

    @Override
    public void b(biu biu2, int n2) {
        if (biu2.getType() == 1424) {
            if ((biu2.NS() & 1) > 0) {
                this.AB();
            } else {
                this.AC();
            }
        }
        super.b(biu2, n2);
    }

    private void AB() {
        if (this.emU != null) {
            dkh.c(5, "SFHouseClient", "addDoor() Door already added");
            return;
        }
        boolean bl2 = true;
        dsy dsy2 = this.aup().js(1408);
        if (dsy2 != null && dsy2 instanceof exf) {
            bl2 = ((exf)dsy2).getBooleanValue();
        }
        this.emU = new jgo(this);
        this.emU.au(bl2);
        this.emU.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.emU);
    }

    private void AC() {
        if (this.emU == null) {
            dkh.c(5, "SFHouseClient", "removeDoor() Door already removed");
            return;
        }
        this.emU.remove();
        this.emU = null;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 1045: {
                this.a((jag)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(jag jag2) {
        if (this.emU == null) {
            return;
        }
        this.emU.b(jag2.jsl, jag2.StartTime);
    }
}

