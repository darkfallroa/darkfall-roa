// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class cji
extends SFAnimatedMeshObjectClient {
    private ckq pof = null;
    private SFGUID alrs = null;
    private int bqao = 0;
    private SFGUID bqiw = null;
    private nip cexr = null;
    private int chyd = Integer.MIN_VALUE;
    private boolean cnmn = false;
    private SFGUID cnmo = null;
    private int cnmp = Integer.MIN_VALUE;

    public cji(SFMeshObjectConstants.MeshTypes meshTypes) {
        super(meshTypes);
    }

    public final void wxa() {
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

    public final void aas(nip nip2) {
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

    public final SFGUID wxd() {
        return this.alrs;
    }

    public final ckq gda() {
        return this.pof;
    }

    @Override
    public void cleanUp() {
        if (this.pof != null) {
            this.MessageDelegator.aoi(this.pof.getGUID());
        }
        super.cleanUp();
    }

    @Override
    public void gbh() {
        this.plc = true;
        switch (cjj.poh[this.pld.ordinal()]) {
            case 1: 
            case 2: {
                ckf ckf2 = new ckf((cjc)((Object)this));
                ckf2.setGUID(this.MessageDelegator.kbu());
                ckf2.amn(false);
                ckf2.amp(false);
                ckf2.aib(30.0f);
                ckf2.aic(12.0f);
                this.MessageDelegator.aaa((SFObject)ckf2);
                this.pof = ckf2;
                this.pof.gds();
                break;
            }
            case 3: {
                ckf ckf3 = new ckf((cjc)((Object)this));
                ckf3.setGUID(this.MessageDelegator.kbu());
                ckf3.amn(false);
                ckf3.amp(true);
                this.MessageDelegator.aaa((SFObject)ckf3);
                this.pof = ckf3;
                this.pof.gds();
                break;
            }
            case 4: {
                ckj ckj2 = new ckj((cko)this);
                ckj2.setGUID(this.MessageDelegator.kbu());
                ckj2.amv(true);
                ckj2.amw(true);
                ckj2.amx(true);
                ckj2.amy(true);
                this.plp = ckj2;
                this.MessageDelegator.aaa((SFObject)this.plp);
                ckf ckf4 = new ckf((cjc)((Object)this));
                ckf4.setGUID(this.MessageDelegator.kbu());
                ckf4.amn(false);
                ckf4.amp(true);
                this.MessageDelegator.aaa((SFObject)ckf4);
                this.pof = ckf4;
                this.pof.gds();
                break;
            }
            case 5: {
                boolean bl = true;
                if (SFResourceConstants.bvf((int)this.ResourceType)) {
                    bl = false;
                }
                ckf ckf5 = new ckf((cjc)((Object)this));
                ckf5.setGUID(this.MessageDelegator.kbu());
                ckf5.amn(false);
                ckf5.amp(bl);
                this.MessageDelegator.aaa((SFObject)ckf5);
                this.pof = ckf5;
                this.pof.gds();
                break;
            }
            case 6: {
                ckf ckf6 = new ckf((cjc)((Object)this));
                ckf6.setGUID(this.MessageDelegator.kbu());
                ckf6.amn(false);
                ckf6.amp(false);
                ckf6.amq(true);
                ckf6.ahy(0.8f);
                ckf6.ahz(1.6f);
                ckf6.aia(0.0f);
                this.MessageDelegator.aaa((SFObject)ckf6);
                this.pof = ckf6;
                this.pof.gds();
                break;
            }
            default: {
                super.gbh();
            }
        }
    }

    @Override
    public void aaa(asq asq2) {
        switch (asq2.dhv) {
            case 5: {
                this.aab(((asp)asq2).gls);
                break;
            }
            case 6: {
                this.amq(((asu)asq2).Value);
                break;
            }
            case 7: {
                this.aaa(((ase)asq2).glk);
                break;
            }
            case 8: {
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
                if (this.alrs != null && this.pld == SFMeshObjectConstants.MeshTypes.MESH_FOR_MOUNT && this.cexr == null) break;
                this.vit();
                break;
            }
            default: {
                super.aaa(asq2);
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        nip nip2;
        super.doTick(sFGameTime);
        if (this.cnmn || this.cexr == null || this.alrs == null || this.pof == null || !this.plc) {
            return;
        }
        if (this.bqiw == null) {
            this.vit();
        }
        if ((nip2 = qtm.bsh((SFGUID)this.alrs)) == null || nip2.btmc == this.chyd) {
            return;
        }
        this.chyd = nip2.btmc;
        nip nip3 = qxp.aab((nip)this.cexr, (nip)nip2);
        if (this.bqiw == null) {
            this.cnmp = Math.max(this.cnmp, nip3.btmc);
            this.pof.aad(nip3);
        }
        this.adp(nip3.shh());
        this.aah(nip3.shj());
        if (this.cza != null) {
            this.cza.aap(this.gav(), this.gax());
        }
    }

    private void aab(nip nip2) {
        if (!SFMeshObjectConstants.aab((SFMeshObjectConstants.MeshTypes)this.pld)) {
            return;
        }
        if (!this.plc) {
            return;
        }
        if (this.pof == null) {
            nhv.aav((int)5, (String)"SFAnimatedMeshObjectStreamingClient", (String)("handlePositionalData() StreamControllerManager is null. MeshType=" + String.valueOf(this.pld)));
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
            nip nip4 = qtm.bsh((SFGUID)this.alrs);
            if (nip4 != null) {
                this.chyd = nip4.btmc;
                nip3 = qxp.aab((nip)nip2, (nip)nip4);
            } else {
                nip3 = null;
            }
            if (this.bqiw == null) {
                if (nip4 == null) {
                    return;
                }
                nip2 = nip3;
            }
        } else {
            this.cexr = null;
        }
        this.cnmp = Math.max(this.cnmp, nip2.btmc);
        LocalMonsterGait.pose(this, nip2);
        if (nip2.btmd) {
            this.pof.aac(nip2);
        } else {
            this.pof.aad(nip2);
        }
        if (nip3 != null) {
            this.adp(nip3.shh());
            this.aah(nip3.shj());
        }
        if (this.cza != null) {
            this.cza.aap(this.gav(), this.gax());
        }
    }

    private void vit() {
        SFGUID sFGUID;
        SFGUID sFGUID2 = sFGUID = this.alrs == null ? null : qtm.bsj((SFGUID)this.alrs);
        if (sFGUID == null ? this.bqiw == null : sFGUID.equals((Object)this.bqiw)) {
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
            if (sFGUID != null && this.pld == SFMeshObjectConstants.MeshTypes.MESH_FOR_MOUNT) {
                this.wxc();
            }
        }
    }
}

