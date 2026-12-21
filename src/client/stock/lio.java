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

public class lio
extends cgf
implements cgj,
liu,
liv {
    public static final boolean bceh = true;
    private static lio bcei;
    public final ljd bcej;
    public final lis bcek;
    public final lko bcel;
    public final lja bcem;
    public final liw bcen;
    private lim bceo;
    private lil bcep = null;
    private SFHIDInterfaceMode bceq = SFHIDInterfaceMode.DISABLED;
    private lix bcer;

    public static final lio pzf() {
        return bcei;
    }

    public lio() {
        assert (bcei == null);
        bcei = this;
        SFJNStub.setNewInputMethod(true);
        this.bcej = new ljd();
        this.bcek = new lis();
        this.bcel = new lko();
        this.bcem = new lja();
        this.bcen = new liw();
        this.bceo = new lim();
    }

    @Override
    public void initialize() {
        super.initialize();
        this.bcej.setGUID(net.bpcs);
        this.MessageDelegator.aaa(this.bcej);
        this.bcek.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.bcek);
        this.bcel.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.bcel);
        this.bcem.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.bcem);
        this.bcen.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.bcen);
        this.bceo.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.bceo);
        this.pzj();
        this.pzk();
        this.bcej.pzz();
        this.bcel.qet();
        gwg gwg2 = (gwg)this.MessageDelegator.aap(11011, this.getGUID(), net.bowd);
        this.MessageDelegator.abc(gwg2);
    }

    @Override
    public void cleanUp() {
        this.MessageDelegator.aoi(this.bcej.getGUID());
        this.MessageDelegator.aoi(this.bcek.getGUID());
        this.MessageDelegator.aoi(this.bcel.getGUID());
        this.MessageDelegator.aoi(this.bcem.getGUID());
        this.MessageDelegator.aoi(this.bcen.getGUID());
        this.MessageDelegator.aoi(this.bceo.getGUID());
        super.cleanUp();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11012: {
                this.aac((gwh)sFMessageBase);
                break;
            }
            case 2574: {
                this.aac((fpz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.bcej.tick(sFGameTime);
        if (this.bcep == null) {
            this.bcep = new lil();
            this.bcep.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.bcep);
        }
        this.bceo.tick(sFGameTime);
    }

    private final void aac(gwh gwh2) {
        if (gwh2.jto != null) {
            fpr fpr2 = (fpr)this.MessageDelegator.aap(2566, this.getGUID(), net.bowd);
            this.MessageDelegator.abc(fpr2);
        } else {
            gwg gwg2 = (gwg)this.MessageDelegator.aap(11011, this.getGUID(), net.bowd);
            this.MessageDelegator.abc(gwg2);
        }
    }

    private final void aac(fpz fpz2) {
        if (fpz2.qsi) {
            this.aaa(SFHIDInterfaceMode.GUI_MODE);
        } else {
            this.aaa(SFHIDInterfaceMode.DISABLED);
        }
    }

    public final SFHIDInterfaceMode pzg() {
        return this.bceq;
    }

    public final void aaa(SFHIDInterfaceMode sFHIDInterfaceMode) {
        if (this.bceq == sFHIDInterfaceMode) {
            return;
        }
        this.bceq = sFHIDInterfaceMode;
        this.bcej.pzz();
        this.bcel.qet();
    }

    public final void pzh() {
        this.bcej.pzy();
        this.bcel.qeu();
    }

    public final void pzi() {
        this.bcej.pzy();
        this.bcel.qeu();
    }

    public final void aaa(SFMainWindowState sFMainWindowState, SFMainWindowState sFMainWindowState2) {
    }

    public final void aaa(SFRectangle sFRectangle, SFRectangle sFRectangle2) {
        this.bcej.pzx();
    }

    public final void aab(char c, int n) {
    }

    public final void ais(int n, int n2) {
    }

    public final void ait(int n, int n2) {
    }

    public final void aaq(int n, int n2, int n3, int n4) {
    }

    public final void aar(int n, int n2, int n3, int n4) {
    }

    public final void aaz(int n, int n2, int n3) {
        switch (this.pzg()) {
            case DISABLED: {
                break;
            }
            case BINDING_MODE: 
            case CHAT_MODE: 
            case GAME_MODE: {
                break;
            }
            case GUI_MODE: {
                this.bcej.abc(n, n2, n3);
            }
        }
    }

    public final void aba(int n, int n2, int n3) {
    }

    public final void abb(int n, int n2, int n3) {
    }

    public final void aas(int n, int n2, int n3, int n4) {
    }

    @Override
    public void aaa(liy liy2, boolean bl) {
        if (liy2 == this.bcer && bl) {
            switch (this.pzg()) {
                case GAME_MODE: {
                    this.aaa(SFHIDInterfaceMode.GUI_MODE);
                    break;
                }
                case GUI_MODE: {
                    this.aaa(SFHIDInterfaceMode.GAME_MODE);
                }
            }
        }
    }

    @Override
    public void aaa(lit lit2, float f) {
    }

    private void pzj() {
        this.bcer = new liy(SFActionCategory.CATEGORY_GUI, SFHIDActionType.TOGGLE_GUI_MODE.toString(), this);
        this.bcen.aaa(this.bcer);
    }

    private void pzk() {
        this.bcem.aab(this.bcer.bcff, "Keyboard ESCAPE");
    }
}

