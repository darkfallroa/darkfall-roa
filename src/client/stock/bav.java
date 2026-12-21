// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import java.util.TreeSet;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class bav
extends cgf
implements cgj {
    private String hna;
    private SFGUID hnb;
    private TreeSet hnc = new TreeSet();
    private SFGUID hnd;
    private ntd hne;
    private mcc[] hnf = new mcc[3];
    private ghb hng = null;
    private bay hnh = null;
    private baz hni;
    private baw hnj = null;
    private final TreeMap hnk = new TreeMap();

    public bav() {
    }

    public bav(String string, SFGUID sFGUID, SFGameTime sFGameTime) {
        this.hna = string;
        this.hnb = sFGUID;
        bax bax2 = new bax();
        bax2.ahp(sFGUID);
        this.hnk.put(sFGUID, bax2);
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            this.hni = new baz(this);
            this.hni.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.hni);
            this.Initialized = true;
            this.hnh = new bay(this);
            this.hnh.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.hnh);
        }
    }

    public void afo(boolean bl) {
        if (this.hng != null) {
            this.hnj.aaa(this.hng, bl ? this.getGUID() : null);
            this.hng = null;
        } else {
            nhv.aav(5, "SFAlliance", "applicationConfigurationLoaded: No createObjectRequest for " + String.valueOf(this));
            assert (false);
        }
    }

    public void aaa(baw baw2) {
        this.hnj = baw2;
    }

    public String ckl() {
        return this.hna;
    }

    void aaa(mbd mbd2) {
        mbd2.akv(this.getGUID());
        mbd2.ajo(this.hna);
        mbd2.akv(this.getGUID());
        mbd2.blr(this.hnb);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7179: {
                this.aaa((ghb)sFMessageBase);
                break;
            }
            case 7193: {
                this.hnh.receiveMessage(sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public SFGUID bol() {
        return this.hnd;
    }

    public void ahh(SFGUID sFGUID) {
        this.hnd = sFGUID;
    }

    public SFGUID ckm() {
        return this.hnb;
    }

    private void aaa(ghb ghb2) {
        if (ghb2.fus == null) {
            return;
        }
        if (ghb2.fus instanceof mbd) {
            this.aab(ghb2);
        }
    }

    private void aab(ghb ghb2) {
        this.hnd = ghb2.fid;
        mbd mbd2 = (mbd)ghb2.fus;
        this.hna = mbd2.ckl();
        this.hnb = mbd2.qry();
        this.hnj.aaa(ghb2, this.getGUID());
        this.hni.ckp();
    }
}

