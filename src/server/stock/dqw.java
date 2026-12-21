// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.airesponse.SFAIResponseBase;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class dqw
implements bba {
    private final hw eAF;
    private final SFGUID bcr;
    private final SFGUID gQ;
    private int WH;
    private ixj eAG;
    private final amh eAH;

    public dqw(amh amh2, SFGUID sFGUID) {
        this.gQ = sFGUID;
        this.eAH = amh2;
        this.eAF = new hw(this);
        this.eAF.fA();
        this.bcr = this.eAF.getMessageDelegator().DT();
        fdm fdm2 = new fdm();
        fdm2.x(new int[]{10400});
        fdm2.setMessageDelegator(this.eAF.getMessageDelegator());
        fdm2.gI(this.eAF.getGUID());
        fdm2.setGUID(this.bcr);
        ebv ebv2 = (ebv)this.eAF.getMessageDelegator().a(8193, this.eAF.getGUID(), this.gQ);
        ebv2.fdJ = fdm2;
        this.eAF.getMessageDelegator().w(ebv2);
    }

    public void dispose() {
        cik cik2 = (cik)this.eAF.getMessageDelegator().a(8194, this.eAF.getGUID(), this.gQ);
        cik2.bcr = this.bcr;
        this.eAF.getMessageDelegator().w(cik2);
        this.eAF.fB();
    }

    private void b(cqa cqa2) {
        if (cqa2.dF instanceof biu) {
            this.ct(((biu)cqa2.dF).NS());
        }
    }

    private void b(bii bii2) {
        if (bii2.jZ == null) {
            return;
        }
        if (bii2.jZ.length < 1) {
            return;
        }
        if (bii2.jZ[0] == null) {
            return;
        }
        if (bii2.jZ[0].getType() != 10400) {
            return;
        }
        this.ct(((biu)bii2.jZ[0]).NS());
    }

    private void ct(int n2) {
        if (n2 == this.WH) {
            return;
        }
        this.WH = n2;
        if (this.WH == 0) {
            if (this.eAG != null) {
                this.eAG.remove();
                this.eAG = null;
            }
        } else {
            if (this.eAG == null) {
                this.eAG = new ixj(this.eAH.cM(), "Power Bar", SFPoint.ZERO, SFSize.llm);
                this.eAH.cM().iqK.c(this.eAG);
            }
            this.eAG.setLevel(this.WH);
        }
    }

    @Override
    public boolean a(SFAIResponseBase sFAIResponseBase) {
        return false;
    }

    @Override
    public boolean b(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 8195: {
                this.b((cqa)sFMessageBase);
                return true;
            }
            case 8196: {
                this.b((bii)sFMessageBase);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean a(SFMiddlewareMessage sFMiddlewareMessage) {
        return false;
    }

    @Override
    public boolean a(SFRenderResponseBase sFRenderResponseBase) {
        return false;
    }

    @Override
    public boolean a(SFResourceResponseBase sFResourceResponseBase) {
        return false;
    }

    @Override
    public boolean a(SFResponseBase sFResponseBase) {
        return false;
    }
}

