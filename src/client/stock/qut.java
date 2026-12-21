// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class qut
extends amu {
    private qwk cjao;
    private String cjak = "";

    public qut() {
        super(SFPersistenceWorkerType.SAVE_INSTANCE_HOST);
    }

    public void aaa(qwk qwk2) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerSaveInstanceHost", "setData: Can't set the host record while working.");
            return;
        }
        this.cjao = qwk2;
        if (qwk2 != null && qwk2.cjak != null) {
            this.cjak = qwk2.cjak;
        }
    }

    public String vng() {
        return this.cjak;
    }

    @Override
    protected void bmk() {
    }

    @Override
    protected void bmj() {
        if (this.cjao == null) {
            this.adx("No host record to save");
            return;
        }
        if (this.cjao.cjak == null || this.cjao.cjak.trim().equals("")) {
            this.adx("Host record has no SatelliteID");
            return;
        }
        maz[] mazArray = new maz[]{new maz()};
        mazArray[0].chy(4);
        mazArray[0].ahm(SFGUID.DUMMY_GUID);
        mazArray[0].bll(this.cjao.cjak);
        mazArray[0].aac(this.cjao);
        mazArray[0].blk("instance_hosts");
        gbl gbl2 = (gbl)this.MessageDelegator.aap(28673, this.GUID, net.bovu);
        gbl2.airq = mazArray;
        this.MessageDelegator.abd(gbl2);
        this.adx(null);
    }

    public qwk vnm() {
        return this.cjao;
    }
}

