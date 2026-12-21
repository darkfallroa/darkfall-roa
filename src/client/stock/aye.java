// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants;

public class aye
extends ayd {
    private int[] hdr = null;

    public aye() {
        this.hcb = SFConstraintConstants$ConstraintTypes.OBJECT_STATE_MULTI_VALUE_CONSTRAINT;
    }

    public int[] cfq() {
        return this.hdr;
    }

    public void aak(int[] nArray) {
        this.hdr = nArray;
    }

    @Override
    protected boolean cdn() {
        assert (this.hdr != null);
        this.hcf = null;
        this.hcg = null;
        cnw cnw2 = this.hce.ioi().isy().hah().goy();
        int n = this.hdr.length;
        for (int i = 0; i < n; ++i) {
            boolean bl = this.aab(cnw2, this.hdr[i]);
            if (!bl) continue;
            return true;
        }
        this.anv(this.hdr[0]);
        return false;
    }

    @Override
    protected boolean cev() {
        assert (this.hdr != null);
        this.hcf = null;
        this.hcg = null;
        cnw cnw2 = this.hce.ioi().isy().hah().goy();
        int n = this.hdr.length;
        for (int i = 0; i < n; ++i) {
            boolean bl = this.aaa(cnw2, this.hdr[i]);
            if (!bl) continue;
            return true;
        }
        this.anw(this.hdr[0]);
        return false;
    }

    @Override
    protected void aaa(axn axn2) {
        super.aaa(axn2);
        aye aye2 = (aye)axn2;
        int[] nArray = new int[this.hdr.length];
        System.arraycopy(this.hdr, 0, nArray, 0, this.hdr.length);
        aye2.aak(nArray);
    }

    @Override
    protected void anv(int n) {
        switch (this.cfp()) {
            case 5: {
                switch (n) {
                    case 6: 
                    case 7: {
                        this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_WRONG_POSTURE_MODE;
                        this.hcg = new nlg[2];
                        this.hcg[0] = this.anx(this.hdr[0]);
                        this.hcg[1] = this.anx(this.hdr[1]);
                        return;
                    }
                }
            }
        }
        super.anv(n);
    }

    private nmc anx(int n) {
        switch (n) {
            case 6: {
                return new nmc("standing");
            }
            case 7: {
                return new nmc("swimming");
            }
        }
        return new nmc("in '" + SFObjectStateConstants.bgc(n) + "'");
    }
}

