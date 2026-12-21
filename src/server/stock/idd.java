// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConfig;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;

public class idd {
    private final kez aFA;
    private final Map ixO;

    public idd(kez kez2) {
        this.aFA = kez2;
        this.ixO = hsj.bwn();
    }

    public final hgz a(SFGUID sFGUID, SFSpecialEffectConfig sFSpecialEffectConfig) {
        hgz hgz2 = (hgz)this.a(SFStateObjectConstants$StateObjectTypes.SPECIAL_EFFECT, sFGUID);
        hgz2.setObjectType(73);
        hgz2.a(sFSpecialEffectConfig);
        return hgz2;
    }

    public final gct a(SFStateObjectConstants$StateObjectTypes sFStateObjectConstants$StateObjectTypes, SFGUID sFGUID) {
        return this.a(sFStateObjectConstants$StateObjectTypes, 0, sFGUID);
    }

    public final gct A(kof kof2) {
        gct gct2 = null;
        if (kof2 instanceof bdf) {
            bdf bdf2 = (bdf)kof2;
            assert (bdf2.isReadyToRun());
            gct2 = gxq.c(bdf2.Jq()) ? this.e(bdf2) : this.d(bdf2);
        } else if (kof2 instanceof gcu) {
            gct2 = kof2 instanceof jxq ? this.f((jxq)kof2) : this.r((gcu)kof2);
        } else if (kof2 instanceof kna) {
            if (kof2 instanceof gxu) {
                gct2 = this.a((gxu)kof2);
            } else if (kof2 instanceof hzz) {
                gct2 = this.a((hzz)kof2);
            }
        } else if (kof2 instanceof exn) {
            gct2 = this.b((exn)kof2);
        } else if (kof2 instanceof kor) {
            kor kor2 = (kor)kof2;
            if (!kor2.bzF()) {
                gct2 = this.bo((kor)kof2);
            }
        } else if (kof2 instanceof abg) {
            abg abg2 = (abg)kof2;
            if (abg2.rI() == 1024) {
                gct2 = this.f((abg)kof2);
            }
        } else if (kof2 instanceof kqe) {
            gct2 = this.b((kqe)kof2);
        } else if (kof2 instanceof ffc) {
            gct2 = this.a((ffc)kof2);
        } else if (kof2 instanceof aof) {
            gct2 = this.B(kof2);
        } else if (kof2 instanceof ddg) {
            gct2 = this.a((ddg)kof2);
        } else if (kof2 instanceof hys) {
            gct2 = this.b((hys)kof2);
        } else if (kof2 instanceof jis) {
            gct2 = this.d((jis)kof2);
        } else if (kof2 instanceof kfi) {
            gct2 = this.a((kfi)kof2);
        } else if (!(kof2 instanceof asd)) {
            if (kof2 instanceof fcn) {
                gct2 = this.a((fcn)kof2);
            } else if (kof2 instanceof cub) {
                gct2 = this.a((cub)kof2);
            } else if (kof2 instanceof cim) {
                gct2 = this.a((cim)kof2);
            }
        }
        return gct2;
    }

