// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.interaction.SFOwnedVendorError;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class lnx
extends jfy
implements lct {
    private int dyK = 1;
    private boolean fwr;
    private boolean fws;
    private boolean loE;
    private Map loF = kvs.cgz();
    private Set dyC = kvs.cgK();
    private SFGUID cOB;
    private SFGUID gce;
    private boolean Initialized = false;

    public lnx() {
        super(false);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.Active = true;
    }

    private int bKN() {
        return this.dyK++;
    }

    private void b(SFMessageBase sFMessageBase, SFMessageBase sFMessageBase2) {
        if (!(sFMessageBase instanceof hbm)) {
            return;
        }
        if (!(sFMessageBase2 instanceof hbm)) {
            return;
        }
        gcd gcd2 = new gcd(null);
        gcd2.eub = sFMessageBase.cC();
        gcd2.bmh = ((hbm)((Object)sFMessageBase)).ac();
        gcd2.hdk = sFMessageBase;
        int n2 = this.bKN();
        ((hbm)((Object)sFMessageBase2)).j(n2);
        this.loF.put(n2, gcd2);
    }

    private gcd N(SFMessageBase sFMessageBase) {
        if (!(sFMessageBase instanceof hbm)) {
            return null;
        }
        int n2 = ((hbm)((Object)sFMessageBase)).ac();
        gcd gcd2 = (gcd)this.loF.remove(n2);
        return gcd2;
    }

    private void c(bru bru2) {
        if (this.gce == null) {
            evt evt2 = (evt)this.MessageDelegator.a(11793, this.getGUID(), bru2.cC());
            evt2.a(bru2);
            evt2.a(SFOwnedVendorError.NotEnoughInformation);
            this.MessageDelegator.w(evt2);
        } else {
            this.b(bru2, bru2);
            bru2.l(this.getGUID());
            bru2.hD(this.cOB);
            this.MessageDelegator.d(bru2);
        }
    }

    private void a(evt evt2) {
        gcd gcd2 = this.N(evt2);
        if (gcd2 != null) {
            evt2.j(gcd2.bmh);
            evt2.hD(gcd2.eub);
            evt2.l(this.getGUID());
            if (evt2.Mb != null) {
                evt2.Mb = new SFGUID(this.getGUID().getNodeID(), evt2.Mb.getObjectSpaceGUID(), evt2.Mb.getObjectGUID());
            }
            this.MessageDelegator.w(evt2);
        }
    }

    private void a(frj frj2) {
        if (frj2.Mb != null) {
            frj2.Mb = new SFGUID(this.getGUID().getNodeID(), frj2.Mb.getObjectSpaceGUID(), frj2.Mb.getObjectGUID());
        }
        for (SFGUID sFGUID : this.dyC) {
            frj frj3 = (frj)this.MessageDelegator.a(11794, this.getGUID(), sFGUID);
            frj3.a(frj2);
            frj2.bu = -1;
            this.MessageDelegator.w(frj3);
        }
    }

    private void b(gbu gbu2) {
        this.b(gbu2, gbu2);
        gbu2.l(this.getGUID());
        gbu2.hD(this.cOB);
        this.MessageDelegator.d(gbu2);
    }

    private void a(fgu fgu2) {
        gcd gcd2 = this.N(fgu2);
        if (gcd2 != null) {
            fgu2.j(gcd2.bmh);
            fgu2.hD(gcd2.eub);
            fgu2.l(this.getGUID());
            fgu2.gce = this.gce;
            this.MessageDelegator.w(fgu2);
        }
    }

    private void b(hls hls2) {
        if (hls2.ioR) {
            this.dyC.add(hls2.cC());
        } else {
            this.dyC.remove(hls2.cC());
        }
    }

    private void b(epd epd2) {
        this.b(epd2, epd2);
        epd2.l(this.getGUID());
        epd2.hD(this.cOB);
        this.MessageDelegator.d(epd2);
    }

    private void a(gxs gxs2) {
        gcd gcd2 = this.N(gxs2);
        if (gcd2 != null) {
            gxs2.j(gcd2.bmh);
            gxs2.hD(gcd2.eub);
            gxs2.l(this.getGUID());
            this.MessageDelegator.w(gxs2);
        } else assert (false);
    }

    private void b(eyw eyw2) {
        this.b(eyw2, eyw2);
        eyw2.l(this.getGUID());
        eyw2.hD(this.cOB);
        this.MessageDelegator.d(eyw2);
    }

    private void a(bcz bcz2) {
        gcd gcd2 = this.N(bcz2);
        if (gcd2 != null) {
            bcz2.j(gcd2.bmh);
            bcz2.hD(gcd2.eub);
            bcz2.l(this.getGUID());
            this.MessageDelegator.w(bcz2);
        } else assert (false);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11792: {
                this.c((bru)sFMessageBase);
                break;
            }
            case 11793: {
                this.a((evt)sFMessageBase);
                break;
            }
            case 11794: {
                this.a((frj)sFMessageBase);
                break;
            }
            case 11799: {
                this.b((epd)sFMessageBase);
                break;
            }
            case 11800: {
                this.a((gxs)sFMessageBase);
                break;
            }
            case 11801: {
                this.b((eyw)sFMessageBase);
                break;
            }
            case 11802: {
                this.a((bcz)sFMessageBase);
                break;
            }
            case 11796: {
                this.b((gbu)sFMessageBase);
                break;
            }
            case 11797: {
                this.a((fgu)sFMessageBase);
                break;
            }
            case 11798: {
                this.b((hls)sFMessageBase);
                break;
            }
            case 11012: {
                this.gce = ((bqw)sFMessageBase).bmf.faW;
                break;
            }
            case 11804: {
                this.a((eqp)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.Initialized) {
            return;
        }
        if (this.fZT == null) {
            return;
        }
        this.cOB = ((lht)this.fZT).mI(this.getGUID());
        this.Initialized = true;
        SFMessageBase sFMessageBase = (hls)this.MessageDelegator.a(11798, this.getGUID(), this.cOB);
        sFMessageBase.ioR = true;
        this.MessageDelegator.w(sFMessageBase);
        sFMessageBase = (jdo)this.MessageDelegator.a(11011, this.getGUID(), bvd.cUM);
        this.MessageDelegator.w(sFMessageBase);
    }

    private void a(eqp eqp2) {
        this.fwr = eqp2.fwr;
        this.fws = eqp2.fws;
        this.loE = true;
    }

    @Override
    public boolean aOg() {
        return super.aOg() && this.loE;
    }

    private void c(bqw bqw2) {
        this.gce = bqw2.bmf.faW;
    }

    public boolean cnM() {
        return this.fwr;
    }

    public boolean cnN() {
        return this.fws;
    }
}

