// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class ipk
extends esw {
    protected static aej aP = new aej("GuiTest");
    private final String Name;
    private final SFGUID jbq;
    private final SFInventoryConstants$InventoryType jbr;
    private final SFGUID Mc;
    private final SFInventoryConstants$InventoryType add;

    public ipk(String string, SFGUID sFGUID, SFGUID sFGUID2, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType, SFGUID sFGUID3, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType2) {
        this.Name = string;
        this.setGUID(sFGUID);
        this.jbq = sFGUID3;
        this.jbr = sFInventoryConstants$InventoryType2;
        this.Mc = sFGUID2;
        this.add = sFInventoryConstants$InventoryType;
    }

    public final void activate() {
        fwo fwo2 = (fwo)this.MessageDelegator.a(9985, this.GUID, bvd.cXH);
        fwo2.aNO = this.jbq;
        fwo2.Mc = this.Mc;
        fwo2.gWc = this.GUID;
        fwo2.gWe = this.jbr;
        fwo2.gWd = this.add;
        fwo2.adf = new lns(this.Name);
        this.MessageDelegator.w(fwo2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase instanceof baj) {
            this.b((baj)sFMessageBase);
            return;
        }
        if (sFMessageBase instanceof cnm) {
            this.b((cnm)sFMessageBase);
            return;
        }
        super.receiveMessage(sFMessageBase);
    }

    private void b(baj baj2) {
        assert (kax.bz(baj2));
    }

    private void b(cnm cnm2) {
        ivz ivz2 = (ivz)this.MessageDelegator.a(7945, this.GUID, cnm2.cC());
        ivz2.Mc = this.Mc;
        ivz2.jjP = 100.0f;
        ivz2.jjQ = 90.0f;
        ivz2.jjO = new HashMap();
        this.MessageDelegator.w(ivz2);
    }
}

