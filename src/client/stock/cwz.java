// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFVector3;

public class cwz
extends cwy {
    private boolean rvx = false;
    private SFVector3 rvy;
    private nir rvz;
    private String rwa;

    public cwz() {
        super(false);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.hic();
    }

    private void hib() {
        if (this.gvy() == null) {
            assert (false);
            return;
        }
        if (!this.gvy().acw(10432)) {
            assert (false);
            return;
        }
        afm afm2 = this.gvy().acx(10432);
        if (afm2 == null) {
            assert (false);
            return;
        }
        if (!(afm2 instanceof agi)) {
            assert (false);
            return;
        }
        agi agi2 = (agi)afm2;
        this.aoq(agi2.aqc());
    }

    @Override
    public void aad(agi agi2) {
        super.aad(agi2);
        if (agi2.getType() == 10432) {
            this.aoq(agi2.aqc());
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        super.receiveMessage(sFMessageBase);
    }

    private void aoq(String string) {
        if (this.rvy == null || this.rvz == null) {
            this.fcd();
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
        this.rwa = null;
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
        nts.aaa(mis2);
        mis2.Position = this.rvy;
        mis2.Rotation = this.rvz;
        this.MessageDelegator.aaa(mis2);
        this.rvx = true;
    }

    @Override
    public void gwm() {
        super.gwm();
        this.fcd();
        this.hib();
    }

    private void fcd() {
        assert (this.gdz() != null);
        if (this.gdz() == null) {
            return;
        }
        Map map2 = afl.acb(this.gdz().getFileName());
        if (map2 == null) {
            assert (false);
            return;
        }
        afk afk2 = (afk)map2.get("AttachPoint Object Owner Display");
        if (afk2 == null) {
            assert (false);
            return;
        }
        this.rvy = new SFVector3();
        this.rvz = new nir();
        afk2.aaa(this.gdz().gaw(), this.gdz().gay(), this.rvy, this.rvz);
    }
}

