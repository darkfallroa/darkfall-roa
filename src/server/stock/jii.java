// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class jii
extends esw {
    private Map jAS = kvs.cgz();
    private Map jAT = kvs.cgz();
    private Map jAU = kvs.cgz();
    private int jV = 1;
    private dux ResourceTree = hsj.bvJ();

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 4609: {
                this.a((mai)sFMessageBase);
                break;
            }
            case 6145: {
                this.a((gzg)sFMessageBase);
                break;
            }
            case 6147: {
                this.a((hs)sFMessageBase);
                break;
            }
            case 6148: {
                this.a((jeg)sFMessageBase);
                break;
            }
            case 6150: {
                this.a((mav)sFMessageBase);
                break;
            }
            case 11527: {
                this.a((fmo)sFMessageBase);
                break;
            }
            case 11530: {
                this.a((hfj)sFMessageBase);
                break;
            }
            default: {
                dkh.c(5, "SFResourceManager", "receiveMessage() Unhandled message received: " + sFMessageBase.getClass().getName());
                assert (false);
                break;
            }
        }
    }

    private void a(hfj hfj2) {
        Object v2 = this.jAS.remove(hfj2.ac());
        if (v2 instanceof gms) {
            gms gms2 = (gms)v2;
            jeg jeg2 = (jeg)gms2.fGI;
            List list = (List)gms2.fGJ;
            assert (list != null);
            assert (list.isEmpty());
            assert (jeg2 != null);
            this.a(jeg2.cC(), (gcu[])null, jeg2.ac());
        } else if (v2 instanceof mav) {
            mav mav2 = (mav)v2;
            this.a(mav2.cC(), mav2.ResourceType, true, mav2.ac());
        } else {
            gzg gzg2 = (gzg)v2;
            if (gzg2 == null) {
                dkh.c(5, "SFResourceManager", "handleIOFailureMessage() CreateMessage is null for MessageTag=" + hfj2.ac());
                return;
            }
            this.a(gzg2.cC(), (gcu)null, gzg2.ac());
        }
    }

    private void a(fmo fmo2) {
        kof kof2 = (kof)fmo2.ghI;
        if (kof2 == null) {
            dkh.c(5, "SFResourceManager", "handleLoadedObjectIOMessage() LoadedObject is null.");
            assert (false);
            return;
        }
        if (kof2 instanceof kor) {
            this.a(fmo2.bu, (kor)kof2);
        } else if (kof2 instanceof gcu) {
            this.a(fmo2.bu, (gcu)kof2);
        } else {
            dkh.c(5, "SFResourceManager", "handleLoadedObjectIOMessage() Unhandled object: " + kof2.getClass().getName() + " GUID=" + kof2.getGUID());
        }
    }

    private void a(int n2, gcu gcu2) {
        assert (gcu2 != null);
        gms gms2 = (gms)this.jAT.get(n2);
        if (gms2 != null) {
            jeg jeg2 = (jeg)gms2.fGI;
            List list = (List)gms2.fGJ;
            cex cex2 = (cex)this.ResourceTree.pi(gcu2.br());
            if (cex2.zu()) {
                if (jeg2.jW > 0) {
                    gcu2.aa(jeg2.jW);
                    gcu2.bbh();
                }
            } else if (gcu2.eo() != 1) {
                dkh.c(5, "SFResourceManager", "handleLoadedResource(MULTI) Invalid quantity found in non-stackable resource.");
                dkh.c(5, "SFResourceManager", "handleLoadedResource(MULTI) " + gcu2);
                gcu2.aa(1);
            }
            list.add(gcu2);
            if (list.size() != jeg2.jxi) {
                return;
            }
            gcu[] gcuArray = list.toArray(new gcu[list.size()]);
            this.a(jeg2.cC(), gcuArray, jeg2.ac());
            this.jAT.remove(n2);
            return;
        }
        jip jip2 = (jip)this.jAS.remove(n2);
        if (jip2 instanceof gzg) {
            gzg gzg2 = (gzg)jip2;
            cex cex3 = (cex)this.ResourceTree.pi(gcu2.br());
            if (cex3.zu()) {
                if (gzg2.jW > 0) {
                    gcu2.aa(gzg2.jW);
                    gcu2.bbh();
                }
            } else if (gcu2.eo() != 1) {
                dkh.c(5, "SFResourceManager", "handleLoadedResource(SINGLE) Invalid quantity found in non-stackable resource.");
                dkh.c(5, "SFResourceManager", "handleLoadedResource(SINGLE) " + gcu2);
                gcu2.aa(1);
            }
            this.a(gzg2.cC(), gcu2, gzg2.ac());
        } else {
            mav mav2 = (mav)jip2;
            if (mav2 == null) {
                dkh.c(5, "SFResourceManager", "handleLoadedResource() LoadMessage is null for MessageTag=" + n2);
                return;
            }
            this.a(mav2.cC(), mav2.ResourceType, true, mav2.ac());
        }
    }

    private void a(int n2, kor kor2) {
        assert (kor2 != null);
        mai mai2 = (mai)this.jAU.remove(n2);
        if (mai2 == null) {
            dkh.c(5, "SFResourceManager", "handleLoadedSkill() SkillMessage is null for MessageTag=" + n2);
            return;
        }
        if (mai2.SkillLevel > 0.0f) {
            if (mai2.SkillLevel > 100.0f) {
                kor2.cq(100.0f);
            } else if (mai2.SkillLevel < 1.0f) {
                kor2.cq(1.0f);
            } else {
                kor2.cq(mai2.SkillLevel);
            }
        } else {
            kor2.cq(1.0f);
        }
        csh csh2 = (csh)this.MessageDelegator.a(4610, this.GUID, mai2.cC());
        csh2.j(n2);
        csh2.dYB = kor2;
        this.MessageDelegator.w(csh2);
    }

    private void a(gzg gzg2) {
        anh anh2 = (anh)this.MessageDelegator.a(11526, this.GUID, bvd.cUQ);
        anh2.kh(this.GUID);
        anh2.setServerObject(true);
        anh2.setObjectType(62);
        anh2.bm(true);
        anh2.j(this.jV++);
        anh2.er(gzg2.ResourceType);
        anh2.es(gzg2.aJF);
        anh2.aH(gzg2.UG);
        anh2.c(gzg2.mG);
        anh2.mo(true);
        this.MessageDelegator.w(anh2);
        this.jAS.put(anh2.ac(), gzg2);
    }

    private void a(jeg jeg2) {
        Object object;
        if (jeg2.jxi <= 0) {
            dkh.c(5, "SFResourceManager", "handleResourceCreateMultiMessage() NumberOfResources is invalid.");
            hpm hpm2 = (hpm)this.MessageDelegator.a(6149, this.GUID, jeg2.cC());
            hpm2.bu = jeg2.bu;
            hpm2.iuC = null;
            this.MessageDelegator.w(hpm2);
            return;
        }
        int n2 = this.jV++;
        for (int i2 = 0; i2 < jeg2.jxi; ++i2) {
            object = (anh)this.MessageDelegator.a(11526, this.GUID, bvd.cUQ);
            ((iqx)object).kh(this.GUID);
            ((anh)object).setServerObject(true);
            ((anh)object).setObjectType(62);
            ((anh)object).bm(true);
            ((anh)object).j(n2);
            ((anh)object).er(jeg2.ResourceType);
            ((anh)object).es(jeg2.aJF);
            ((iqx)object).aH(jeg2.UG);
            ((anh)object).c(jeg2.mG);
            ((iqx)object).mo(true);
            this.MessageDelegator.w((SFMessageBase)object);
        }
        ArrayList arrayList = kvs.Il(jeg2.jxi);
        object = new gms(jeg2, arrayList);
        this.jAT.put(n2, object);
    }

    private void a(mav mav2) {
        anh anh2 = (anh)this.MessageDelegator.a(11526, this.GUID, bvd.cUQ);
        anh2.kh(this.GUID);
        anh2.setServerObject(true);
        anh2.setObjectType(62);
        anh2.bm(true);
        anh2.j(this.jV++);
        anh2.er(mav2.ResourceType);
        anh2.es(0);
        anh2.aH(null);
        anh2.c(null);
        anh2.mo(true);
        this.MessageDelegator.w(anh2);
        this.jAS.put(anh2.ac(), mav2);
    }

    private void a(hs hs2) {
        if (hs2.mF == null) {
            dkh.c(5, "SFResourceManager", "handleResourceRemoveMessage() OwnerObjectGUID is null.");
            return;
        }
        if (hs2.mG == null) {
            dkh.c(5, "SFResourceManager", "handleResourceRemoveMessage() ResourceGUID is null.");
            return;
        }
        if (hs2.ResourceType <= 0) {
            dkh.c(5, "SFResourceManager", "handleResourceRemoveMessage() ResourceType is invalid.");
            return;
        }
        if ((float)hs2.jW <= 0.0f) {
            dkh.c(5, "SFResourceManager", "handleResourceRemoveMessage() Quantity is invalid.");
            return;
        }
    }

    private void a(mai mai2) {
        anh anh2 = (anh)this.MessageDelegator.a(11526, this.GUID, bvd.cUQ);
        anh2.kh(this.GUID);
        anh2.setServerObject(true);
        anh2.setObjectType(56);
        anh2.bm(true);
        anh2.j(this.jV++);
        anh2.er(mai2.SkillType);
        anh2.es(mai2.aJF);
        anh2.aH(mai2.UG);
        anh2.mo(true);
        this.MessageDelegator.w(anh2);
        this.jAU.put(anh2.ac(), mai2);
    }

    private void a(SFGUID sFGUID, gcu[] gcuArray, int n2) {
        hpm hpm2 = (hpm)this.MessageDelegator.a(6149, this.GUID, sFGUID);
        hpm2.bu = n2;
        hpm2.iuC = gcuArray;
        this.MessageDelegator.w(hpm2);
    }

    private void a(SFGUID sFGUID, gcu gcu2, int n2) {
        ejw ejw2 = (ejw)this.MessageDelegator.a(6146, this.GUID, sFGUID);
        ejw2.bu = n2;
        ejw2.aDe = gcu2;
        this.MessageDelegator.w(ejw2);
    }

    private void a(SFGUID sFGUID, int n2, boolean bl2, int n3) {
        jsa jsa2 = (jsa)this.MessageDelegator.a(6151, this.GUID, sFGUID);
        jsa2.bu = n3;
        jsa2.ResourceType = n2;
        jsa2.jOX = bl2;
        this.MessageDelegator.w(jsa2);
    }
}

