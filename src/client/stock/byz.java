// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class byz
extends cgf {
    protected static nhw abk = new nhw("GuiTest");
    private final String ntr;
    private final SFGUID nts;
    private final SFInventoryConstants$InventoryType ntt;
    private final SFGUID ntu;
    private final SFInventoryConstants$InventoryType ntv;

    public byz(String string, SFGUID sFGUID, SFGUID sFGUID2, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType, SFGUID sFGUID3, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType2) {
        this.ntr = string;
        this.setGUID(sFGUID);
        this.nts = sFGUID3;
        this.ntt = sFInventoryConstants$InventoryType2;
        this.ntu = sFGUID2;
        this.ntv = sFInventoryConstants$InventoryType;
    }

    public final void ffo() {
        gug gug2 = (gug)this.MessageDelegator.aap(9985, this.GUID, net.bpct);
        gug2.odg = this.nts;
        gug2.gpb = this.ntu;
        gug2.ajwr = this.GUID;
        gug2.grv = this.ntt;
        gug2.ajws = this.ntv;
        gug2.ogu = new nly(this.ntr);
        this.MessageDelegator.abd(gug2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase instanceof geo) {
            this.aab((geo)sFMessageBase);
            return;
        }
        if (sFMessageBase instanceof fvm) {
            this.aaa((fvm)sFMessageBase);
            return;
        }
        super.receiveMessage(sFMessageBase);
    }

    private void aab(geo geo2) {
        assert (nfe.ahn(geo2));
    }

    private void aaa(fvm fvm2) {
        fvn fvn2 = (fvn)this.MessageDelegator.aap(7945, this.GUID, fvm2.aej());
        fvn2.gpb = this.ntu;
        fvn2.aihm = 100.0f;
        fvn2.aihn = 90.0f;
        fvn2.aihl = new HashMap();
        this.MessageDelegator.abd(fvn2);
    }
}

