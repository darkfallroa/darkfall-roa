// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;

public class blg
extends ksm {
    private boolean cCN = false;
    private SFGUID cCO = null;
    private int cCP = 5;
    private boolean cCQ = false;
    private SFGUID cCR = null;
    private boolean cCS = false;
    private SFGUID PhysicsStateSensorGUID = null;
    private mq cCT = null;
    private int cCU = 0;

    public blg(gte gte2) {
        super(gte2);
    }

    public void cZ(boolean bl2) {
        this.cCN = bl2;
    }

    public void da(boolean bl2) {
        this.cCQ = bl2;
    }

    public void db(boolean bl2) {
        this.cCS = bl2;
    }

    @Override
    public void Rw() {
        assert (this.kJt != null);
        assert (this.kJu != null);
        super.Rw();
        if (this.cCN) {
            this.Ry();
        }
        if (this.cCQ) {
            this.RA();
        }
        if (this.cCS) {
            this.RC();
        }
    }

    @Override
    public void cleanUp() {
        if (this.cCO != null) {
            this.Rz();
        }
        if (this.cCR != null) {
            this.RB();
        }
        if (this.PhysicsStateSensorGUID != null) {
            this.removePhysicsStateSensor();
        }
        super.cleanUp();
    }

    @Override
    public void Rx() {
        assert (this.kJt != null);
        assert (this.kJu != null);
        super.Rx();
        if (this.cCN) {
            this.Rz();
        }
        if (this.cCQ) {
            this.RB();
        }
        if (this.cCS) {
            this.removePhysicsStateSensor();
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 512: {
                this.a((fwe)sFResponseBase);
                break;
            }
            case 519: {
                this.a((wo)sFResponseBase);
                break;
            }
            case 518: {
                this.a((hyz)sFResponseBase);
                break;
            }
            case 527: {
                this.a((bcq)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    protected void a(fwe fwe2) {
        jad jad2 = (jad)this.aDg.get(fwe2.gJ());
        if (jad2 == null) {
            dkh.c(5, "SFMeshObjectExtensiveSensorManager", "handleSensorResponse() Could not find request " + fwe2.gJ());
            assert (false);
            return;
        }
        int n2 = jad2.jsf;
        if (fwe2.getResult() != 0) {
            dkh.c(5, "SFMeshObjectExtensiveSensorManager", "handleSensorResponse() A sensor could not be created: " + fwe2.getResult());
            dkh.c(5, "SFMeshObjectExtensiveSensorManager", "handleSensorResponse() RequestType=" + n2);
            return;
        }
        switch (n2) {
            case 520: {
                this.aDg.remove(fwe2.gJ());
                if (this.cCO != null) {
                    dkh.c(5, "SFMeshObjectExtensiveSensorManager", "handleSensorResponse() PhysicsMotionStateSensorGUID is already set.");
                    dkh.c(5, "SFMeshObjectExtensiveSensorManager", "handleSensorResponse() PhysicsMotionStateSensorGUID=" + this.cCO + " EngineGUID=" + fwe2.Jr());
                    return;
                }
                this.cCO = fwe2.Jr();
                break;
            }
            case 519: {
                this.aDg.remove(fwe2.gJ());
                if (this.PhysicsStateSensorGUID != null) {
                    dkh.c(5, "SFMeshObjectExtensiveSensorManager", "handleSensorResponse() PhysicsStateSensorGUID is already set.");
                    dkh.c(5, "SFMeshObjectExtensiveSensorManager", "handleSensorResponse() PhysicsStateSensorGUID=" + this.PhysicsStateSensorGUID + " EngineGUID=" + fwe2.Jr());
                    return;
                }
                this.PhysicsStateSensorGUID = fwe2.Jr();
                break;
            }
            case 527: {
                this.aDg.remove(fwe2.gJ());
                if (this.cCR != null) {
                    dkh.c(5, "SFMeshObjectExtensiveSensorManager", "handleSensorResponse() PhysicsMovementSensorGUID is already set.");
                    dkh.c(5, "SFMeshObjectExtensiveSensorManager", "handleSensorResponse() PhysicsMovementSensorGUID=" + this.cCR + " EngineGUID=" + fwe2.Jr());
                    return;
                }
                this.cCR = fwe2.Jr();
                break;
            }
            default: {
                super.a(fwe2);
            }
        }
    }

    private void Ry() {
        assert (this.kJt != null);
        assert (this.kJu != null);
        assert (this.cCO == null);
        jgd jgd2 = (jgd)this.MessageDelegator.ef(520);
        jgd2.i(this.GUID);
        jgd2.EZ(1);
        jgd2.Fa(1);
        jgd2.b(true);
        jgd2.a(this.kJu);
        jgd2.ey(true);
        jgd2.eq(this.kJu);
        jgd2.iH(0.0f);
        jgd2.ep(this.cCP);
        this.MessageDelegator.a(jgd2);
        this.aDg.put(jgd2.GUID, jgd2);
    }

    private void a(wo wo2) {
        if (this.cCO == null) {
            dkh.c(5, "SFMeshObjectExtensiveSensorManager", "handlePhysicsStateSensorResponse() Received sensorresponse from unknown physicsmotionstatesensor.");
            return;
        }
        this.cCP = wo2.oN();
        --this.cCP;
        jgd jgd2 = (jgd)this.MessageDelegator.ef(520);
        jgd2.EZ(4);
        jgd2.i(this.GUID);
        jgd2.a(this.cCO);
        jgd2.eq(this.kJu);
        this.MessageDelegator.a(jgd2);
        ((gte)this.kJt).d(wo2.getVelocity());
    }

    private void Rz() {
        assert (this.kJt != null);
        assert (this.kJu != null);
        assert (this.cCO != null);
        jgd jgd2 = (jgd)this.MessageDelegator.ef(520);
        jgd2.i(this.GUID);
        jgd2.EZ(2);
        jgd2.Fa(1);
        jgd2.a(this.cCO);
        jgd2.eq(this.kJu);
        this.MessageDelegator.a(jgd2);
        this.cCO = null;
        this.cCP = 5;
    }

    private void RA() {
        assert (this.kJt != null);
        assert (this.kJu != null);
        assert (this.cCR == null);
        ijh ijh2 = (ijh)this.MessageDelegator.ef(527);
        ijh2.i(this.GUID);
        ijh2.CR(1);
        ijh2.b(true);
        ijh2.a(this.kJu);
        ijh2.ey(true);
        ijh2.eq(this.kJu);
        ijh2.ep(100);
        this.MessageDelegator.a(ijh2);
        this.aDg.put(ijh2.GUID, ijh2);
    }

    private void a(bcq bcq2) {
        if (this.cCR == null) {
            dkh.c(5, "SFMeshObjectExtensiveSensorManager", "handlePhysicsMovementSensorResponse() Received sensorresponse from unknown physicsmovementsensor.");
            return;
        }
        assert (this.kJu != null);
        mq mq2 = new mq(bcq2.IT(), bcq2.IS(), bcq2.getRotation(), bcq2.IU());
        if (this.cCT != null) {
            if (this.cCT.jI().equals(mq2.jI()) && this.cCT.jJ().equals(mq2.jJ())) {
                if (this.cCU > 3) {
                    return;
                }
                ++this.cCU;
                if (this.cCU == 3) {
                    mq2 = new mq(bcq2.IT(), bcq2.IS(), bcq2.getRotation(), true);
                }
            } else {
                this.cCU = 0;
                this.cCT = mq2;
            }
        } else {
            this.cCU = 0;
            this.cCT = mq2;
        }
        ((gte)this.kJt).d(mq2);
    }

    private void RB() {
        assert (this.kJt != null);
        assert (this.kJu != null);
        assert (this.cCR != null);
        ijh ijh2 = (ijh)this.MessageDelegator.ef(527);
        ijh2.i(this.GUID);
        ijh2.CR(2);
        ijh2.a(this.cCR);
        ijh2.eq(this.kJu);
        this.MessageDelegator.a(ijh2);
        this.cCR = null;
    }

    private void RC() {
        assert (this.kJt != null);
        assert (this.kJu != null);
        assert (this.PhysicsStateSensorGUID == null);
        diu diu2 = (diu)this.MessageDelegator.ef(519);
        diu2.i(this.GUID);
        diu2.nW(1);
        diu2.nX(1);
        diu2.b(true);
        diu2.a(this.kJu);
        diu2.ey(true);
        diu2.eq(this.kJu);
        this.MessageDelegator.a(diu2);
        this.aDg.put(diu2.GUID, diu2);
    }

    private void a(hyz hyz2) {
        if (this.PhysicsStateSensorGUID == null) {
            dkh.c(5, "SFMeshObjectExtensiveSensorManager", "handlePhysicsStateSensorResponse() Received sensorresponse from unknown physicsstatesensor.");
            return;
        }
        if (hyz2.brS != 0 && hyz2.brT <= 0) {
            dkh.c(5, "SFMeshObjectExtensiveSensorManager", "handlePhysicsStateSensorResponse() WaterContactResourceType is invalid.");
            return;
        }
        if (hyz2.brU == null) {
            dkh.c(5, "SFMeshObjectExtensiveSensorManager", "handlePhysicsStateSensorResponse() ContactResourceTypes array is null.");
            return;
        }
        assert (this.kJu != null);
        azt azt2 = new azt();
        azt2.hT = this.MessageDelegator.yx().TotalTime;
        azt2.brO = hyz2.brO;
        azt2.brP = hyz2.brP;
        azt2.brQ = hyz2.brQ;
        azt2.brR = hyz2.brR;
        azt2.brS = hyz2.brS;
        azt2.brT = hyz2.brT;
        azt2.brU = hyz2.brU;
        ((gte)this.kJt).a(azt2);
    }

    private void removePhysicsStateSensor() {
        assert (this.kJt != null);
        assert (this.kJu != null);
        assert (this.PhysicsStateSensorGUID != null);
        diu diu2 = (diu)this.MessageDelegator.ef(519);
        diu2.i(this.GUID);
        diu2.nW(2);
        diu2.nX(1);
        diu2.a(this.PhysicsStateSensorGUID);
        diu2.eq(this.kJu);
        this.MessageDelegator.a(diu2);
        this.PhysicsStateSensorGUID = null;
    }
}

