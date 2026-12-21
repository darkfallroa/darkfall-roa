// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.hid.action.SFActionCategory;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class lim
extends liq
implements liu,
liv {
    private boolean bceg = false;

    @Override
    public void initialize() {
        super.initialize();
        this.aab(SFGamelogicInfo.sbu().sgl());
        this.bcev.bcem.aab("a_Run_Forward", "Keyboard W");
        this.bcev.bcem.aab("a_Run_Backward", "Keyboard S");
        this.bcev.bcem.aab("a_Run_Left", "Keyboard A");
        this.bcev.bcem.aab("a_Run_Right", "Keyboard D");
        this.bcev.bcem.aab("a_Crouch", "Keyboard C");
        this.bcev.bcem.aab("a_Walk", "Keyboard LCONTROL");
        this.bcev.bcem.aab("a_Sprint", "Keyboard LSHIFT");
        this.bcev.bcem.aab("a_Jump", "Keyboard SPACE");
        this.bcev.bcem.aab("a_Rotate_Along_X_Axis", "Mouse X-Axis");
        this.bcev.bcem.aab("a_Rotate_Along_Y_Axis", "Mouse Y-Axis");
        this.bcev.bcem.aab("a_Rotate_Along_Z_Axis", "Mouse Z-Axis");
    }

    private void aab(ngx ngx2) {
        ngx ngx3 = SFGamelogicInfo.sbu().aag(ngx2);
        while (ngx3 != null) {
            if (((ned)ngx3).ryy()) {
                var3_3 = new liy(SFActionCategory.CATEGORY_GAME, ngx3.getName(), this);
                this.bcev.bcen.aaa(var3_3);
            } else {
                var3_3 = new lit(SFActionCategory.CATEGORY_GAME, ngx3.getName(), this);
                this.bcev.bcen.aaa(var3_3);
            }
            this.aab(ngx3);
            ngx3 = SFGamelogicInfo.sbu().aah(ngx3);
        }
    }

    @Override
    public void aaa(liy liy2, boolean bl) {
        int n = SFGamelogicInfo.sbu().arm(liy2.bcff);
        if (n != -1) {
            fsk fsk2 = (fsk)this.MessageDelegator.aap(2818, this.getGUID(), net.bpbg);
            fsk2.aicl = bl;
            fsk2.agur = n;
            this.MessageDelegator.abc(fsk2);
            this.bceg = true;
        }
    }

    @Override
    public void aaa(lit lit2, float f) {
        int n = SFGamelogicInfo.sbu().arm(lit2.bcff);
        if (n != -1) {
            fsj fsj2 = (fsj)this.MessageDelegator.aap(2817, this.getGUID(), net.bpbg);
            fsj2.agur = n;
            fsj2.aick = f;
            this.MessageDelegator.abc(fsj2);
            this.bceg = true;
        }
    }

    @Override
    public void tick(SFGameTime sFGameTime) {
        if (!this.bceg) {
            return;
        }
        this.bceg = false;
        fsm fsm2 = (fsm)this.MessageDelegator.aap(2820, this.getGUID(), net.bpbg);
        this.MessageDelegator.abc(fsm2);
    }
}