    private gct a(SFStateObjectConstants$StateObjectTypes sFStateObjectConstants$StateObjectTypes, int n2, SFGUID sFGUID) {
        gct gct2 = null;
        switch (sFStateObjectConstants$StateObjectTypes) {
            case ANIMATED_FRAME_RELATION: {
                gct2 = new jsw();
                break;
            }
            case ANIMATED_MESH: {
                gct2 = new iea();
                break;
            }
            case ANNOTATION_MANAGER: {
                gct2 = new jtb();
                break;
            }
            case BIND_STONE: {
                gct2 = new khb();
                break;
            }
            case CITY: {
                gct2 = new hwg();
                break;
            }
            case CLAN: {
                gct2 = new jgr();
                break;
            }
            case CLAN_STONE: {
                gct2 = new ftw();
                break;
            }
            case CREATURE_OBJECT: {
                gct2 = new lef();
                break;
            }
            case EMPTY_STATEOBJECT: {
                gct2 = new bgc();
                break;
            }
            case GROUNDED_MONSTER: {
                gct2 = new wq();
                break;
            }
            case INTERACTION_LOGIC: {
                gct2 = new fcl();
                break;
            }
            case INTERACTION_MANAGER: {
                gct2 = new ekw();
                break;
            }
            case INVENTORY_MANAGER: {
                gct2 = new dtk();
                break;
            }
            case INVENTORY_SERVER: {
                gct2 = new hez();
                break;
            }
            case INVENTORY_VENDOR: {
                gct2 = new jbc();
                break;
            }
            case MESH: {
                gct2 = new bph();
                break;
            }
            case MISSILE_OBJECT: {
                gct2 = new cqo();
                break;
            }
            case MOUNT_OBJECT: {
                gct2 = new hlj();
                break;
            }
            case OBJECT_TO_OBJECT_RELATION: {
                gct2 = new fcp();
                break;
            }
            case OWNED_PHYSICAL_OBJECT: {
                gct2 = new hcc();
                break;
            }
            case PAPERDOLL_MANAGER: {
                gct2 = new lwq();
                break;
            }
            case PARTY: {
                gct2 = new czj();
                break;
            }
            case PHYSICAL_OBJECT: {
                gct2 = new djb();
                break;
            }
            case PLAYER_OBJECT: {
                gct2 = new acj();
                break;
            }
            case PORTAL: {
                gct2 = new jko();
                break;
            }
            case RELATION: {
                gct2 = new lzu();
                break;
            }
            case SKILL: {
                gct2 = new eah();
                break;
            }
            case SIEGE_STONE: {
                gct2 = new loh();
                break;
            }
            case SKILL_RELATION_MANAGER: {
                gct2 = new cou();
                break;
            }
            case SPECIAL_EFFECT: {
                gct2 = new hgz();
                break;
            }
            case STORAGE_OBJECT: {
                gct2 = new ejf();
                break;
            }
            case STREAMING_ANIMATED_MESH: {
                gct2 = new igt();
                break;
            }
            case STREAMING_MESH: {
                gct2 = new ecb();
                break;
            }
            case TITLE_COLLECTION: {
                gct2 = new duo();
                break;
            }
            case VENDOR_OBJECT: {
                gct2 = new lbl();
                break;
            }
            case WILDLIFE_OBJECT: {
                gct2 = new bfw();
                break;
            }
            default: {
                dkh.c(5, "SFStateObjectFactory", "createStateObject() Invalid stateobjecttype provided: '" + sFStateObjectConstants$StateObjectTypes.name() + "'");
                assert (false);
                return null;
            }
        }
        if (sFGUID == null) {
            return gct2;
        }
        gct2.setGUID(sFGUID);
        ckn ckn2 = new ckn(sFStateObjectConstants$StateObjectTypes, n2);
        kzn kzn2 = (kzn)this.ixO.get(ckn2);
        if (kzn2 == null) {
            dkh.c(5, "SFStateObjectFactory", "createStateObject() No stateobjectdefinition mapped to " + ckn2);
            assert (false);
            return null;
        }
        if (kzn2 instanceof bns) {
            kzn2 = ((bns)kzn2).TM();
        }
        gct2.b(kzn2);
        if (gct2 instanceof gmv) {
            gmv gmv2 = (gmv)gct2;
            this.a(gmv2);
        }
        gct2.initialize();
        return gct2;
    }

