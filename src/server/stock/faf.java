// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class faf
extends kkg {
    private int[] fTv = null;

    public faf() {
        this.kXG = SFConstraintConstants$ConstraintTypes.OBJECT_STATE_MULTI_VALUE_CONSTRAINT;
    }

    public int[] aLB() {
        return this.fTv;
    }

    public void w(int[] nArray) {
        this.fTv = nArray;
    }

    @Override
    protected boolean o() {
        assert (this.fTv != null);
        this.bG = null;
        this.bH = null;
        keb keb2 = this.ezX.aty().bWI().iH().LI();
        int n2 = this.fTv.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            boolean bl2 = this.b(keb2, this.fTv[i2]);
            if (!bl2) continue;
            return true;
        }
        this.sk(this.fTv[0]);
        return false;
    }

    @Override
    protected boolean aLC() {
        assert (this.fTv != null);
        this.bG = null;
        this.bH = null;
        keb keb2 = this.ezX.aty().bWI().iH().LI();
        int n2 = this.fTv.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            boolean bl2 = this.a(keb2, this.fTv[i2]);
            if (!bl2) continue;
            return true;
        }
        this.Hr(this.fTv[0]);
        return false;
    }

    @Override
    protected void a(lfn lfn2) {
        super.a(lfn2);
        faf faf2 = (faf)lfn2;
        int[] nArray = new int[this.fTv.length];
        System.arraycopy(this.fTv, 0, nArray, 0, this.fTv.length);
        faf2.w(nArray);
    }

    @Override
    protected void sk(int n2) {
        switch (this.ll()) {
            case 5: {
                switch (n2) {
                    case 6: 
                    case 7: {
                        this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_WRONG_POSTURE_MODE;
                        this.bH = new hbe[2];
                        this.bH[0] = this.sl(this.fTv[0]);
                        this.bH[1] = this.sl(this.fTv[1]);
                        return;
                    }
                }
            }
        }
        super.sk(n2);
    }

    private fsj sl(int n2) {
        switch (n2) {
            case 6: {
                return new fsj("standing");
            }
            case 7: {
                return new fsj("swimming");
            }
        }
        return new fsj("in '" + bwm.jQ(n2) + "'");
    }
}

