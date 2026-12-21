// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class ajv
extends cgf {
    public static final String egy = "prop\\all\\pc_dead\\player_character_tomb_stone_01.xml";
    public static final String egz = "special\\tombstone_wildlife_small_01.xml";
    private SFGUID del = null;
    private SFGUID dny = null;
    private int eha = 0;
    private SFVector3 ehb = null;
    private nir ehc = null;
    private czf ehd;
    private boolean ehe = true;
    public float ehf = 0.0f;
    public float ehg = 0.0f;
    private static SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public SFGUID asi() {
        return this.del;
    }

    public void acs(SFGUID sFGUID) {
        this.del = sFGUID;
    }

    public void aen(SFGUID sFGUID) {
        this.dny = sFGUID;
    }

    public boolean bfn() {
        return this.ehe;
    }

    public float bfo() {
        return this.ehf;
    }

    public float bfp() {
        return this.ehg;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.aaa(true, this.del, this.GUID.getOSGUID());
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11015: {
                this.aaa((gwx)sFMessageBase);
                break;
            }
            case 11030: {
                this.aaa((gyr)sFMessageBase);
                break;
            }
            case 11028: {
                this.aaa((gvp)sFMessageBase);
                break;
            }
            case 6146: {
                this.aaa((gny)sFMessageBase);
                break;
            }
            case 6161: {
                this.aab((gnu)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void bfq() {
        assert (this.dny != null);
        assert (this.ehd.hvh() == 4);
        afu afu2 = (afu)this.ehd.gvx().acx(10992);
        if (afu2 == null || Math.random() < (double)afu2.aom()) {
            gnt gnt2 = (gnt)this.MessageDelegator.aap(6160, this.GUID, net.bozr);
            agi agi2 = (agi)this.ehd.gvx().acx(1328);
            gnt2.ajmc = agi2.aqc();
            gnt2.ResourceType = this.eha;
            gnt2.ajmd = this.MessageDelegator.kbz().getTimeInMillis();
            this.MessageDelegator.abd(gnt2);
        } else {
            this.bfr();
        }
    }

    private final void aab(gnu gnu2) {
        Object object;
        Object object2;
        SFVector3 sFVector3 = this.ehd.gdz().gav();
        cxf cxf2 = this.bft();
        cxf2.gdz().ado(sFVector3);
        cxf2.gdz().aag(new nir());
        ddr[] ddrArray = dds.bpz(this.ehd.getResourceType());
        ArrayList arrayList = ner.rzj();
        if (gnu2 != null && (object2 = gnu2.ajme) != null && ((dea[])object2).length != 0) {
            for (dea dea2 : object2) {
                dds.aaa(dea2, arrayList);
            }
        }
        if (ddrArray != null) {
            for (int i = 0; i < ddrArray.length; ++i) {
                object = ddrArray[i];
                arrayList.add(object);
            }
        }
        cxf2.aad(arrayList.toArray(new ddr[arrayList.size()]));
        if (SFDarkfallConfig.sah() && SFDarkfallConfig.bplb) {
            object2 = new dxg();
            ((dxg)object2).setActive(true);
            ((dxg)object2).cfu(0);
            object = ((dxg)this.MessageDelegator).kbs();
            nga nga2 = ngb.sbn().sbp();
            ((SFObject)object2).setGUID(nga2.kbu());
            ((SFObjectSpaceManager)object).aac((dxg)object2);
            cxf2.setGUID(((dxg)object2).kbu());
            cxf2.gdz().setGUID(((dxg)object2).kbu());
            cxf2.hag().fgb().setGUID(((dxg)object2).kbu());
            ((dxg)object2).aaa(cxf2);
        } else {
            this.MessageDelegator.aaa(cxf2);
        }
        this.bfr();
    }

    private void bfr() {
        this.MessageDelegator.aoi(this.ehd.getGUID());
        this.ber();
        this.aaa(false, this.asi(), this.GUID.getOSGUID());
        this.MessageDelegator.aoi(this.GUID);
        gys gys2 = (gys)this.MessageDelegator.aap(11031, this.GUID, net.boyx);
        gys2.afnn = 2;
        gys2.akdc = false;
        gys2.akdd = true;
        gys2.del = this.asi();
        this.MessageDelegator.abd(gys2);
    }

    public final void bfs() {
        assert (this.ehd.hvh() == 3);
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        switch (gxy2.akci) {
            case 13315: {
                break;
            }
            default: {
                super.handleSystemMessageSendingErrorMessage(gxy2);
            }
        }
    }

    private cxf bft() {
        cxf cxf2 = new cxf();
        cxf2.setGUID(this.MessageDelegator.azx(net.boxl));
        cxf2.bhn(SFResourceConstants.ucm);
        cxf2.bli(this.eha);
        if (ddt.tya) {
            cxf2.ady(15.0);
        } else {
            cxf2.ady(600.0);
        }
        agi agi2 = new agi();
        agi2.setType(1328);
        agi agi3 = (agi)this.ehd.gvx().acx(1328);
        String string = "creature";
        if (agi3 != null) {
            string = agi3.aqc();
        }
        agi2.ach("Poor '" + string + "' is lying here..");
        cxf2.gvx().aab(agi2);
        cjz cjz2 = (cjz)cjx.aad(SFMeshObjectConstants$MeshTypes.MESH_FOR_CORPSE);
        cjz2.setGUID(this.MessageDelegator.azx(cxf2.getGUID()));
        if (ResourceTree != null && ResourceTree.adz(this.eha, SFResourceConstants.ucx)) {
            cjz2.amr(egz);
        } else {
            cjz2.amr(egy);
        }
        cjz2.amm(true);
        cxf2.aae(cjz2);
        cef cef2 = new cef();
        cef2.setGUID(this.MessageDelegator.azx(cxf2.getGUID()));
        cef2.bcl(1);
        cef2.aac(SFInventoryConstants$InventoryType.INVENTORY_LOOT_MONSTER);
        cxf2.hag().setGUID(this.MessageDelegator.azx(cxf2.getGUID()));
        cxf2.hag().aab(cef2);
        cxf2.hag().fgb().setObjectType(95);
        return cxf2;
    }

    private void aaa(gvp gvp2) {
        gys gys2 = (gys)this.MessageDelegator.aap(11031, this.GUID, net.boyx);
        gys2.afnn = 1;
        gys2.akdc = false;
        gys2.akdd = true;
        gys2.del = this.del;
        this.MessageDelegator.abd(gys2);
        this.MessageDelegator.aaa(this.ehd);
        this.aag(this.ehd.gdz().getGUID(), true);
    }

    private void aaa(gwx gwx2) {
        if (gwx2.drp <= 0) {
            nhv.aav(5, "SFSessionObjectWildlife", "handleCreateCharacterMessage() CharacterResourceType is invalid.");
            return;
        }
        if (gwx2.aai == null) {
            nhv.aav(5, "SFSessionObjectWildlife", "handleCreateCharacterMessage() CharacterName is null.");
            return;
        }
        if (gwx2.ajra == null) {
            nhv.aav(5, "SFSessionObjectWildlife", "handleCreateCharacterMessage() CharacterPosition is null.");
            return;
        }
        if (gwx2.akah == null) {
            nhv.aav(5, "SFSessionObjectWildlife", "handleCreateCharacterMessage() CharacterRotation is null.");
            return;
        }
        if (!gwx2.aej().equals(this.del)) {
            nhv.aav(5, "SFSessionObjectWildlife", "handleCreateCharacterMessage() SystemOS " + String.valueOf(this.del) + " not " + String.valueOf(gwx2.aej()) + " can send this message.");
            return;
        }
        assert (this.ehd == null);
        this.eha = gwx2.drp;
        this.ehb = gwx2.ajra;
        this.ehc = gwx2.akah;
        this.ehe = gwx2.ehe;
        if (this.ehe) {
            if (gwx2.ehf > 0.0f) {
                this.ehf = gwx2.ehf;
            }
            if (gwx2.ehg > 0.0f) {
                this.ehg = gwx2.ehg;
            }
        }
        gnx gnx2 = (gnx)this.MessageDelegator.aap(6145, this.GUID, net.bpch);
        gnx2.ResourceType = this.eha;
        gnx2.aino = 1;
        gnx2.dpj = this.GUID;
        this.MessageDelegator.abg(gnx2);
    }

    private void aaa(gny gny2) {
        assert (this.ehd == null);
        if (gny2.ajmn == null) {
            nhv.aav(5, "SFSessionObjectWildlife", "handleResourceCreateResponse() Resource could not be created. MessageTag=" + gny2.hqo());
            return;
        }
        this.ehd = (czf)gny2.ajmn;
        cqv cqv2 = this.ehd.gvw();
        assert (cqv2.gat() != null);
        assert (SFMeshObjectConstants.aaa(cqv2.gat()));
        assert (this.ehd.gdz() != null);
        this.ehd.aaa(this);
        cjt cjt2 = (cjt)this.ehd.gdz();
        cjt2.ado(this.ehb);
        cjt2.aag(this.ehc);
        cjt2.bea(this.ehd.getResourceType());
        cqv cqv3 = this.ehd.gvw();
        cqv3.setPosition(cjt2.gav());
        cqv3.setRotation(cjt2.gax());
        this.bfu();
    }

    private void aaa(gyr gyr2) {
        if (this.ehd != null) {
            this.MessageDelegator.aoi(this.ehd.getGUID());
        }
        this.MessageDelegator.aoi(this.GUID);
        this.ber();
        this.aaa(false, this.del, this.GUID.getOSGUID());
        gys gys2 = (gys)this.MessageDelegator.aap(11031, this.GUID, net.boyx);
        gys2.afnn = 2;
        gys2.akdc = false;
        gys2.akdd = true;
        gys2.del = this.del;
        this.MessageDelegator.abd(gys2);
    }

    private void ber() {
        assert (this.dny != null);
        eld eld2 = (eld)this.MessageDelegator.aap(13315, this.GUID, this.dny);
        eld2.acom = true;
        this.MessageDelegator.abd(eld2);
    }

    private void bfu() {
        assert (this.del != null);
        assert (this.ehd != null);
        assert (this.ehd.gdz() != null);
        gvo gvo2 = (gvo)this.MessageDelegator.aap(11027, this.GUID, this.del);
        gvo2.acom = true;
        gvo2.aftq = 8;
        gvo2.eft = this.ehd.getResourceType();
        gvo2.ajyq = this.ehd.getGUID();
        gvo2.gft = this.ehd.gdz().getGUID();
        gvo2.ajyr = null;
        gvo2.ajys = null;
        gvo2.aadh = 0;
        this.MessageDelegator.abc(gvo2);
    }

    private void aaa(boolean bl, SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        gzd gzd2 = (gzd)this.MessageDelegator.aap(11049, this.GUID, net.bozn);
        gzd2.afnn = bl ? 4 : 5;
        gzd2.eeq = sFGUID;
        gzd2.pdx = sFGUID2;
        this.MessageDelegator.abd(gzd2);
    }

    private void aag(SFGUID sFGUID, boolean bl) {
        assert (sFGUID != null);
        int[] nArray = new int[]{5, 7};
        gvi gvi2 = (gvi)this.MessageDelegator.aap(21765, this.GUID, net.boyz);
        gvi2.eeq = this.del;
        gvi2.eer = sFGUID;
        gvi2.ajyk = nArray;
        gvi2.afnn = bl ? 1 : 2;
        this.MessageDelegator.abd(gvi2);
    }
}

