// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class cio
extends cgf {
    private cip pja;
    private hdq pjb = null;
    private Map pjc = ner.rzk();

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 12057: {
                this.aaa((hdq)sFMessageBase);
                break;
            }
            case 521: {
                this.aaa((gpc)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    private void aaa(gpc gpc2) {
        gpd gpd2 = (gpd)this.MessageDelegator.aap(522, this.getGUID(), gpc2.aej());
        this.MessageDelegator.aab(gpc2, gpd2);
        switch (gpc2.aft) {
            case 1: {
                if (gpc2.dhk == null) {
                    gpd2.agn = 4;
                    break;
                }
                if (this.pjc.containsKey(gpc2.dhk)) {
                    gpd2.agn = 1;
                    break;
                }
                this.pjc.put(gpc2.dhk, gpc2.aej());
                this.aaa(gpd2);
                break;
            }
            case 2: {
                if (gpc2.dhk == null) {
                    gpd2.agn = 4;
                    break;
                }
                if (!this.pjc.containsKey(gpc2.dhk)) {
                    gpd2.agn = 2;
                    break;
                }
                this.pjc.remove(gpc2.dhk);
                gpd2.agn = 5;
                break;
            }
            default: {
                gpd2.agn = 3;
            }
        }
        this.MessageDelegator.abd(gpd2);
    }

    private void aaa(gpd gpd2) {
        gpd2.agn = 5;
        if (this.pjb == null) {
            gpd2.ajnn = false;
            gpd2.ezw = false;
        } else {
            gpd2.ajnn = this.pjb.ezt;
            gpd2.ezw = this.pjb.ezw;
        }
    }

    private void aaa(hdq hdq2) {
        this.pjb = hdq2;
        if (!this.pjb.ezt) {
            this.fzj();
            this.fzl();
            return;
        }
        this.fzj();
        this.fzk();
        assert (this.pja != null);
        this.pja.aeb(hdq2.ezu);
        this.pja.aec(hdq2.ezv);
        this.pja.fzp();
        if (this.pjb.ezw) {
            this.pja.fzo();
        } else {
            this.pja.fzr();
        }
    }

    private void fzj() {
        if (!this.pjc.isEmpty()) {
            for (Map.Entry entry : this.pjc.entrySet()) {
                gpd gpd2 = (gpd)this.MessageDelegator.aap(522, this.getGUID(), (SFGUID)entry.getValue());
                gpd2.dhk = (SFGUID)entry.getKey();
                this.aaa(gpd2);
                this.MessageDelegator.abd(gpd2);
            }
        }
    }

    private void fzk() {
        if (this.pja != null) {
            return;
        }
        this.pja = new cip();
        this.pja.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.pja);
    }

    private void fzl() {
        if (this.pja == null) {
            return;
        }
        this.MessageDelegator.aoi(this.pja.getGUID());
        this.pja = null;
    }
}

