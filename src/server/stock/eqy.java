// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class eqy
extends hwv {
    private boolean Initialized = false;
    private SFGUID OB = null;
    private double fxP = -2.0;
    private static final double fxQ = 3.0;

    public eqy() {
        super(new ahr(eqy.class, hwv.iDE, "ChatProxyForEmotes", new ezp[0], null));
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 2321: {
                this.a((lzl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected final void a(int n2, Object[] objectArray, String string) {
        if (this.OB == null) {
            return;
        }
        if (n2 == 0) {
            for (kgp kgp2 : hsj.bwr().values()) {
                if (kgp2.fdK <= 0) continue;
                this.l(new fsj(kgp2.gUW));
            }
            return;
        }
        for (kgp kgp3 : hsj.bwr().values()) {
            if (kgp3.fdK != n2) continue;
            this.rq(kgp3.UL);
            return;
        }
        super.a(n2, objectArray, string);
    }

    @Override
    protected final void B() {
        assert (this.Initialized);
        this.byv();
        super.B();
        this.Initialized = false;
    }

    @Override
    protected final void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        fsj fsj2 = new fsj("lists all emote chatcommands");
        this.a(SFPlayerAccessLevelType.PLAYER, 0, "list_emotes", (hbe)fsj2, new aan[0]);
        fsj2 = new fsj("emote chatcommand");
        for (kgp kgp2 : hsj.bwr().values()) {
            if (kgp2.gUW.equals("war_cry_02_NOT-IN-YET")) continue;
            this.a(SFPlayerAccessLevelType.PLAYER, kgp2.fdK, kgp2.gUW, (hbe)fsj2, new aan[0]);
        }
    }

    private void a(lzl lzl2) {
        if (lzl2.OB == null) {
            return;
        }
        this.OB = lzl2.OB;
    }

    private void rq(int n2) {
        if (this.MessageDelegator.yx().TotalTime < this.fxP + 3.0) {
            return;
        }
        this.fxP = this.MessageDelegator.yx().TotalTime;
        eyq eyq2 = (eyq)this.n(16643, this.OB);
        eyq2.UL = n2;
        this.a(eyq2);
    }
}

