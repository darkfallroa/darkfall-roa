// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.trigger.SFTriggerVolumeDefinition;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class rsb
extends duw {
    public static final String cqms = "SFTriggerVolumeRepresentationObject";
    private static final int cqmt = 24;
    private static final int cqmu = 16;
    private SFTriggerVolumeDefinition cqki = new SFTriggerVolumeDefinition();
    private SFGUID cqmv = null;
    private boolean cqmw = false;

    public rsb() {
        this.ObjectType = 168;
    }

    public SFTriggerVolumeDefinition xqj() {
        return this.cqki;
    }

    public void aaf(SFTriggerVolumeDefinition sFTriggerVolumeDefinition) {
        if (sFTriggerVolumeDefinition != null) {
            this.cqki = sFTriggerVolumeDefinition;
        }
    }

    @Override
    public void aab(duz duz2) {
        super.aab(duz2);
        if (!(duz2 instanceof rsb)) {
            return;
        }
        rsb rsb2 = (rsb)duz2;
        SFTriggerVolumeDefinition sFTriggerVolumeDefinition = new SFTriggerVolumeDefinition();
        sFTriggerVolumeDefinition.Name = this.cqki.Name + "_copy";
        sFTriggerVolumeDefinition.cqlc = this.cqki.cqlc;
        sFTriggerVolumeDefinition.Position = new SFVector3(this.cqki.Position);
        sFTriggerVolumeDefinition.Radius = this.cqki.Radius;
        sFTriggerVolumeDefinition.cqfx = this.cqki.cqfx;
        sFTriggerVolumeDefinition.cqld = this.cqki.cqld;
        sFTriggerVolumeDefinition.cqle = this.cqki.cqle;
        sFTriggerVolumeDefinition.Rotation = new SFVector3(this.cqki.Rotation);
        sFTriggerVolumeDefinition.cqlf = this.cqki.cqlf;
        sFTriggerVolumeDefinition.Enabled = this.cqki.Enabled;
        sFTriggerVolumeDefinition.cqlj.addAll(this.cqki.cqlj);
        sFTriggerVolumeDefinition.cqlk.addAll(this.cqki.cqlk);
        rsb2.aaf(sFTriggerVolumeDefinition);
    }

    @Override
    public void initialize() {
        if (!SFDarkfallConfig.bpli) {
            nhv.aav(5, cqms, "initialize() Representation objects belong to the World Builder only");
            return;
        }
        this.ObjectDescriptionFilename = "gizmos\\gizmo_spawnpoint_01.xml";
        if (this.Rotation == null) {
            this.Rotation = new nir();
        }
        super.initialize();
        if (this.cqki.Position == null || rsb.ann(this.cqki.Position)) {
            this.cqki.Position = new SFVector3(this.getPosition());
        }
        this.cqmv = this.MessageDelegator.kbu();
        this.jyl();
    }

    @Override
    public void cleanUp() {
        this.jyk();
        super.cleanUp();
    }

    @Override
    public void setPosition(SFVector3 sFVector3) {
        super.setPosition(sFVector3);
        if (sFVector3 == null) {
            return;
        }
        this.cqki.Position = new SFVector3(sFVector3);
        if (this.MessageDelegator == null || this.cqmv == null || !this.cqmw) {
            return;
        }
        nir nir2 = new nir();
        nir2.akb(this.cqki.Rotation);
        miz miz2 = (miz)this.MessageDelegator.aae(1025);
        miz2.blad = sFVector3.x;
        miz2.blae = sFVector3.y;
        miz2.blaf = sFVector3.z;
        miz2.bbm = nir2.x;
        miz2.bbn = nir2.y;
        miz2.bbo = nir2.z;
        miz2.blag = nir2.btms;
        miz2.ahm(this.cqmv);
        miz2.blu(this.GUID);
        miz2.bjk(false);
        miz2.blac = 8;
        this.MessageDelegator.aaa(miz2);
    }

    @Override
    public void setRotation(nir nir2) {
        super.setRotation(nir2);
        if (nir2 == null) {
            return;
        }
        SFVector3 sFVector3 = nir2.shq();
        if (sFVector3 == null) {
            return;
        }
        if (rsb.abg(sFVector3, this.cqki.Rotation)) {
            return;
        }
        this.cqki.Rotation = new SFVector3(sFVector3);
        this.xqw();
    }

    private static boolean abg(SFVector3 sFVector3, SFVector3 sFVector32) {
        if (sFVector3 == null || sFVector32 == null) {
            return sFVector3 == sFVector32;
        }
        return Math.abs(sFVector3.x - sFVector32.x) < 5.0E-4f && Math.abs(sFVector3.y - sFVector32.y) < 5.0E-4f && Math.abs(sFVector3.z - sFVector32.z) < 5.0E-4f;
    }

    public void xqw() {
        if (this.MessageDelegator == null) {
            return;
        }
        this.jyk();
        this.cqmv = this.MessageDelegator.kbu();
        this.jyl();
    }

    public String getDisplayName() {
        if (this.cqki.Name != null && !this.cqki.Name.trim().isEmpty()) {
            return this.cqki.Name + " (" + String.valueOf((Object)this.cqki.cqlc) + (this.cqki.xqn() ? ", rotated" : "") + ")";
        }
        return "unnamed trigger volume";
    }

    private void jyl() {
        if (this.MessageDelegator == null || this.cqmv == null) {
            return;
        }
        mji mji2 = (mji)this.MessageDelegator.aae(1033);
        mji2.bjk(false);
        mji2.blu(this.GUID);
        mji2.ahm(this.cqmv);
        mji2.setPosition(this.cqki.Position);
        mji2.setRotation(new SFVector3(this.cqki.Rotation));
        mji2.apj(0.0f);
        mji2.cfb(0);
        mji2.cfc(0);
        switch (this.cqki.cqlc) {
            case SPHERE: {
                mji2.cvr(1);
                mji2.setRadius(this.cqki.Radius);
                mji2.apk(0.0f);
                mji2.apl(0.0f);
                mji2.apm(0.0f);
                mji2.cez(24);
                mji2.cfa(16);
                break;
            }
            case CYLINDER: {
                mji2.cvr(4);
                mji2.setRadius(this.cqki.Radius);
                mji2.apj(this.cqki.Radius);
                mji2.apl(this.cqki.cqld * 2.0f);
                mji2.apk(0.0f);
                mji2.apm(0.0f);
                mji2.cez(24);
                mji2.cfa(2);
                break;
            }
            default: {
                mji2.cvr(2);
                mji2.setRadius(0.0f);
                mji2.apk(this.cqki.cqfx * 2.0f);
                mji2.apl(this.cqki.cqld * 2.0f);
                mji2.apm(this.cqki.cqle * 2.0f);
                mji2.cez(0);
                mji2.cfa(0);
            }
        }
        this.MessageDelegator.aaa(mji2);
        this.cqmw = true;
    }

    private void jyk() {
        if (this.MessageDelegator == null || this.cqmv == null || !this.cqmw) {
            return;
        }
        mjc mjc2 = (mjc)this.MessageDelegator.aae(1026);
        mjc2.bjk(false);
        mjc2.blu(this.GUID);
        mjc2.cqn(mjc.aiux);
        mjc2.ahm(this.cqmv);
        this.MessageDelegator.aaa(mjc2);
        this.cqmw = false;
        this.cqmv = null;
    }

    private static boolean ann(SFVector3 sFVector3) {
        return sFVector3.x == 0.0f && sFVector3.y == 0.0f && sFVector3.z == 0.0f;
    }
}

