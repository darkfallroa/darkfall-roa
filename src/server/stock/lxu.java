// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class lxu
extends esw
implements lct {
    private SFGUID wp;
    private List fR;
    private List lBd;
    private List lBe = kvs.cgy();
    private List lBf = kvs.cgy();
    private List lBg = kvs.cgy();
    private boolean vJ = true;
    ewh lBh;
    private boolean cmn;

    public lxu(ewh ewh2) {
        this.lBh = ewh2;
        assert (ewh2 != null);
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    private void crV() {
        int n2;
        int[] nArray = new int[this.lBe.size()];
        for (int i2 = 0; i2 < this.lBe.size(); ++i2) {
            nArray[i2] = (Integer)this.lBe.get(i2);
        }
        int[] nArray2 = new int[this.lBf.size()];
        for (int i3 = 0; i3 < this.lBf.size(); ++i3) {
            nArray2[i3] = (Integer)this.lBf.get(i3);
        }
        float[] fArray = new float[this.lBg.size()];
        for (n2 = 0; n2 < this.lBg.size(); ++n2) {
            fArray[n2] = ((Float)this.lBg.get(n2)).floatValue();
        }
        n2 = this.fR.indexOf(this.lBh.aJu());
        int n3 = n2 - 1;
        if (n2 == 0) {
            n3 = n2 + 1;
        }
        if (n2 == -1) {
            dkh.c(5, this.getClass().getSimpleName(), "setupController() : Problem with keyponts");
            n2 = 1;
            n3 = 0;
        }
        this.wp = this.MessageDelegator.DT();
        gup gup2 = (gup)this.MessageDelegator.ef(2053);
        gup2.xC(109);
        gup2.ba(bvd.cyr);
        gup2.i(this.GUID);
        gup2.fg(this.wp);
        gup2.f(this.fR.toArray(new SFVector3[this.fR.size()]));
        gup2.a(this.lBd.toArray(new jei[this.lBd.size()]));
        gup2.J(nArray);
        gup2.K(nArray2);
        gup2.g(fArray);
        gup2.xD(n3);
        gup2.xE(n2);
        this.MessageDelegator.a(gup2);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.vJ) {
            this.vJ = false;
            this.crV();
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.azW() == 2307) {
            this.a((jos)sFResponseBase);
        } else {
            super.receiveResponse(sFResponseBase);
        }
    }

    private void a(jos jos2) {
        dkh.c(0, this.getClass().getSimpleName(), "handlerAnimatedCameraControllerResponse() : Got it! ID = " + jos2.bTd());
        if (this.cmn) {
            this.lBh.aJt();
        }
    }

    public void w(SFVector3 sFVector3, jei jei2) {
        int n2 = this.fR.indexOf(sFVector3);
        assert (n2 != -1);
        gup gup2 = (gup)this.MessageDelegator.ef(2053);
        gup2.xC(64);
        gup2.ba(bvd.cyr);
        gup2.i(this.GUID);
        gup2.fg(this.wp);
        gup2.xE(n2);
        this.MessageDelegator.a(gup2);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        jwh jwh2 = (jwh)this.MessageDelegator.ef(2057);
        jwh2.FW(2);
        jwh2.ba(bvd.cyr);
        jwh2.i(this.GUID);
        jwh2.fg(this.wp);
        this.MessageDelegator.a(jwh2);
    }

    public void j(List list) {
        this.fR = list;
    }

    public void br(List list) {
        this.lBd = list;
    }

    public void fg(SFGUID sFGUID) {
        this.wp = sFGUID;
    }

    public void bs(List list) {
        this.lBf = list;
    }

    public void bt(List list) {
        this.lBg = list;
    }

    public void bu(List list) {
        this.lBe = list;
    }

    public boolean crW() {
        return this.cmn;
    }

    public void px(boolean bl2) {
        this.cmn = bl2;
    }
}

