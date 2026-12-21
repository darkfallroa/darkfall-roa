// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class dyf
implements dxe {
    private dxg aakm = null;

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 13569: {
                this.aaa((ggz)sFMessageBase);
                break;
            }
            default: {
                nhv.aav(5, "SFPermissionManager", "receiveMessage() Unhandled message received from " + String.valueOf(sFMessageBase.aej()) + ": " + sFMessageBase.getClass().getName());
                return;
            }
        }
    }

    public SFMessageBase aaa(SFMessageBase sFMessageBase, boolean bl) {
        if (bl) {
            if (this.abw(sFMessageBase)) {
                return sFMessageBase;
            }
            return null;
        }
        if (this.abv(sFMessageBase)) {
            return sFMessageBase;
        }
        return null;
    }

    private boolean abv(SFMessageBase sFMessageBase) {
        return true;
    }

    private boolean abw(SFMessageBase sFMessageBase) {
        return true;
    }

    public boolean aaa(SFGUID sFGUID, List list) {
        return true;
    }

    public boolean aaa(SFGUID sFGUID, SFGUID sFGUID2, List list) {
        return true;
    }

    public boolean aaa(SFGUID sFGUID, SFGUID sFGUID2, int n, int n2) {
        return true;
    }

    private void aaa(ggz ggz2) {
        boolean bl = true;
        gha gha2 = (gha)this.aakm.aap(13570, this.aakm.getGUID(), ggz2.aej());
        gha2.axv(bl);
        this.aakm.abd(gha2);
    }

    @Override
    public SFMessageBase aaf(SFMessageBase sFMessageBase) {
        return sFMessageBase;
    }

    @Override
    public SFMessageBase aag(SFMessageBase sFMessageBase) {
        return sFMessageBase;
    }

    @Override
    public boolean aab(SFObject sFObject) {
        return true;
    }

    @Override
    public void aac(SFObject sFObject) {
    }

    @Override
    public void aad(SFObject sFObject) {
    }

    @Override
    public boolean aae(SFObject sFObject) {
        return true;
    }

    @Override
    public void aab(dxg dxg2) {
        this.aakm = dxg2;
    }
}