    private void a(gmv gmv2) {
        ejp ejp2;
        int n2;
        int n3;
        aat[] aatArray;
        assert (gmv2 != null);
        assert (gmv2.baO() != null);
        kzn kzn2 = gmv2.baO();
        cyl cyl2 = this.aFA.bYz().ra.ep(gmv2.getGUID().getOSGUID());
        if (kzn2.kRc == null && kzn2.kRd == null) {
            ejp ejp3 = new ejp();
            gmv2.bgl().add(ejp3);
            return;
        }
        if (kzn2.kRc != null) {
            if (cyl2 == null) {
                dkh.c(5, "SFStateObjectFactory", "configureStateObject() Could not find subscriber for stateobject " + gmv2);
                assert (false);
                return;
            }
            aatArray = kzn2.kRc;
            n3 = aatArray.length;
            for (n2 = 0; n2 < n3; ++n2) {
                ejp2 = new ejp();
                if (!aatArray[n2].rk()) {
                    this.a(((kjw)aatArray[n2]).acy, cyl2, ejp2.cZU);
                    if (ejp2.cZU.bfD().length == 0) {
                        dkh.c(5, "SFStateObjectFactory", "configureStateObject() No keys were added to the keyset.");
                        assert (false);
                    }
                }
                gmv2.bgl().add(ejp2);
            }
        }
        if (kzn2.kRd != null) {
            assert (cyl2 != null);
            aatArray = kzn2.kRd;
            n3 = aatArray.length;
            for (n2 = 0; n2 < n3; ++n2) {
                ejp2 = new ejp();
                if (!aatArray[n2].rk()) {
                    this.a(((gfa)aatArray[n2]).acy, cyl2, ejp2.cZU);
                    if (ejp2.cZU.bfD().length == 0) {
                        dkh.c(5, "SFStateObjectFactory", "configureStateObject() No keys were added to the keyset.");
                        assert (false);
                    }
                }
                gmv2.bgm().add(ejp2);
            }
        }
    }

