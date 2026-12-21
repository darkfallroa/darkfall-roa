// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.city.SFCityServer;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.physicalobject.creature.monster.SFCollisionSchemeManagerMonster;
import spenefett.gamelogic.framework.object.physicalobject.creature.player.SFCollisionSchemeManager;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConfig;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class awm {
    private final alg gzp;
    private final Map gzq;

    public awm(alg alg2) {
        this.gzp = alg2;
        this.gzq = SFGamelogicInfo.sdb();
    }

    public final awj aaa(SFGUID sFGUID, SFSpecialEffectConfig sFSpecialEffectConfig) {
        awj awj2 = (awj)this.aaa(SFStateObjectConstants$StateObjectTypes.SPECIAL_EFFECT, sFGUID);
        awj2.amu(73);
        awj2.aaa(sFSpecialEffectConfig);
        return awj2;
    }

    public final awk aaa(SFStateObjectConstants$StateObjectTypes sFStateObjectConstants$StateObjectTypes, SFGUID sFGUID) {
        return this.aaa(sFStateObjectConstants$StateObjectTypes, 0, sFGUID);
    }

    public final awk aah(SFObject sFObject) {
        awk awk2 = null;
        if (sFObject instanceof cjc) {
            cjc cjc2 = (cjc)sFObject;
            assert (cjc2.isReadyToRun());
            awk2 = SFMeshObjectConstants.aab(cjc2.gat()) ? this.aab(cjc2) : this.aaa(cjc2);
        } else if (sFObject instanceof SFPhysicalObject) {
            awk2 = sFObject instanceof cra ? this.aaa((cra)sFObject) : this.aae((SFPhysicalObject)sFObject);
        } else if (sFObject instanceof cdb) {
            if (sFObject instanceof cec) {
                awk2 = this.aab((cec)sFObject);
            } else if (sFObject instanceof ceg) {
                awk2 = this.aaa((ceg)sFObject);
            }
        } else if (sFObject instanceof cdl) {
            awk2 = this.aaa((cdl)sFObject);
        } else if (sFObject instanceof dhf) {
            dhf dhf2 = (dhf)sFObject;
            if (!dhf2.iok()) {
                awk2 = this.aaa((dhf)sFObject);
            }
        } else if (sFObject instanceof dyr) {
            dyr dyr2 = (dyr)sFObject;
            if (dyr2.keu() == 1024) {
                awk2 = this.aab((dyr)sFObject);
            }
        } else if (sFObject instanceof bzr) {
            awk2 = this.aaa((bzr)sFObject);
        } else if (sFObject instanceof bzj) {
            awk2 = this.aaa((bzj)sFObject);
        } else if (sFObject instanceof aeg) {
            awk2 = this.aai(sFObject);
        } else if (sFObject instanceof cky) {
            awk2 = this.aaa((cky)sFObject);
        } else if (sFObject instanceof cqn) {
            awk2 = this.aaa((cqn)sFObject);
        } else if (sFObject instanceof aiq) {
            awk2 = this.aae((aiq)sFObject);
        } else if (sFObject instanceof SFCityServer) {
            awk2 = this.aaa((SFCityServer)sFObject);
        } else if (!(sFObject instanceof bnl)) {
            if (sFObject instanceof cpx) {
                awk2 = this.aaa((cpx)sFObject);
            } else if (sFObject instanceof bgz) {
                awk2 = this.aaa((bgz)sFObject);
            } else if (sFObject instanceof csx) {
                awk2 = this.aaa((csx)sFObject);
            } else if (sFObject instanceof brd) {
                awk2 = this.aaa((brd)sFObject);
            }
        }
        return awk2;
    }

    private awk aaa(SFStateObjectConstants$StateObjectTypes sFStateObjectConstants$StateObjectTypes, int n, SFGUID sFGUID) {
        return this.aaa(sFStateObjectConstants$StateObjectTypes, n, sFGUID, false);
    }

    private awk aaa(SFStateObjectConstants$StateObjectTypes sFStateObjectConstants$StateObjectTypes, int n, SFGUID sFGUID, boolean bl) {
        awk awk2 = null;
        switch (sFStateObjectConstants$StateObjectTypes) {
            case ANIMATED_FRAME_RELATION: {
                awk2 = new aub();
                break;
            }
            case ANIMATED_MESH: {
                awk2 = new auc();
                break;
            }
            case ANNOTATION_MANAGER: {
                awk2 = new aue();
                break;
            }
            case BIND_STONE: {
                awk2 = new auh(3);
                break;
            }
            case PLAYER_VENDOR: {
                awk2 = new avz();
                break;
            }
            case CITY: {
                awk2 = new aul();
                break;
            }
            case CLAN: {
                awk2 = new aum();
                break;
            }
            case CLAN_STONE: {
                awk2 = new aun();
                break;
            }
            case FACTION_STONE: {
                awk2 = new ava();
                break;
            }
            case CREATURE_OBJECT: {
                awk2 = new aur();
                break;
            }
            case EMPTY_STATEOBJECT: {
                awk2 = new auv();
                break;
            }
            case GROUNDED_MONSTER: {
                awk2 = new avc();
                break;
            }
            case INTERACTION_LOGIC: {
                awk2 = new avd();
                break;
            }
            case INTERACTION_MANAGER: {
                awk2 = new ave();
                break;
            }
            case INVENTORY_MANAGER: {
                awk2 = new avh();
                break;
            }
            case INVENTORY_SERVER: {
                awk2 = new avi();
                break;
            }
            case INVENTORY_VENDOR: {
                awk2 = new avj();
                break;
            }
            case MESH: {
                awk2 = new avo();
                break;
            }
            case MISSILE_OBJECT: {
                awk2 = new avp();
                break;
            }
            case MOUNT_OBJECT: {
                awk2 = new avr();
                break;
            }
            case OBJECT_TO_OBJECT_RELATION: {
                awk2 = new avs();
                break;
            }
            case OWNED_PHYSICAL_OBJECT: {
                awk2 = new avt();
                break;
            }
            case PAPERDOLL_MANAGER: {
                awk2 = new avu();
                break;
            }
            case PARTY: {
                awk2 = new avw();
                break;
            }
            case PHYSICAL_OBJECT: {
                awk2 = new avx();
                break;
            }
            case PLAYER_OBJECT: {
                awk2 = new avy();
                break;
            }
            case PORTAL: {
                awk2 = new awa();
                break;
            }
            case RELATION: {
                awk2 = new awc();
                break;
            }
            case SKILL: {
                awk2 = new awi();
                break;
            }
            case SIEGE_STONE: {
                awk2 = new awd();
                break;
            }
            case SKILL_RELATION_MANAGER: {
                awk2 = new awg();
                break;
            }
            case SPECIAL_EFFECT: {
                awk2 = new awj();
                break;
            }
            case STORAGE_OBJECT: {
                awk2 = new awt();
                break;
            }
            case STREAMING_ANIMATED_MESH: {
                awk2 = new awu();
                break;
            }
            case STREAMING_MESH: {
                awk2 = bl ? new ren() : new awv();
                break;
            }
            case TITLE_COLLECTION: {
                awk2 = new aww();
                break;
            }
            case VENDOR_OBJECT: {
                awk2 = new awy();
                break;
            }
            case WILDLIFE_OBJECT: {
                awk2 = new axa();
                break;
            }
            case DUEL: {
                awk2 = new aut();
                break;
            }
            default: {
                nhv.aav(5, "SFStateObjectFactory", "createStateObject() Invalid stateobjecttype provided: '" + sFStateObjectConstants$StateObjectTypes.name() + "'");
                assert (false);
                return null;
            }
        }
        if (sFGUID == null) {
            return awk2;
        }
        awk2.ait(sFGUID);
        akb akb2 = new akb(sFStateObjectConstants$StateObjectTypes, n);
        aka aka2 = (aka)this.gzq.get(akb2);
        if (aka2 == null) {
            nhv.aav(5, "SFStateObjectFactory", "createStateObject() No stateobjectdefinition mapped to " + String.valueOf(akb2));
            assert (false);
            return null;
        }
        if (aka2 instanceof akc) {
            aka2 = ((akc)aka2).bga();
        }
        awk2.aab(aka2);
        if (awk2 instanceof aws) {
            aws aws2 = (aws)awk2;
            this.aaa(aws2);
        }
        awk2.initialize();
        return awk2;
    }

    private void aaa(aws aws2) {
        avn avn2;
        int n;
        int n2;
        ajj[] ajjArray;
        assert (aws2 != null);
        assert (aws2.cch() != null);
        aka aka2 = aws2.cch();
        akh akh2 = this.gzp.bim().ekv.aff(aws2.cci().getOSGUID());
        if (aka2.ehw == null && aka2.ehx == null) {
            avn avn3 = new avn();
            aws2.ccz().add(avn3);
            return;
        }
        if (aka2.ehw != null) {
            if (akh2 == null) {
                nhv.aav(5, "SFStateObjectFactory", "configureStateObject() Could not find subscriber for stateobject " + String.valueOf(aws2));
                assert (false);
                return;
            }
            ajjArray = aka2.ehw;
            n2 = ajjArray.length;
            for (n = 0; n < n2; ++n) {
                avn2 = new avn();
                if (!ajjArray[n].bdr()) {
                    this.aaa(((ajk)ajjArray[n]).edx, akh2, avn2.eev);
                    if (avn2.eev.atv().length == 0) {
                        nhv.aav(5, "SFStateObjectFactory", "configureStateObject() No keys were added to the keyset.");
                        assert (false);
                    }
                }
                aws2.ccz().add(avn2);
            }
        }
        if (aka2.ehx != null) {
            assert (akh2 != null);
            ajjArray = aka2.ehx;
            n2 = ajjArray.length;
            for (n = 0; n < n2; ++n) {
                avn2 = new avn();
                if (!ajjArray[n].bdr()) {
                    this.aaa(((ajl)ajjArray[n]).edx, akh2, avn2.eev);
                    if (avn2.eev.atv().length == 0) {
                        nhv.aav(5, "SFStateObjectFactory", "configureStateObject() No keys were added to the keyset.");
                        assert (false);
                    }
                }
                aws2.cda().add(avn2);
            }
        }
    }

    private void aaa(int[] nArray, akh akh2, ahy ahy2) {
        assert (nArray != null);
        assert (nArray.length > 0);
        assert (akh2 != null);
        assert (ahy2 != null);
        assert (ahy2.atv().length == 0);
        ahv ahv2 = null;
        int n = nArray.length;
        for (int i = 0; i < n; ++i) {
            ahv2 = akh2.ahu(nArray[i]);
            if (ahv2 == null) continue;
            ahy2.aaa(ahv2);
        }
    }

    public final awc aab(int n, SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3) {
        awc awc2 = (awc)this.aaa(SFStateObjectConstants$StateObjectTypes.RELATION, sFGUID);
        awc2.amu(37);
        awc2.amv(n);
        awc2.aiq(sFGUID2);
        awc2.air(sFGUID3);
        return awc2;
    }

    private void aaa(avx avx2, SFPhysicalObject sFPhysicalObject) {
        assert (avx2 != null);
        assert (sFPhysicalObject != null);
        avx2.amu(sFPhysicalObject.getObjectType());
        avx2.amv(sFPhysicalObject.getResourceType());
        avx2.ams(sFPhysicalObject.getResourceType());
        avx2.amt(sFPhysicalObject.gvv());
        if (sFPhysicalObject.gvx().anq().isEmpty()) {
            return;
        }
        for (afm afm2 : sFPhysicalObject.gvx().anq().values()) {
            if (!SFAttributeTypes.aeg(afm2.getType())) continue;
            avx2.aaa(afm2.ank(), -1);
        }
    }

    private aue aaa(bgz bgz2) {
        aue aue2 = (aue)this.aaa(SFStateObjectConstants$StateObjectTypes.ANNOTATION_MANAGER, bgz2.getGUID());
        aue2.amu(bgz2.getObjectType());
        return aue2;
    }

    private auh aaa(cra cra2) {
        auh auh2 = null;
        if (cra2 instanceof crh) {
            crh crh2 = (crh)cra2;
            aun aun2 = (aun)this.aaa(SFStateObjectConstants$StateObjectTypes.CLAN_STONE, cra2.getGUID());
            aun2.aev(crh2.dxa());
            aun2.aew(crh2.gxr());
            aun2.abs(crh2.dxc());
            aun2.abo(crh2.dxb());
            auh2 = aun2;
        } else if (cra2 instanceof crj) {
            crj crj2 = (crj)cra2;
            ava ava2 = (ava)this.aaa(SFStateObjectConstants$StateObjectTypes.FACTION_STONE, cra2.getGUID());
            ava2.aev(crj2.dxa());
            ava2.aac(crj2.eae());
            ava2.abs(crj2.dxc());
            ava2.abo(crj2.dxb());
            auh2 = ava2;
        } else if (cra2 instanceof crp) {
            crp crp2 = (crp)cra2;
            awd awd2 = (awd)this.aaa(SFStateObjectConstants$StateObjectTypes.SIEGE_STONE, cra2.getGUID());
            auh2 = awd2;
        } else {
            auh2 = (auh)this.aaa(SFStateObjectConstants$StateObjectTypes.BIND_STONE, cra2.getGUID());
        }
        this.aaa(auh2, cra2);
        return auh2;
    }

    private aul aaa(SFCityServer sFCityServer) {
        aul aul2 = (aul)this.aaa(SFStateObjectConstants$StateObjectTypes.CITY, sFCityServer.getGUID());
        aul2.amu(sFCityServer.getObjectType());
        aul2.setName(sFCityServer.dxa());
        aul2.setPosition(sFCityServer.dxc());
        return aul2;
    }

    private aum aaa(bnl bnl2) {
        aum aum2 = (aum)this.aaa(SFStateObjectConstants$StateObjectTypes.CLAN, bnl2.getGUID());
        aum2.amu(bnl2.getObjectType());
        akc akc2 = (akc)aum2.cch();
        return aum2;
    }

    private auv aai(SFObject sFObject) {
        auv auv2 = (auv)this.aaa(SFStateObjectConstants$StateObjectTypes.EMPTY_STATEOBJECT, sFObject.getGUID());
        auv2.amu(sFObject.getObjectType());
        return auv2;
    }

    private avd aaa(bzj bzj2) {
        avd avd2 = (avd)this.aaa(SFStateObjectConstants$StateObjectTypes.INTERACTION_LOGIC, bzj2.getGUID());
        avd2.amu(bzj2.getObjectType());
        avd2.amv(bzj2.fft());
        return avd2;
    }

    private ave aaa(bzr bzr2) {
        ave ave2 = (ave)this.aaa(SFStateObjectConstants$StateObjectTypes.INTERACTION_MANAGER, bzr2.getGUID());
        ave2.amu(bzr2.getObjectType());
        ave2.amg(bzr2.ffy());
        ave2.abq(bzr2.ffz());
        ave2.amh(bzr2.getGUID().getNodeID());
        return ave2;
    }

    private avh aaa(cdl cdl2) {
        avh avh2 = (avh)this.aaa(SFStateObjectConstants$StateObjectTypes.INVENTORY_MANAGER, cdl2.getObjectType(), cdl2.getGUID());
        avh2.amu(cdl2.getObjectType());
        return avh2;
    }

    private avi aab(cec cec2) {
        avi avi2 = (avi)this.aaa(SFStateObjectConstants$StateObjectTypes.INVENTORY_SERVER, cec2.getObjectType(), cec2.getGUID());
        avi2.amu(cec2.getObjectType());
        avi2.aaa(cec2.fmg());
        avi2.abr(cec2.fmh());
        avi2.cbg().cbs().ail(cec2.getGUID());
        if (cec2.fmi().frc() != null) {
            avi2.aaa(cec2.fmi().frc(), 0);
        }
        if (cec2.fmi().fre() != null) {
            avi2.aaa(cec2.fmi().fre(), 0);
        }
        if (cec2.fmi().frg() != null) {
            avi2.aaa(cec2.fmi().frg(), 0);
        }
        return avi2;
    }

    private avj aaa(ceg ceg2) {
        avj avj2 = (avj)this.aaa(SFStateObjectConstants$StateObjectTypes.INVENTORY_VENDOR, ceg2.getGUID());
        avj2.amu(ceg2.getObjectType());
        avj2.aaa(ceg2.fmg());
        avj2.cbg().cbs().ail(ceg2.getGUID());
        return avj2;
    }

    private avo aaa(cjc cjc2) {
        avo avo2 = null;
        if (cjc2 instanceof cjb) {
            cjb cjb2 = (cjb)cjc2;
            auc auc2 = (auc)this.aaa(SFStateObjectConstants$StateObjectTypes.ANIMATED_MESH, cjc2.getGUID());
            auc2.aet(cjb2.gar());
            avo2 = auc2;
        } else {
            avo2 = (avo)this.aaa(SFStateObjectConstants$StateObjectTypes.MESH, cjc2.getGUID());
        }
        avo2.amu(cjc2.getObjectType());
        avo2.amv(cjc2.gat().ordinal());
        avo2.setFileName(cjc2.getFileName());
        avo2.abt(cjc2.gav());
        avo2.aab(cjc2.gax());
        avo2.aml(cjc2.gba());
        return avo2;
    }

    private avp aaa(cky cky2) {
        avp avp2 = (avp)this.aaa(SFStateObjectConstants$StateObjectTypes.MISSILE_OBJECT, cky2.getGUID());
        avp2.amu(cky2.getObjectType());
        avp2.amm(cky2.cby());
        avp2.amn(cky2.ghu());
        avp2.esq(cky2.wfv());
        avp2.setPosition(cky2.ghv());
        avp2.setRotation(cky2.ghw());
        avp2.abb(cky2.ghx());
        avp2.setStartDirection(cky2.getStartDirection());
        avp2.abt(cky2.ghy());
        avp2.abu(cky2.ghz());
        avp2.abv(cky2.gia());
        avp2.aad(cky2.gib());
        return avp2;
    }

    private avu aaa(cpx cpx2) {
        avu avu2 = (avu)this.aaa(SFStateObjectConstants$StateObjectTypes.PAPERDOLL_MANAGER, cpx2.getGUID());
        avu2.amu(cpx2.getObjectType());
        avu2.aai(cpx2.gsn().getResourceType());
        avu2.aac(new SFColorRGBA(cpx2.gsq()));
        avu2.aab(new SFColorRGBA(cpx2.gsr()));
        return avu2;
    }

    private avw aaa(cqn cqn2) {
        assert (cqn2.guy() != null);
        avw avw2 = (avw)this.aaa(SFStateObjectConstants$StateObjectTypes.PARTY, cqn2.getGUID());
        avw2.amu(cqn2.getObjectType());
        akc akc2 = (akc)avw2.cch();
        akc2.eic = cqn2.guy();
        return avw2;
    }

    private avx aae(SFPhysicalObject sFPhysicalObject) {
        avx avx2 = null;
        if (sFPhysicalObject instanceof cux) {
            cux cux2 = (cux)sFPhysicalObject;
            avy avy2 = (avy)this.aaa(SFStateObjectConstants$StateObjectTypes.PLAYER_OBJECT, sFPhysicalObject.getObjectType(), sFPhysicalObject.getGUID());
            avy2.afb(cux2.haa());
            SFCollisionSchemeManager sFCollisionSchemeManager = cux2.hfm().hdm();
            if (sFCollisionSchemeManager.hcs() != null) {
                avy2.amf(sFCollisionSchemeManager.hcs().iff().grs);
            }
            avy2.abw(0.5f);
            avx2 = avy2;
        } else if (sFPhysicalObject instanceof ctm) {
            ctm ctm2 = (ctm)sFPhysicalObject;
            avc avc2 = (avc)this.aaa(SFStateObjectConstants$StateObjectTypes.GROUNDED_MONSTER, sFPhysicalObject.getObjectType(), sFPhysicalObject.getGUID());
            SFCollisionSchemeManagerMonster sFCollisionSchemeManagerMonster = ctm2.hcc().hby();
            if (sFCollisionSchemeManagerMonster.hbu() != null) {
                avc2.amf(sFCollisionSchemeManagerMonster.hbu().ifi().grs);
            }
            avx2 = avc2;
        } else if (sFPhysicalObject instanceof css) {
            css css2 = (css)sFPhysicalObject;
            aur aur2 = (aur)this.aaa(SFStateObjectConstants$StateObjectTypes.CREATURE_OBJECT, sFPhysicalObject.getObjectType(), sFPhysicalObject.getGUID());
            aur2.afb(css2.haa());
            avx2 = aur2;
        } else if (sFPhysicalObject instanceof cyr) {
            cyr cyr2 = (cyr)sFPhysicalObject;
            avr avr2 = (avr)this.aaa(SFStateObjectConstants$StateObjectTypes.MOUNT_OBJECT, sFPhysicalObject.getObjectType(), sFPhysicalObject.getGUID());
            avx2 = avr2;
        } else if (sFPhysicalObject instanceof cys) {
            avt avt2;
            avx2 = avt2 = (avt)this.aaa(SFStateObjectConstants$StateObjectTypes.OWNED_PHYSICAL_OBJECT, sFPhysicalObject.getGUID());
        } else if (sFPhysicalObject instanceof cxj) {
            awt awt2 = (awt)this.aaa(SFStateObjectConstants$StateObjectTypes.STORAGE_OBJECT, sFPhysicalObject.getObjectType(), sFPhysicalObject.getGUID());
            awt2.amh(sFPhysicalObject.getGUID().getNodeID());
            avx2 = awt2;
        } else if (sFPhysicalObject instanceof czb) {
            czb czb2 = (czb)sFPhysicalObject;
            awy awy2 = (awy)this.aaa(SFStateObjectConstants$StateObjectTypes.VENDOR_OBJECT, sFPhysicalObject.getGUID());
            awy2.anf(czb2.hve());
            avx2 = awy2;
        } else if (sFPhysicalObject instanceof czd) {
            czd czd2 = (czd)sFPhysicalObject;
            axa axa2 = (axa)this.aaa(SFStateObjectConstants$StateObjectTypes.WILDLIFE_OBJECT, sFPhysicalObject.getObjectType(), sFPhysicalObject.getGUID());
            avx2 = axa2;
        } else if (sFPhysicalObject instanceof cru) {
            avx avx3 = (avx)this.aaa(SFStateObjectConstants$StateObjectTypes.PHYSICAL_OBJECT, sFPhysicalObject.getObjectType(), sFPhysicalObject.getGUID());
            avx2 = avx3;
        } else if (sFPhysicalObject instanceof cvn) {
            avx avx4 = (avx)this.aaa(SFStateObjectConstants$StateObjectTypes.PHYSICAL_OBJECT, sFPhysicalObject.getObjectType(), sFPhysicalObject.getGUID());
            avx2 = avx4;
        } else if (sFPhysicalObject instanceof cvu) {
            avx avx5 = (avx)this.aaa(SFStateObjectConstants$StateObjectTypes.PHYSICAL_OBJECT, sFPhysicalObject.getObjectType(), sFPhysicalObject.getGUID());
            avx2 = avx5;
        } else if (sFPhysicalObject instanceof csj) {
            avx avx6 = (avx)this.aaa(SFStateObjectConstants$StateObjectTypes.PHYSICAL_OBJECT, sFPhysicalObject.getObjectType(), sFPhysicalObject.getGUID());
            avx2 = avx6;
        } else if (sFPhysicalObject instanceof csb) {
            avx avx7 = (avx)this.aaa(SFStateObjectConstants$StateObjectTypes.PHYSICAL_OBJECT, sFPhysicalObject.getObjectType(), sFPhysicalObject.getGUID());
            avx2 = avx7;
        } else if (sFPhysicalObject instanceof cwn) {
            cwn cwn2 = (cwn)sFPhysicalObject;
            awa awa2 = (awa)this.aaa(SFStateObjectConstants$StateObjectTypes.PORTAL, sFPhysicalObject.getObjectType(), sFPhysicalObject.getGUID());
            awa2.aex(cwn2.hlo());
            avx2 = awa2;
        } else if (sFPhysicalObject instanceof cxr) {
            avx avx8 = (avx)this.aaa(SFStateObjectConstants$StateObjectTypes.PHYSICAL_OBJECT, sFPhysicalObject.getObjectType(), sFPhysicalObject.getGUID());
            avx2 = avx8;
        } else if (sFPhysicalObject instanceof cxa) {
            avx avx9 = (avx)this.aaa(SFStateObjectConstants$StateObjectTypes.PHYSICAL_OBJECT, sFPhysicalObject.getObjectType(), sFPhysicalObject.getGUID());
            avx2 = avx9;
        } else if (sFPhysicalObject instanceof cvk) {
            avx avx10 = (avx)this.aaa(SFStateObjectConstants$StateObjectTypes.PHYSICAL_OBJECT, sFPhysicalObject.getObjectType(), sFPhysicalObject.getGUID());
            avx2 = avx10;
        } else if (sFPhysicalObject instanceof pzg) {
            avx avx11 = (avx)this.aaa(SFStateObjectConstants$StateObjectTypes.PHYSICAL_OBJECT, sFPhysicalObject.getObjectType(), sFPhysicalObject.getGUID());
            avx2 = avx11;
        } else if (sFPhysicalObject instanceof cxz) {
            avx avx12 = (avx)this.aaa(SFStateObjectConstants$StateObjectTypes.PHYSICAL_OBJECT, sFPhysicalObject.getObjectType(), sFPhysicalObject.getGUID());
            avx2 = avx12;
        } else if (sFPhysicalObject instanceof cwd) {
            avx avx13 = (avx)this.aaa(SFStateObjectConstants$StateObjectTypes.PHYSICAL_OBJECT, sFPhysicalObject.getObjectType(), sFPhysicalObject.getGUID());
            avx2 = avx13;
        } else if (sFPhysicalObject instanceof cwx) {
            avx avx14 = (avx)this.aaa(SFStateObjectConstants$StateObjectTypes.PHYSICAL_OBJECT, sFPhysicalObject.getObjectType(), sFPhysicalObject.getGUID());
            avx2 = avx14;
        } else if (sFPhysicalObject instanceof cwk) {
            avz avz2 = (avz)this.aaa(SFStateObjectConstants$StateObjectTypes.PLAYER_VENDOR, sFPhysicalObject.getObjectType(), sFPhysicalObject.getGUID());
            avx2 = avz2;
        } else {
            SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes = null;
            if (sFPhysicalObject.gdz() != null) {
                sFMeshObjectConstants$MeshTypes = sFPhysicalObject.gdz().gat();
            } else if (sFPhysicalObject.gvw() != null) {
                sFMeshObjectConstants$MeshTypes = sFPhysicalObject.gvw().gat();
            } else {
                nhv.aav(5, "SFStateObjectFactory", "createPhysicalObjectStateObject() Object has no meshobject or meshobjectinfo.");
                nhv.aav(5, "SFStateObjectFactory", "createPhysicalObjectStateObject() " + String.valueOf(sFPhysicalObject));
                return null;
            }
            if (sFMeshObjectConstants$MeshTypes == SFMeshObjectConstants$MeshTypes.MESH_FOR_ITEM) {
                avx2 = (avx)this.aaa(SFStateObjectConstants$StateObjectTypes.PHYSICAL_OBJECT, sFPhysicalObject.getObjectType(), sFPhysicalObject.getGUID());
            } else {
                nhv.aav(5, "SFStateObjectFactory", "createPhysicalObjectStateObject() Unhandled object provided: " + sFPhysicalObject.getClass().getName());
                nhv.aav(5, "SFStateObjectFactory", "createPhysicalObjectStateObject() " + String.valueOf(sFPhysicalObject));
                assert (false);
                return null;
            }
        }
        if (avx2 == null) {
            return null;
        }
        this.aaa(avx2, sFPhysicalObject);
        return avx2;
    }

    private awc aab(dyr dyr2) {
        return this.aab(dyr2.getRelationType(), dyr2.getGUID(), dyr2.ccb(), dyr2.ccc());
    }

    private awg aaa(csx csx2) {
        awg awg2 = (awg)this.aaa(SFStateObjectConstants$StateObjectTypes.SKILL_RELATION_MANAGER, csx2.getGUID());
        awg2.amu(csx2.getObjectType());
        Map map2 = csx2.hbn();
        if (!map2.isEmpty()) {
            for (csw csw2 : map2.values()) {
                awg2.aaa(csw2.hbm(), -1);
            }
        }
        return awg2;
    }

    private awi aaa(dhf dhf2) {
        awi awi2 = (awi)this.aaa(SFStateObjectConstants$StateObjectTypes.SKILL, dhf2.getGUID());
        awi2.amu(dhf2.getObjectType());
        awi2.amv(dhf2.aod());
        awi2.abx(dhf2.ioo());
        return awi2;
    }

    private awv aab(cjc cjc2) {
        awv awv2 = null;
        if (cjc2 instanceof cjb) {
            cjb cjb2 = (cjb)cjc2;
            awu awu2 = (awu)this.aaa(SFStateObjectConstants$StateObjectTypes.STREAMING_ANIMATED_MESH, cjc2.getGUID());
            awu2.aey(cjb2.gar());
            awv2 = awu2;
        } else {
            awv2 = cjc2.gat() == SFMeshObjectConstants$MeshTypes.MESH_FOR_WARHULK ? (awv)this.aaa(SFStateObjectConstants$StateObjectTypes.STREAMING_MESH, 0, cjc2.getGUID(), true) : (awv)this.aaa(SFStateObjectConstants$StateObjectTypes.STREAMING_MESH, cjc2.getGUID());
        }
        awv2.amu(cjc2.getObjectType());
        awv2.amv(cjc2.gat().ordinal());
        awv2.setFileName(cjc2.getFileName());
        awv2.abt(cjc2.gav());
        awv2.aab(cjc2.gax());
        awv2.aml(cjc2.gba());
        return awv2;
    }

    private aww aae(aiq aiq2) {
        if (aiq2.ayt() == null) {
            aiq2.adw(aiq2.getMessageDelegator().kbu());
        }
        aww aww2 = (aww)this.aaa(SFStateObjectConstants$StateObjectTypes.TITLE_COLLECTION, aiq2.ayt());
        aww2.amu(98);
        aww2.setFirstName(aiq2.avw());
        aww2.setLastName(aiq2.avy());
        aww2.acy(aiq2.awc());
        return aww2;
    }

    private aut aaa(brd brd2) {
        aut aut2 = (aut)this.aaa(SFStateObjectConstants$StateObjectTypes.DUEL, brd2.getGUID());
        aut2.amu(brd2.getObjectType());
        aut2.aaa(brd2.evo());
        akc akc2 = (akc)aut2.cch();
        akc2.eic = brd2.evm();
        return aut2;
    }
}

