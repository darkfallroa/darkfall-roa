// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashSet;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;

public class cyx
extends cgf {
    private SFGUID svg = null;
    private HashSet suy = new HashSet();
    private SFGUID nkl = null;
    private final cyy svh;

    public cyx(cyy cyy2) {
        this.svh = cyy2;
    }

    public void cqz() {
        this.hvd();
    }

    public void cqy() {
        this.hvc();
    }

    public void bmc(int n) {
        assert (n > 0);
        this.suy.add(n);
    }

    public boolean bmd(int n) {
        return this.suy.remove(n);
    }

    public void hva() {
        this.suy.clear();
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 5636: {
                this.aab((gdw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 512: {
                this.aaa((mtm)sFResponseBase);
                break;
            }
            case 513: {
                this.aaa((msv)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.hvc();
    }

    private void aaa(mtm mtm2) {
        assert (mtm2.ple != null);
        if (mtm2.ple == null) {
            return;
        }
        this.svg = mtm2.ple;
    }

    private void aaa(msv msv2) {
        if (this.suy.isEmpty() || this.suy.contains(msv2.bnex)) {
            gdv gdv2 = (gdv)this.MessageDelegator.aap(5635, this.getGUID(), msv2.bnew);
            gdv2.aiwq = 1;
            gdv2.blt(msv2.bnex);
            this.MessageDelegator.abd(gdv2);
        }
    }

    private void aab(gdw gdw2) {
        if (this.svg == null) {
            return;
        }
        if (this.svh == null) {
            return;
        }
        if (gdw2.nla != null) {
            this.svh.aar(gdw2.hqo(), gdw2.nla);
        }
    }

    private void hvc() {
        if (this.svg == null) {
            return;
        }
        mmd mmd2 = (mmd)this.MessageDelegator.aae(515);
        mmd2.dst(2);
        mmd2.blu(this.getGUID());
        mmd2.bjk(false);
        mmd2.avf(false);
        mmd2.bll(this.svg);
        mmd2.apw(this.nkl);
        mmd2.dsu(1);
        this.MessageDelegator.aaa(mmd2);
    }

    private void hvd() {
        if (this.svg != null) {
            return;
        }
        mmd mmd2 = (mmd)this.MessageDelegator.aae(515);
        mmd2.ayg(true);
        mmd2.dst(1);
        mmd2.blu(this.getGUID());
        mmd2.apw(this.nkl);
        mmd2.dsu(1);
        this.MessageDelegator.aaa(mmd2);
    }
}

