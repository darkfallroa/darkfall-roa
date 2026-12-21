// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.hid.action.SFActionCategory;
import spenefett.util.SFGameTime;

public class jgy
extends hmr
implements ap,
bha {
    private boolean jzy = false;

    @Override
    public void initialize() {
        super.initialize();
        this.i(hsj.bvF().awh());
        this.hIb.hPB.b("a_Run_Forward", "Keyboard W");
        this.hIb.hPB.b("a_Run_Backward", "Keyboard S");
        this.hIb.hPB.b("a_Run_Left", "Keyboard A");
        this.hIb.hPB.b("a_Run_Right", "Keyboard D");
        this.hIb.hPB.b("a_Crouch", "Keyboard C");
        this.hIb.hPB.b("a_Walk", "Keyboard LCONTROL");
        this.hIb.hPB.b("a_Sprint", "Keyboard LSHIFT");
        this.hIb.hPB.b("a_Jump", "Keyboard SPACE");
        this.hIb.hPB.b("a_Rotate_Along_X_Axis", "Mouse X-Axis");
        this.hIb.hPB.b("a_Rotate_Along_Y_Axis", "Mouse Y-Axis");
        this.hIb.hPB.b("a_Rotate_Along_Z_Axis", "Mouse Z-Axis");
    }

    private void i(fcv fcv2) {
        fcv fcv3 = hsj.bvF().d(fcv2);
        while (fcv3 != null) {
            wh wh2;
            if (((fdk)fcv3).aNk()) {
                wh2 = new ffb(SFActionCategory.CATEGORY_GAME, fcv3.getName(), this);
                this.hIb.hPC.a(wh2);
            } else {
                wh2 = new gai(SFActionCategory.CATEGORY_GAME, fcv3.getName(), this);
                this.hIb.hPC.a(wh2);
            }
            this.i(fcv3);
            fcv3 = hsj.bvF().e(fcv3);
        }
    }

    @Override
    public void a(ffb ffb2, boolean bl2) {
        int n2 = hsj.bvF().getType(ffb2.ID);
        if (n2 != -1) {
            lae lae2 = (lae)this.MessageDelegator.a(2818, this.getGUID(), bvd.cWW);
            lae2.kSO = bl2;
            lae2.mL = n2;
            this.MessageDelegator.d(lae2);
            this.jzy = true;
        }
    }

    @Override
    public void a(gai gai2, float f2) {
        int n2 = hsj.bvF().getType(gai2.ID);
        if (n2 != -1) {
            pw pw2 = (pw)this.MessageDelegator.a(2817, this.getGUID(), bvd.cWW);
            pw2.mL = n2;
            pw2.KQ = f2;
            this.MessageDelegator.d(pw2);
            this.jzy = true;
        }
    }

    @Override
    public void tick(SFGameTime sFGameTime) {
        if (!this.jzy) {
            return;
        }
        this.jzy = false;
        lha lha2 = (lha)this.MessageDelegator.a(2820, this.getGUID(), bvd.cWW);
        this.MessageDelegator.d(lha2);
    }
}

