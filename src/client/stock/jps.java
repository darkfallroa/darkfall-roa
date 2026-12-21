// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.airesponse.SFAIResponseBase;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jps
implements bbb {
    private final bbc avjq;
    private final SFGUID avjr;
    private final SFGUID avjs;
    private int kvh;
    private ivd avjt;
    private final SFGuiManagerDarkfall avju;

    public jps(SFGuiManagerDarkfall sFGuiManagerDarkfall, SFGUID sFGUID) {
        this.avjs = sFGUID;
        this.avju = sFGuiManagerDarkfall;
        this.avjq = new bbc(this);
        this.avjq.ckr();
        this.avjr = this.avjq.getMessageDelegator().kbu();
        dun dun2 = new dun();
        dun2.abi(new int[]{10400});
        dun2.aac(this.avjq.getMessageDelegator());
        dun2.bdd(this.avjq.getGUID());
        dun2.setGUID(this.avjr);
        hfo hfo2 = (hfo)this.avjq.getMessageDelegator().aap(8193, this.avjq.getGUID(), this.avjs);
        hfo2.akmv = dun2;
        this.avjq.getMessageDelegator().abd(hfo2);
    }

    public void dispose() {
        hfs hfs2 = (hfs)this.avjq.getMessageDelegator().aap(8194, this.avjq.getGUID(), this.avjs);
        hfs2.jih = this.avjr;
        this.avjq.getMessageDelegator().abd(hfs2);
        this.avjq.cks();
    }

    private void aaa(hfq hfq2) {
        if (hfq2.gqd instanceof afx) {
            this.atu(((afx)hfq2.gqd).aop());
        }
    }

    private void aaa(hfr hfr2) {
        if (hfr2.caq == null) {
            return;
        }
        if (hfr2.caq.length < 1) {
            return;
        }
        if (hfr2.caq[0] == null) {
            return;
        }
        if (hfr2.caq[0].getType() != 10400) {
            return;
        }
        this.atu(((afx)hfr2.caq[0]).aop());
    }

    private void atu(int n) {
        if (n == this.kvh) {
            return;
        }
        this.kvh = n;
        if (this.kvh == 0) {
            if (this.avjt != null) {
                this.avjt.ous();
                this.avjt = null;
            }
        } else {
            if (this.avjt == null) {
                this.avjt = new ivd(this.avju.mkz(), "Power Bar", SFPoint.ZERO, SFSize.btwg);
                this.avju.mkz().anux.aal(this.avjt);
            }
            this.avjt.cga(this.kvh);
        }
    }

    @Override
    public boolean aaa(SFAIResponseBase sFAIResponseBase) {
        return false;
    }

    @Override
    public boolean aai(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 8195: {
                this.aaa((hfq)sFMessageBase);
                return true;
            }
            case 8196: {
                this.aaa((hfr)sFMessageBase);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean aaa(SFMiddlewareMessage sFMiddlewareMessage) {
        return false;
    }

    @Override
    public boolean aaa(SFRenderResponseBase sFRenderResponseBase) {
        return false;
    }

    @Override
    public boolean aaa(SFResourceResponseBase sFResourceResponseBase) {
        return false;
    }

    @Override
    public boolean aaa(SFResponseBase sFResponseBase) {
        return false;
    }
}

