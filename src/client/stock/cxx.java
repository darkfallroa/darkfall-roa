// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.objectspace.SFSystemObjectSpace;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cxx
extends cxw {
    private ckg qvx = null;
    private gdl qvy = null;
    private boolean rvx = false;
    private SFVector3 rvy;
    private nir rvz;
    private String rwa;
    private SFGUID skk = null;
    private int adp = -1;

    public cxx() {
        super(false);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.qvx != null) {
            this.qvx.doTick(sFGameTime);
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.qvx != null) {
            this.qvx.cleanUp();
        }
        this.qvx = null;
        if (this.skk != null) {
            this.ayd(this.skk);
        }
        this.skk = null;
        this.hic();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 1038: {
                this.aaa((gdl)sFMessageBase);
                break;
            }
            case 27140: {
                this.aaa((hbv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gdl gdl2) {
        if (this.gdz() == null) {
            this.qvy = gdl2;
            return;
        }
        this.aab(gdl2);
        this.qvy = null;
    }

    private void aaa(hbv hbv2) {
        assert (this.adp != -1);
        hbv2.akgd = net.acu(this.getGUID(), this.adp);
        SFSystemObjectSpace sFSystemObjectSpace = (SFSystemObjectSpace)this.MessageDelegator.kbw().kbs().beo(net.bowd);
        if (sFSystemObjectSpace != null && sFSystemObjectSpace.kdm().dgh != null) {
            hbv2.bfa(sFSystemObjectSpace.kdm().dgh);
            this.MessageDelegator.abd(hbv2);
        }
    }

    @Override
    public void gwm() {
        super.gwm();
        this.hif();
        this.hib();
        this.skk = this.apc(this.hpf().hpk());
        if (this.qvy != null) {
            this.aab(this.qvy);
            this.qvy = null;
        }
    }

    private void hib() {
        if (this.gvy() == null) {
            return;
        }
        if (!this.gvy().acw(10432)) {
            return;
        }
        afm afm2 = this.gvy().acx(10432);
        if (afm2 == null) {
            return;
        }
        if (!(afm2 instanceof agi)) {
            return;
        }
        agi agi2 = (agi)afm2;
        this.aoq(agi2.aqc());
    }

    private void aab(gdl gdl2) {
        assert (this.gdz() != null);
        if (this.qvx != null) {
            this.qvx.cleanUp();
        }
        this.qvx = new ckg();
        this.qvx.ams(false);
        this.qvx.amt(false);
        this.qvx.aad(this.gdz());
        this.qvx.setMessageDelegator(this.MessageDelegator);
        this.qvx.aeh(gdl2.Duration);
        this.qvx.adw(gdl2.StartPosition);
        this.qvx.aan(gdl2.aivs);
        this.qvx.ady(gdl2.EndPosition);
        this.qvx.aao(gdl2.aivt);
        this.qvx.setStartTime(gdl2.StartTime);
        this.qvx.initialize();
    }

    @Override
    public void aad(agi agi2) {
        if (agi2.getType() == 10432) {
            this.aoq(agi2.aqc());
        }
        super.aad(agi2);
    }

    private void aoq(String string) {
        if (this.rvy == null || this.rvz == null) {
            this.hif();
        }
        if (this.rvx && this.rwa != null && this.rwa.equalsIgnoreCase(string)) {
            return;
        }
        this.hic();
        this.aor(string);
    }

    private void hic() {
        if (!this.rvx) {
            return;
        }
        mjc mjc2 = (mjc)this.MessageDelegator.aae(1026);
        mjc2.afs = this.GUID;
        mjc2.aiuz = mjc.aiuy;
        mjc2.ahm(this.GUID);
        this.MessageDelegator.aaa(mjc2);
        this.rvx = false;
    }

    private void aor(String string) {
        if (string == null) {
            return;
        }
        if (string.isEmpty()) {
            return;
        }
        if (this.rvy == null || this.rvz == null) {
            return;
        }
        assert (!this.rvx);
        this.rwa = string;
        mis mis2 = (mis)this.MessageDelegator.aae(1041);
        mis2.ajnu = false;
        mis2.acom = false;
        mis2.afs = this.getGUID();
        mis2.eer = this.getGUID();
        mis2.gnq = string;
        nts.aab(mis2);
        mis2.Position = this.rvy;
        mis2.Rotation = this.rvz;
        this.MessageDelegator.aaa(mis2);
        this.rvx = true;
    }

    private void hif() {
        if (this.rvy != null && this.rvz != null) {
            return;
        }
        assert (this.gdz() != null);
        if (this.gdz() == null) {
            return;
        }
        Map map2 = afl.acb(this.gdz().getFileName());
        if (map2 == null) {
            return;
        }
        afk afk2 = (afk)map2.get("AttachPoint Object Owner Display");
        if (afk2 == null) {
            return;
        }
        this.rvy = new SFVector3();
        this.rvz = new nir();
        afk2.aaa(this.gdz().gaw(), this.gdz().gay(), this.rvy, this.rvz);
    }

    private void hpg() {
        assert (this.hpf() != null);
    }

    private SFGUID apc(String string) {
        SFGUID sFGUID = this.MessageDelegator.kbu();
        mpd mpd2 = (mpd)this.MessageDelegator.aag(1);
        assert (mpd2 != null);
        mpd2.dtz(1);
        mpd2.dua(2);
        mpd2.bnr(true);
        mpd2.bmk(string);
        mpd2.ahm(sFGUID);
        mpd2.amu(0);
        mpd2.blu(this.getGUID());
        mpd2.bmm("");
        mpd2.bml("");
        mpd2.setPosition(this.gdz().gav());
        mpd2.setRotation(this.gdz().gax());
        this.MessageDelegator.aaa(mpd2);
        return sFGUID;
    }

    private void ayd(SFGUID sFGUID) {
        mjc mjc2 = (mjc)this.MessageDelegator.aae(1026);
        assert (mjc2 != null);
        mjc2.ahm(sFGUID);
        mjc2.blu(this.getGUID());
        mjc2.cqn(mjc.aiuy);
        this.MessageDelegator.aaa(mjc2);
        this.MessageDelegator.bel(sFGUID);
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    public final int hph() {
        return this.adp;
    }

    public final void bln(int n) {
        this.adp = n;
    }
}

