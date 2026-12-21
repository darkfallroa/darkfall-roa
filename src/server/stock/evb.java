// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class evb
extends gyl {
    private static final float fDe = 10.0f;
    private static final float fDf = 50.0f;
    private float fI = 0.0f;
    private float fJ = 0.0f;
    private float fK = 0.0f;
    private Map fDg;
    int fDh;
    int fDi;
    private SFVector3 fDj;

    public float cb() {
        return this.fI;
    }

    public void u(float f2) {
        this.fI = f2;
    }

    public float cc() {
        return this.fJ;
    }

    public void v(float f2) {
        this.fJ = f2;
    }

    public float cd() {
        return this.fK;
    }

    public void w(float f2) {
        this.fK = f2;
    }

    @Override
    public float D(int n2) {
        switch (n2) {
            case 20: {
                return this.fI;
            }
            case 19: {
                return this.fJ;
            }
            case 21: {
                return this.fK;
            }
        }
        return super.D(n2);
    }

    @Override
    protected void a(kor kor2) {
        super.a(kor2);
        evb evb2 = (evb)kor2;
        evb2.u(this.fI);
        evb2.v(this.fJ);
        evb2.w(this.fK);
    }

    @Override
    protected final void a(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        if (sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.LAST_TIME) {
            return;
        }
        assert (this.getFunctionType() == lmr.lnS);
        if (!this.aID()) {
            this.cnZ();
            return;
        }
        if (this.fDg != null) {
            this.fDg.clear();
        }
        fba fba2 = (fba)this.HM.bWI().eR();
        jua jua2 = (jua)fba2.rK();
        gkw[] gkwArray = jua2.ccW().apb();
        this.fDh = 0;
        this.fDi = -1;
        for (int i2 = 0; i2 < gkwArray.length; ++i2) {
            if (!lft.Ko(gkwArray[i2].ResourceType)) continue;
            bqi bqi2 = (bqi)this.MessageDelegator.a(10759, this.getGUID(), gkwArray[i2].GUID);
            bqi2.AttributeType = 10976;
            this.MessageDelegator.d(bqi2);
            ++this.fDh;
        }
        if (this.fDh == 0) {
            this.aIC();
        }
    }

    private void aIC() {
        float f2;
        boolean bl2;
        Object object;
        if (!this.aID()) {
            this.cnZ();
            return;
        }
        SFVector3 sFVector3 = this.aty().bWI().bu().Js();
        fba fba2 = (fba)this.HM.bWI().eR();
        jua jua2 = (jua)fba2.rK();
        SFGUID sFGUID = null;
        float f3 = 0.0f;
        this.fDi = -1;
        if (this.fDg != null) {
            for (SFGUID sFGUID2 : this.fDg.keySet()) {
                float f4;
                object = (SFVector3)this.fDg.get(sFGUID2);
                if (object == null || (f4 = ((SFVector3)object).distanceLength(sFVector3)) > 10.0f) continue;
                if (jua2.e(sFGUID2) == null) {
                    dkh.c(5, "SFDiggingSkill", "mapPositionsCollected(): Could not find inventory item " + sFGUID2 + " for " + this);
                    continue;
                }
                if (sFGUID != null && !(f4 < f3)) continue;
                sFGUID = sFGUID2;
                f3 = f4;
                this.fDi = jua2.e(sFGUID).br();
            }
            this.fDg.clear();
        }
        if (bl2 = this.bw(f2 = this.HG(2067))) {
            if (sFGUID != null) {
                object = (vm)this.MessageDelegator.a(7949, this.getGUID(), jua2.getGUID());
                ((vm)object).ie = new SFGUID[]{sFGUID};
                this.MessageDelegator.d((SFMessageBase)object);
            } else {
                Object object2;
                boolean bl3 = false;
                if (this.fDj == null) {
                    bl3 = true;
                } else if (this.fDj.distanceLength(sFVector3) > 50.0f) {
                    bl3 = true;
                }
                ft[] ftArray = null;
                if (bl3 && (object2 = (ftm)hsj.bww().get(lft.laR)) != null) {
                    ftArray = aph.a((ftm)object2);
                }
                if (ftArray != null && ftArray.length > 0) {
                    object2 = (itz)this.MessageDelegator.a(9229, this.GUID, this.MessageDelegator.getGUID());
                    ((itz)object2).aYS = 0;
                    ((itz)object2).bt = this.getFunctionType();
                    ((itz)object2).TargetObjectGUID = ((itz)object2).SourceObjectGUID = this.HM.bWI().getGUID();
                    ((itz)object2).ctM = ftArray;
                    ((itz)object2).ctN = false;
                    ((itz)object2).jhq = true;
                    this.MessageDelegator.w((SFMessageBase)object2);
                    this.b(SFSkillConstants$SkillPartTypes.SKILLPART_FUNCTION_COMPLETED);
                    this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_TREASURE_MAP_RANDOM_ITEMS);
                    this.aOK();
                } else {
                    this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_TREASURE_MAP_NOTHING_HERE);
                    this.cnZ();
                }
            }
        } else if (sFGUID != null) {
            this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_TREASURE_MAP_SOMETHING_HERE);
            this.cnZ();
        } else {
            this.cnZ();
        }
        this.fDj = sFVector3;
    }

    private void b(dxj dxj2) {
        if (dxj2.eJx == null || dxj2.eJx.length == 0) {
            dkh.c(5, "SFDiggingSkill", "handleInventoryItemLockResponseMessage(): Couldn't lock treasure map for " + this);
            return;
        }
        if (!this.aID()) {
            fnm fnm2 = (fnm)this.MessageDelegator.a(7952, this.getGUID(), dxj2.cC());
            fnm2.ie = dxj2.ie;
            fnm2.eJx = dxj2.eJx;
            this.MessageDelegator.d(fnm2);
            this.cnZ();
            return;
        }
        acy acy2 = (acy)this.MessageDelegator.a(7940, this.getGUID(), dxj2.cC());
        acy2.Mb = dxj2.ie[0];
        acy2.ahZ = dxj2.eJx[0];
        acy2.aia = true;
        acy2.aic = true;
        this.MessageDelegator.d(acy2);
    }

    private void b(iyi iyi2) {
        if (iyi2.jlX == null) {
            dkh.c(5, "SFDiggingSkill", "handleInventoryRemoveItemResponseMessage(): Couldn't remove treasure map for " + this);
            this.cnZ();
            return;
        }
        if (!this.aID()) {
            dkh.c(5, "SFDiggingSkill", "handleInventoryRemoveItemResponseMessage(): Removed item but can't create loot for " + this);
            this.cnZ();
            return;
        }
        ftm ftm2 = (ftm)hsj.bww().get(this.fDi);
        if (ftm2 == null) {
            dkh.c(5, "SFDiggingSkill", "handleInventoryRemoveItemResponseMessage(): No InventoryInfo for " + this.fDi);
            this.cnZ();
            return;
        }
        ft[] ftArray = aph.a(ftm2);
        if (ftArray == null) {
            dkh.c(5, "SFDiggingSkill", "handleInventoryRemoveItemResponseMessage(): No items created for " + this.fDi);
            this.cnZ();
            return;
        }
        itz itz2 = (itz)this.MessageDelegator.a(9229, this.GUID, this.MessageDelegator.getGUID());
        itz2.aYS = 0;
        itz2.bt = this.getFunctionType();
        itz2.TargetObjectGUID = itz2.SourceObjectGUID = this.HM.bWI().getGUID();
        itz2.ctM = ftArray;
        itz2.ctN = false;
        itz2.jhq = true;
        this.MessageDelegator.w(itz2);
        this.b(SFSkillConstants$SkillPartTypes.SKILLPART_FUNCTION_COMPLETED);
        this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_TREASURE_MAP_SUCCESS);
        this.aOK();
    }

    private void a(nv nv2) {
        if (nv2.dF == null) {
            dkh.c(5, "SFDiggingSkill", "handleAttributeValueResponseMessage(): Couldn't get map position for " + nv2.cC());
        } else if (!(nv2.dF instanceof avv)) {
            dkh.c(5, "SFDiggingSkill", "handleAttributeValueResponseMessage(): Map position for " + nv2.cC() + " isn't a vector3");
        } else {
            if (this.fDg == null) {
                this.fDg = kvs.cgz();
            }
            this.fDg.put(nv2.cC(), ((avv)nv2.dF).FD());
        }
        --this.fDh;
        if (this.fDh == 0) {
            this.aIC();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 10760: {
                this.a((nv)sFMessageBase);
                break;
            }
            case 7951: {
                this.b((dxj)sFMessageBase);
                break;
            }
            case 7941: {
                this.b((iyi)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private boolean aID() {
        beo beo2;
        if (this.aty() == null) {
            dkh.c(5, "SFDiggingSkill", "checkPlayerState(): SkillManager is null for " + this);
            return false;
        }
        if (this.aty().bWI() == null) {
            dkh.c(5, "SFDiggingSkill", "checkPlayerState(): SkillOwner is null for " + this);
            return false;
        }
        if (!(this.aty().bWI() instanceof beo)) {
            dkh.c(5, "SFDiggingSkill", "checkPlayerState(): SkillOwner isn't a SFPlayerObjectServer for " + this);
        }
        if ((beo2 = (beo)this.aty().bWI()).bu() == null) {
            dkh.c(5, "SFDiggingSkill", "checkPlayerState(): MeshObject is null for " + beo2);
            return false;
        }
        if (beo2.bu().Js() == null) {
            dkh.c(5, "SFDiggingSkill", "checkPlayerState(): MeshObject position is null for " + beo2);
            return false;
        }
        if (beo2.eR() == null) {
            dkh.c(5, "SFDiggingSkill", "checkPlayerState(): InventoryManager is null for " + beo2);
            return false;
        }
        if (beo2.eR().rK() == null) {
            dkh.c(5, "SFDiggingSkill", "checkPlayerState(): Inventory is null for " + beo2);
            return false;
        }
        return true;
    }
}

