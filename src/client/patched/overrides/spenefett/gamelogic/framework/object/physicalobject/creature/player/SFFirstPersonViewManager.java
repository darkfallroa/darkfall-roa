// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.physicalobject.creature.player;

import java.util.Map;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.physicalobject.creature.player.SFFirstPersonViewManager;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.input.gamelogic.SFCameraManager;
import spenefett.input.gamelogic.SFGamelogicActionHandler;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class SFFirstPersonViewManager
extends ctq {
    private static final boolean rlq = false;
    private String rlr = "human_f_hands.xml";
    private Map qql = ner.rzk();
    public final int[] rls = new int[]{0, 0, 130, 139, 148};
    public final int[] rlt = new int[]{0, 0, 130, 139, 148};
    public final int[] rlu = new int[]{0, 0, 131, 133, 150};
    public final int[] rlv = new int[]{0, 0, 128, 137, 146};
    public final int[] rlw = new int[]{0, 0, 129, 138, 147};
    public final int[] rlx = new int[]{0, 0, 153, 152, 151};
    public final int[] rly = new int[]{0, 0, 127, 136, 145};
    private boolean rlz = false;
    private SFGUID rma;
    private SFGUID rmb;
    private SFVector3 rmc = new SFVector3(-0.015f, -0.28f, -0.06f);
    private SFVector3 rmd = new SFVector3((double)-0.21f, 0.0, 0.0);
    private boolean rme = false;
    private boolean rmf = false;
    private boolean rmg = false;
    private boolean rmh = false;
    private cuh rmi;
    private cuh rmj;
    private boolean rmk = false;
    private FirstPersonModes rml = FirstPersonModes.FP_MODE_UNARMED;
    private double rmm = 0.0;
    private double rmn = 0.0;
    private double rmo = 0.0;
    private double rmp = 0.0;
    private final double rmq = 0.5;
    private boolean aih = true;
    private int rmr = 10;
    private boolean rms = false;
    private final boolean rmt = false;
    private Map rmu = null;
    SFAnimatedMeshObjectClient rmv = null;
    private final double rmw = 60.0;
    private double rmx = 0.0;
    private double rmy;
    private boolean rmz;
    private int pxe;
    private int pxd;
    public static boolean rna;
    private boolean rnb = false;
    private double rnc = 0.0;
    private double rnd = 1.0;
    private boolean rne = false;
    private mnj ShaderMaterialRequest = null;
    private Boolean rnf = null;
    int rng = -1;
    SFGUID rnh = null;

    public void initialize() {
        this.rnc = this.MessageDelegator.fcs().TotalTime;
        if (!this.Initialized) {
            super.initialize();
            this.rmu = afl.acb((String)("animations/" + this.rlr));
            assert (this.rmu != null);
            this.Initialized = true;
        }
    }

    public void doTick(SFGameTime sFGameTime) {
        int n;
        assert (this.Initialized);
        if (this.rnb && sFGameTime.TotalTime > this.rnc + this.rnd) {
            nhv.aav((int)0, (String)"SFFirstPersonViewManager", (String)("doTick() HandsMesh = " + this.rlr));
            this.rnc = sFGameTime.TotalTime;
        }
        if (rna) {
            rna = false;
            if (this.rmk) {
                this.gpv();
            }
        }
        if (this.aih) {
            --this.rmr;
            if (this.rmr > 0) {
                return;
            }
            this.hen();
            this.aih = false;
        } else {
            this.hef();
        }
        if (this.rmk && this.rmz) {
            if (this.rmx == 0.0) {
                this.rmx = 60.0 + 60.0 * Math.random();
            }
            if (sFGameTime.TotalTime > this.rmy + this.rmx) {
                this.rmy = sFGameTime.TotalTime;
            }
        }
        if (this.rmf && this.aab(this.rmi)) {
            this.rmf = false;
        }
        if (this.rmg && this.aab(this.rmj)) {
            this.rmg = false;
        }
        if (this.rmh) {
            this.hek();
        }
        if (this.rmk && this.rmb != null && this.rma != null) {
            n = this.hem();
            if (this.rnf == null || this.rnf != n) {
                this.rnf = n != 0;
                this.aot(n == 0);
            }
        }
        if (this.rmm != 0.0 && sFGameTime.TotalTime >= this.rmm) {
            this.rmm = 0.0;
            this.aab(this.rmi);
        }
        if (this.rmv == null) {
            this.rmv = (SFAnimatedMeshObjectClient)this.MessageDelegator.aad(this.rma);
            if (this.rmv != null) {
                this.rmv.amj(false);
            }
        }
        if (this.rmn != 0.0 && this.rmn + this.rmo <= sFGameTime.TotalTime) {
            this.rmn = 0.0;
            switch (this.pxe) {
                case 2: 
                case 7: {
                    return;
                }
            }
            if (!this.rlz) {
                if (!this.rms) {
                    this.bjn(this.rlt[this.rml.ordinal()]);
                } else if (this.rmv != null && (n = this.rls[this.rml.ordinal()]) != 0) {
                    this.rmv.bed(n);
                }
            }
        }
        if (this.rmp != 0.0 && this.rmp <= sFGameTime.TotalTime) {
            this.hei();
            this.rmp = 0.0;
        }
    }

    private void hef() {
        if (this.rmv == null) {
            return;
        }
        if (this.rmv.gau() == null) {
            return;
        }
        if (this.rgz == null) {
            return;
        }
        if (this.rgz.gpr() == null) {
            return;
        }
        if (this.rgz.gpr().hcb() == null) {
            return;
        }
        if (this.rgz.gpr().hcb().gsr() == null) {
            return;
        }
        if (this.rgz.gpr().gvy() == null) {
            return;
        }
        if (this.ShaderMaterialRequest == null) {
            this.ShaderMaterialRequest = (mnj)this.MessageDelegator.aae(3589);
        }
        float f = this.rgz.gpr().gvy().adf(352);
        float f2 = this.rgz.gpr().gvy().adc(352);
        float f3 = f / f2;
        if ((f3 = 1.0f - f3) > 1.0f) {
            f3 = 1.0f;
        }
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        SFColorRGBA sFColorRGBA = this.rgz.gpr().hcb().gsr();
        this.ShaderMaterialRequest.blu(this.getGUID());
        this.ShaderMaterialRequest.ahm(this.rmv.gau());
        this.ShaderMaterialRequest.alc(0);
        this.ShaderMaterialRequest.dto(0);
        this.ShaderMaterialRequest.dtn(40);
        nmh nmh2 = new nmh(sFColorRGBA.a, sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b);
        nmh nmh3 = new nmh(f3, f3, 1.0f, 1.0f);
        this.ShaderMaterialRequest.aab(nmh2);
        this.ShaderMaterialRequest.aaa(nmh3);
        this.MessageDelegator.aaa((mfr)this.ShaderMaterialRequest);
    }

    public void bjm(int n) {
        this.rlr = SFResourceConstants.brw((int)n);
    }

    public ctq hci() {
        SFFirstPersonViewManager sFFirstPersonViewManager = new SFFirstPersonViewManager();
        sFFirstPersonViewManager.rlr = this.rlr;
        return sFFirstPersonViewManager;
    }

    public void cleanUp() {
        this.rmp = 0.0;
        if (this.MessageDelegator != null) {
            if (this.rmi != null) {
                this.aac(this.rmi);
                this.aad(this.rmi);
                this.rmi = null;
            }
            if (this.rmj != null) {
                this.aac(this.rmj);
                this.aad(this.rmj);
                this.rmj = null;
            }
            if (this.rma != null) {
                this.MessageDelegator.aoi(this.rma);
                if (this.rmb != null) {
                    mkx mkx2 = (mkx)this.MessageDelegator.aae(772);
                    mkx2.blu(this.GUID);
                    mkx2.drl(2);
                    mkx2.setActive(false);
                    mkx2.abu(new SFVector3());
                    mkx2.aac(new nir());
                    mkx2.bim(this.rha.getGUID());
                    mkx2.bin(this.rma);
                    mkx2.axs(this.rmb);
                    this.MessageDelegator.aaa((mfr)mkx2);
                    this.rmb = null;
                }
                this.rma = null;
            }
        }
        super.cleanUp();
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        int n = sFMessageBase.kor();
        switch (n) {
            case 6146: {
                this.aag((gny)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aag(gny gny2) {
        SFPhysicalObject sFPhysicalObject = gny2.ajmn;
        this.MessageDelegator.aaa((SFObject)sFPhysicalObject);
        this.rmi.awv(sFPhysicalObject.getGUID());
    }

    public boolean heg() {
        switch (this.rml.ordinal()) {
            case 0: 
            case 1: {
                return false;
            }
        }
        return true;
    }

    public void heh() {
        if (this.rnh != null) {
            this.hei();
            this.abs(this.rnh, this.rng);
        }
    }

    public void gpv() {
        this.rnh = null;
        this.rng = -1;
        if (this.rmk && this.rmb != null && this.rma != null) {
            this.aot(false);
        }
        this.rmk = false;
        this.rnf = null;
        this.rmp = this.MessageDelegator.fcs().TotalTime + 0.5;
        this.heo();
        this.rml = FirstPersonModes.FP_MODE_UNARMED;
    }

    private void hei() {
        this.rmp = 0.0;
        if (this.MessageDelegator != null) {
            if (this.rmi != null) {
                this.aac(this.rmi);
                this.aad(this.rmi);
                this.rmi = null;
            }
            if (this.rmj != null) {
                this.aac(this.rmj);
                this.aad(this.rmj);
                this.rmj = null;
            }
            this.hel();
            this.heo();
            this.rml = FirstPersonModes.FP_MODE_UNARMED;
        }
    }

    public void abs(SFGUID sFGUID, int n) {
        if (this.rmp != 0.0) {
            this.rmp = 0.0;
            this.hei();
        }
        this.rng = n;
        this.rnh = sFGUID;
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(n);
        String string = null;
        if (njb2 != null && this.rgz != null && this.MessageDelegator != null) {
            string = this.rgz.gpr().hcb().bhc(njb2.getType());
            if (string != null) {
                doi doi2 = this.rgz.gpr().haf();
                switch (cug.rnj[doi2.jbr().ordinal()]) {
                    case 1: {
                        if (this.rmi == null) {
                            afk afk2 = (afk)this.rmu.get("AttachPoint FP Hands Hum_f Staff");
                            assert (afk2 != null);
                            this.rmi = new cuh(this);
                            this.rmi.aol(afk2.amx());
                            this.rmi.awv(this.MessageDelegator.kbu());
                            this.rmi.aom(string);
                            this.rmi.aen(afk2.getRotation());
                            this.rmi.aeo(afk2.amy());
                            this.aaa(this.rmi);
                            this.rmf = true;
                            this.rml = FirstPersonModes.FP_MODE_MAGIC;
                            break;
                        }
                        nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"notifyViewModeChanged() : Cannot double-attach!");
                        break;
                    }
                    case 2: {
                        if (this.rmj != null) break;
                        afk afk3 = (afk)this.rmu.get("AttachPoint FP Hands Hum_f Bow");
                        assert (afk3 != null);
                        this.rmj = new cuh(this);
                        this.rmj.aol(afk3.amx());
                        this.rmj.awv(this.MessageDelegator.kbu());
                        this.rmj.aom(string);
                        this.rmj.aen(afk3.getRotation());
                        this.rmj.aeo(afk3.amy());
                        this.aaa(this.rmj);
                        this.rmg = true;
                        this.rml = FirstPersonModes.FP_MODE_BOW;
                        this.hej();
                        this.aaa(this.rmi, false);
                        break;
                    }
                    case 3: {
                        if (this.rmi != null) break;
                        afk afk4 = (afk)this.rmu.get("AttachPoint FP Hands Hum_f Grenade");
                        assert (afk4 != null);
                        this.rmi = new cuh(this);
                        this.rmi.aol(afk4.amx());
                        this.rmi.awv(this.MessageDelegator.kbu());
                        this.rmi.aom(string);
                        this.rmi.aen(afk4.getRotation());
                        this.rmi.aeo(afk4.amy());
                        this.aaa(this.rmi);
                        this.rmf = true;
                        this.rml = FirstPersonModes.FP_MODE_GRENADE;
                        break;
                    }
                    case 4: {
                        this.rml = FirstPersonModes.FP_MODE_BOW;
                        break;
                    }
                    case 5: {
                        this.rml = FirstPersonModes.FP_MODE_MAGIC;
                        break;
                    }
                    case 6: {
                        return;
                    }
                    default: {
                        return;
                    }
                }
                this.hek();
                this.hep();
            } else {
                String string2 = "MeshDescriptionFilename is null!";
                nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("createNewMeshForResource() : " + string2));
                assert (false) : string2;
            }
        } else {
            String string3 = "ResourceListItem is null!";
            nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("createNewMeshForResource() : " + string3 + ", ItemGUID = " + String.valueOf(sFGUID) + ", ItemResourceType = " + n));
        }
    }

    private void hej() {
        if (this.rmi != null) {
            return;
        }
        assert (this.rmi == null) : "Right Hand resource is not null!";
        int n = this.hcn();
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(n);
        if (njb2 != null) {
            String string = njb2.kfe();
            if (string != null) {
                afk afk2 = (afk)this.rmu.get("AttachPoint FP Hands Hum_f Arrow");
                assert (afk2 != null);
                this.rmi = new cuh(this);
                this.rmi.aol(afk2.amx());
                this.rmi.awv(this.MessageDelegator.kbu());
                this.rmi.aom(string);
                this.rmi.aen(afk2.getRotation());
                this.rmi.aeo(afk2.amy());
                this.aaa(this.rmi);
            } else {
                nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"notifyItemUnsheathed() : AmmoMeshDescriptionFilename is null!");
            }
        } else {
            nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("notifyItemUnsheathed() : Ammo ResourceListItem  = null, for AmmotResourceType = " + n));
        }
    }

    private void aaa(cuh cuh2) {
        cjc cjc2 = cjo.aac((SFMeshObjectConstants.MeshTypes)SFMeshObjectConstants.MeshTypes.MESH_FOR_ITEM);
        cjc2.setGUID(cuh2.her());
        cjc2.amr(cuh2.hev());
        this.MessageDelegator.aaa((SFObject)cjc2);
        cuh2.rnr = cjc2;
    }

    public void anw(boolean bl) {
        if (bl) {
            switch (this.rml.ordinal()) {
                case 2: 
                case 3: 
                case 4: {
                    this.rmk = true;
                    break;
                }
            }
        } else {
            if (this.rmk && this.rmb != null && this.rma != null) {
                this.aot(false);
            }
            this.rmk = false;
            this.rnf = null;
        }
    }

    private boolean aab(cuh cuh2) {
        boolean bl = false;
        if (cuh2 != null && !cuh2.het()) {
            cuh2.aou(this.awu(cuh2.her()));
            if (!cuh2.het()) {
                return bl;
            }
        }
        if (cuh2 != null && cuh2.her() != null && cuh2.hes() == null) {
            cuh2.aww(this.MessageDelegator.kbu());
            mlc mlc2 = (mlc)this.MessageDelegator.aae(775);
            mlc2.bjk(true);
            mlc2.csq(1);
            mlc2.aev(false);
            SFVector3 sFVector3 = cuh2.hew();
            if (sFVector3 == null) {
                sFVector3 = new SFVector3();
            }
            mlc2.abr(sFVector3);
            SFVector3 sFVector32 = cuh2.hex();
            if (sFVector32 == null) {
                sFVector32 = new SFVector3();
            }
            mlc2.abq(sFVector32);
            mlc2.setScale(new SFVector3(1.0f, 1.0f, 1.0f));
            mlc2.aby(cuh2.heu());
            mlc2.bim(this.rma);
            mlc2.bin(cuh2.her());
            mlc2.axs(cuh2.hes());
            mlc2.blu(this.GUID);
            this.MessageDelegator.aaa((mfr)mlc2);
            bl = true;
        }
        return bl;
    }

    private void aac(cuh cuh2) {
        if (cuh2 != null && cuh2.her() != null && cuh2.hes() != null) {
            if (cuh2.hes() != null) {
                mlc mlc2 = (mlc)this.MessageDelegator.aae(775);
                mlc2.csq(2);
                mlc2.aev(false);
                mlc2.abr(new SFVector3());
                mlc2.abq(new SFVector3());
                mlc2.aby(cuh2.heu());
                mlc2.bim(this.rma);
                mlc2.bin(cuh2.her());
                mlc2.axs(cuh2.hes());
                mlc2.blu(this.GUID);
                mlc2.avf(true);
                this.MessageDelegator.aaa((mfr)mlc2);
                this.MessageDelegator.bel(cuh2.hes());
                cuh2.aww(null);
            }
        } else {
            nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("unAttachItemFromHand() : Could not UnAttach. ResourceItemData = " + String.valueOf(cuh2)));
        }
    }

    private void aaa(cuh cuh2, boolean bl) {
        if (cuh2 != null && cuh2.her() != null && cuh2.hes() != null && cuh2.hes() != null) {
            cjc cjc2 = cuh2.rnr;
            cjc2.ama(bl);
        }
    }

    private void aad(cuh cuh2) {
        this.MessageDelegator.aoi(cuh2.her());
    }

    private void hek() {
        if (!this.rme) {
            this.rme = this.awu(this.rma);
            if (!this.rme) {
                this.rmh = true;
                return;
            }
            this.rmh = false;
        }
        if (SFDarkfallConfig.sag() || SFDarkfallConfig.sah()) {
            if (this.rha != null && this.rma != null) {
                mkx mkx2 = (mkx)this.MessageDelegator.aae(772);
                mkx2.blu(this.GUID);
                if (this.rmb == null) {
                    mkx2.drl(1);
                    this.rmb = this.MessageDelegator.kbu();
                } else {
                    mkx2.drl(28);
                }
                mkx2.setActive(true);
                mkx2.abu(this.rmc);
                mkx2.aac(new nir(this.rmd));
                mkx2.bim(this.rha.getGUID());
                mkx2.bin(this.rma);
                mkx2.axs(this.rmb);
                this.MessageDelegator.aaa((mfr)mkx2);
                boolean bl = this.hem();
                if (bl) {
                    this.aot(false);
                } else {
                    this.aos(true);
                }
                this.rnf = bl;
            } else {
                nhv.aav((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("setupFirstPersonObjectsAndRelations() : CameraObject = " + String.valueOf(this.rha) + ", FirstPersonHandsAnimationGUID = " + String.valueOf(this.rma)));
            }
        } else {
            nhv.aav((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"setupFirstPersonObjectsAndRelations() : not Client Version");
        }
    }

    private void hel() {
        if (!this.rmk) {
            return;
        }
        if (this.rme && SFDarkfallConfig.sag() || SFDarkfallConfig.sah()) {
            if (this.rmb != null && this.rha != null && this.rma != null) {
                mkx mkx2 = (mkx)this.MessageDelegator.aae(772);
                mkx2.blu(this.GUID);
                mkx2.drl(16);
                mkx2.setActive(false);
                mkx2.abu(new SFVector3());
                mkx2.aac(new nir());
                mkx2.bim(this.rha.getGUID());
                mkx2.bin(this.rma);
                mkx2.axs(this.rmb);
                this.MessageDelegator.aaa((mfr)mkx2);
                this.aos(false);
            } else {
                nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("removeFirstPersonObjectsAndRelations() : \nFirstPersonViewActive = " + this.rmk + "\n\n"));
                nhv.aav((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("removeFirstPersonObjectsAndRelations() : CameraToObjectRelationGUID = " + String.valueOf(this.rmb) + ", CameraObject = " + String.valueOf(this.rha) + ", FirstPersonHandsAnimationGUID = " + String.valueOf(this.rma)));
            }
        } else {
            nhv.aav((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"removeFirstPersonObjectsAndRelations() : not Client Version");
        }
    }

    private void aos(boolean bl) {
        gdf gdf2 = (gdf)this.MessageDelegator.aap(1029, this.GUID, this.rma);
        gdf2.cqm(2);
        gdf2.setVisible(bl);
        this.MessageDelegator.abd((SFMessageBase)gdf2);
    }

    private void aot(boolean bl) {
        if (this.rmb == null || this.rha == null || this.rma == null) {
            return;
        }
        if (SFDarkfallConfig.sag() || SFDarkfallConfig.sah()) {
            mkx mkx2 = (mkx)this.MessageDelegator.aae(772);
            mkx2.blu(this.GUID);
            mkx2.drl(16);
            mkx2.setActive(bl);
            mkx2.abu(bl ? this.rmc : new SFVector3());
            mkx2.aac(bl ? new nir(this.rmd) : new nir());
            mkx2.bim(this.rha.getGUID());
            mkx2.bin(this.rma);
            mkx2.axs(this.rmb);
            this.MessageDelegator.aaa((mfr)mkx2);
            this.aos(bl);
            this.aaa(this.rmi, bl);
            this.aaa(this.rmj, bl);
        }
    }

    private boolean hem() {
        if (this.MessageDelegator == null) {
            return false;
        }
        SFObject sFObject = null;
        try {
            sFObject = ((dxg)this.MessageDelegator).kbs().aad(net.bpbg);
        }
        catch (Exception exception) {
            return false;
        }
        if (!(sFObject instanceof SFGamelogicActionHandler)) {
            return false;
        }
        SFCameraManager sFCameraManager = ((SFGamelogicActionHandler)sFObject).qir();
        return sFCameraManager != null && sFCameraManager.qhs();
    }

    private void hen() {
        this.rma = this.MessageDelegator.kbu();
        fxx fxx2 = (fxx)this.MessageDelegator.aap(11521, this.GUID, net.bowh);
        fxx2.avo("xml-files/object/animation/" + this.rlr);
        fxx2.bhv(this.rma);
        fxx2.axh(true);
        fxx2.ams(false);
        if (this.rha != null) {
            fxx2.setPosition(this.rha.getPosition());
        } else {
            nhv.aav((int)4, (String)"SFFirstPersonViewManager", (String)"setupFirstPersonAnimations() No CameraObject Found!");
            fxx2.setPosition(new SFVector3());
        }
        fxx2.setRotation(new SFVector3());
        fxx2.aae(SFMeshObjectConstants.MeshTypes.FIRST_PERSON_HANDS);
        this.MessageDelegator.abd((SFMessageBase)fxx2);
    }

    public void aaa(dmd dmd2, float f) {
        this.rmz = false;
        if (!this.rmk) {
            return;
        }
        if (this.rml == FirstPersonModes.FP_MODE_UNARMED) {
            return;
        }
        switch (dmd2.gmb()) {
            case 983046: 
            case 983047: 
            case 983049: 
            case 983050: 
            case 983051: 
            case 983053: 
            case 983072: 
            case 983076: {
                break;
            }
            case 0x10000E: 
            case 0x10000F: 
            case 0x100012: 
            case 1048616: 
            case 1048617: 
            case 1048620: {
                break;
            }
            case 65539: 
            case 65540: 
            case 65566: {
                break;
            }
            case 167772277: {
                if (this.rmi != null) {
                    this.rmf = true;
                    this.aaa(this.rmi, true);
                }
                this.aaw(dmd2.gmb(), f);
                this.rms = true;
                break;
            }
            case 0x2000072: {
                this.aaw(dmd2.gmb(), f);
                this.rms = true;
                break;
            }
            case 0x3000077: {
                this.aaw(dmd2.gmb(), f);
                if (this.rmi != null) {
                    this.aac(this.rmi);
                    if (this.rmi != null) {
                        this.aaa(this.rmi, false);
                    }
                }
                this.rms = false;
                break;
            }
            case 33554547: 
            case 33554548: 
            case 33554638: 
            case 33554639: 
            case 0x20000D0: 
            case 33554783: 
            case 33554784: 
            case 33554785: {
                this.aaw(dmd2.gmb(), f);
                this.rms = false;
                break;
            }
            case 149: {
                this.aaw(dmd2.gmb(), f);
                this.rms = false;
                break;
            }
            default: {
                nhv.aav((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("startSkillAnimation() : Unknown State = " + dmd2.gmb() + ", Name: " + dmd2.iyx()));
                if (!this.rms) break;
                return;
            }
        }
    }

    public void aaa(dmd dmd2) {
        switch (dmd2.gmb()) {
            case 0x2000072: 
            case 167772277: {
                this.rms = false;
                break;
            }
        }
        eni eni2 = (eni)this.MessageDelegator.aap(7426, this.GUID, this.rma);
        eni2.afpz = dmd2.gmb();
        this.MessageDelegator.abf((SFMessageBase)eni2);
    }

    public void bje(int n) {
        this.pxd = n;
        switch (this.pxe) {
            case 2: 
            case 7: {
                return;
            }
        }
        this.rmz = false;
        int n2 = 0;
        if (this.pxd == 1) {
            this.rmy = this.MessageDelegator.fcs().TotalTime;
            this.rmz = true;
            this.rmx = 0.0;
            this.rlz = false;
            this.rmn = this.rmy;
            if (this.rms) {
                if (this.rmv != null) {
                    int n3 = this.rls[this.rml.ordinal()];
                    if (n3 != 0) {
                        this.rmv.bed(n3);
                    }
                } else {
                    nhv.aav((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"startSkillAnimation() : HandsMesh is null!");
                }
            }
        } else if (this.pxd == 2) {
            if (this.rms) {
                if (this.rmv != null) {
                    int n4 = this.rlv[this.rml.ordinal()];
                    if (n4 != 0) {
                        this.rmv.bed(n4);
                    }
                } else {
                    nhv.aav((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"startSkillAnimation() : HandsMesh is null!");
                }
                return;
            }
            if (this.rmn == 0.0) {
                n2 = this.rlv[this.rml.ordinal()];
            }
            this.rlz = true;
        } else if (this.pxd == 3) {
            if (this.rms) {
                if (this.rmv != null) {
                    int n5 = this.rlw[this.rml.ordinal()];
                    if (n5 != 0) {
                        this.rmv.bed(n5);
                    }
                } else {
                    nhv.aav((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"startSkillAnimation() : HandsMesh is null!");
                }
                return;
            }
            if (this.rmn == 0.0) {
                n2 = this.rlw[this.rml.ordinal()];
            }
            this.rlz = true;
        } else if (this.pxd == 4) {
            if (this.rms) {
                if (this.rmv != null) {
                    int n6 = this.rlx[this.rml.ordinal()];
                    if (n6 != 0) {
                        this.rmv.bed(n6);
                    }
                } else {
                    nhv.aav((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"startSkillAnimation() : HandsMesh is null!");
                }
                return;
            }
            if (this.rmn == 0.0) {
                n2 = this.rlx[this.rml.ordinal()];
            }
            this.rlz = true;
        }
        if (n2 != 0 && !this.rms && this.rmk) {
            this.bjn(n2);
        }
    }

    public void bik(int n) {
        this.pxe = n;
        switch (this.pxe) {
            case 2: 
            case 7: {
                int n2;
                if (!this.rms) {
                    this.bjn(this.rly[this.rml.ordinal()]);
                    break;
                }
                if (this.rmv == null || (n2 = this.rly[this.rml.ordinal()]) == 0) break;
                this.rmv.bed(n2);
            }
        }
    }

    private void heo() {
        if (this.MessageDelegator != null) {
            int n = 0;
            switch (this.rml.ordinal()) {
                case 0: {
                    break;
                }
                case 2: {
                    n = 127;
                    break;
                }
                case 4: {
                    n = 145;
                    break;
                }
                case 3: {
                    n = 136;
                    break;
                }
                case 1: {
                    return;
                }
                default: {
                    assert (false);
                    break;
                }
            }
            this.bjn(n);
        }
    }

    private void hep() {
        if (this.MessageDelegator == null) {
            return;
        }
        int n = 0;
        n = !this.rlz ? this.rlt[this.rml.ordinal()] : this.heq();
        this.bjn(n);
    }

    private int heq() {
        switch (this.pxe) {
            case 2: 
            case 7: {
                return this.rly[this.rml.ordinal()];
            }
        }
        switch (this.pxd) {
            case 1: {
                return this.rlt[this.rml.ordinal()];
            }
            case 2: {
                return this.rlv[this.rml.ordinal()];
            }
            case 3: 
            case 4: {
                return this.rlw[this.rml.ordinal()];
            }
        }
        nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("getStateForMovementMode() : Invalid ModementMode = " + this.pxd));
        return 0;
    }

    private void bjn(int n) {
        this.aaw(n, 0.0f);
    }

    private void aaw(int n, float f) {
        if (n == 0) {
            return;
        }
        if (this.MessageDelegator != null) {
            enh enh2 = (enh)this.MessageDelegator.aap(7425, this.GUID, this.rma);
            enh2.pou = n;
            enh2.glh = f;
            this.MessageDelegator.abf((SFMessageBase)enh2);
        } else {
            nhv.aav((int)5, (String)"SFFirstPersonViewManager", (String)"sendStartAnimationMessage() Cannot Start Animation. MessageDelegator is null!");
        }
    }

    private boolean awu(SFGUID sFGUID) {
        boolean bl = false;
        cjc cjc2 = (cjc)this.MessageDelegator.aad(sFGUID);
        if (cjc2 != null && cjc2.isReadyToRun()) {
            bl = true;
        }
        return bl;
    }

    public void bij(int n) {
        switch (n) {
            case 1: {
                this.anw(true);
                if (!this.rne) break;
                this.hep();
                break;
            }
            case 2: {
                this.heo();
                this.anw(false);
                this.rne = true;
                return;
            }
            case 3: {
                break;
            }
            case 4: {
                this.anw(true);
                break;
            }
            case 5: {
                break;
            }
            default: {
                return;
            }
        }
        this.rne = false;
    }
}

