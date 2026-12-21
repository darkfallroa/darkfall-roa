// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class cvp
extends cvo {
    public cvp() {
        super(false);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }

    @Override
    public void gwm() {
        super.gwm();
        this.hin();
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.hip();
    }

    @Override
    public void aab(afs afs2, boolean bl) {
        super.aab(afs2, bl);
        if (afs2.getType() == 1408 && this.rwn != null) {
            this.rwn.aoc(afs2.aoa());
        }
    }

    private void hin() {
        afm afm2 = this.gvx().acx(1424);
        if (afm2 != null) {
            if (!(afm2 instanceof afx)) {
                return;
            }
            afx afx2 = (afx)afm2;
            if ((afx2.aop() & 1) > 0) {
                this.hio();
            }
        }
    }

    @Override
    public void aac(afx afx2, int n) {
        if (afx2.getType() == 1424) {
            if ((afx2.aop() & 1) > 0) {
                this.hio();
            } else {
                this.hip();
            }
        }
        super.aac(afx2, n);
    }

    private void hio() {
        if (this.rwn != null) {
            return;
        }
        boolean bl = true;
        afm afm2 = this.gvx().acx(1408);
        if (afm2 != null && afm2 instanceof afs) {
            bl = ((afs)afm2).aoa();
        }
        this.rwn = new cvq(this);
        this.rwn.apd(bl);
        this.rwn.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.rwn);
    }

    private void hip() {
        if (this.rwn == null) {
            nhv.aav(5, "SFHouseClient", "removeDoor() Door already removed");
            return;
        }
        this.rwn.remove();
        this.rwn = null;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 1045: {
                this.aaa((gdm)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gdm gdm2) {
        if (this.rwn == null) {
            return;
        }
        this.rwn.aaa(gdm2.aivu, gdm2.StartTime);
    }
}

