// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareLogMessage;
import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventSubType;
import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventType;

public class cwd
extends cwb {
    private final ana rzq = new ana();
    private cgi rwd = null;
    private cwe rzr = null;
    private int rzs = 0;
    private boolean rzt = false;
    private List rzu = ner.rzo();

    public cwd() {
        super(true);
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    public void aaa(mcd mcd2) {
        SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType = SFInventoryConstants$InventoryType.getInventoryTypeByResourceType(this.getResourceType());
        assert (sFInventoryConstants$InventoryType != null);
        cef cef2 = new cef();
        cef2.aac(sFInventoryConstants$InventoryType);
        cef2.setGUID(this.MessageDelegator.kbu());
        this.rzr = new cwe(this);
        this.rzr.setGUID(this.MessageDelegator.kbu());
        this.rzr.setObjectType(115);
        this.rzr.bhn(SFResourceConstants.utj);
        this.rzr.hag().setGUID(this.MessageDelegator.kbu());
        this.rzr.hag().aab(cef2);
        this.rzr.hag().fgb().akt(true);
        if (mcd2 != null) {
            ntd ntd2 = new ntd(this.MessageDelegator);
            ntd2.aaa(mcd2.bjbu, this.rzr);
        }
        this.MessageDelegator.aaa(this.rzr);
    }

    protected void aab(mcd mcd2) {
        SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType = SFInventoryConstants$InventoryType.getInventoryTypeByResourceType(this.getResourceType());
        assert (sFInventoryConstants$InventoryType != null);
        cef cef2 = new cef();
        cef2.aac(sFInventoryConstants$InventoryType);
        cef2.setGUID(this.MessageDelegator.kbu());
        this.rzr = new cwe(this);
        this.rzr.setGUID(this.MessageDelegator.kbu());
        this.rzr.setObjectType(115);
        this.rzr.bhn(SFResourceConstants.utj);
        this.rzr.hag().setGUID(this.MessageDelegator.kbu());
        this.rzr.hag().aab(cef2);
        if (mcd2 != null) {
            ntd ntd2 = new ntd(this.MessageDelegator);
            ntd2.aaa(mcd2.bjbu, this.rzr);
        }
        this.MessageDelegator.aaa(this.rzr);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.rzr != null) {
            this.rzr.hof();
            this.MessageDelegator.aoi(this.rzr.getGUID());
            this.rzr = null;
        }
    }

    public void aab(cgi cgi2) {
        this.rwd = cgi2;
    }

    public void hkg() {
        this.rwd = null;
    }

    public void gxe() {
        this.gwm();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.rwd != null && this.rwd.aaa(sFMessageBase, this)) {
            return;
        }
        switch (sFMessageBase.kor()) {
            case 25860: {
                this.aaa((fzy)sFMessageBase);
                break;
            }
            case 26632: {
                this.aaa((gbr)sFMessageBase);
                break;
            }
            case 8001: {
                this.aaa((fxr)sFMessageBase);
                break;
            }
            case 7193: {
                this.aab((gja)sFMessageBase);
                break;
            }
            case 7190: {
                this.aaa((ghm)sFMessageBase);
                break;
            }
            case 7192: {
                this.aab((gjh)sFMessageBase);
                break;
            }
            case 7194: {
                this.aab((gjb)sFMessageBase);
                break;
            }
            case 7196: {
                this.aaa((gib)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void hkh() {
        if (this.rzt) {
            nhv.aav(4, "SFLocalStorageObjectServer", "save(): Already saving");
            return;
        }
        if (this.rzr == null) {
            this.aaa((mcd)null);
        }
        this.rzt = true;
        gja gja2 = (gja)this.MessageDelegator.aap(7193, this.getGUID(), this.getGUID());
        gja2.ajep = true;
        this.receiveMessage(gja2);
    }

    private void aab(gjb gjb2) {
        assert (this.rzt);
        this.rzt = false;
    }

    private void aaa(gbr gbr2) {
        cdj[] cdjArray;
        gbs gbs2 = (gbs)this.MessageDelegator.aap(26633, this.getGUID(), gbr2.pzh);
        gbs2.blt(gbr2.hqo());
        gbs2.dqb = gbr2.dqb;
        gbs2.aisb = 3;
        cej[] cejArray = null;
        if (this.rzr != null) {
            cejArray = this.rzr.hag().fgb().fmi().fqw();
        }
        if (cejArray == null) {
            cdjArray = new cdj[]{};
        } else {
            cdjArray = new cdj[cejArray.length];
            for (int i = 0; i < cejArray.length; ++i) {
                cdjArray[i] = new cdj();
                cdjArray[i].gjm = cejArray[i].gjm;
                cdjArray[i].ResourceType = cejArray[i].ResourceType;
            }
        }
        gbs2.blt(gbr2.hqo());
        gbs2.aisa = cdjArray;
        this.MessageDelegator.abc(gbs2);
    }

    private void aaa(fxr fxr2) {
        if ((fxr2.aimg & 4) != 0 && this.rzr != null) {
            cec cec2 = (cec)this.rzr.hag().fgb();
            cej[] cejArray = cec2.fmi().fqw();
            if (cejArray != null) {
                for (cej cej2 : cejArray) {
                    if (SFResourceConstants.bup(cej2.ResourceType)) continue;
                    SFMiddlewareLogMessage sFMiddlewareLogMessage = (SFMiddlewareLogMessage)this.MessageDelegator.aaq(278, this.getGUID(), net.bovn);
                    sFMiddlewareLogMessage.aol = 0;
                    sFMiddlewareLogMessage.dfe = fxr2.aej().getObjectSpaceGUID();
                    sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventType.Account);
                    sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventSubType.Account_ClearItems);
                    sFMiddlewareLogMessage.gnq = "Local Bank Wipe by " + fxr2.agms.getObjectSpaceGUID();
                    sFMiddlewareLogMessage.biur = cej2.ResourceType + " " + cej2.gjm;
                    this.MessageDelegator.aab(sFMiddlewareLogMessage);
                }
            }
            fwo fwo2 = (fwo)this.MessageDelegator.aap(7976, this.getGUID(), this.rzr.hag().getGUID());
            fwo2.rjq = 2;
            this.MessageDelegator.abf(fwo2);
        }
    }

    public void hki() {
        if (this.rzs == 0) {
            this.aaa((mcd)null);
        } else {
            gia gia2 = (gia)this.MessageDelegator.aap(7195, this.getGUID(), net.tzr);
            gia2.aae(SFPersistenceStorableCategory.LOCAL_STORAGE);
            gia2.fox = this.rzs;
            gia2.Sequence = 0;
            this.MessageDelegator.abc(gia2);
        }
    }

    private void aaa(gib gib2) {
        this.aaa((mcd)gib2.fus);
    }

    private void aaa(fzy fzy2) {
        nhv.aav(5, "SFLocalStorageObjectServer", "handleLocalStorageObjectAccessRequest() This message should not really be handled here. Will just give access to everyone.");
        fzz fzz2 = (fzz)this.MessageDelegator.aap(25861, this.GUID, fzy2.aej());
        this.MessageDelegator.aab(fzy2, fzz2);
        if (this.rzr == null) {
            fzz2.agly = false;
        } else {
            fzz2.agly = true;
            fzz2.odh = this.rzr.getGUID();
            fzz2.aiqe = this.getResourceType();
        }
        this.MessageDelegator.abd(fzz2);
    }

    public final cxj hkj() {
        return this.rzr;
    }

    public final void aaa(cwe cwe2) {
        this.rzr = cwe2;
    }

    public int hkk() {
        return this.rzs;
    }

    public void bkt(int n) {
        this.rzs = n;
    }

    private void aab(gja gja2) {
        if (!this.rzu.isEmpty()) {
            this.rzu.add(gja2);
            return;
        }
        this.rzu.add(gja2);
        if (this.rzs == 0) {
            ghl ghl2 = (ghl)this.MessageDelegator.aap(7189, this.getGUID(), net.tzr);
            ghl2.ajcs = this.getGUID();
            ghl2.aae(SFPersistenceStorableCategory.LOCAL_STORAGE);
            ghl2.kym = 1;
            this.MessageDelegator.abc(ghl2);
        } else {
            this.hkl();
        }
    }

    private void aaa(ghm ghm2) {
        if (this.rzs != 0) {
            nhv.aav(5, "SFLocalStorageObjectServer", "handlePersistenceManagerGUIDAllocationResponseMessage: PersistenceIndex already set to " + this.rzs);
            assert (false);
        } else {
            this.rzs = ghm2.fux[0].getObjectSpaceGUID();
        }
        this.hkl();
    }

    private void hkl() {
        gjg gjg2 = (gjg)this.MessageDelegator.aap(7191, this.getGUID(), net.tzr);
        gjg2.aae(SFPersistenceStorableCategory.LOCAL_STORAGE);
        gjg2.fox = this.rzs;
        gjg2.Sequence = 0;
        ntd ntd2 = new ntd(this.MessageDelegator);
        mcd mcd2 = new mcd();
        mcd2.bjbu = ntd2.aaa(this.rzr, this.rzs, true);
        gjg2.fus = mcd2;
        this.MessageDelegator.abc(gjg2);
    }

    void hkm() {
        if (this.rzr == null) {
            return;
        }
        if (this.rzr.hag().fgb().fmg() != SFInventoryConstants$InventoryType.INVENTORY_PLAYER_HOUSE_BANK) {
            return;
        }
        ntd ntd2 = new ntd(this.MessageDelegator);
        mcd mcd2 = new mcd();
        mcd2.bjbu = ntd2.aaa(this.rzr, this.rzs, true);
        this.rzq.aaa(mcd2, SFPersistenceStorableCategory.LOCAL_STORAGE.getPersistenceGUID(this.rzs));
    }

    private void aab(gjh gjh2) {
        for (gja gja2 : this.rzu) {
            gjb gjb2 = (gjb)this.MessageDelegator.aap(7194, this.getGUID(), gja2.aej());
            gjb2.nhn = gja2.nhn;
            gjb2.agf = gjh2.agf;
            this.MessageDelegator.abc(gjb2);
        }
        this.rzu.clear();
    }
}

