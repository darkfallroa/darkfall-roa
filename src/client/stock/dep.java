// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class dep {
    private Map vjh = ner.rzk();
    private lvo vji = null;
    private lxn vjj = null;
    private boolean vjk = true;
    private static SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public dep(boolean bl) {
        this.vjk = bl;
        this.vji = new lvo(this.vjk);
        this.vjj = new lxn(this, this.vjk);
    }

    public lxn igs() {
        return this.vjj;
    }

    public dhj igt() {
        return this.vjj.igt();
    }

    public SFPhysicalObject aar(int n, boolean bl) {
        Object object;
        assert (!this.vjk);
        if (n <= 0) {
            nhv.aav(5, "SFResourceFactory", "createClientResource() ResourceType is invalid.");
            return null;
        }
        int n2 = 0;
        n2 = ResourceTree.adz(n, SFResourceConstants.ucd) ? SFResourceConstants.ucd : (ResourceTree.adz(n, SFResourceConstants.uch) ? SFResourceConstants.uch : (ResourceTree.adz(n, SFResourceConstants.uck) ? SFResourceConstants.uck : (ResourceTree.adz(n, SFResourceConstants.utq) ? SFResourceConstants.utq : (ResourceTree.adz(n, SFResourceConstants.uco) ? SFResourceConstants.uco : (ResourceTree.adz(n, SFResourceConstants.uub) ? SFResourceConstants.uub : (ResourceTree.adz(n, SFResourceConstants.ucw) ? SFResourceConstants.ucw : n))))));
        String string = ResourceTree.dww(n);
        if (string == null) {
            nhv.aav(5, "SFResourceFactory", "createClientResource() ResourceType " + n2 + " is invalid.");
            return null;
        }
        Integer n3 = new Integer(n2);
        SFPhysicalObject sFPhysicalObject = null;
        if (!this.vjh.containsKey(n3)) {
            String string2;
            object = "xml-files/client/resource/";
            if (((String)object).endsWith("/")) {
                object = ((String)object).substring(0, ((String)object).length() - 1);
            }
            if ((string2 = this.bvn(n2)) == null) {
                nhv.aav(5, "SFResourceFactory", "createClientResource() -----------------------------------------------------------------------------------------");
                nhv.aav(5, "SFResourceFactory", "createClientResource() There is no defined XML-file for resource '" + string + "' or any of its ancestors.");
                nhv.aav(5, "SFResourceFactory", "createClientResource() Tried this resourcefile '" + string2 + "'");
                nhv.aav(5, "SFResourceFactory", "createClientResource() -----------------------------------------------------------------------------------------");
                return null;
            }
            sFPhysicalObject = this.aab((String)object, string2, true);
            if (sFPhysicalObject == null) {
                nhv.aav(5, "SFResourceFactory", "createClientResource() Loaded resource is null.");
                return null;
            }
            if (sFPhysicalObject.getResourceType() != n) {
                sFPhysicalObject.bhn(n);
            }
            if (sFPhysicalObject.gvw() != null) {
                this.vjh.put(n3, sFPhysicalObject);
            }
        } else {
            sFPhysicalObject = (SFPhysicalObject)this.vjh.get(n3);
            if (sFPhysicalObject == null) {
                nhv.aav(5, "SFResourceFactory", "createResource() Resource '" + string + "' was not found in resourcemap.");
                return null;
            }
        }
        object = sFPhysicalObject;
        if (bl) {
            object = sFPhysicalObject.gwb();
        }
        assert (n == ((SFPhysicalObject)object).getResourceType()) : "ResourceType=" + n + " TemplateResourceType=" + ((SFPhysicalObject)object).getResourceType();
        return object;
    }

    public SFPhysicalObject aas(int n, boolean bl) {
        Object object;
        assert (this.vjk);
        if (n <= 0) {
            nhv.aav(5, "SFResourceFactory", "createResource() ResourceType is invalid.");
            return null;
        }
        String string = ResourceTree.dww(n);
        if (string == null) {
            nhv.aav(5, "SFResourceFactory", "createResource() ResourceType " + n + " is invalid.");
            return null;
        }
        Integer n2 = new Integer(n);
        SFPhysicalObject sFPhysicalObject = null;
        if (!this.vjh.containsKey(n2)) {
            String string2;
            Object object2;
            String string3;
            object = null;
            object = this.vjk ? "xml-files/server/resource/" : "xml-files/client/resource/";
            if (((String)object).endsWith("/")) {
                object = ((String)object).substring(0, ((String)object).length() - 1);
            }
            if ((string3 = this.bvn(n)) == null) {
                nhv.aav(5, "SFResourceFactory", "createResource() There is no defined XML-file for resource '" + string + "' or any of its ancestors.");
                return null;
            }
            sFPhysicalObject = this.aab((String)object, string3, true);
            if (sFPhysicalObject == null) {
                nhv.aav(5, "SFResourceFactory", "createResource() Loaded resource is null.");
                return null;
            }
            if (sFPhysicalObject.gvw() == null) {
                nhv.aav(5, "SFResourceFactory", "createResource() Resource '" + sFPhysicalObject.gwa() + "' does not have a meshobjectinfo.");
                return null;
            }
            if (sFPhysicalObject.getResourceType() != n) {
                sFPhysicalObject.bhn(n);
                object2 = (njb)ResourceTree.dxj(n);
                assert (object2 != null);
                sFPhysicalObject.gvw().setFileName(((njb)object2).kfe());
            }
            object2 = sFPhysicalObject.gvw().gat();
            if (sFPhysicalObject.gdz() == null && SFMeshObjectConstants.aaa((SFMeshObjectConstants$MeshTypes)((Object)object2)) && !(string2 = sFPhysicalObject.gvw().getFileName()).contains("smallcube")) {
                cjb cjb2 = this.vji.aad(string2, (SFMeshObjectConstants$MeshTypes)((Object)object2));
                if (cjb2 == null) {
                    nhv.aav(5, "SFResourceFactory", "createResource() Could not create animated meshobject '" + string2 + "' for resource '" + sFPhysicalObject.gwa() + "'");
                    return null;
                }
                sFPhysicalObject.aae(cjb2);
            }
            this.vjh.put(n2, sFPhysicalObject);
        } else {
            sFPhysicalObject = (SFPhysicalObject)this.vjh.get(n2);
            if (sFPhysicalObject == null) {
                nhv.aav(5, "SFResourceFactory", "createResource() Resource '" + string + "' was not found in resourcemap.");
                return null;
            }
        }
        object = sFPhysicalObject;
        if (bl) {
            object = sFPhysicalObject.gwb();
        }
        assert (n == ((SFPhysicalObject)object).getResourceType()) : "ResourceType=" + n + " TemplateResourceType=" + ((SFPhysicalObject)object).getResourceType();
        return object;
    }

    public SFPhysicalObject bvm(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFResourceFactory", "getTemplateResource() ResoureceType is invalid.");
            return null;
        }
        SFPhysicalObject sFPhysicalObject = (SFPhysicalObject)this.vjh.get(n);
        if (sFPhysicalObject != null) {
            return sFPhysicalObject;
        }
        sFPhysicalObject = this.aas(n, false);
        if (sFPhysicalObject == null) {
            nhv.aav(5, "SFResourceFactory", "getTemplateResource() Resource '" + ResourceTree.dww(n) + "' could not be loaded.");
            return null;
        }
        return sFPhysicalObject;
    }

    public SFPhysicalObject aaz(String string, String string2) {
        if (string == null) {
            nhv.aav(5, "SFResourceFactory", "loadResourceFromBackup() BackupDirName is null.");
            return null;
        }
        if (string2 == null) {
            nhv.aav(5, "SFResourceFactory", "loadResourceFromBackup() ResourceName is null.");
            return null;
        }
        String string3 = string2 + ".xml";
        SFPhysicalObject sFPhysicalObject = this.aab(string, string3, false);
        if (sFPhysicalObject == null) {
            nhv.aav(5, "SFResourceFactory", "loadResourceFromBackup() Loaded resource is null.");
            return null;
        }
        SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes = sFPhysicalObject.gvw().gat();
        if (sFPhysicalObject.gdz() == null && SFMeshObjectConstants.aaa(sFMeshObjectConstants$MeshTypes)) {
            String string4 = sFPhysicalObject.gvw().getFileName();
            cjb cjb2 = this.vji.aad(string4, sFMeshObjectConstants$MeshTypes);
            if (cjb2 == null) {
                nhv.aav(5, "SFResourceFactory", "loadResourceFromBackup() Could not create animated meshobject '" + string4 + "' for resource '" + sFPhysicalObject.gwa() + "'");
                return null;
            }
            cjb2.setGUID(sFPhysicalObject.gvw().getGUID());
            sFPhysicalObject.aae(cjb2);
        }
        return sFPhysicalObject;
    }

    private SFPhysicalObject aab(String string, String string2, boolean bl) {
        try {
            return this.vjj.aag(string.toLowerCase(), string2.toLowerCase(), bl);
        }
        catch (acf acf2) {
            nhv.aad("SFResourceFactory", acf2);
            return null;
        }
    }

    private String bvn(int n) {
        njb njb2 = (njb)ResourceTree.dxj(n);
        while (njb2 != null) {
            if (njb2.sjf()) {
                String string = njb2.getName() + ".xml";
                return string;
            }
            njb2 = (njb)ResourceTree.aai(njb2);
        }
        return null;
    }

    public void aav(SFPhysicalObject sFPhysicalObject) {
        Object object;
        Object object2;
        if (sFPhysicalObject == null) {
            nhv.aav(5, "SFResourceFactory", "addUsedResourceGUID() Resource is null.");
            return;
        }
        this.azw(sFPhysicalObject.getGUID());
        if (sFPhysicalObject.gdz() != null) {
            this.azw(sFPhysicalObject.gdz().getGUID());
        }
        if (sFPhysicalObject instanceof css) {
            object2 = (css)sFPhysicalObject;
            if (((css)object2).hag().fgb() != null) {
                this.azw(((css)object2).hag().fgb().getGUID());
            }
            object = ((css)object2).had().itf().values().iterator();
            while (object.hasNext()) {
                this.aad((dhf)object.next());
            }
        }
        if (!(object2 = sFPhysicalObject.gwk()).isEmpty()) {
            object = null;
            for (int i = 0; i < object2.size(); ++i) {
                object = (azr)object2.get(i);
                this.azw(((azr)object).getGUID());
            }
        }
    }

    public void aaa(SFPhysicalObject sFPhysicalObject, SFGUID sFGUID, SFGUID sFGUID2) {
        Object object;
        Object object2;
        if (sFPhysicalObject == null) {
            nhv.aav(5, "SFResourceFactory", "assignGUIDToResource() Resource is null.");
            return;
        }
        if (sFGUID == null) {
            nhv.aav(5, "SFResourceFactory", "assignGUIDToResource() OSGUID is null.");
            return;
        }
        if (sFGUID2 == null) {
            sFPhysicalObject.setGUID(this.azx(sFGUID));
        } else {
            sFPhysicalObject.setGUID(sFGUID2);
        }
        if (sFPhysicalObject.gdz() != null) {
            sFPhysicalObject.gdz().setGUID(this.azx(sFGUID));
        } else if (sFPhysicalObject.gvw() != null) {
            sFPhysicalObject.gvw().setGUID(this.azx(sFGUID));
        }
        if (sFPhysicalObject instanceof css) {
            object2 = (css)sFPhysicalObject;
            ((css)object2).hag().setGUID(this.azx(sFGUID));
            if (((css)object2).hag().fgb() != null) {
                ((css)object2).hag().fgb().setGUID(this.azx(sFGUID));
            }
            object = ((css)object2).had().itf().values().iterator();
            while (object.hasNext()) {
                this.aab((dhf)object.next(), sFGUID);
            }
        }
        if (sFPhysicalObject instanceof cxj) {
            object2 = (cxj)sFPhysicalObject;
            ((cxj)object2).hag().setGUID(this.azx(sFGUID));
            if (((cxj)object2).hag().fgb() != null) {
                ((cxj)object2).hag().fgb().setGUID(this.azx(sFGUID));
            }
        }
        if (!(object2 = sFPhysicalObject.gwk()).isEmpty()) {
            object = null;
            int n = object2.size();
            for (int i = 0; i < n; ++i) {
                object = (azr)object2.get(i);
                ((azr)object).setGUID(this.azx(sFGUID));
            }
        }
    }

    public void aaa(dhf dhf2, SFGUID sFGUID) {
        if (dhf2 == null) {
            nhv.aav(5, "SFResourceFactory", "assignGUIDToSkillBase() Skill is null.");
            return;
        }
        if (sFGUID == null) {
            nhv.aav(5, "SFResourceFactory", "assignGUIDToSkillBase() OSGUID is null.");
            return;
        }
        this.aab(dhf2, sFGUID);
    }

    private void aag(css css2) {
        assert (css2 != null);
        assert (css2.getGUID() != null);
        Iterator iterator = css2.had().itf().values().iterator();
        while (iterator.hasNext()) {
            this.aab((dhf)iterator.next(), css2.getGUID().getOSGUID());
        }
    }

    private void aab(dhf dhf2, SFGUID sFGUID) {
        dhf2.setGUID(this.azx(sFGUID));
        if (dhf2 instanceof djy) {
            djy djy2 = (djy)dhf2;
            djq[] djqArray = djy2.ivj();
            int n = djqArray.length;
            for (int i = 0; i < n; ++i) {
                this.aab(djqArray[i], sFGUID);
            }
        }
    }

    private void azw(SFGUID sFGUID) {
        ngb.sbn().dwy(sFGUID.getObjectSpaceGUID()).azw(sFGUID);
    }

    private void aad(dhf dhf2) {
        this.azw(dhf2.getGUID());
    }

    private SFGUID azx(SFGUID sFGUID) {
        if (this.vjk) {
            SFGUID sFGUID2 = ngb.sbn().ajt(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID()).azx(sFGUID);
            return sFGUID2;
        }
        return ngb.sbn().dwy(sFGUID.getObjectSpaceGUID()).azx(sFGUID);
    }
}

