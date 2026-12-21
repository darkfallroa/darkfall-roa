// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.session.SFSessionConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dgy
extends epa {
    private lco eqU = null;
    private gcu eqV = null;
    private boolean eqW = false;
    private boolean eqX = false;

    public dgy() {
        this.fuB = SFFunctionConstants.FunctionObjectTypes.USE_OBJECT;
    }

    public final void a(int n, ayz ayz2) {
        block16: {
            block15: {
                if (ayz2 == null) {
                    dkh.c((int)5, (String)"SFUseObjectFO", (String)"doFunction() FunctionMessage is null.");
                    this.aAC();
                    return;
                }
                if (ayz2.caC() != 9240) {
                    dkh.c((int)5, (String)"SFUseObjectFO", (String)("doFunction() Message is not a SFFunctionUseObjectMessage: " + ayz2.getClass().getName()));
                    this.aAC();
                    return;
                }
                this.eqU = (lco)ayz2;
                boolean bl = true;
                kof kof2 = this.br(ayz2.TargetObjectGUID);
                if (kof2 == null) {
                    dkh.c((int)5, (String)"SFUseObjectFO", (String)("doFunction() TargetObject " + ayz2.TargetObjectGUID + " was not found."));
                    bl = false;
                } else if (!(kof2 instanceof gcu)) {
                    dkh.c((int)5, (String)"SFUseObjectFO", (String)("doFunction() TargetObject is of unknown type: " + kof2.getClass().getName()));
                    bl = false;
                }
                if (!bl) {
                    if (ayz2.Cq()) {
                        this.cN(this.eqU.SourceObjectGUID);
                    }
                    this.aAC();
                    return;
                }
                this.eqV = (gcu)kof2;
                if (DfPortableWorkbench.use((SFGUID)this.eqU.SourceObjectGUID, (gcu)this.eqV)) {
                    this.cN(this.eqU.SourceObjectGUID);
                    this.aAC();
                    return;
                }
                if (this.eqV instanceof DfQuestChest) {
                    this.b(this.eqU.SourceObjectGUID, this.eqV.getGUID(), this.eqV.bu().getPosition());
                    this.cN(this.eqU.SourceObjectGUID);
                    this.aAC();
                    return;
                }
                SFGUID cfr_ignored_0 = this.eqU.SourceObjectGUID;
                if (false || DfScratchTickets.useShop((SFGUID)this.eqU.SourceObjectGUID, (gcu)this.eqV) || DfTownProjects.useBoard(this.eqU.SourceObjectGUID, this.eqV)) break block15;
                SFGUID cfr_ignored_1 = this.eqU.SourceObjectGUID;
                if (!false) break block16;
            }
            this.cN(this.eqU.SourceObjectGUID);
            this.aAC();
            return;
        }
        int n2 = this.eqV.br();
        if (this.eqU.TargetResourceType > 0) {
            n2 = this.eqU.TargetResourceType;
        }
        this.nM(n2);
        if (this.eqX) {
            this.cN(this.eqU.SourceObjectGUID);
        }
        if (this.eqW) {
            this.aAC();
        }
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 6153: {
                this.a((joi)sFMessageBase);
                break;
            }
            case 7982: {
                this.a((dmz)sFMessageBase);
                break;
            }
            case 13885: {
                this.a((ace)sFMessageBase);
                break;
            }
            case 13891: {
                this.a((giw)sFMessageBase);
                break;
            }
            case 13903: {
                this.a((dak)sFMessageBase);
                break;
            }
            case 23045: {
                this.a((ayn)sFMessageBase);
                break;
            }
            case 24581: {
                this.a((fbt)sFMessageBase);
                break;
            }
            case 23047: {
                this.a((nt)sFMessageBase);
                break;
            }
            case 25861: {
                this.a((exh)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    protected void b(int n, int n2, SFGUID sFGUID, SFGUID sFGUID2) {
        switch (n2) {
            case 13890: {
                dkh.c((int)5, (String)"SFUseObjectFO", (String)"handleSendingErrorMessage() Clan bank was not found.");
                this.aAC();
                break;
            }
            case 13884: {
                dkh.c((int)5, (String)"SFUseObjectFO", (String)"handleSendingErrorMessage() Clan workstation was not found.");
                this.aAC();
                break;
            }
            case 24580: {
                dkh.c((int)0, (String)"SFUseObjectFO", (String)"handleSendingErrorMessage() Teleporter was not found");
                this.aAC();
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFUseObjectFO", (String)("handleSendingErrorMessage() Unhandled notification of failed message: " + n2));
                super.b(n, n2, sFGUID, sFGUID2);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private void nM(int n) {
        boolean bl;
        block62: {
            block63: {
                block57: {
                    block66: {
                        ber ber2;
                        block67: {
                            block65: {
                                block64: {
                                    block61: {
                                        assert (this.eqU != null);
                                        assert (this.eqV != null);
                                        bl = false;
                                        if (ResourceTree.isDescendant(n, lft.lcT)) {
                                            this.a(this.eqU.SourceObjectGUID, SFSessionConstants.BankTypes.PERSONAL_BANK_STATIC, this.eqU.TargetPosition);
                                            SFGUID sFGUID = bvd.dO((SFGUID)this.eqU.IW);
                                            mf mf2 = (mf)this.MessageDelegator.a(10253, this.GUID, sFGUID);
                                            mf2.aR(this.eqU.IY);
                                            mf2.aS(n);
                                            this.MessageDelegator.w((SFMessageBase)mf2);
                                            this.eqX = true;
                                            this.eqW = true;
                                            return;
                                        }
                                        if (ResourceTree.isDescendant(n, lft.let)) {
                                            SFGUID sFGUID = bvd.dO((SFGUID)this.eqU.IW);
                                            this.y(this.eqV.getGUID(), sFGUID);
                                            this.eqX = true;
                                            this.eqW = false;
                                            return;
                                        }
                                        if (ResourceTree.isDescendant(n, lft.lfM)) {
                                            SFGUID sFGUID = bvd.dO((SFGUID)this.eqU.IW);
                                            this.A(this.eqV.getGUID(), sFGUID);
                                            this.eqX = true;
                                            this.eqW = false;
                                            return;
                                        }
                                        if (ResourceTree.isDescendant(n, lft.laV)) {
                                            SFGUID sFGUID = bvd.dO((SFGUID)this.eqU.IW);
                                            this.A(this.eqV.getGUID(), sFGUID);
                                            this.eqX = true;
                                            this.eqW = false;
                                            return;
                                        }
                                        if (ResourceTree.isDescendant(n, lft.lfN)) {
                                            SFGUID sFGUID = bvd.dO((SFGUID)this.eqU.IW);
                                            ga ga2 = (ga)this.MessageDelegator.a(26121, this.getGUID(), sFGUID);
                                            ga2.ResourceType = this.eqV.br();
                                            ga2.kp = this.eqV.getGUID();
                                            this.MessageDelegator.w((SFMessageBase)ga2);
                                            this.eqX = true;
                                            this.eqW = true;
                                            return;
                                        }
                                        if (ResourceTree.isDescendant(n, lft.lcA)) {
                                            SFGUID sFGUID = bvd.dO((SFGUID)this.eqU.SourceObjectGUID);
                                            aot aot2 = (aot)this.MessageDelegator.a(17423, this.GUID, sFGUID);
                                            aot2.aNd = this.eqV.getGUID();
                                            this.MessageDelegator.w((SFMessageBase)aot2);
                                            this.eqX = true;
                                            this.eqW = true;
                                            return;
                                        }
                                        if (ResourceTree.isDescendant(n, lft.kXU)) {
                                            assert (this.eqV.bu() != null);
                                            assert (this.eqV instanceof hty);
                                            if (this.eqV.bu() != null && this.eqV instanceof hty) {
                                                hty hty2 = (hty)this.eqV;
                                                this.b(this.eqU.SourceObjectGUID, hty2.getGUID(), hty2.bu().getPosition());
                                            }
                                            this.eqX = true;
                                            this.eqW = true;
                                            return;
                                        }
                                        if (ResourceTree.isDescendant(n, lft.kYe)) break block61;
                                        if (!ResourceTree.isDescendant(n, lft.lcW)) break block62;
                                        break block63;
                                    }
                                    if (this.eqV instanceof ber) break block64;
                                    dkh.c((int)5, (String)"SFUseObjectFO", (String)("checkTargetResourceType() This is not instance of SFMount: " + this.eqV));
                                    this.eqX = true;
                                    break block57;
                                }
                                ber2 = (ber)this.eqV;
                                if (ber2.iJ()) break block65;
                                if (!ber2.D(this.eqU.SourceObjectGUID)) break block66;
                                break block67;
                            }
                            this.a(this.eqU.SourceObjectGUID, 3, this.eqV.getGUID(), n);
                            this.eqX = false;
                            break block57;
                        }
                        if (ber2.iH().LI().bYa()) {
                            this.a(this.eqU.SourceObjectGUID, 3, this.eqV.getGUID(), n);
                            this.eqX = false;
                            break block57;
                        } else {
                            this.eqX = true;
                        }
                        break block57;
                    }
                    this.eqX = true;
                }
                this.eqW = true;
                return;
            }
            assert (this.eqV instanceof guh);
            guh guh2 = (guh)this.eqV;
            if (guh2.iJ() || guh2.D(this.eqU.SourceObjectGUID)) {
                this.a(this.eqU.SourceObjectGUID, 2, this.eqV.getGUID(), n);
                this.eqX = false;
            } else {
                this.eqX = true;
            }
            this.eqW = true;
            return;
        }
        if (ResourceTree.isDescendant(n, lft.ldc)) {
            if (this.eqV instanceof guh) {
                guh guh3 = (guh)this.eqV;
                if (guh3.iJ() || guh3.D(this.eqU.SourceObjectGUID)) {
                    this.a(this.eqU.SourceObjectGUID, 4, this.eqV.getGUID(), n);
                    this.eqX = false;
                } else {
                    this.eqX = true;
                }
            } else {
                dkh.c((int)5, (String)"SFUseObjectFO", (String)("checkTargetResourceType() This is not an instance of gun: " + this.eqV));
                this.eqX = true;
            }
            this.eqW = true;
            return;
        }
        if (ResourceTree.isDescendant(n, lft.ldd)) {
            if (this.eqV instanceof mp) {
                mp mp2 = (mp)this.eqV;
                if (mp2.jb() == null) {
                    dkh.c((int)5, (String)"SFUseObjectFO", (String)"checkTargetResourceType() Ownerobject in steeringwheel is null.");
                    this.eqX = true;
                    this.eqW = true;
                    return;
                }
                if (!(mp2.jb() instanceof feg)) {
                    dkh.c((int)5, (String)"SFUseObjectFO", (String)"checkTargetResourceType() OwnerObject in steeringwheel is not a boat.");
                    this.eqX = true;
                    this.eqW = true;
                    return;
                }
                feg feg2 = (feg)mp2.jb();
                if (feg2.iJ() || feg2.D(this.eqU.SourceObjectGUID)) {
                    this.a(this.eqU.SourceObjectGUID, 1, feg2.getGUID(), n);
                    this.eqX = false;
                    this.eqW = true;
                    return;
                }
                if (feg2.D(this.eqU.SourceObjectGUID)) {
                    // empty if block
                }
            } else {
                dkh.c((int)5, (String)"SFUseObjectFO", (String)("checkTargetResourceType() Not instanceof SFOwnedPhysicalObject: " + this.eqV));
            }
            this.eqX = true;
            this.eqW = true;
            return;
        }
        if (ResourceTree.isDescendant(n, lft.kYX)) {
            if (this.eqV instanceof jlu) {
                if (this.eqV.bu() != null) {
                    assert (this.eqV.bu() != null);
                    jlu jlu2 = (jlu)this.eqV;
                    bl = jlu2.bhC().ceh();
                    this.a(this.eqU.SourceObjectGUID, jlu2.getGUID(), jlu2.bu().getPosition(), bl);
                }
            } else {
                dkh.c((int)5, (String)"SFUseObjectFO", (String)("checkTargetResourceType() Not an instanceof SFVendorObjectServer: " + this.eqV));
            }
            this.eqX = true;
            this.eqW = true;
            return;
        }
        if (ResourceTree.isDescendant(n, lft.ldi)) {
            if (this.eqV instanceof feg) {
                feg feg3 = (feg)this.eqV;
                if (feg3.iG() != null && feg3.iG().equals((Object)this.eqU.SourceObjectGUID)) {
                    this.a(this.eqU.SourceObjectGUID, 1, feg3.getGUID(), n);
                    this.eqX = false;
                } else {
                    this.eqX = true;
                }
            } else {
                dkh.c((int)5, (String)"SFUseObjectFO", (String)("checkTargetResourceType() TargetObject not instanceof SFBoatServer: " + this.eqV));
            }
            this.eqW = true;
            return;
        }
        if (ResourceTree.isDescendant(n, lft.laP)) {
            this.nP(n);
            this.eqX = true;
            this.eqW = true;
            return;
        }
        if (ResourceTree.isDescendant(n, lft.leF)) {
            SFGUID sFGUID = bvd.dO((SFGUID)this.eqU.IW);
            this.z(this.eqV.getGUID(), sFGUID);
            this.eqX = true;
            this.eqW = false;
            return;
        }
        if (ResourceTree.isDescendant(n, lft.lcY)) {
            if (this.eqV instanceof jnb) {
                jnb jnb2 = (jnb)this.eqV;
                if (jnb2.iJ() || jnb2.D(this.eqU.SourceObjectGUID)) {
                    this.a(this.eqU.SourceObjectGUID, 6, this.eqV.getGUID(), n);
                    this.eqX = false;
                } else {
                    this.eqX = true;
                }
            } else {
                dkh.c((int)5, (String)"SFUseObjectFO", (String)"checkTargetResourceType() This is not an instance of land vehicle.");
                this.eqX = true;
            }
            this.eqW = true;
            return;
        }
        if (ResourceTree.isDescendant(n, lft.lad)) {
            azk azk2 = (azk)this.MessageDelegator.a(6152, this.GUID, bvd.cWn);
            azk2.ano = this.eqU.ano;
            azk2.SourceObjectGUID = this.eqU.SourceObjectGUID;
            azk2.brr = ResourceTree.isDescendant(n, lft.lae) ? this.eqU.TargetObjectGUID : (ResourceTree.isDescendant(n, lft.laf) ? this.eqU.TargetObjectGUID : this.eqU.IU);
            azk2.brs = n;
            this.MessageDelegator.w((SFMessageBase)azk2);
            this.eqX = true;
            this.eqW = false;
            return;
        }
        if (ResourceTree.isDescendant(n, lft.laz)) {
            dpa dpa2 = (dpa)this.MessageDelegator.a(23044, this.GUID, this.eqV.getGUID());
            dpa2.mP(true);
            this.MessageDelegator.w((SFMessageBase)dpa2);
            this.eqX = false;
            this.eqW = false;
            return;
        }
        if (ResourceTree.isDescendant(n, lft.lgz)) {
            SFGUID sFGUID;
            hws hws2 = (hws)this.MessageDelegator.a(24580, this.GUID, this.eqV.getGUID());
            hws2.jse = true;
            hws2.mD = sFGUID = bvd.dO((SFGUID)this.eqU.IW);
            this.MessageDelegator.w((SFMessageBase)hws2);
            this.eqX = false;
            this.eqW = false;
            return;
        }
        if (ResourceTree.isDescendant(n, lft.lfv)) {
            SFGUID sFGUID = bvd.dO((SFGUID)this.eqU.IW);
            mf mf3 = (mf)this.MessageDelegator.a(10253, this.GUID, sFGUID);
            mf3.aR(this.eqU.IY);
            mf3.aS(n);
            this.MessageDelegator.w((SFMessageBase)mf3);
            this.eqX = true;
            this.eqW = true;
            return;
        }
        if (ResourceTree.isDescendant(n, lft.lgQ)) {
            SFGUID sFGUID = bvd.dO((SFGUID)this.eqU.IW);
            hvh hvh2 = (hvh)this.MessageDelegator.a(13917, this.getGUID(), sFGUID);
            hvh2.mD = sFGUID;
            hvh2.iBA = this.eqU.TargetObjectGUID;
            this.MessageDelegator.w((SFMessageBase)hvh2);
            this.eqX = true;
            this.eqW = true;
            return;
        }
        if (ResourceTree.isDescendant(n, lft.lgU) || ResourceTree.isDescendant(n, lft.lgV)) {
            SFGUID sFGUID = bvd.dO((SFGUID)this.eqU.IW);
            hwi hwi2 = (hwi)this.MessageDelegator.a(25606, this.getGUID(), sFGUID);
            hwi2.ewQ = this.eqU.TargetObjectGUID;
            hwi2.ResourceType = n;
            this.MessageDelegator.w((SFMessageBase)hwi2);
            this.eqX = true;
            this.eqW = true;
            return;
        }
        if (this.nO(n)) {
            SFGUID sFGUID = bvd.dO((SFGUID)this.eqU.IW);
            ud ud2 = (ud)this.MessageDelegator.a(13902, this.GUID, this.eqV.getGUID());
            ud2.jse = true;
            ud2.mD = sFGUID;
            this.MessageDelegator.w((SFMessageBase)ud2);
            this.eqX = true;
            this.eqW = true;
            return;
        }
        if (this.nN(n)) {
            SFGUID sFGUID = bvd.dO((SFGUID)this.eqU.IW);
            ekh ekh2 = (ekh)this.MessageDelegator.a(23822, this.GUID, sFGUID);
            ekh2.bso = this.eqV.getGUID();
            this.MessageDelegator.w((SFMessageBase)ekh2);
            this.eqX = true;
            this.eqW = true;
            return;
        }
        if (lft.JO((int)n)) {
            SFGUID sFGUID = new SFGUID(this.eqU.ano, bvd.cYE.getObjectSpaceGUID(), bvd.cYE.getObjectGUID());
            SFGUID sFGUID2 = bvd.dO((SFGUID)this.eqU.IW);
            bgg bgg2 = (bgg)this.MessageDelegator.a(24582, this.GUID, sFGUID);
            bgg2.mD = sFGUID2;
            bgg2.cpO = this.eqU.TargetObjectGUID;
            this.MessageDelegator.w((SFMessageBase)bgg2);
            this.eqX = true;
            this.eqW = true;
            return;
        }
        if (ResourceTree.isDescendant(n, lft.lgB)) {
            SFGUID sFGUID = bvd.dO((SFGUID)this.eqU.IW);
            abz abz2 = (abz)this.MessageDelegator.a(27142, this.getGUID(), this.eqV.getGUID());
            abz2.mD = sFGUID;
            this.MessageDelegator.w((SFMessageBase)abz2);
            this.eqX = true;
            this.eqW = true;
            return;
        }
        if (ResourceTree.isDescendant(n, lft.lgL)) {
            SFGUID sFGUID = bvd.dO((SFGUID)this.eqU.IW);
            lgx lgx2 = (lgx)this.MessageDelegator.a(1046, this.getGUID(), this.eqV.getGUID());
            lgx2.mD = sFGUID;
            this.MessageDelegator.w((SFMessageBase)lgx2);
            this.eqX = true;
            this.eqW = true;
            return;
        }
        this.eqX = true;
        this.eqW = true;
    }

    private boolean nN(int n) {
        return hsj.bvJ().isDescendant(n, lft.lfC);
    }

    private boolean nO(int n) {
        if (n == lft.ldF || n == lft.ldG || n == lft.ldH) {
            return true;
        }
        if (n == lft.ldt || n == lft.ldu || n == lft.ldv) {
            return true;
        }
        if (n == lft.ldz || n == lft.ldA || n == lft.ldB) {
            return true;
        }
        if (n == lft.ldw || n == lft.ldw || n == lft.ldy) {
            return true;
        }
        if (n == lft.ldI || n == lft.ldJ || n == lft.ldK) {
            return true;
        }
        return n == lft.ldC || n == lft.ldD || n == lft.ldE;
    }

    private void nP(int n) {
        assert (n > 0);
        assert (this.eqU.IU != null);
        assert (this.eqU.TargetPosition != null);
        if (n == lft.lan || n == lft.leC || n == lft.lgo) {
            dim dim2 = (dim)this.MessageDelegator.a(4868, this.GUID, this.eqU.SourceObjectGUID);
            dim2.eso = arc.aSM;
            dim2.esp = this.eqU.IU;
            dim2.ako = this.eqU.TargetPosition;
            this.MessageDelegator.w((SFMessageBase)dim2);
        } else {
            int[] nArray = euj.rB((int)n);
            if (nArray == null || nArray.length == 0) {
                dkh.c((int)5, (String)"SFUseObjectFO", (String)("checkWorkstation() No crafting skilltypes found for resource '" + ResourceTree.getName(n) + "'"));
                this.aAC();
                return;
            }
            adp adp2 = (adp)this.MessageDelegator.a(4867, this.GUID, this.eqU.SourceObjectGUID);
            adp2.akj = true;
            adp2.akk = nArray;
            adp2.akl = n;
            adp2.akm = this.eqU.IU;
            adp2.akn = this.eqU.TargetObjectGUID;
            adp2.ako = this.eqU.TargetPosition;
            this.MessageDelegator.w((SFMessageBase)adp2);
        }
    }

    private void a(giw giw2) {
        assert (this.eqU != null);
        assert (this.eqV != null);
        if (giw2.aeC) {
            this.a(this.eqU.SourceObjectGUID, SFSessionConstants.BankTypes.PERSONAL_BANK_DYNAMIC, this.eqU.TargetPosition);
        } else if (giw2.lGU) {
            heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, this.eqU.SourceObjectGUID);
            heu2.a(SFChatConstants.ChatNotificationType.NOTIFICATION_CLAN_CITY_BANK_ACCESS_DENIED);
            this.MessageDelegator.w((SFMessageBase)heu2);
        } else {
            heu heu3 = (heu)this.MessageDelegator.a(2305, this.GUID, this.eqU.SourceObjectGUID);
            heu3.a(SFChatConstants.ChatNotificationType.NOTIFICATION_CLAN_CITY_BANK_DISABLED);
            this.MessageDelegator.w((SFMessageBase)heu3);
        }
        this.aAC();
    }

    private void a(dak dak2) {
        this.aAC();
    }

    private void a(ace ace2) {
        assert (this.eqU != null);
        if (ace2.aeC) {
            this.nP(this.eqV.br());
        }
        this.aAC();
    }

    private void a(exh exh2) {
        assert (this.eqU != null);
        assert (this.eqV != null);
        int n = exh2.fGM;
        SFSessionConstants.BankTypes bankTypes = SFSessionConstants.BankTypes.getBankTypeByResourceType((int)n);
        if (exh2.aeC) {
            cmx cmx2 = (cmx)this.MessageDelegator.a(4865, this.GUID, this.eqU.SourceObjectGUID);
            cmx2.dNs = bankTypes.ordinal();
            cmx2.aNR = exh2.aNR;
            cmx2.cvj = this.eqU.TargetPosition;
            cmx2.dNt = exh2.cC();
            if (bankTypes.isShipStrongBoxBank()) {
                cmx2.dNu = exh2.dNu;
            }
            this.MessageDelegator.w((SFMessageBase)cmx2);
        } else {
            lns lns2 = new lns("");
            String string = lft.Jn((int)n);
            if (string != null) {
                lns2 = new lns(string);
            }
            this.e(this.eqU.IW, SFChatConstants.ChatNotificationType.NOTIFICATION_STRONGBOX_ACCESS_DENIED, new hbe[]{lns2});
        }
        this.aAC();
    }

    private void a(joi joi2) {
        assert (this.eqU != null);
        if (joi2.ctM == null) {
            this.aAC();
            return;
        }
        itz itz2 = (itz)this.MessageDelegator.a(9229, this.GUID, this.MessageDelegator.getGUID());
        itz2.bt = lmr.lnS;
        itz2.SourceObjectGUID = this.eqU.SourceObjectGUID;
        itz2.TargetObjectGUID = this.eqU.SourceObjectGUID;
        itz2.ctM = joi2.ctM;
        itz2.jhq = true;
        this.MessageDelegator.w((SFMessageBase)itz2);
        this.aAC();
    }

    private void a(ayn ayn2) {
        if (ayn2.bqp > 0) {
            kja kja2 = (kja)this.MessageDelegator.a(7981, this.GUID, ayn2.cC());
            kja2.ResourceType = ayn2.bqp;
            kja2.jW = 1;
            this.MessageDelegator.w((SFMessageBase)kja2);
        } else {
            aby aby2 = (aby)this.MessageDelegator.a(23046, this.GUID, ayn2.cC());
            this.MessageDelegator.w((SFMessageBase)aby2);
        }
    }

    private void a(nt nt2) {
        if (nt2.HL == null) {
            dkh.c((int)5, (String)"SFUseObjectFO", (String)"handlePortalSpawnPositionResponse() SpawnPosition is null.");
        } else if (!DfPortal.channel((SFGUID)this.eqU.SourceObjectGUID, (Object)this.eqV, (SFVector3)nt2.HL)) {
            bts bts2 = (bts)this.MessageDelegator.a(11052, this.GUID, this.eqU.SourceObjectGUID);
            bts2.a(SFSessionObjectPlayer.LimboStates.TELEPORTING);
            bts2.Position = DfPortal.arrival((SFVector3)nt2.HL);
            this.MessageDelegator.w((SFMessageBase)bts2);
        }
        this.cN(this.eqU.SourceObjectGUID);
        this.aAC();
    }

    private void a(fbt fbt2) {
        block14: {
            block13: {
                if (fbt2.cW == 4) break block13;
                switch (fbt2.cW) {
                    case 5: {
                        if (this.eqU.IW != null) {
                            this.e(this.eqU.IW, SFChatConstants.ChatNotificationType.NOTIFICATION_TELEPORTER_NOT_A_TELEPORTER_ENTRANCE, null);
                            break;
                        }
                        break block14;
                    }
                    case 3: {
                        if (this.eqU.IW != null) {
                            this.e(this.eqU.IW, SFChatConstants.ChatNotificationType.NOTIFICATION_TELEPORTER_TELEPORTER_DEAD, null);
                            break;
                        }
                        break block14;
                    }
                    case 1: {
                        if (this.eqU.IW != null) {
                            this.e(this.eqU.IW, SFChatConstants.ChatNotificationType.NOTIFICATION_TELEPORTER_TELEPORTER_WAITING, null);
                            break;
                        }
                        break block14;
                    }
                    case 2: {
                        if (this.eqU.IW == null) break block14;
                        this.e(this.eqU.IW, SFChatConstants.ChatNotificationType.NOTIFICATION_TELEPORTER_TELEPORTER_NO_ACCESS, null);
                    }
                    default: {
                        break;
                    }
                    {
                    }
                }
                break block14;
            }
            if (fbt2.fUx != null) {
                bts bts2 = (bts)this.MessageDelegator.a(11052, this.GUID, this.eqU.SourceObjectGUID);
                bts2.a(SFSessionObjectPlayer.LimboStates.TELEPORTING);
                bts2.Position = fbt2.fUx;
                this.MessageDelegator.w((SFMessageBase)bts2);
            }
        }
        this.cN(this.eqU.SourceObjectGUID);
        this.aAC();
    }

    private void a(dmz dmz2) {
        if (!dmz2.ewz) {
            this.cN(this.eqU.SourceObjectGUID);
            this.aAC();
            return;
        }
        aby aby2 = (aby)this.MessageDelegator.a(23046, this.GUID, this.eqV.getGUID());
        this.MessageDelegator.w((SFMessageBase)aby2);
    }

    private void y(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        cys cys2 = (cys)this.MessageDelegator.a(13890, this.GUID, sFGUID);
        cys2.jse = true;
        cys2.my = sFGUID2;
        this.MessageDelegator.w((SFMessageBase)cys2);
    }

    private void z(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        abh abh2 = (abh)this.MessageDelegator.a(13884, this.GUID, sFGUID);
        abh2.mP(true);
        abh2.L = sFGUID;
        abh2.my = sFGUID2;
        this.MessageDelegator.w((SFMessageBase)abh2);
    }

    private void a(SFGUID sFGUID, int n, SFGUID sFGUID2, int n2) {
        zm zm2 = (zm)this.MessageDelegator.a(16900, this.GUID, sFGUID);
        zm2.fw = n;
        zm2.fv = sFGUID2;
        zm2.cBi = n2;
        this.MessageDelegator.w((SFMessageBase)zm2);
    }

    private void A(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        lkm lkm2 = (lkm)this.MessageDelegator.a(25860, this.GUID, sFGUID);
        lkm2.jse = true;
        lkm2.mD = sFGUID2;
        this.MessageDelegator.w((SFMessageBase)lkm2);
    }

    private void a(SFGUID sFGUID, SFSessionConstants.BankTypes bankTypes, SFVector3 sFVector3) {
        assert (sFGUID != null);
        assert (bankTypes != null);
        assert (sFVector3 != null);
        cmx cmx2 = (cmx)this.MessageDelegator.a(4865, this.GUID, sFGUID);
        cmx2.dNs = bankTypes.ordinal();
        cmx2.cvj = sFVector3;
        this.MessageDelegator.w((SFMessageBase)cmx2);
    }

    private void b(SFGUID sFGUID, SFGUID sFGUID2, SFVector3 sFVector3) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (sFVector3 != null);
        dnz dnz2 = (dnz)this.MessageDelegator.a(4870, this.GUID, sFGUID);
        dnz2.bkS = sFGUID2;
        dnz2.bkT = sFVector3;
        this.MessageDelegator.w((SFMessageBase)dnz2);
    }

    private void a(SFGUID sFGUID, SFGUID sFGUID2, SFVector3 sFVector3, boolean bl) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (sFVector3 != null);
        leg leg2 = (leg)this.MessageDelegator.a(4872, this.GUID, sFGUID);
        leg2.drH = sFGUID2;
        leg2.jqM = sFVector3;
        leg2.jqN = bl;
        this.MessageDelegator.w((SFMessageBase)leg2);
    }

    private void aw(SFVector3 sFVector3) {
        int n = lut.Q((String)"se_bindstone_ack");
        if (n < 0) {
            dkh.c((int)5, (String)"SFUseObjectFO", (String)"startSpecialEffectBinding() SpecialEffect 'se_bindstone_ack' is invalid.");
            return;
        }
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, bvd.cZc);
        gmp2.setSpecialEffectType(n);
        gmp2.setTargetPosition(sFVector3);
        this.MessageDelegator.w((SFMessageBase)gmp2);
    }
}

