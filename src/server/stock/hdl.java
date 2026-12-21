// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.util.SFGUID;

public class hdl {
    private Map hUM = kvs.cgz();
    private avq eBu = null;
    private keo hUN = null;
    private boolean hUO = true;
    private static dux ResourceTree = hsj.bvJ();

    public hdl(boolean bl2) {
        this.hUO = bl2;
        this.eBu = new avq(this.hUO);
        this.hUN = new keo(this, this.hUO);
    }

    public keo boU() {
        return this.hUN;
    }

    public bhk boV() {
        return this.hUN.boV();
    }

    public gcu D(int n2, boolean bl2) {
        Object object;
        assert (!this.hUO);
        if (n2 <= 0) {
            dkh.c(5, "SFResourceFactory", "createClientResource() ResourceType is invalid.");
            return null;
        }
        int n3 = 0;
        n3 = ResourceTree.isDescendant(n2, lft.kXT) ? lft.kXT : (ResourceTree.isDescendant(n2, lft.kXX) ? lft.kXX : (ResourceTree.isDescendant(n2, lft.kYa) ? lft.kYa : (ResourceTree.isDescendant(n2, lft.lcY) ? lft.lcY : (ResourceTree.isDescendant(n2, lft.kYe) ? lft.kYe : (ResourceTree.isDescendant(n2, lft.ldi) ? lft.ldi : (ResourceTree.isDescendant(n2, lft.kYk) ? lft.kYk : n2))))));
        String string = ResourceTree.getName(n2);
        if (string == null) {
            dkh.c(5, "SFResourceFactory", "createClientResource() ResourceType " + n3 + " is invalid.");
            return null;
        }
        Integer n4 = new Integer(n3);
        gcu gcu2 = null;
        if (!this.hUM.containsKey(n4)) {
            String string2;
            object = "xml-files/client/resource/";
            if (((String)object).endsWith("/")) {
                object = ((String)object).substring(0, ((String)object).length() - 1);
            }
            if ((string2 = this.zb(n3)) == null) {
                dkh.c(5, "SFResourceFactory", "createClientResource() -----------------------------------------------------------------------------------------");
                dkh.c(5, "SFResourceFactory", "createClientResource() There is no defined XML-file for resource '" + string + "' or any of its ancestors.");
                dkh.c(5, "SFResourceFactory", "createClientResource() Tried this resourcefile '" + string2 + "'");
                dkh.c(5, "SFResourceFactory", "createClientResource() -----------------------------------------------------------------------------------------");
                return null;
            }
            gcu2 = this.f((String)object, string2, true);
            if (gcu2 == null) {
                dkh.c(5, "SFResourceFactory", "createClientResource() Loaded resource is null.");
                return null;
            }
            if (gcu2.br() != n2) {
                gcu2.S(n2);
            }
            if (gcu2.baX() != null) {
                this.hUM.put(n4, gcu2);
            }
        } else {
            gcu2 = (gcu)this.hUM.get(n4);
            if (gcu2 == null) {
                dkh.c(5, "SFResourceFactory", "createResource() Resource '" + string + "' was not found in resourcemap.");
                return null;
            }
        }
        object = gcu2;
        if (bl2) {
            object = gcu2.bba();
        }
        assert (n2 == ((gcu)object).br()) : "ResourceType=" + n2 + " TemplateResourceType=" + ((gcu)object).br();
        return object;
    }

