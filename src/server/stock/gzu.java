// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.hid.action.SFActionCategory;
import spenefett.hid.util.SFHIDActionType;
import spenefett.hid.util.SFHIDInterfaceMode;
import spenefett.hid.util.SFMainWindowState;
import spenefett.util.SFGameTime;
import spenefett.util.SFRectangle;
import spenefett.util.jni.SFJNStub;

public class gzu
extends esw
implements ap,
bha,
lct {
    public static final boolean bX = true;
    private static gzu hPy;
    public final guk LO;
    public final lxe hPz;
    public final hhy hPA;
    public final cpj hPB;
    public final afo hPC;
    private jgy hPD;
    private dnb hPE = null;
    private SFHIDInterfaceMode hPF = SFHIDInterfaceMode.DISABLED;
    private wh hPG;

    public static final gzu bmC() {
        return hPy;
    }

    public gzu() {
        assert (hPy == null);
        hPy = this;
        SFJNStub.setNewInputMethod(true);
        this.LO = new guk();
        this.hPz = new lxe();
        this.hPA = new hhy();
        this.hPB = new cpj();
        this.hPC = new afo();
        this.hPD = new jgy();
    }

    @Override
    public void initialize() {
        super.initialize();
        this.LO.setGUID(bvd.cXG);
        this.MessageDelegator.a(this.LO);
        this.hPz.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.hPz);
        this.hPA.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.hPA);
        this.hPB.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.hPB);
        this.hPC.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.hPC);
        this.hPD.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.hPD);
        this.bmG();
        this.bmH();
        this.LO.bjJ();
        this.hPA.bjJ();
        jdo jdo2 = (jdo)this.MessageDelegator.a(11011, this.getGUID(), bvd.cUM);
        this.MessageDelegator.d(jdo2);
    }

    @Override
    public void cleanUp() {
        this.MessageDelegator.bv(this.LO.getGUID());
        this.MessageDelegator.bv(this.hPz.getGUID());
        this.MessageDelegator.bv(this.hPA.getGUID());
        this.MessageDelegator.bv(this.hPB.getGUID());
        this.MessageDelegator.bv(this.hPC.getGUID());
        this.MessageDelegator.bv(this.hPD.getGUID());
        super.cleanUp();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11012: {
                this.b((bqw)sFMessageBase);
                break;
            }
            case 2574: {
                this.b((cxh)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.LO.tick(sFGameTime);
        if (this.hPE == null) {
            this.hPE = new dnb();
            this.hPE.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.hPE);
        }
        this.hPD.tick(sFGameTime);
    }

    private final void b(bqw bqw2) {
        if (bqw2.bmf != null) {
            fdi fdi2 = (fdi)this.MessageDelegator.a(2566, this.getGUID(), bvd.cUM);
            this.MessageDelegator.d(fdi2);
        } else {
            jdo jdo2 = (jdo)this.MessageDelegator.a(11011, this.getGUID(), bvd.cUM);
            this.MessageDelegator.d(jdo2);
        }
    }

    private final void b(cxh cxh2) {
        if (cxh2.dCw) {
            this.a(SFHIDInterfaceMode.GUI_MODE);
        } else {
            this.a(SFHIDInterfaceMode.DISABLED);
        }
    }

    public final SFHIDInterfaceMode bmD() {
        return this.hPF;
    }

    public final void a(SFHIDInterfaceMode sFHIDInterfaceMode) {
        if (this.hPF == sFHIDInterfaceMode) {
            return;
        }
        this.hPF = sFHIDInterfaceMode;
        this.LO.bjJ();
        this.hPA.bjJ();
    }

    public final void bmE() {
        this.LO.bjI();
        this.hPA.bjI();
    }

    public final void bmF() {
        this.LO.bjI();
        this.hPA.bjI();
    }

    public final void a(SFMainWindowState sFMainWindowState, SFMainWindowState sFMainWindowState2) {
    }

    public final void a(SFRectangle sFRectangle, SFRectangle sFRectangle2) {
        this.LO.bjH();
    }

    public final void a(char c2, int n2) {
    }

    public final void br(int n2, int n3) {
    }

    public final void bs(int n2, int n3) {
    }

    public final void h(int n2, int n3, int n4, int n5) {
    }

    public final void i(int n2, int n3, int n4, int n5) {
    }

    public final void f(int n2, int n3, int n4) {
        switch (this.bmD()) {
            case DISABLED: {
                break;
            }
            case BINDING_MODE: 
            case CHAT_MODE: 
            case GAME_MODE: {
                break;
            }
            case GUI_MODE: {
                this.LO.f(n2, n3, n4);
            }
        }
    }

    public final void r(int n2, int n3, int n4) {
    }

    public final void s(int n2, int n3, int n4) {
    }

    public final void j(int n2, int n3, int n4, int n5) {
    }

    @Override
    public void a(ffb ffb2, boolean bl2) {
        if (ffb2 == this.hPG && bl2) {
            switch (this.bmD()) {
                case GAME_MODE: {
                    this.a(SFHIDInterfaceMode.GUI_MODE);
                    break;
                }
                case GUI_MODE: {
                    this.a(SFHIDInterfaceMode.GAME_MODE);
                }
            }
        }
    }

    @Override
    public void a(gai gai2, float f2) {
    }

    private void bmG() {
        this.hPG = new ffb(SFActionCategory.CATEGORY_GUI, SFHIDActionType.TOGGLE_GUI_MODE.toString(), this);
        this.hPC.a(this.hPG);
    }

    private void bmH() {
        this.hPB.b(this.hPG.ID, "Keyboard ESCAPE");
    }
}

