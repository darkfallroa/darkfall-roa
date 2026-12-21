// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.SFWebGateRequestOwner;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;

public class ekk
extends ehj {
    public ekk(ehn ehn2) {
        super(ehn2);
        this.abky = this.abkz;
    }

    @Override
    public void eck() {
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        this.kka().aaa(String.valueOf(SFWebGateJournalRequest.MenuHarvester.ordinal()), SFWebGateRequestOwner.JOURNAL.Value, this.kkb(), this.kkc(), this.knu().abob.klf());
        boolean bl = this.knv().kkx();
        if (!bl) {
            this.kka().aua("/../static/gamebrowser/xsl/journal_start_page");
        }
    }

    @Override
    protected void kiy() {
        ebs.atq(this.knv().kkz());
        this.MessageDelegator.aoi(this.getGUID());
    }
}