    public gcu E(int n2, boolean bl2) {
        Object object;
        assert (this.hUO);
        if (n2 <= 0) {
            dkh.c(5, "SFResourceFactory", "createResource() ResourceType is invalid.");
            return null;
        }
        String string = ResourceTree.getName(n2);
        if (string == null) {
            dkh.c(5, "SFResourceFactory", "createResource() ResourceType " + n2 + " is invalid.");
            return null;
        }
        Integer n3 = new Integer(n2);
        gcu gcu2 = null;
        if (!this.hUM.containsKey(n3)) {
            String string2;
            Object object2;
            String string3;
            object = null;
            object = this.hUO ? "xml-files/server/resource/" : "xml-files/client/resource/";
            if (((String)object).endsWith("/")) {
                object = ((String)object).substring(0, ((String)object).length() - 1);
            }
            if ((string3 = this.zb(n2)) == null) {
                dkh.c(5, "SFResourceFactory", "createResource() There is no defined XML-file for resource '" + string + "' or any of its ancestors.");
                return null;
            }
            gcu2 = this.f((String)object, string3, true);
            if (gcu2 == null) {
                dkh.c(5, "SFResourceFactory", "createResource() Loaded resource is null.");
                return null;
            }
            if (gcu2.baX() == null) {
                dkh.c(5, "SFResourceFactory", "createResource() Resource '" + gcu2.getResourceName() + "' does not have a meshobjectinfo.");
                return null;
            }
            if (gcu2.br() != n2) {
                gcu2.S(n2);
                object2 = (cex)ResourceTree.pi(n2);
                assert (object2 != null);
                gcu2.baX().setFileName(((cex)object2).bv());
            }
            object2 = gcu2.baX().Jq();
            if (gcu2.bu() == null && gxq.b((SFMeshObjectConstants$MeshTypes)((Object)object2)) && !(string2 = gcu2.baX().getFileName()).contains("smallcube")) {
                fr fr2 = this.eBu.a(string2, (SFMeshObjectConstants$MeshTypes)((Object)object2));
                if (fr2 == null) {
                    dkh.c(5, "SFResourceFactory", "createResource() Could not create animated meshobject '" + string2 + "' for resource '" + gcu2.getResourceName() + "'");
                    return null;
                }
                gcu2.b(fr2);
            }
            this.hUM.put(n3, gcu2);
        } else {
            gcu2 = (gcu)this.hUM.get(n3);
            if (gcu2 == null) {
                dkh.c(5, "SFResourceFactory", "createResource() Resource '" + string + "' was not found in resourcemap.");
                return null;
            }
        }
        object = gcu2;
        if (bl2) {
            object = gcu2.bba();
        }
        assert (n2 == ((gcu)object).br()) : "ResourceType=" + n2 + " TemplateResourceType=" + ((gcu)object).br();
        return object;
    }

