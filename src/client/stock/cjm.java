// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cjm
extends cjc
implements cko {
    private boolean plc = false;
    private ckl plp = null;
    private ckq pof = null;
    private int chye = 0;
    private SFGUID alrs = null;
    private SFGUID bqiw = null;
    private nip cexr = null;
    private int chyd = Integer.MIN_VALUE;
    private boolean cnmn = false;
    private SFGUID cnmo = null;
    private int cnmp = Integer.MIN_VALUE;

    public cjm(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        super(sFMeshObjectConstants$MeshTypes);
    }

    @Override
    public final boolean gas() {
        return this.plc;
    }

    public final ckl gdb() {
        return this.plp;
    }

    public final ckq gdc() {
        return this.pof;
    }

    @Override
    public void cleanUp() {
        if (!this.CleanedUp) {
            if (this.pld == SFMeshObjectConstants$MeshTypes.MESH_FOR_BOAT || this.pld == SFMeshObjectConstants$MeshTypes.MESH_FOR_WARHULK) {
                qtm.adi(this.getGUID(), this.gau());
            }
            if (this.plp != null) {
                this.MessageDelegator.aoi(this.plp.getGUID());
            }
            if (this.pof != null) {
                this.MessageDelegator.aoi(this.pof.getGUID());
            }
            super.cleanUp();
        }
    }

    @Override
    public final boolean ano() {
        return false;
    }

    @Override
    public final void ads(SFVector3 sFVector3) {
        if (this.cza == null) {
            nhv.aav(5, "SFMeshObjectClient", "notifyPhysicsMotionStateUpdated() PhysicalObject is null for meshobject " + String.valueOf(this.GUID));
            nhv.aav(5, "SFMeshObjectClient", "notifyPhysicsMotionStateUpdated() " + this.toString());
            return;
        }
        this.cza.ads(sFVector3);
    }

    @Override
    public final void aaa(nip nip2) {
        if (this.cza == null) {
            nhv.aav(5, "SFMeshObjectClient", "notifyPhysicsMovementUpdated() PhysicalObject is null for meshobject " + String.valueOf(this.GUID));
            nhv.aav(5, "SFMeshObjectClient", "notifyPhysicsMovementUpdated() " + this.toString());
            return;
        }
        this.cza.aae(nip2);
    }

    @Override
    public final void aaa(cod cod2) {
        if (this.cza == null) {
            nhv.aav(5, "SFMeshObjectClient", "notifyPhysicsStateUpdated() PhysicalObject is null for meshobject " + String.valueOf(this.GUID));
            nhv.aav(5, "SFMeshObjectClient", "notifyPhysicsStateUpdated() " + this.toString());
            return;
        }
        this.cza.aaa(cod2);
    }

    @Override
    public void bsd(SFGUID sFGUID) {
    }

    @Override
    public void aao(nip nip2) {
    }

    @Override
    public final void aal(SFVector3 sFVector3, nir nir2) {
        assert (sFVector3 != null);
        assert (nir2 != null);
        this.Position = sFVector3;
        this.Rotation = nir2;
        if (this.cza != null) {
            this.cza.aap(this.gav(), this.gax());
        }
    }

    @Override
    protected void gbf() {
        assert (this.GUID != null);
        assert (this.ple == null);
        assert (this.Position != null);
        assert (this.Rotation != null);
        this.ple = this.GUID;
        mpd mpd2 = (mpd)this.MessageDelegator.aag(1);
        mpd2.dtz(1);
        mpd2.dua(4);
        mpd2.ahm(this.ple);
        mpd2.blu(this.GUID);
        mpd2.bmk(this.FileName);
        mpd2.bnr(true);
        mpd2.bmm("");
        mpd2.bml("");
        mpd2.setPosition(this.Position);
        mpd2.setRotation(this.Rotation);
        mpd2.amu(this.ResourceType);
        this.MessageDelegator.aaa(mpd2);
    }

    @Override
    protected void gbh() {
        this.plc = true;
        switch (this.pld) {
            case GENERIC_MESH: {
                break;
            }
            case MESH_FOR_BOAT: {
                ckj ckj2 = new ckj(this);
                ckj2.setGUID(this.MessageDelegator.kbu());
                ckj2.amv(false);
                ckj2.amw(true);
                ckj2.amx(true);
                ckj2.amy(true);
                this.plp = ckj2;
                this.MessageDelegator.aaa(this.plp);
                ckf ckf2 = new ckf(this);
                ckf2.setGUID(this.MessageDelegator.kbu());
                ckf2.amn(true);
                ckf2.amp(false);
                this.MessageDelegator.aaa(ckf2);
                this.pof = ckf2;
                this.pof.gds();
                break;
            }
            case MESH_FOR_CORPSE: 
            case MESH_FOR_GUNBASE: 
            case MESH_FOR_STRUCTURE: {
                break;
            }
            case MESH_FOR_GUN: {
                this.plp = new ckl(this);
                this.plp.amy(true);
                this.plp.setGUID(this.MessageDelegator.kbu());
                this.MessageDelegator.aaa(this.plp);
                break;
            }
            case MESH_FOR_WARHULK: {
                ckj ckj3 = new ckj(this);
                ckj3.setGUID(this.MessageDelegator.kbu());
                ckj3.amv(true);
                ckj3.amw(true);
                ckj3.amx(true);
                ckj3.amy(true);
                this.plp = ckj3;
                this.MessageDelegator.aaa(this.plp);
                ckf ckf3 = new ckf(this);
                ckf3.setGUID(this.MessageDelegator.kbu());
                ckf3.amn(true);
                ckf3.amp(true);
                this.MessageDelegator.aaa(ckf3);
                this.pof = ckf3;
                this.pof.gds();
                break;
            }
            default: {
                nhv.aav(5, "SFMeshObjectClient", "configureMeshObject() Invalid meshtype provided: " + String.valueOf((Object)this.pld));
                return;
            }
        }
    }

    @Override
    protected void aaa(asq asq2) {
        switch (asq2.dhv) {
            case 5: {
                this.aab(((asp)asq2).gls);
                break;
            }
            case 6: 
            case 7: {
                if (this.pld == SFMeshObjectConstants$MeshTypes.MESH_FOR_WARHULK) break;
                super.aaa(asq2);
                break;
            }
            case 8: {
                if (this.pld != SFMeshObjectConstants$MeshTypes.MESH_FOR_WARHULK) {
                    super.aaa(asq2);
                    break;
                }
                SFGUID sFGUID = ((asm)asq2).cxr;
                if (this.cnmn) {
                    this.cnmo = sFGUID;
                    if (sFGUID != null) break;
                    this.cexr = null;
                    break;
                }
                this.alrs = sFGUID;
                if (this.alrs == null) {
                    this.cexr = null;
                }
                if (this.alrs != null && this.cexr == null) break;
                this.vit();
                break;
            }
            default: {
                super.aaa(asq2);
            }
        }
    }

    public final void wxe() {
        this.cnmn = true;
        this.cnmo = null;
        if (this.bqiw != null && this.plc && this.pof instanceof ckf) {
            this.wxb();
            ((ckf)this.pof).bse(null);
        }
        this.alrs = null;
        this.bqiw = null;
        this.cexr = null;
    }

    public final void aat(nip nip2) {
        this.cnmn = false;
        if (nip2 != null && this.pof != null) {
            this.pof.aac(new nip(this.eyz(nip2.btmc), nip2.shh(), nip2.shj(), true));
            this.adp(nip2.shh());
            this.aah(nip2.shj());
        }
        if (this.cnmo != null) {
            this.alrs = this.cnmo;
            this.cnmo = null;
            if (this.cexr != null) {
                this.vit();
            }
        }
    }

    private void wxb() {
        this.pof.aac(new nip(this.eyz(Integer.MIN_VALUE), this.gav(), this.gax(), true));
    }

    private int eyz(int n) {
        int n2;
        this.cnmp = n2 = Math.max(this.cnmp + 1, n);
        return n2;
    }

    private void wxc() {
        if (this.cexr == null || this.pof == null) {
            return;
        }
        nip nip2 = new nip(this.cexr, this.eyz(this.cexr.btmc + 1), this.cexr.btmd);
        if (nip2.btmd) {
            this.pof.aac(nip2);
        } else {
            this.pof.aad(nip2);
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        nip nip2;
        super.doTick(sFGameTime);
        if (this.cnmn || this.alrs == null || this.cexr == null || this.pof == null || !this.plc) {
            return;
        }
        if (this.bqiw == null) {
            this.vit();
        }
        if ((nip2 = qtm.bsh(this.alrs)) == null || nip2.btmc == this.chyd) {
            return;
        }
        this.chyd = nip2.btmc;
        nip nip3 = qxp.aab(this.cexr, nip2);
        if (this.bqiw == null) {
            this.cnmp = Math.max(this.cnmp, nip2.btmc);
            this.pof.aad(new nip(nip3, nip2.btmc, false));
        }
        this.adp(nip3.shh());
        this.aah(nip3.shj());
        if (this.cza != null) {
            this.cza.aap(this.gav(), this.gax());
        }
    }

    private void vit() {
        SFGUID sFGUID;
        SFGUID sFGUID2 = sFGUID = this.alrs == null ? null : qtm.bsj(this.alrs);
        if (sFGUID == null ? this.bqiw == null : sFGUID.equals(this.bqiw)) {
            return;
        }
        if (!(this.pof instanceof ckf)) {
            return;
        }
        if (sFGUID == null && this.bqiw != null && this.plc) {
            this.wxb();
        }
        if (((ckf)this.pof).bse(sFGUID)) {
            this.bqiw = sFGUID;
            if (sFGUID != null) {
                this.wxc();
            }
        }
    }

    private SFGUID vje() {
        return qtm.bsf(this.getGUID());
    }

    private void aab(nip nip2) {
        Object object;
        if (!SFMeshObjectConstants.aab(this.pld)) {
            return;
        }
        if (!this.plc) {
            return;
        }
        if (this.pof == null) {
            nhv.aav(5, "SFMeshObjectClient", "handlePositionalData() StreamControllerManager is null. MeshType=" + String.valueOf((Object)this.pld));
            return;
        }
        if (nip2 == null) {
            return;
        }
        nip nip3 = nip2;
        if (nip2.cjwu) {
            this.cexr = nip2;
            if (this.alrs == null || this.cnmn) {
                return;
            }
            object = qtm.bsh(this.alrs);
            if (object != null) {
                this.chyd = ((nip)object).btmc;
                nip3 = qxp.aab(nip2, (nip)object);
            } else {
                nip3 = null;
            }
            if (this.bqiw == null) {
                if (object == null) {
                    return;
                }
                nip2 = nip3;
            }
        } else {
            this.cexr = null;
        }
        this.cnmp = Math.max(this.cnmp, nip2.btmc);
        if (nip2.btmd) {
            this.pof.aac(nip2);
        } else {
            this.pof.aad(nip2);
        }
        if (nip3 == null) {
            if (this.cza != null) {
                this.cza.aap(this.gav(), this.gax());
            }
            return;
        }
        this.adp(nip3.shh());
        this.aah(nip3.shj());
        if ((this.pld == SFMeshObjectConstants$MeshTypes.MESH_FOR_BOAT || this.pld == SFMeshObjectConstants$MeshTypes.MESH_FOR_WARHULK) && (object = this.vje()) != null) {
            qtm.aad((SFGUID)object, nip3);
        }
        if (this.cza != null) {
            this.cza.aap(this.gav(), this.gax());
        }
    }
}

