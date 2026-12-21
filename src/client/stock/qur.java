// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class qur
extends amu {
    private qwk[] cjal = new qwk[0];
    private int nhn;

    public qur() {
        super(SFPersistenceWorkerType.LOAD_INSTANCE_HOSTS);
    }

    public void blt(int n) {
        this.nhn = n;
    }

    public int hqo() {
        return this.nhn;
    }

    public qwk[] vnh() {
        return this.cjal;
    }

    @Override
    protected void bmk() {
        this.cjal = new qwk[0];
    }

    @Override
    protected void bmj() {
        maz[] mazArray = new maz[]{new maz()};
        mazArray[0].chy(5);
        mazArray[0].ahm(SFGUID.DUMMY_GUID);
        mazArray[0].bll("");
        mazArray[0].blk("instance_hosts");
        gbl gbl2 = (gbl)this.MessageDelegator.aap(28673, this.GUID, net.bovu);
        gbl2.airq = mazArray;
        this.MessageDelegator.abd(gbl2);
    }

    @Override
    protected void aaa(amw amw2, mba[] mbaArray) {
        if (mbaArray == null || mbaArray.length <= 0) {
            this.adx("No Results Found");
            return;
        }
        if (mbaArray[0].kph() == 2) {
            this.cjal = new qwk[0];
            this.adx(null);
            return;
        }
        if (mbaArray[0].kph() != 0) {
            this.adx("Error reading the instance host registry: " + mbaArray[0].kph());
            return;
        }
        if (!(mbaArray[0].qrv() instanceof qwl)) {
            this.adx("Instance host read returned the wrong storable type");
            return;
        }
        qwl qwl2 = (qwl)mbaArray[0].qrv();
        this.cjal = qwl2.cjal != null ? qwl2.cjal : new qwk[]{};
        this.adx(null);
    }
}

