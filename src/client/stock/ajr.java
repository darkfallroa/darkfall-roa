// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class ajr
extends cgf {
    public static final int efh = 1;
    public static final int efi = 2;
    public static final int efj = 3;
    public static final int efk = 4;
    public static final String efl = "Character";
    public static final String efm = "prop\\all\\pc_dead\\player_character_tomb_stone_01.xml";
    public static final String efn = "special\\tombstone_player_characters_01.xml";
    public static final String efo = "special\\tombstone_monsters_01.xml";
    public static final String efp = "special\\tombstone_dragon_01.xml";
    public static final String efq = "special\\tombstone_dragon_ice_01.xml";
    public static final String efr = "special\\player_dropped_item_001.xml";
    protected static final double efs = 30.0;
    private int drx = 0;
    private int dry = 0;
    private SFGUID del = null;
    private SFGUID dgk = null;
    private int eft = 0;
    private String efu = null;
    private SFVector3 efv = null;
    private nir efw = null;
    private String efx = null;
    private boolean efy = false;
    protected css efz;
    private static SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public void ago(int n) {
        this.drx = n;
    }

    public void agp(int n) {
        this.dry = n;
    }

    public SFGUID asi() {
        return this.del;
    }

    public void acs(SFGUID sFGUID) {
        this.del = sFGUID;
    }

    public SFGUID asm() {
        return this.dgk;
    }

    public void acw(SFGUID sFGUID) {
        this.dgk = sFGUID;
    }

    public int bdt() {
        if (!SFDarkfallConfig.sah()) {
            return this.eft;
        }
        if (this.eft == 0 && this.efz != null) {
            return this.efz.getResourceType();
        }
        return this.eft;
    }

    public void ahm(int n) {
        this.eft = n;
    }

    public String bdu() {
        if (this.efz == null || !this.efz.isInitialized()) {
            return this.efu;
        }
        agi agi2 = (agi)this.efz.gvx().acx(1328);
        if (agi2 == null) {
            return this.efu;
        }
        return agi2.aqc();
    }

    public SFVector3 bdv() {
        return this.efv;
    }

    public void aax(SFVector3 sFVector3) {
        this.efv = sFVector3;
    }

    public nir bdw() {
        return this.efw;
    }

    public void aaa(nir nir2) {
        this.efw = nir2;
    }

    public String bdx() {
        return this.efx;
    }

    public void adh(String string) {
        this.efx = string;
    }

    public boolean bdy() {
        return this.efy;
    }

    public void adq(boolean bl) {
        this.efy = bl;
    }

    public final SFGUID bdz() {
        if (this.efz == null) {
            return null;
        }
        return this.efz.getGUID();
    }

    public final void bea() {
        assert (this.efz.hah().goy().gnk() == 4);
        this.beg();
    }

    public final void adr(boolean bl) {
        assert (this.efz.hah().goy().gnk() == 3);
        this.adt(bl);
    }

    public final void aaj(double d) {
        assert (this.efz.hah().goy().gnk() == 2);
        this.aak(d);
    }

    public final void beb() {
        assert (this.efz.hah().goy().fnf());
        this.beh();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 6146: {
                this.aaa((gny)sFMessageBase);
                break;
            }
            case 11527: {
                this.aab((fyh)sFMessageBase);
                break;
            }
            case 11530: {
                this.aaa((fxw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        switch (gxy2.akci) {
            case 11027: {
                break;
            }
            default: {
                super.handleSystemMessageSendingErrorMessage(gxy2);
            }
        }
    }

    private void aaa(cjt cjt2) {
        assert (this.efz != null);
        if (cjt2 == null) {
            this.bei();
            return;
        }
        cqv cqv2 = this.efz.gvw();
        cjt2.setGUID(cqv2.getGUID());
        this.efz.aae(cjt2);
        this.bee();
    }

    private void aab(fyh fyh2) {
        assert (fyh2.aink != null);
        switch (fyh2.nhn) {
            case 2: {
                this.aaa((css)fyh2.aink);
                break;
            }
            case 3: {
                this.aaa((cjt)fyh2.aink);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aaa(gny gny2) {
        if (gny2.ajmn == null) {
            nhv.aav(5, "SFSessionObject", "handleResourceCreateResponse() Resource could not be created. MessageTag=" + gny2.hqo());
            this.bei();
            return;
        }
        switch (gny2.hqo()) {
            case 1: {
                this.aaa((cxg)gny2.ajmn);
                break;
            }
            case 4: {
                this.aab((cxg)gny2.ajmn);
                break;
            }
            case 2: {
                this.aaa((css)gny2.ajmn);
                break;
            }
            default: {
                nhv.aav(5, "SFSessionObject", "handleResourceCreateResponse() Unhandled messagetag received: " + gny2.hqo());
                assert (false);
                return;
            }
        }
    }

    protected void aaa(cxg cxg2) {
    }

    protected void aab(cxg cxg2) {
    }

    private void aaa(css css2) {
        assert (this.efz == null);
        assert (css2 != null);
        this.efz = css2;
        cqv cqv2 = this.efz.gvw();
        assert (cqv2.gat() != null);
        if (SFMeshObjectConstants.aaa(cqv2.gat())) {
            if (this.efz.gdz() == null) {
                this.adi(cqv2.getFileName());
            } else {
                if (this.efz.gdz() == null) {
                    this.bei();
                    return;
                }
                this.bee();
            }
        } else {
            cjc cjc2 = cjx.aad(cqv2.gat());
            cjc2.setGUID(cqv2.getGUID());
            cjc2.amr(cqv2.getFileName());
            this.efz.aae(cjc2);
            this.bee();
        }
    }

    private void adi(String string) {
        fyi fyi2 = (fyi)this.MessageDelegator.aap(11526, this.GUID, net.bowh);
        fyi2.amu(13);
        fyi2.ams(true);
        fyi2.adh(null);
        fyi2.avo(string);
        fyi2.axg(true);
        fyi2.bhw(this.GUID);
        fyi2.blt(3);
        this.MessageDelegator.abc(fyi2);
    }

    private void bec() {
        assert (this.efz == null);
        this.aho(this.eft);
    }

    private void bed() {
        assert (this.efz == null);
        assert (this.efx != null);
        fyi fyi2 = (fyi)this.MessageDelegator.aap(11526, this.GUID, net.bowh);
        fyi2.bhw(this.GUID);
        fyi2.amu(62);
        fyi2.adq(false);
        fyi2.adh(this.efx);
        fyi2.avo(efl);
        fyi2.axg(true);
        fyi2.blt(2);
        this.MessageDelegator.abd(fyi2);
    }

    public final cxf ads(boolean bl) {
        assert (this.efz != null);
        cxf cxf2 = ajr.aaa(bl, this.MessageDelegator, this.bdu(), this.efz.getResourceType());
        cxf2.bli(this.efz.getResourceType());
        return cxf2;
    }

    public static final cxf aaa(boolean bl, ekm ekm2, String string, int n) {
        return ajr.aaa(bl, ekm2, string, n, true);
    }

    public static final cxf aaa(boolean bl, ekm ekm2, String string, int n, boolean bl2) {
        assert (ekm2 != null);
        cxf cxf2 = new cxf();
        cxf2.setGUID(ekm2.azx(net.boxl));
        if (ddt.tya) {
            cxf2.ady(15.0);
        } else if (bl) {
            cxf2.ady(7200.0);
        } else {
            cxf2.ady(600.0);
        }
        if (bl) {
            cxf2.bhn(SFResourceConstants.ucp);
            cxf2.aev(7140.0);
            cxf2.apj(false);
            cxf2.apk(false);
        } else {
            cxf2.bhn(SFResourceConstants.ucm);
            cxf2.aev(60.0);
            cxf2.apj(false);
            cxf2.apk(true);
        }
        agi agi2 = new agi();
        agi2.setType(1328);
        agi2.ach((String)(bl2 ? "Here '" + string + "' rests in peace" : string));
        cxf2.gvx().aab(agi2);
        cjz cjz2 = (cjz)cjx.aad(SFMeshObjectConstants$MeshTypes.MESH_FOR_CORPSE);
        cjz2.setGUID(ekm2.azx(cxf2.getGUID()));
        if (bl) {
            cjz2.amr(efn);
        } else if (n == SFResourceConstants.udm) {
            cjz2.amr(efp);
        } else if (n == SFResourceConstants.udl) {
            cjz2.amr(efq);
        } else {
            cjz2.amr(efo);
        }
        cjz2.amm(true);
        cxf2.aae(cjz2);
        cef cef2 = new cef();
        cef2.setGUID(ekm2.azx(cxf2.getGUID()));
        cef2.bcl(1);
        if (bl) {
            cef2.aac(SFInventoryConstants$InventoryType.INVENTORY_LOOT_PLAYER);
            cef2.alx(string);
        } else {
            cef2.aac(SFInventoryConstants$InventoryType.INVENTORY_LOOT_MONSTER);
            cef2.alx(string);
        }
        cxf2.hag().setGUID(ekm2.azx(cxf2.getGUID()));
        cxf2.hag().aab(cef2);
        cxf2.hag().fgb().setObjectType(95);
        return cxf2;
    }

    protected cxi aaa(String object, cdi cdi2) {
        Object object2;
        Object object3;
        cxi cxi2 = new cxi();
        object = (String)object + "::rt::" + cdi2.getResourceName();
        cxi2.setGUID(this.MessageDelegator.azx(net.boxl));
        int n = cdi2.fnx() || ResourceTree.adz(cdi2.getResourceType(), SFResourceConstants.vfy) ? cdi2.getResourceType() : SFResourceConstants.ucq;
        String string = SFResourceConstants.bsc(n);
        if (cdi2.fnx() && !ResourceTree.adz(cdi2.getResourceType(), SFResourceConstants.vfy)) {
            string = efr;
        }
        if (string == null || string.equalsIgnoreCase("mesh_of_doom.xml")) {
            string = efr;
        }
        cxi2.bhn(n);
        agi agi2 = new agi();
        agi2.setType(1328);
        agi2.ach((String)object);
        cxi2.gvx().aab(agi2);
        afs afs2 = new afs();
        afs2.setType(5552);
        cxi2.gvx().aab(afs2);
        afs2 = new afs();
        afs2.setType(10960);
        cxi2.gvx().aab(afs2);
        if (!cdi2.fnz()) {
            object3 = cdi2.fof().iterator();
            while (object3.hasNext()) {
                object2 = (afm)object3.next();
                cxi2.gvx().aab((afm)object2);
            }
        }
        if ((object3 = (cjz)cjx.aad(SFMeshObjectConstants$MeshTypes.MESH_FOR_CORPSE)) == null) {
            return null;
        }
        ((SFObject)object3).setGUID(this.MessageDelegator.azx(cxi2.getGUID()));
        ((cjc)object3).amr(string);
        ((cjz)object3).amm(false);
        cxi2.aae((cjc)object3);
        afs2.acc(true);
        afs2.acc(true);
        object2 = new cef();
        ((SFObject)object2).setGUID(this.MessageDelegator.azx(cxi2.getGUID()));
        ((cec)object2).bcl(1);
        ((cdb)object2).aac(SFInventoryConstants$InventoryType.INVENTORY_LOOT_DROPPED_ITEM);
        cxi2.hag().setGUID(this.MessageDelegator.azx(cxi2.getGUID()));
        cxi2.hag().aab((cdb)object2);
        cxi2.hag().fgb().setObjectType(95);
        return cxi2;
    }

    public void bee() {
        assert (this.efz != null);
        assert (this.efz.gdz() != null);
        assert (this.efz.hag() != null);
        assert (this.efz.hag().fgb() != null);
        this.efz.aaa(this);
        SFGUID sFGUID = net.aal(this.efz.getGUID(), this.asi().getNodeID(), this.efz.getGUID().getObjectSpaceGUID());
        this.efz.hbg().bbe(sFGUID);
        cjt cjt2 = (cjt)this.efz.gdz();
        cjt2.ado(this.efv);
        cjt2.aag(this.efw);
        cjt2.bea(this.efz.getResourceType());
        if (this.efz.dph()) {
            this.efz.gvx().aam(10944, this.efz.getResourceType());
        }
        this.efz.hag().fgb().setObjectType(55);
        ((cec)this.efz.hag().fgb()).bcl(this.drx);
        cqv cqv2 = this.efz.gvw();
        cqv2.setPosition(cjt2.gav());
        cqv2.setRotation(cjt2.gax());
    }

    protected final void bef() {
        if (this.efy) {
            this.bec();
        } else {
            this.bed();
        }
    }

    public void beg() {
        assert (this.efz != null);
        assert (this.efz.hag() != null);
        assert (this.efz.hag().fgb() != null);
        assert (this.efz.gdz() != null);
        ((cdx)this.efz.hag().fgb()).alj(true);
    }

    public void adt(boolean bl) {
        assert (this.efz != null);
        assert (this.efz.hag() != null);
        assert (this.efz.hag().fgb() != null);
        assert (this.efz.gdz() != null);
        if (bl) {
            this.efz.hag().fgb().fmj().fon();
        } else {
            this.efz.gdz().bea(this.efz.getResourceType());
            if (this.efz.dph()) {
                this.efz.gvx().aam(10944, this.efz.getResourceType());
            }
        }
    }

    public void aak(double d) {
        assert (this.efz != null);
        assert (this.efz.hag() != null);
        assert (this.efz.hag().fgb() != null);
        assert (this.efz.gdz() != null);
        assert (d > 0.0);
        this.efz.hag().fgb().fmj().fon();
        this.efz.gdz().bea(SFResourceConstants.uci);
        this.efz.gvx().aam(10944, SFResourceConstants.uci);
    }

    public void beh() {
        assert (this.efz != null);
        assert (this.efz.hag() != null);
        assert (this.efz.hag().fgb() != null);
        assert (this.efz.gdz() != null);
        this.efz.hag().fgb().fmj().fom();
        this.efz.gdz().bea(this.efz.getResourceType());
        this.efz.gvx().aam(10944, this.efz.getResourceType());
    }

    protected void aaa(fxw fxw2) {
    }

    protected void bei() {
    }

    protected final void bej() {
        assert (this.efz != null);
        assert (this.efz.hag() != null);
        assert (this.efz.hag().fgb() != null);
        assert (this.efz.gdz() != null);
        this.efz.hah().aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_ENTERED_LIMBO);
        ((cdx)this.efz.hag().fgb()).alj(false);
        this.efz.hag().fgb().fmj().fon();
    }

    public void ahn(int n) {
        assert (this.del != null);
        assert (n > 0);
        gvo gvo2 = (gvo)this.MessageDelegator.aap(11027, this.GUID, this.del);
        gvo2.acom = true;
        gvo2.aftq = n;
        switch (n) {
            case 1: {
                assert (this.efz != null);
                assert (this.efz.gdz() != null);
                gvo2.eft = this.efz.getResourceType();
                gvo2.ajyq = this.efz.getGUID();
                gvo2.gft = this.efz.gdz().getGUID();
                gvo2.ajyr = this.efz.hag().getGUID();
                gvo2.ajys = this.efz.hag().fgb().getGUID();
                if (this instanceof SFSessionObjectPlayer) {
                    SFSessionObjectPlayer sFSessionObjectPlayer = (SFSessionObjectPlayer)this;
                    gvo2.ajyt = sFSessionObjectPlayer.bet().hag().fgb().getGUID();
                    gvo2.ajyu = sFSessionObjectPlayer.beu().hag().fgb().getGUID();
                }
                gvo2.aadh = this.efz.had().itf().size();
                break;
            }
            case 4: {
                break;
            }
            default: {
                return;
            }
        }
        this.MessageDelegator.abc(gvo2);
    }

    public final void aaa(ddr[] ddrArray) {
        this.aaa(SFFunctionConstants.nin, ddrArray, false);
    }

    protected final void aaa(int n, ddr[] ddrArray, boolean bl) {
        boolean bl2;
        assert (this.efz != null);
        if (ddrArray == null || ddrArray.length == 0) {
            return;
        }
        if (ddrArray == null || ddrArray.length == 0) {
            nhv.aav(5, "SFSessionObject", "sendFunctionEquipmentMessage() Empty equipment for object " + String.valueOf(this.efz != null ? this.efz.getGUID() : null) + "; check the resource's inventory file. Skipping.");
            return;
        }
        fnr fnr2 = (fnr)this.MessageDelegator.aap(9229, this.GUID, this.MessageDelegator.getGUID());
        fnr2.hig = n;
        fnr2.TargetObjectGUID = fnr2.SourceObjectGUID = this.efz.getGUID();
        fnr2.nra = ddrArray;
        fnr2.agxe = bl2 = ddrArray[0].tws != 0;
        if (bl) {
            fnr2.ahvp = 8;
        }
        this.MessageDelegator.abd(fnr2);
    }

    protected final void aab(int n, SFGUID sFGUID, SFGUID sFGUID2) {
        gnj gnj2 = (gnj)this.MessageDelegator.aap(769, this.GUID, this.MessageDelegator.getGUID());
        gnj2.RelationType = n;
        gnj2.gym = sFGUID;
        gnj2.gyn = sFGUID2;
        this.MessageDelegator.abd(gnj2);
    }

    protected final void aho(int n) {
        assert (n > 0);
        gnx gnx2 = (gnx)this.MessageDelegator.aap(6145, this.GUID, net.bpch);
        gnx2.nhn = 2;
        gnx2.ResourceType = n;
        gnx2.aino = 1;
        gnx2.dpj = this.GUID;
        this.MessageDelegator.abg(gnx2);
    }

    protected final void aag(SFGUID sFGUID, boolean bl) {
        assert (sFGUID != null);
        int[] nArray = new int[]{5, 7};
        gvi gvi2 = (gvi)this.MessageDelegator.aap(21765, this.GUID, net.boyz);
        gvi2.eeq = this.del;
        gvi2.eer = sFGUID;
        gvi2.ajyk = nArray;
        gvi2.afnn = bl ? 1 : 2;
        this.MessageDelegator.abd(gvi2);
    }

    public void adj(String string) {
        this.efu = string;
    }
}

