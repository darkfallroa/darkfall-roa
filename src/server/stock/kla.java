// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;

public class kla
extends hwv {
    private static final int kzs = 0;
    protected static final int Iw = 1;
    protected static final int dwr = 0;
    private static final ezp[] eH = new ezp[0];
    public static final ahr kzt = new ahr(kla.class, hwv.iDE, "ChatProxyForInput", eH, null);
    private static final aan[] kzu = new aan[]{new aan("key", SFChatCommandParameter$TYPE.STRING, false, eab.ePQ), new aan("command", SFChatCommandParameter$TYPE.STRING, true, eab.ePR)};
    private final aps kzv = new ioz(this);
    private boolean Initialized;

    public kla() {
        super(kzt);
    }

    @Override
    protected final void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.aD(true);
    }

    @Override
    protected final void B() {
        assert (this.Initialized);
        this.aD(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected final void a(int n2, Object[] objectArray, String string) {
        switch (n2) {
            case 0: {
                String string2 = (String)objectArray[0];
                String string3 = objectArray.length > 1 ? (String)objectArray[1] : null;
                this.fq.kyU.l(hea.a(this.fq.kyT, string2, string3));
                return;
            }
        }
        super.a(n2, objectArray, string);
    }

    @Override
    protected void b(int n2, Object object) {
        super.b(n2, object);
    }

    private void aD(boolean bl2) {
        this.fq.dIH.a(bl2, byr.class, this.kzv);
        if (bl2) {
            this.a(SFPlayerAccessLevelType.PLAYER, 0, "bind", eab.ePP, kzu);
        } else {
            this.byv();
        }
    }
}

