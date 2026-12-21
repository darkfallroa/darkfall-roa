// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.math.BigDecimal;
import spenefett.gamelogic.framework.clientcontrol.market.SFMarketConstants$OrderLength;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jgy
extends jhb {
    private int akmg;

    public jgy(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, ndk ndk2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, 1, ndk2);
    }

    @Override
    protected final SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }

    @Override
    protected void aaa(ipi ipi2, int n) {
        if (!this.Initialized) {
            this.bal(true);
            this.Initialized = true;
        }
        this.akmg = ipi2.arip.Type;
        super.aaa(ipi2, n);
    }

    @Override
    protected void nwg() {
        if (this.akmg == 0) {
            return;
        }
        super.nwg();
    }

    @Override
    public void nwh() {
        String string = SFGamelogicInfo.sby().dxj(this.akmg).getNameUtterance().fjh();
        boolean bl = this.atwl.equals((Object)SFMarketConstants$OrderLength.INSTANT);
        if (bl && this.atvo == null) {
            axfu.bro("InstantItem is null");
            return;
        }
        this.atsq = this.lyt().aaa(bl ? "Buy Now" : "Create Buy Order", "You are about to " + (this.atwl.equals((Object)SFMarketConstants$OrderLength.INSTANT) ? "buy " : "create a buy order for ") + (int)this.atul.pvh().oub() + " " + string + " For " + this.atwg.pvh().oub() + " Gold!", new kuw[]{atvl, atvm}, null, atvl, atvm, this.atvn);
    }

    @Override
    public boolean nwi() {
        if (this.akmg == 0 || this.atwl == null) {
            return false;
        }
        if (this.atwl.equals((Object)SFMarketConstants$OrderLength.INSTANT)) {
            if (this.atvo == null) {
                axfu.bro("InstantItem is null");
                return false;
            }
            this.atvo.dbn((int)this.atul.pvh().oub());
            this.lyt().mfz().aoft.aaa(this.atvo.nux(), this.atvo.nwm(), new BigDecimal(this.atwg.pvh().oub()));
            return true;
        }
        this.lyt().mfz().aoft.aaa(this.akmg, this.atwl.getHours(), String.valueOf(this.atwg.pvh().oub()), new String[]{SFGamelogicInfo.sby().dww(this.akmg)}, (int)this.atul.pvh().oub());
        return true;
    }

    @Override
    public boolean aab(SFComponent sFComponent) {
        if (sFComponent != null && sFComponent instanceof ipi) {
            ipi ipi2 = (ipi)sFComponent;
            return SFResourceConstants.bun(ipi2.arip.Type);
        }
        return false;
    }

    @Override
    public void mot() {
    }

    @Override
    public void mou() {
    }
}

