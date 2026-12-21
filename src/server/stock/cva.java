// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.SFWebGateRequestOwner;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;

public class cva
extends afz {
    public cva(iwb iwb2) {
        super(iwb2);
        this.bbc = this.bbd;
    }

    @Override
    public void b() {
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        this.Dv().a(String.valueOf(SFWebGateJournalRequest.MenuHarvester.ordinal()), SFWebGateRequestOwner.JOURNAL.Value, this.Dw(), this.Dx(), this.bId().eNN.amk());
        boolean bl2 = this.bIe().bxV();
        if (!bl2) {
            this.Dv().bh("/../static/gamebrowser/xsl/journal_start_page");
        }
    }

    @Override
    protected void e() {
        fin.iV(this.bIe().bpk());
        this.MessageDelegator.bv(this.getGUID());
    }
}