    private void a(int[] nArray, cyl cyl2, glu glu2) {
        assert (nArray != null);
        assert (nArray.length > 0);
        assert (cyl2 != null);
        assert (glu2 != null);
        assert (glu2.bfD().length == 0);
        aer aer2 = null;
        int n2 = nArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            aer2 = cyl2.mV(nArray[i2]);
            if (aer2 == null) continue;
            glu2.d(aer2);
        }
    }

    public final lzu c(int n2, SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3) {
        lzu lzu2 = (lzu)this.a(SFStateObjectConstants$StateObjectTypes.RELATION, sFGUID);
        lzu2.setObjectType(37);
        lzu2.er(n2);
        lzu2.aI(sFGUID2);
        lzu2.aJ(sFGUID3);
        return lzu2;
    }

    private void a(djb djb2, gcu gcu2) {
        assert (djb2 != null);
        assert (gcu2 != null);
        djb2.setObjectType(gcu2.getObjectType());
        djb2.er(gcu2.br());
        djb2.S(gcu2.br());
        djb2.aa(gcu2.eo());
        if (gcu2.aup().getAttributeMap().isEmpty()) {
            return;
        }
        for (dsy dsy2 : gcu2.aup().getAttributeMap().values()) {
            if (!nc.bp(dsy2.getType())) continue;
            djb2.a(dsy2.FF(), -1);
        }
    }

    private jtb a(cub cub2) {
        jtb jtb2 = (jtb)this.a(SFStateObjectConstants$StateObjectTypes.ANNOTATION_MANAGER, cub2.getGUID());
        jtb2.setObjectType(cub2.getObjectType());
        return jtb2;
    }

    private khb f(jxq jxq2) {
        khb khb2 = null;
        if (jxq2 instanceof iax) {
            iax iax2 = (iax)jxq2;
            ftw ftw2 = (ftw)this.a(SFStateObjectConstants$StateObjectTypes.CLAN_STONE, jxq2.getGUID());
            ftw2.bp(iax2.pe());
            ftw2.jF(iax2.bAH());
            ftw2.E(iax2.zl());
            ftw2.bp(iax2.zn());
            khb2 = ftw2;
        } else if (jxq2 instanceof fot) {
            fot fot2 = (fot)jxq2;
            loh loh2 = (loh)this.a(SFStateObjectConstants$StateObjectTypes.SIEGE_STONE, jxq2.getGUID());
            khb2 = loh2;
        } else {
            khb2 = (khb)this.a(SFStateObjectConstants$StateObjectTypes.BIND_STONE, jxq2.getGUID());
        }
        this.a(khb2, jxq2);
        return khb2;
    }

    private hwg a(kfi kfi2) {
        hwg hwg2 = (hwg)this.a(SFStateObjectConstants$StateObjectTypes.CITY, kfi2.getGUID());
        hwg2.setObjectType(kfi2.getObjectType());
        hwg2.setName(kfi2.pe());
        hwg2.setPosition(kfi2.zl());
        return hwg2;
    }

    private jgr b(asd asd2) {
        jgr jgr2 = (jgr)this.a(SFStateObjectConstants$StateObjectTypes.CLAN, asd2.getGUID());
        jgr2.setObjectType(asd2.getObjectType());
        bns bns2 = (bns)jgr2.baO();
        return jgr2;
    }

    private bgc B(kof kof2) {
        bgc bgc2 = (bgc)this.a(SFStateObjectConstants$StateObjectTypes.EMPTY_STATEOBJECT, kof2.getGUID());
        bgc2.setObjectType(kof2.getObjectType());
        return bgc2;
    }

    private fcl a(ffc ffc2) {
        fcl fcl2 = (fcl)this.a(SFStateObjectConstants$StateObjectTypes.INTERACTION_LOGIC, ffc2.getGUID());
        fcl2.setObjectType(ffc2.getObjectType());
        fcl2.er(ffc2.aOe());
        return fcl2;
    }

    private ekw b(kqe kqe2) {
        ekw ekw2 = (ekw)this.a(SFStateObjectConstants$StateObjectTypes.INTERACTION_MANAGER, kqe2.getGUID());
        ekw2.setObjectType(kqe2.getObjectType());
        ekw2.qA(kqe2.ced());
        ekw2.fE(kqe2.cee());
        ekw2.ac(kqe2.getGUID().getNodeID());
        return ekw2;
    }

    private dtk b(exn exn2) {
        dtk dtk2 = (dtk)this.a(SFStateObjectConstants$StateObjectTypes.INVENTORY_MANAGER, exn2.getObjectType(), exn2.getGUID());
        dtk2.setObjectType(exn2.getObjectType());
        return dtk2;
    }

    private hez a(gxu gxu2) {
        hez hez2 = (hez)this.a(SFStateObjectConstants$StateObjectTypes.INVENTORY_SERVER, gxu2.getObjectType(), gxu2.getGUID());
        hez2.setObjectType(gxu2.getObjectType());
        hez2.d(gxu2.ccU());
        hez2.in(gxu2.ccV());
        hez2.bIF().beM().setGUID(gxu2.getGUID());
        if (gxu2.ccW().ape() != null) {
            hez2.a(gxu2.ccW().ape(), 0);
        }
        if (gxu2.ccW().apg() != null) {
            hez2.a(gxu2.ccW().apg(), 0);
        }
        return hez2;
    }

    private jbc a(hzz hzz2) {
        jbc jbc2 = (jbc)this.a(SFStateObjectConstants$StateObjectTypes.INVENTORY_VENDOR, hzz2.getGUID());
        jbc2.setObjectType(hzz2.getObjectType());
        jbc2.d(hzz2.ccU());
        jbc2.bIF().beM().setGUID(hzz2.getGUID());
        return jbc2;
    }

    private bph d(bdf bdf2) {
        bph bph2 = null;
        if (bdf2 instanceof fr) {
            fr fr2 = (fr)bdf2;
            iea iea2 = (iea)this.a(SFStateObjectConstants$StateObjectTypes.ANIMATED_MESH, bdf2.getGUID());
            iea2.B(fr2.dX());
            bph2 = iea2;
        } else {
            bph2 = (bph)this.a(SFStateObjectConstants$StateObjectTypes.MESH, bdf2.getGUID());
        }
        bph2.setObjectType(bdf2.getObjectType());
        bph2.er(bdf2.Jq().ordinal());
        bph2.setFileName(bdf2.getFileName());
        bph2.setPosition(bdf2.getPosition());
        bph2.setRotation(bdf2.getRotation());
        bph2.S(bdf2.br());
        return bph2;
    }

    private cqo a(ddg ddg2) {
        cqo cqo2 = (cqo)this.a(SFStateObjectConstants$StateObjectTypes.MISSILE_OBJECT, ddg2.getGUID());
        cqo2.setObjectType(ddg2.getObjectType());
        cqo2.mg(ddg2.aiP());
        cqo2.cB(ddg2.qg());
        cqo2.setPosition(ddg2.getPosition());
        cqo2.setRotation(ddg2.getRotation());
        cqo2.t(ddg2.qh());
        cqo2.setStartDirection(ddg2.getStartDirection());
        cqo2.p(ddg2.bG());
        cqo2.setPower(ddg2.getPower());
        cqo2.t(ddg2.bK());
        cqo2.a(ddg2.bQ());
        return cqo2;
    }

    private lwq a(fcn fcn2) {
        lwq lwq2 = (lwq)this.a(SFStateObjectConstants$StateObjectTypes.PAPERDOLL_MANAGER, fcn2.getGUID());
        lwq2.setObjectType(fcn2.getObjectType());
        lwq2.S(fcn2.bYg().br());
        lwq2.ab(new SFColorRGBA(fcn2.bYj()));
        lwq2.ac(new SFColorRGBA(fcn2.bYk()));
        return lwq2;
    }

    private czj b(hys hys2) {
        assert (hys2.bzk() != null);
        czj czj2 = (czj)this.a(SFStateObjectConstants$StateObjectTypes.PARTY, hys2.getGUID());
        czj2.setObjectType(hys2.getObjectType());
        bns bns2 = (bns)czj2.baO();
        bns2.cHt = hys2.bzk();
        return czj2;
    }

    private djb r(gcu gcu2) {
        djb djb2 = null;
        if (gcu2 instanceof beo) {
            beo beo2 = (beo)gcu2;
            acj acj2 = (acj)this.a(SFStateObjectConstants$StateObjectTypes.PLAYER_OBJECT, gcu2.getObjectType(), gcu2.getGUID());
            acj2.oB(beo2.atw());
            gop gop2 = beo2.cde().QB();
            if (gop2.bhq() != null) {
                acj2.cp(gop2.bhq().bav().cl);
            }
            acj2.aD(0.5f);
            djb2 = acj2;
        } else if (gcu2 instanceof imz) {
            imz imz2 = (imz)gcu2;
            wq wq2 = (wq)this.a(SFStateObjectConstants$StateObjectTypes.GROUNDED_MONSTER, gcu2.getObjectType(), gcu2.getGUID());
            kso kso2 = imz2.bGF().wH();
            if (kso2.cfS() != null) {
                wq2.cp(kso2.cfS().bak().cl);
            }
            djb2 = wq2;
        } else if (gcu2 instanceof drx) {
            drx drx2 = (drx)gcu2;
            lef lef2 = (lef)this.a(SFStateObjectConstants$StateObjectTypes.CREATURE_OBJECT, gcu2.getObjectType(), gcu2.getGUID());
            lef2.oB(drx2.atw());
            djb2 = lef2;
        } else if (gcu2 instanceof khe) {
            khe khe2 = (khe)gcu2;
            hlj hlj2 = (hlj)this.a(SFStateObjectConstants$StateObjectTypes.MOUNT_OBJECT, gcu2.getObjectType(), gcu2.getGUID());
            djb2 = hlj2;
        } else if (gcu2 instanceof mp) {
            hcc hcc2;
            djb2 = hcc2 = (hcc)this.a(SFStateObjectConstants$StateObjectTypes.OWNED_PHYSICAL_OBJECT, gcu2.getGUID());
        } else if (gcu2 instanceof hty) {
            ejf ejf2 = (ejf)this.a(SFStateObjectConstants$StateObjectTypes.STORAGE_OBJECT, gcu2.getObjectType(), gcu2.getGUID());
            ejf2.ac(gcu2.getGUID().getNodeID());
            djb2 = ejf2;
        } else if (gcu2 instanceof jlu) {
            jlu jlu2 = (jlu)gcu2;
            lbl lbl2 = (lbl)this.a(SFStateObjectConstants$StateObjectTypes.VENDOR_OBJECT, gcu2.getGUID());
            lbl2.tY(jlu2.mM());
            djb2 = lbl2;
        } else if (gcu2 instanceof ido) {
            ido ido2 = (ido)gcu2;
            bfw bfw2 = (bfw)this.a(SFStateObjectConstants$StateObjectTypes.WILDLIFE_OBJECT, gcu2.getObjectType(), gcu2.getGUID());
            djb2 = bfw2;
        } else if (gcu2 instanceof fwj) {
            djb djb3 = (djb)this.a(SFStateObjectConstants$StateObjectTypes.PHYSICAL_OBJECT, gcu2.getObjectType(), gcu2.getGUID());
            djb2 = djb3;
        } else if (gcu2 instanceof lwh) {
            djb djb4 = (djb)this.a(SFStateObjectConstants$StateObjectTypes.PHYSICAL_OBJECT, gcu2.getObjectType(), gcu2.getGUID());
            djb2 = djb4;
        } else if (gcu2 instanceof fxj) {
            djb djb5 = (djb)this.a(SFStateObjectConstants$StateObjectTypes.PHYSICAL_OBJECT, gcu2.getObjectType(), gcu2.getGUID());
            djb2 = djb5;
        } else if (gcu2 instanceof mar) {
            djb djb6 = (djb)this.a(SFStateObjectConstants$StateObjectTypes.PHYSICAL_OBJECT, gcu2.getObjectType(), gcu2.getGUID());
            djb2 = djb6;
        } else if (gcu2 instanceof dqt) {
            dqt dqt2 = (dqt)gcu2;
            jko jko2 = (jko)this.a(SFStateObjectConstants$StateObjectTypes.PORTAL, gcu2.getObjectType(), gcu2.getGUID());
            jko2.oU(dqt2.bMQ());
            djb2 = jko2;
        } else if (gcu2 instanceof htk) {
            djb djb7 = (djb)this.a(SFStateObjectConstants$StateObjectTypes.PHYSICAL_OBJECT, gcu2.getObjectType(), gcu2.getGUID());
            djb2 = djb7;
        } else if (gcu2 instanceof gmk) {
            djb djb8 = (djb)this.a(SFStateObjectConstants$StateObjectTypes.PHYSICAL_OBJECT, gcu2.getObjectType(), gcu2.getGUID());
            djb2 = djb8;
        } else if (gcu2 instanceof frf) {
            djb djb9 = (djb)this.a(SFStateObjectConstants$StateObjectTypes.PHYSICAL_OBJECT, gcu2.getObjectType(), gcu2.getGUID());
            djb2 = djb9;
        } else if (gcu2 instanceof jft) {
            djb djb10 = (djb)this.a(SFStateObjectConstants$StateObjectTypes.PHYSICAL_OBJECT, gcu2.getObjectType(), gcu2.getGUID());
            djb2 = djb10;
        } else if (gcu2 instanceof jvb) {
            djb djb11 = (djb)this.a(SFStateObjectConstants$StateObjectTypes.PHYSICAL_OBJECT, gcu2.getObjectType(), gcu2.getGUID());
            djb2 = djb11;
        } else if (gcu2 instanceof gfp) {
            djb djb12 = (djb)this.a(SFStateObjectConstants$StateObjectTypes.PHYSICAL_OBJECT, gcu2.getObjectType(), gcu2.getGUID());
            djb2 = djb12;
        } else {
            SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes = null;
            if (gcu2.bu() != null) {
                sFMeshObjectConstants$MeshTypes = gcu2.bu().Jq();
            } else if (gcu2.baX() != null) {
                sFMeshObjectConstants$MeshTypes = gcu2.baX().Jq();
            } else {
                dkh.c(5, "SFStateObjectFactory", "createPhysicalObjectStateObject() Object has no meshobject or meshobjectinfo.");
                dkh.c(5, "SFStateObjectFactory", "createPhysicalObjectStateObject() " + gcu2);
                return null;
            }
            if (sFMeshObjectConstants$MeshTypes == SFMeshObjectConstants$MeshTypes.MESH_FOR_ITEM) {
                djb2 = (djb)this.a(SFStateObjectConstants$StateObjectTypes.PHYSICAL_OBJECT, gcu2.getObjectType(), gcu2.getGUID());
            } else {
                dkh.c(5, "SFStateObjectFactory", "createPhysicalObjectStateObject() Unhandled object provided: " + gcu2.getClass().getName());
                dkh.c(5, "SFStateObjectFactory", "createPhysicalObjectStateObject() " + gcu2);
                assert (false);
                return null;
            }
        }
        this.a(djb2, gcu2);
        return djb2;
    }

    private lzu f(abg abg2) {
        return this.c(abg2.getRelationType(), abg2.getGUID(), abg2.rG(), abg2.rH());
    }

    private cou a(cim cim2) {
        cou cou2 = (cou)this.a(SFStateObjectConstants$StateObjectTypes.SKILL_RELATION_MANAGER, cim2.getGUID());
        cou2.setObjectType(cim2.getObjectType());
        Map map2 = cim2.ael();
        if (!map2.isEmpty()) {
            for (bvk bvk2 : map2.values()) {
                cou2.a(bvk2.XE(), -1);
            }
        }
        return cou2;
    }

    private eah bo(kor kor2) {
        eah eah2 = (eah)this.a(SFStateObjectConstants$StateObjectTypes.SKILL, kor2.getGUID());
        eah2.setObjectType(kor2.getObjectType());
        eah2.er(kor2.gQ());
        eah2.cq(kor2.cdw());
        return eah2;
    }

    private ecb e(bdf bdf2) {
        ecb ecb2 = null;
        if (bdf2 instanceof fr) {
            fr fr2 = (fr)bdf2;
            igt igt2 = (igt)this.a(SFStateObjectConstants$StateObjectTypes.STREAMING_ANIMATED_MESH, bdf2.getGUID());
            igt2.B(fr2.dX());
            ecb2 = igt2;
        } else {
            ecb2 = (ecb)this.a(SFStateObjectConstants$StateObjectTypes.STREAMING_MESH, bdf2.getGUID());
        }
        ecb2.setObjectType(bdf2.getObjectType());
        ecb2.er(bdf2.Jq().ordinal());
        ecb2.setFileName(bdf2.getFileName());
        ecb2.setPosition(bdf2.getPosition());
        ecb2.setRotation(bdf2.getRotation());
        ecb2.S(bdf2.br());
        return ecb2;
    }

    private duo d(jis jis2) {
        if (jis2.bRj() == null) {
            jis2.kY(jis2.getMessageDelegator().DT());
        }
        duo duo2 = (duo)this.a(SFStateObjectConstants$StateObjectTypes.TITLE_COLLECTION, jis2.bRj());
        duo2.setObjectType(98);
        duo2.setFirstName(jis2.us());
        duo2.setLastName(jis2.ut());
        duo2.bM(jis2.oP());
        return duo2;
    }
}