    public gcu za(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFResourceFactory", "getTemplateResource() ResoureceType is invalid.");
            return null;
        }
        gcu gcu2 = (gcu)this.hUM.get(n2);
        if (gcu2 != null) {
            return gcu2;
        }
        gcu2 = this.E(n2, false);
        if (gcu2 == null) {
            dkh.c(5, "SFResourceFactory", "getTemplateResource() Resource '" + ResourceTree.getName(n2) + "' could not be loaded.");
            return null;
        }
        return gcu2;
    }

    public gcu Q(String string, String string2) {
        if (string == null) {
            dkh.c(5, "SFResourceFactory", "loadResourceFromBackup() BackupDirName is null.");
            return null;
        }
        if (string2 == null) {
            dkh.c(5, "SFResourceFactory", "loadResourceFromBackup() ResourceName is null.");
            return null;
        }
        String string3 = string2 + ".xml";
        gcu gcu2 = this.f(string, string3, false);
        if (gcu2 == null) {
            dkh.c(5, "SFResourceFactory", "loadResourceFromBackup() Loaded resource is null.");
            return null;
        }
        SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes = gcu2.baX().Jq();
        if (gcu2.bu() == null && gxq.b(sFMeshObjectConstants$MeshTypes)) {
            String string4 = gcu2.baX().getFileName();
            fr fr2 = this.eBu.a(string4, sFMeshObjectConstants$MeshTypes);
            if (fr2 == null) {
                dkh.c(5, "SFResourceFactory", "loadResourceFromBackup() Could not create animated meshobject '" + string4 + "' for resource '" + gcu2.getResourceName() + "'");
                return null;
            }
            fr2.setGUID(gcu2.baX().getGUID());
            gcu2.b(fr2);
        }
        return gcu2;
    }

    private gcu f(String string, String string2, boolean bl2) {
        try {
            return this.hUN.h(string.toLowerCase(), string2.toLowerCase(), bl2);
        }
        catch (iyg iyg2) {
            dkh.log("SFResourceFactory", iyg2);
            return null;
        }
    }

    private String zb(int n2) {
        cex cex2 = (cex)ResourceTree.pi(n2);
        while (cex2 != null) {
            if (cex2.acY()) {
                String string = cex2.getName() + ".xml";
                return string;
            }
            cex2 = (cex)ResourceTree.f(cex2);
        }
        return null;
    }

    public void n(gcu gcu2) {
        Object object;
        Object object2;
        if (gcu2 == null) {
            dkh.c(5, "SFResourceFactory", "addUsedResourceGUID() Resource is null.");
            return;
        }
        this.ho(gcu2.getGUID());
        if (gcu2.bu() != null) {
            this.ho(gcu2.bu().getGUID());
        }
        if (gcu2 instanceof drx) {
            object2 = (drx)gcu2;
            if (((drx)object2).eR().rK() != null) {
                this.ho(((drx)object2).eR().rK().getGUID());
            }
            object = ((drx)object2).aty().bWP().values().iterator();
            while (object.hasNext()) {
                this.bm((kor)object.next());
            }
        }
        if (!(object2 = gcu2.bbi()).isEmpty()) {
            object = null;
            for (int i2 = 0; i2 < object2.size(); ++i2) {
                object = (ilc)object2.get(i2);
                this.ho(((ilc)object).getGUID());
            }
        }
    }

    public void a(gcu gcu2, SFGUID sFGUID, SFGUID sFGUID2) {
        Object object;
        Object object2;
        if (gcu2 == null) {
            dkh.c(5, "SFResourceFactory", "assignGUIDToResource() Resource is null.");
            return;
        }
        if (sFGUID == null) {
            dkh.c(5, "SFResourceFactory", "assignGUIDToResource() OSGUID is null.");
            return;
        }
        if (sFGUID2 == null) {
            gcu2.setGUID(this.bk(sFGUID));
        } else {
            gcu2.setGUID(sFGUID2);
        }
        if (gcu2.bu() != null) {
            gcu2.bu().setGUID(this.bk(sFGUID));
        } else if (gcu2.baX() != null) {
            gcu2.baX().setGUID(this.bk(sFGUID));
        }
        if (gcu2 instanceof drx) {
            object2 = (drx)gcu2;
            ((drx)object2).eR().setGUID(this.bk(sFGUID));
            if (((drx)object2).eR().rK() != null) {
                ((drx)object2).eR().rK().setGUID(this.bk(sFGUID));
            }
            object = ((drx)object2).aty().bWP().values().iterator();
            while (object.hasNext()) {
                this.c((kor)object.next(), sFGUID);
            }
        }
        if (gcu2 instanceof hty) {
            object2 = (hty)gcu2;
            ((hty)object2).eR().setGUID(this.bk(sFGUID));
            if (((hty)object2).eR().rK() != null) {
                ((hty)object2).eR().rK().setGUID(this.bk(sFGUID));
            }
        }
        if (!(object2 = gcu2.bbi()).isEmpty()) {
            object = null;
            int n2 = object2.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                object = (ilc)object2.get(i2);
                ((ilc)object).setGUID(this.bk(sFGUID));
            }
        }
    }

    public void b(kor kor2, SFGUID sFGUID) {
        if (kor2 == null) {
            dkh.c(5, "SFResourceFactory", "assignGUIDToSkillBase() Skill is null.");
            return;
        }
        if (sFGUID == null) {
            dkh.c(5, "SFResourceFactory", "assignGUIDToSkillBase() OSGUID is null.");
            return;
        }
        this.c(kor2, sFGUID);
    }

    private void f(drx drx2) {
        assert (drx2 != null);
        assert (drx2.getGUID() != null);
        Iterator iterator = drx2.aty().bWP().values().iterator();
        while (iterator.hasNext()) {
            this.c((kor)iterator.next(), drx2.getGUID().getOSGUID());
        }
    }

    private void c(kor kor2, SFGUID sFGUID) {
        kor2.setGUID(this.bk(sFGUID));
        if (kor2 instanceof bib) {
            bib bib2 = (bib)kor2;
            fgx[] fgxArray = bib2.Nb();
            int n2 = fgxArray.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                this.c(fgxArray[i2], sFGUID);
            }
        }
    }

    private void ho(SFGUID sFGUID) {
        lp.hR().aO(sFGUID.getObjectSpaceGUID()).ho(sFGUID);
    }

    private void bm(kor kor2) {
        this.ho(kor2.getGUID());
    }

    private SFGUID bk(SFGUID sFGUID) {
        if (this.hUO) {
            SFGUID sFGUID2 = lp.hR().i(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID()).bk(sFGUID);
            return sFGUID2;
        }
        return lp.hR().aO(sFGUID.getObjectSpaceGUID()).bk(sFGUID);
    }
}

