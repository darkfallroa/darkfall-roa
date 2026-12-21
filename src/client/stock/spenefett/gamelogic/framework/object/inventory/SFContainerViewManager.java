// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.inventory;

import java.util.Map;
import spenefett.gamelogic.framework.object.inventory.SFContainerViewManager$States;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class SFContainerViewManager
extends cgf
implements cgj {
    private SFContainerViewManager$States ogs = SFContainerViewManager$States.IDLE;
    private SFInventoryConstants$InventoryType ntv = null;
    private cdc ogt = null;
    private SFGUID gpb = null;
    private nlg ogu = null;
    private boolean ogv = false;
    private boolean ogw = false;
    private nhe ogx = null;

    public SFInventoryConstants$InventoryType fle() {
        return this.ntv;
    }

    public void aab(SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType) {
        this.ntv = sFInventoryConstants$InventoryType;
    }

    public cdb fgb() {
        return this.ogt;
    }

    public void aaa(cdc cdc2) {
        this.ogt = cdc2;
    }

    public SFGUID cbp() {
        return this.gpb;
    }

    public void arw(SFGUID sFGUID) {
        this.gpb = sFGUID;
    }

    public nlg flf() {
        return this.ogu;
    }

    public void aae(nlg nlg2) {
        this.ogu = nlg2;
    }

    public boolean flg() {
        return this.ogv;
    }

    public void akn(boolean bl) {
        this.ogv = bl;
    }

    public boolean flh() {
        return this.ogw;
    }

    public void ako(boolean bl) {
        this.ogw = bl;
    }

    @Override
    public final void doTick(SFGameTime sFGameTime) {
        assert (this.ogs == SFContainerViewManager$States.SESSION_INACTIVE);
        this.Active = false;
        this.MessageDelegator.aoi(this.GUID);
    }

    @Override
    public final void initialize() {
        assert (this.ogs == SFContainerViewManager$States.IDLE);
        super.initialize();
        if (this.ogw) {
            this.fll();
            this.ogs = SFContainerViewManager$States.SESSION_ACTIVE;
        }
        this.Active = false;
    }

    public final void bbk(int n) {
        switch (n) {
            case 1: {
                if (this.ogx == null || this.ogx.bthu >= this.MessageDelegator.fcs().TickCount) break;
                this.abh(this.ogx.ahsc, this.ogx.pnz);
                this.ogx.bthu = this.MessageDelegator.fcs().TickCount;
                break;
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7944: {
                this.aab((fvm)sFMessageBase);
                break;
            }
            case 12289: {
                this.aac((geo)sFMessageBase);
                break;
            }
            case 12290: {
                this.aab((geu)sFMessageBase);
                break;
            }
            case 9987: {
                this.aaa((guf)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public final void fli() {
        if (this.ogs != SFContainerViewManager$States.SESSION_ACTIVE) {
            return;
        }
        this.flk();
        this.ogs = SFContainerViewManager$States.SESSION_INACTIVE;
        this.Active = true;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFContainerViewManager: GUID=");
        stringBuilder.append(this.GUID);
        if (this.ogu != null) {
            stringBuilder.append(" '");
            stringBuilder.append(this.ogu.fjh());
            stringBuilder.append("'");
        }
        return stringBuilder.toString();
    }

    private float flj() {
        ceh ceh2 = this.ogt.ary(this.gpb);
        if (ceh2 == null) {
            return 0.0f;
        }
        if (ceh2 instanceof cco) {
            return ((cco)ceh2).god;
        }
        return ((cdi)ceh2).cat();
    }

    private void aab(fvm fvm2) {
        assert (this.Initialized);
        assert (this.gpb != null);
        Map map2 = null;
        map2 = this.ogv ? this.ogt.fmi().aaj(this.gpb, this.ogt.fms()) : this.ogt.fmi().atk(this.gpb);
        fvn fvn2 = (fvn)this.MessageDelegator.aap(7945, this.GUID, fvm2.aej());
        this.MessageDelegator.aab(fvm2, fvn2);
        fvn2.aihl = map2;
        fvn2.gpb = this.gpb;
        fvn2.aihm = this.ogt.fmh();
        fvn2.aihn = this.flj();
        fvn2.aiho = this.fgb().oie.fqr().size();
        this.MessageDelegator.abd(fvn2);
    }

    private void aac(geo geo2) {
        if (geo2.pnz <= 0) {
            return;
        }
        if (geo2.aiph <= 0) {
            return;
        }
        switch (geo2.aiph) {
            case 1: {
                if (this.ogx != null) {
                    return;
                }
                this.ogx = new nhe();
                this.ogx.ahsc = geo2.aej();
                this.ogx.pnz = geo2.pnz;
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aab(geu geu2) {
        if (geu2.aiph <= 0) {
            return;
        }
        switch (geu2.aiph) {
            case 1: {
                if (this.ogx == null) {
                    return;
                }
                this.ogx = null;
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aaa(guf guf2) {
        if (!guf2.aej().equals(net.bpct)) {
            return;
        }
        if (this.ogs == SFContainerViewManager$States.SESSION_ACTIVE) {
            this.fli();
            this.ogt.asl(this.gpb);
        } else {
            nhv.aav(5, "SFContainerViewManager", "handleStorageSessionEndRequestMessage() Session is not active: " + String.valueOf((Object)this.ogs) + ". ContainerItemGUID =" + String.valueOf(this.gpb) + ", GUID = " + String.valueOf(this.GUID));
        }
    }

    private void abh(SFGUID sFGUID, int n) {
        ges ges2 = (ges)this.MessageDelegator.aap(12291, this.GUID, sFGUID);
        ges2.pnz = n;
        this.MessageDelegator.abd(ges2);
    }

    private void flk() {
        assert (this.ogs == SFContainerViewManager$States.SESSION_ACTIVE);
        assert (this.ogt != null);
        assert (this.gpb != null);
        gue gue2 = (gue)this.MessageDelegator.aap(9986, this.GUID, net.bpct);
        gue2.gpb = this.gpb;
        this.MessageDelegator.abd(gue2);
    }

    private void fll() {
        assert (this.ogs == SFContainerViewManager$States.IDLE);
        assert (this.ogt != null);
        assert (this.gpb != null);
        gug gug2 = (gug)this.MessageDelegator.aap(9985, this.GUID, net.bpct);
        gug2.ajwr = this.GUID;
        gug2.odg = this.ogt.getGUID();
        gug2.gpb = this.gpb;
        gug2.ogu = this.ogu;
        gug2.ajws = this.ogt.fmg();
        gug2.grv = this.ntv;
        this.MessageDelegator.abd(gug2);
    }
}

