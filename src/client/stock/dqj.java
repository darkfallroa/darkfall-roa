// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.concurrent.TimeUnit;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$AttributeBlockingTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class dqj
extends dqd {
    private dqg yur = new dqg(this);
    private cru yus = null;
    private cru yut = null;
    private boolean lon = false;
    private double yuu = 0.0;
    private double yuv = 60.0;
    private double yuw = 0.0;
    private boolean yux = false;
    private boolean yuy = false;
    private double yuz = 1.0;
    private double ghp = 0.0;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        String string;
        super.doTick(sFGameTime);
        if (this.yut == null) {
            return;
        }
        if (SFResourceConstants.btd(this.yut.getResourceType()) && (this.jkk() || this.jkm() || this.jkn()) && (string = this.getDisplayName()) != null) {
            this.yut.aoh(string);
            this.asl(false);
        }
    }

    public int jkj() {
        double d;
        if (!this.gdx() || !this.isEnabled()) {
            return 1;
        }
        if (this.kwf == null || this.kwf.dxf() == null) {
            return 0;
        }
        if (this.yuw != 0.0 && (d = this.MessageDelegator.fcs().TotalTime) < this.yuw + this.yuv) {
            return 3;
        }
        if (this.jkn() && (d = this.MessageDelegator.fcs().TotalTime) < this.yuu + 3600.0) {
            return 11;
        }
        return 6;
    }

    public String getDisplayName() {
        if (this.yut == null || this.MessageDelegator == null) {
            return "";
        }
        String string = SFResourceConstants.bru(this.yut.getResourceType()).fjh();
        switch (this.jkj()) {
            case 1: {
                this.asm(false);
                this.asn(false);
                return string + " Inactive";
            }
            case 0: {
                this.asm(false);
                this.asn(false);
                return string + " No owner";
            }
            case 3: {
                if (this.MessageDelegator.fcs().TotalTime < this.ghp + this.yuz) {
                    return null;
                }
                double d = this.yuw + this.yuv - this.MessageDelegator.fcs().TotalTime;
                if (d <= 0.0) {
                    this.asm(false);
                    this.asl(false);
                    return string + " Active";
                }
                this.ghp = this.MessageDelegator.fcs().TotalTime;
                return string + " Recharging " + (int)Math.ceil(d);
            }
            case 11: {
                if (this.MessageDelegator.fcs().TotalTime < this.yuu + this.yuz) {
                    return null;
                }
                long l = (long)(this.yuu + 3600.0 - this.MessageDelegator.fcs().TotalTime);
                if (l <= 0L) {
                    this.asn(false);
                    this.asl(false);
                    return string + " Active";
                }
                this.ghp = this.MessageDelegator.fcs().TotalTime;
                String string2 = String.format("%d min, %d sec", TimeUnit.MILLISECONDS.toMinutes(l *= 1000L), TimeUnit.MILLISECONDS.toSeconds(l) - TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(l)));
                return string + " Restoring " + string2;
            }
            case 6: {
                this.asm(false);
                this.asn(false);
                return string + " Active";
            }
        }
        return "Unknown State";
    }

    public void cdc(int n) {
        if (n == 0) {
            this.yuv = 60.0;
            return;
        }
        if (n == 1) {
            this.yuv = 45.0;
            return;
        }
        if (n == 2) {
            this.yuv = 30.0;
            return;
        }
        assert (false) : "Level :" + n;
    }

    @Override
    public boolean aaa(SFMessageBase sFMessageBase, cgf cgf2) {
        switch (sFMessageBase.kor()) {
            case 19458: {
                this.aab((eqk)sFMessageBase);
                break;
            }
            case 7965: 
            case 7982: 
            case 9251: 
            case 11107: 
            case 12812: 
            case 13887: 
            case 18180: 
            case 18703: 
            case 18736: 
            case 24582: {
                this.yur.abb(sFMessageBase);
                break;
            }
            default: {
                return false;
            }
        }
        return true;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 19458: {
                this.aab((eqk)sFMessageBase);
                break;
            }
            case 7965: 
            case 7982: 
            case 9251: 
            case 11107: 
            case 12813: 
            case 13887: 
            case 18180: 
            case 18703: 
            case 18736: 
            case 24582: {
                this.yur.abb(sFMessageBase);
            }
        }
    }

    @Override
    protected void afg(int n, int n2) {
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFTeleportationChamberStructure", "createStructure(): MessageDelegator is null");
            assert (false);
            return;
        }
        if (this.kwc == null) {
            nhv.aav(5, "SFTeleportationChamberStructure", "createStructure(): ElementInfo is null");
            assert (false);
            return;
        }
        eqj eqj2 = (eqj)this.MessageDelegator.aap(19457, this.getGUID(), net.bpae);
        eqj2.aai(n);
        eqj2.blt(n2);
        eqj2.avn(true);
        eqj2.setPosition(this.kwc.getPosition());
        eqj2.setRotation(this.kwc.getRotation());
        eqj2.bgj(this.getGUID());
        this.MessageDelegator.abd(eqj2);
    }

    @Override
    protected void aab(eqk eqk2) {
        if (eqk2.afui == null) {
            nhv.aav(5, "SFTeleportationChamberStructure", "handleBuildingCreateResponse(): Building is null");
            this.ysl = true;
            assert (false);
            return;
        }
        if (eqk2.qze == null) {
            nhv.aav(5, "SFTeleportationChamberStructure", "handleBuildingCreateResponse(): BuildingGUID is null");
            this.ysl = true;
            assert (false);
            return;
        }
        if (SFResourceConstants.btf(eqk2.afui.getResourceType())) {
            if (eqk2.hqo() < yso) {
                super.aab(eqk2);
                return;
            }
            this.ysl = true;
            if (eqk2.hqo() == ysp) {
                this.aac(eqk2);
                return;
            }
            if (eqk2.hqo() == yso) {
                if (this.yut == null) {
                    nhv.aav(5, "SFTeleportationChamberStructure", "handleBuildingCreateResponse(): ExternalBuildingServer is null");
                    assert (false);
                    return;
                }
                this.aaw(this.yut);
                this.yut = null;
                this.aaa(null);
            }
            this.yut = eqk2.kra();
            this.aaa(this.yut);
            this.yut.aaa(this);
            this.cdc(this.dxx());
            if (eqk2.hqo() == ysr) {
                this.jjp();
                this.yut.gxe();
                this.jjq();
                if (SFResourceConstants.btd(this.yut.getResourceType())) {
                    this.cdd(ysq);
                }
            } else {
                this.hkp();
                this.yut.gxe();
            }
            if (eqk2.hqo() != ysr) {
                this.aaa(this.gbc(), 15.0f, SFAttributeTypes$AttributeBlockingTypes.BLOCK_ALL_CHANGES);
            }
            return;
        }
        this.yus = eqk2.kra();
        SFVector3 sFVector3 = this.kwc.getPosition();
        this.yus.gdz().ado(sFVector3);
        this.yus.gdz().aag(this.kwc.getRotation());
        this.MessageDelegator.aaa(this.yus);
        this.yus.gxe();
        this.yus.aaa(this);
    }

    @Override
    protected void jiu() {
        super.jiu();
        if (this.yut == null) {
            nhv.aav(5, "SFTeleportationChamberStructure", "notifyAnimationUpDone(): ExternalBuildingServer is null");
            assert (false);
            return;
        }
        if (SFResourceConstants.btd(this.yut.getResourceType())) {
            this.cdd(ysq);
            this.asl(true);
        } else {
            this.asl(true);
        }
    }

    @Override
    protected void hkr() {
        super.hkr();
        this.asl(true);
    }

    @Override
    protected void jjr() {
        if (this.yus == null) {
            nhv.aav(5, "SFTeleportationChamberStructure", "startAnimatingDown(): InternalBuildingServer is null");
            assert (false);
            return;
        }
        this.aaw(this.yus);
        this.yus = null;
        super.jjr();
        this.asl(true);
    }

    private void cdd(int n) {
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFTeleportationChamberStructure", "createPortal(): MessageDelegator is null");
            assert (false);
            return;
        }
        if (this.kwc == null) {
            nhv.aav(5, "SFTeleportationChamberStructure", "createPortal(): ElementInfo is null");
            assert (false);
            return;
        }
        eqj eqj2 = (eqj)this.MessageDelegator.aap(19457, this.getGUID(), net.bpae);
        eqj2.aai(SFResourceConstants.btg(this.yut.getResourceType()));
        eqj2.blt(n);
        eqj2.avn(true);
        eqj2.setPosition(this.kwc.getPosition());
        eqj2.setRotation(this.kwc.getRotation());
        eqj2.bgj(this.getGUID());
        this.MessageDelegator.abd(eqj2);
    }

    private void aac(eqk eqk2) {
        if (eqk2.kra() == null) {
            nhv.aav(5, "SFTeleportationChamberStructure", "changeStructureDamage(): Message.Building is null");
            assert (false);
            return;
        }
        super.aax(eqk2.kra());
        this.yut = eqk2.kra();
        this.yut.aaa(this);
        this.yut.aaa(this);
        this.yut.gxe();
    }

    @Override
    public void jik() {
        super.jik();
    }

    @Override
    public void dyf() {
        if (this.yus != null) {
            this.aaw(this.yus);
            this.yus = null;
        }
        if (this.yut != null) {
            this.yut = null;
        }
        super.dyf();
    }

    @Override
    protected void cqy() {
        super.cqy();
        this.asl(true);
    }

    @Override
    protected void aaw(SFPhysicalObject sFPhysicalObject) {
        if (sFPhysicalObject == null) {
            nhv.aav(5, "SFTeleportationChamberStructure", "removeStructure(): PO is null");
            assert (false);
            return;
        }
        if (!(sFPhysicalObject instanceof cru)) {
            nhv.aav(5, "SFTeleportationChamberStructure", "removeStructure(): PO isn't SFBuildingServer but " + String.valueOf(sFPhysicalObject));
            assert (false);
            return;
        }
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFTeleportationChamberStructure", "removeStructure(): MessageDelegator is null");
            assert (false);
            return;
        }
        cru cru2 = (cru)sFPhysicalObject;
        eqp eqp2 = (eqp)this.MessageDelegator.aap(19459, this.getGUID(), net.bpae);
        eqp2.awm(cru2.getGUID());
        eqp2.avq(true);
        this.MessageDelegator.abd(eqp2);
        this.MessageDelegator.aoi(cru2.getGUID());
        super.aaw(sFPhysicalObject);
        this.asl(true);
    }

    @Override
    public void aaa(SFPhysicalObject sFPhysicalObject, afu afu2) {
        boolean bl = this.isEnabled();
        super.aaa(sFPhysicalObject, afu2);
        if (!bl && this.isEnabled() && this.yut != null && SFResourceConstants.btd(this.yut.getResourceType())) {
            this.yuu = this.MessageDelegator.fcs().TotalTime;
            this.asn(true);
            this.asl(true);
        }
    }

    @Override
    public bbl gwy() {
        if (this.yut == null) {
            return null;
        }
        return this.yut.gxv();
    }

    public boolean jkk() {
        return this.yux;
    }

    public void asl(boolean bl) {
        this.yux = bl;
    }

    public double jkl() {
        return this.yuw;
    }

    public void afk(double d) {
        this.yuw = d;
    }

    public boolean jkm() {
        return this.yuy;
    }

    public void asm(boolean bl) {
        this.yuy = bl;
    }

    public boolean jkn() {
        return this.lon;
    }

    public void asn(boolean bl) {
        this.lon = bl;
    }
}

