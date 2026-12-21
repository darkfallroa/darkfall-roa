// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class gzb
implements arh {
    private guv bhb = null;

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 13569: {
                this.a((eyv)sFMessageBase);
                break;
            }
            default: {
                dkh.c(5, "SFPermissionManager", "receiveMessage() Unhandled message received from " + sFMessageBase.cC() + ": " + sFMessageBase.getClass().getName());
                return;
            }
        }
    }

    public SFMessageBase a(SFMessageBase sFMessageBase, boolean bl2) {
        if (bl2) {
            if (this.G(sFMessageBase)) {
                return sFMessageBase;
            }
            return null;
        }
        if (this.F(sFMessageBase)) {
            return sFMessageBase;
        }
        return null;
    }

    private boolean F(SFMessageBase sFMessageBase) {
        return true;
    }

    private boolean G(SFMessageBase sFMessageBase) {
        return true;
    }

    public boolean c(SFGUID sFGUID, List list) {
        return true;
    }

    public boolean a(SFGUID sFGUID, SFGUID sFGUID2, List list) {
        return true;
    }

    public boolean a(SFGUID sFGUID, SFGUID sFGUID2, int n2, int n3) {
        return true;
    }

    private void a(eyv eyv2) {
        boolean bl2 = true;
        cel cel2 = (cel)this.bhb.a(13570, this.bhb.getGUID(), eyv2.cC());
        cel2.eo(bl2);
        this.bhb.w(cel2);
    }

    @Override
    public SFMessageBase l(SFMessageBase sFMessageBase) {
        return sFMessageBase;
    }

    @Override
    public SFMessageBase m(SFMessageBase sFMessageBase) {
        return sFMessageBase;
    }

    @Override
    public boolean b(kof kof2) {
        return true;
    }

    @Override
    public void c(kof kof2) {
    }

    @Override
    public void d(kof kof2) {
    }

    @Override
    public boolean e(kof kof2) {
        return true;
    }

    @Override
    public void c(guv guv2) {
        this.bhb = guv2;
    }
}

