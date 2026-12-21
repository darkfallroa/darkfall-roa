// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;

public class ckj
extends ckl {
    private boolean chyj = false;
    private SFGUID chyk = null;
    private boolean chxc = false;
    private SFGUID cidq = null;
    private boolean prm = false;
    private SFGUID pro = null;
    private int prp = 5;
    private boolean prq = false;
    private SFGUID prr = null;
    private boolean chyl = false;
    private SFGUID chym = null;
    private boolean cidr = false;
    private SFGUID cids = null;
    private boolean prs = false;
    private SFGUID PhysicsStateSensorGUID = null;
    private nip prt = null;
    private int pru = 0;

    public ckj(cko cko2) {
        super(cko2);
    }

    public void bun(boolean bl) {
        this.chyj = bl;
    }

    public void amv(boolean bl) {
        this.prm = bl;
    }

    public final void buo(boolean bl) {
        this.chyl = bl;
    }

    public void amw(boolean bl) {
        this.prq = bl;
    }

    public void amx(boolean bl) {
        this.prs = bl;
    }

    @Override
    public void ges() {
        assert (this.pry != null);
        assert (this.prz != null);
        super.ges();
        if (this.prm) {
            this.geu();
        }
        if (this.chyj) {
            this.vjg();
        }
        if (this.prq) {
            this.gew();
        }
        if (this.chyl) {
            this.vjh();
        }
        if (this.prs) {
            this.gey();
        }
    }

    @Override
    public void cleanUp() {
        if (this.pro != null) {
            this.gev();
        }
        if (this.prr != null) {
            this.gex();
        }
        if (this.chyk != null) {
            this.vko();
        }
        if (this.chym != null) {
            this.vjt();
        }
        if (this.PhysicsStateSensorGUID != null) {
            this.removePhysicsStateSensor();
        }
        super.cleanUp();
    }

    @Override
    public void get() {
        assert (this.pry != null);
        assert (this.prz != null);
        super.get();
        if (this.prm) {
            this.gev();
        }
        if (this.prq) {
            this.gex();
        }
        if (this.chyj) {
            this.vko();
        }
        if (this.chyl) {
            this.vjt();
        }
        if (this.prs) {
            this.removePhysicsStateSensor();
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 512: {
                this.aaa((mtm)sFResponseBase);
                break;
            }
            case 519: {
                this.aaa((mth)sFResponseBase);
                break;
            }
            case 518: {
                this.aaa((mtj)sFResponseBase);
                break;
            }
            case 527: {
                this.aaa((mti)sFResponseBase);
                break;
            }
            case 526: {
                this.aaa((mtf)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    protected void aaa(mtm mtm2) {
        mfr mfr2 = (mfr)this.ppd.get(mtm2.qvs());
        if (mfr2 == null) {
            nhv.aav(5, "SFMeshObjectExtensiveSensorManager", "handleSensorResponse() Could not find request " + String.valueOf(mtm2.qvs()));
            assert (false);
            return;
        }
        int n = mfr2.bjvl;
        if (mtm2.kph() != 0) {
            nhv.aav(5, "SFMeshObjectExtensiveSensorManager", "handleSensorResponse() A sensor could not be created: " + mtm2.kph());
            nhv.aav(5, "SFMeshObjectExtensiveSensorManager", "handleSensorResponse() RequestType=" + n);
            return;
        }
        switch (n) {
            case 520: {
                this.ppd.remove(mtm2.qvs());
                if (this.pro != null) {
                    nhv.aav(5, "SFMeshObjectExtensiveSensorManager", "handleSensorResponse() PhysicsMotionStateSensorGUID is already set.");
                    nhv.aav(5, "SFMeshObjectExtensiveSensorManager", "handleSensorResponse() PhysicsMotionStateSensorGUID=" + String.valueOf(this.pro) + " EngineGUID=" + String.valueOf(mtm2.gau()));
                    return;
                }
                this.pro = mtm2.gau();
                break;
            }
            case 519: {
                this.ppd.remove(mtm2.qvs());
                if (this.PhysicsStateSensorGUID != null) {
                    nhv.aav(5, "SFMeshObjectExtensiveSensorManager", "handleSensorResponse() PhysicsStateSensorGUID is already set.");
                    nhv.aav(5, "SFMeshObjectExtensiveSensorManager", "handleSensorResponse() PhysicsStateSensorGUID=" + String.valueOf(this.PhysicsStateSensorGUID) + " EngineGUID=" + String.valueOf(mtm2.gau()));
                    return;
                }
                this.PhysicsStateSensorGUID = mtm2.gau();
                break;
            }
            case 527: {
                boolean bl = false;
                if (mfr2 instanceof mna) {
                    bl = (((mna)mfr2).rkf() & 0x20) != 0;
                }
                this.ppd.remove(mtm2.qvs());
                if (bl) {
                    if (this.chyk != null) break;
                    if (!this.chxc || this.cidq == null || !this.cidq.equals(mtm2.qvs())) {
                        if (mtm2.gau() == null || this.prz == null) break;
                        this.bsn(mtm2.gau());
                        break;
                    }
                    this.chyk = mtm2.gau();
                    break;
                }
                if (this.prr != null) {
                    nhv.aav(5, "SFMeshObjectExtensiveSensorManager", "handleSensorResponse() PhysicsMovementSensorGUID is already set.");
                    nhv.aav(5, "SFMeshObjectExtensiveSensorManager", "handleSensorResponse() PhysicsMovementSensorGUID=" + String.valueOf(this.prr) + " EngineGUID=" + String.valueOf(mtm2.gau()));
                    return;
                }
                this.prr = mtm2.gau();
                break;
            }
            case 526: {
                this.ppd.remove(mtm2.qvs());
                if (!this.cidr || this.cids == null || !this.cids.equals(mtm2.qvs())) {
                    if (mtm2.gau() != null && this.prz != null) {
                        this.bso(mtm2.gau());
                    }
                    return;
                }
                if (this.chym != null) {
                    if (this.chym.equals(mtm2.gau())) {
                        return;
                    }
                    nhv.aav(5, "SFMeshObjectExtensiveSensorManager", "handleSensorResponse() PhysicsAnimatedContactSensorGUID is already set.");
                    nhv.aav(5, "SFMeshObjectExtensiveSensorManager", "handleSensorResponse() PhysicsAnimatedContactSensorGUID=" + String.valueOf(this.chym) + " EngineGUID=" + String.valueOf(mtm2.gau()));
                    return;
                }
                this.chym = mtm2.gau();
                break;
            }
            default: {
                super.aaa(mtm2);
            }
        }
    }

    private void geu() {
        assert (this.pry != null);
        assert (this.prz != null);
        assert (this.pro == null);
        mmz mmz2 = (mmz)this.MessageDelegator.aae(520);
        mmz2.blu(this.GUID);
        mmz2.dtc(1);
        mmz2.dtd(1);
        mmz2.ayg(true);
        mmz2.bll(this.prz);
        mmz2.bjk(true);
        mmz2.apw(this.prz);
        mmz2.axi(0.0f);
        mmz2.cby(this.prp);
        this.MessageDelegator.aaa(mmz2);
        this.ppd.put(mmz2.GUID, mmz2);
    }

    private void aaa(mth mth2) {
        if (this.pro == null) {
            nhv.aav(5, "SFMeshObjectExtensiveSensorManager", "handlePhysicsStateSensorResponse() Received sensorresponse from unknown physicsmotionstatesensor.");
            return;
        }
        this.prp = mth2.jcq();
        --this.prp;
        mmz mmz2 = (mmz)this.MessageDelegator.aae(520);
        mmz2.dtc(4);
        mmz2.blu(this.GUID);
        mmz2.bll(this.pro);
        mmz2.apw(this.prz);
        this.MessageDelegator.aaa(mmz2);
        ((cko)this.pry).ads(mth2.getVelocity());
    }

    private void gev() {
        assert (this.pry != null);
        assert (this.prz != null);
        assert (this.pro != null);
        mmz mmz2 = (mmz)this.MessageDelegator.aae(520);
        mmz2.blu(this.GUID);
        mmz2.dtc(2);
        mmz2.dtd(1);
        mmz2.bll(this.pro);
        mmz2.apw(this.prz);
        this.MessageDelegator.aaa(mmz2);
        this.pro = null;
        this.prp = 5;
    }

    private void vjg() {
        if (this.prz == null || this.chyk != null || this.chxc) {
            return;
        }
        mna mna2 = (mna)this.MessageDelegator.aae(527);
        mna2.blu(this.GUID);
        mna2.dte(33);
        mna2.ayg(true);
        mna2.bll(this.prz);
        mna2.bjk(true);
        mna2.apw(this.prz);
        mna2.cby(100);
        this.MessageDelegator.aaa(mna2);
        this.chxc = true;
        this.cidq = mna2.GUID;
        this.ppd.put(mna2.GUID, mna2);
    }

    private void vko() {
        this.chxc = false;
        this.cidq = null;
        if (this.prz != null && this.chyk != null) {
            this.bsn(this.chyk);
        }
        this.chyk = null;
    }

    private void bsn(SFGUID sFGUID) {
        mna mna2 = (mna)this.MessageDelegator.aae(527);
        mna2.blu(this.GUID);
        mna2.dte(2);
        mna2.bll(sFGUID);
        mna2.apw(this.prz);
        this.MessageDelegator.aaa(mna2);
    }

    private void gew() {
        assert (this.pry != null);
        assert (this.prz != null);
        assert (this.prr == null);
        mna mna2 = (mna)this.MessageDelegator.aae(527);
        mna2.blu(this.GUID);
        mna2.dte(1);
        mna2.ayg(true);
        mna2.bll(this.prz);
        mna2.bjk(true);
        mna2.apw(this.prz);
        mna2.cby(100);
        this.MessageDelegator.aaa(mna2);
        this.ppd.put(mna2.GUID, mna2);
    }

    private void vjh() {
        if (this.pry == null || this.prz == null || this.chym != null || this.cidr) {
            nhv.aav(5, "SFMeshObjectExtensiveSensorManager", "createPhysicsAnimatedContactSensor() Invalid state, sensor not created.");
            return;
        }
        mmx mmx2 = (mmx)this.MessageDelegator.aae(526);
        mmx2.blu(this.GUID);
        mmx2.dta(1);
        mmx2.ayg(true);
        mmx2.bll(this.prz);
        mmx2.bjk(true);
        mmx2.apw(this.prz);
        mmx2.cby(100);
        this.MessageDelegator.aaa(mmx2);
        this.cidr = true;
        this.cids = mmx2.GUID;
        this.ppd.put(mmx2.GUID, mmx2);
    }

    private void aaa(mtf mtf2) {
        if (!this.cidr) {
            return;
        }
        if (this.chym == null) {
            if (this.cids == null || !this.cids.equals(mtf2.qvs())) {
                return;
            }
            this.chym = mtf2.gau();
            if (this.chym == null) {
                nhv.aav(5, "SFMeshObjectExtensiveSensorManager", "handlePhysicsAnimatedContactSensorResponse() sensorresponse carries no engine GUID.");
                return;
            }
        } else if (!this.chym.equals(mtf2.gau())) {
            return;
        }
        SFGUID sFGUID = mtf2.rpi() ? mtf2.rpj() : null;
        ((cko)this.pry).bsd(sFGUID);
        mmx mmx2 = (mmx)this.MessageDelegator.aae(526);
        mmx2.blu(this.GUID);
        mmx2.dta(4);
        mmx2.bll(this.chym);
        this.MessageDelegator.aaa(mmx2);
    }

    private void vjt() {
        this.cidr = false;
        boolean bl = this.cids != null && this.ppd.containsKey(this.cids);
        this.cids = null;
        if (this.prz != null && this.chym != null && !bl) {
            this.bso(this.chym);
        }
        this.chym = null;
    }

    private void bso(SFGUID sFGUID) {
        mmx mmx2 = (mmx)this.MessageDelegator.aae(526);
        mmx2.blu(this.GUID);
        mmx2.dta(2);
        mmx2.bll(sFGUID);
        mmx2.apw(this.prz);
        this.MessageDelegator.aaa(mmx2);
    }

    private void aaa(mti mti2) {
        if (this.chyk != null && this.chyk.equals(mti2.gau())) {
            ((cko)this.pry).aao(new nip(mti2.rgi(), mti2.rgh(), mti2.getRotation(), mti2.rpm()));
            return;
        }
        if (this.prr == null) {
            nhv.aav(5, "SFMeshObjectExtensiveSensorManager", "handlePhysicsMovementSensorResponse() Received sensorresponse from unknown physicsmovementsensor.");
            return;
        }
        assert (this.prz != null);
        nip nip2 = new nip(mti2.rgi(), mti2.rgh(), mti2.getRotation(), mti2.rpm());
        if (this.prt != null) {
            if (this.prt.shi().equals(nip2.shi()) && this.prt.shj().equals(nip2.shj())) {
                if (this.pru > 3) {
                    return;
                }
                ++this.pru;
                if (this.pru == 3) {
                    nip2 = new nip(mti2.rgi(), mti2.rgh(), mti2.getRotation(), true);
                }
            } else {
                this.pru = 0;
                this.prt = nip2;
            }
        } else {
            this.pru = 0;
            this.prt = nip2;
        }
        ((cko)this.pry).aaa(nip2);
    }

    private void gex() {
        assert (this.pry != null);
        assert (this.prz != null);
        assert (this.prr != null);
        mna mna2 = (mna)this.MessageDelegator.aae(527);
        mna2.blu(this.GUID);
        mna2.dte(2);
        mna2.bll(this.prr);
        mna2.apw(this.prz);
        this.MessageDelegator.aaa(mna2);
        this.prr = null;
    }

    private void gey() {
        assert (this.pry != null);
        assert (this.prz != null);
        assert (this.PhysicsStateSensorGUID == null);
        mnb mnb2 = (mnb)this.MessageDelegator.aae(519);
        mnb2.blu(this.GUID);
        mnb2.dtf(1);
        mnb2.dtg(1);
        mnb2.ayg(true);
        mnb2.bll(this.prz);
        mnb2.bjk(true);
        mnb2.apw(this.prz);
        this.MessageDelegator.aaa(mnb2);
        this.ppd.put(mnb2.GUID, mnb2);
    }

    private void aaa(mtj mtj2) {
        if (this.PhysicsStateSensorGUID == null) {
            nhv.aav(5, "SFMeshObjectExtensiveSensorManager", "handlePhysicsStateSensorResponse() Received sensorresponse from unknown physicsstatesensor.");
            return;
        }
        if (mtj2.qkl != 0 && mtj2.qkm <= 0) {
            nhv.aav(5, "SFMeshObjectExtensiveSensorManager", "handlePhysicsStateSensorResponse() WaterContactResourceType is invalid.");
            return;
        }
        if (mtj2.qkn == null) {
            nhv.aav(5, "SFMeshObjectExtensiveSensorManager", "handlePhysicsStateSensorResponse() ContactResourceTypes array is null.");
            return;
        }
        assert (this.prz != null);
        cod cod2 = new cod();
        cod2.dbh = this.MessageDelegator.fcs().TotalTime;
        cod2.qkh = mtj2.qkh;
        cod2.qki = mtj2.qki;
        cod2.qkj = mtj2.qkj;
        cod2.qkk = mtj2.qkk;
        cod2.qkl = mtj2.qkl;
        cod2.qkm = mtj2.qkm;
        cod2.qkn = mtj2.qkn;
        ((cko)this.pry).aaa(cod2);
    }

    private void removePhysicsStateSensor() {
        assert (this.pry != null);
        assert (this.prz != null);
        assert (this.PhysicsStateSensorGUID != null);
        mnb mnb2 = (mnb)this.MessageDelegator.aae(519);
        mnb2.blu(this.GUID);
        mnb2.dtf(2);
        mnb2.dtg(1);
        mnb2.bll(this.PhysicsStateSensorGUID);
        mnb2.apw(this.prz);
        this.MessageDelegator.aaa(mnb2);
        this.PhysicsStateSensorGUID = null;
    }
}

