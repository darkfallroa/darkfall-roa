// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFGUID;

public class cht
extends cgf {
    private Map pea = ner.rzk();
    private chi pbn = null;
    private cho ozu = null;
    private cgq pcl = null;
    private che peb = null;

    public void aaa(chi chi2) {
        this.pbn = chi2;
    }

    public void aaa(cho cho2) {
        this.ozu = cho2;
    }

    public cgq fxp() {
        return this.pcl;
    }

    public che fxq() {
        return this.peb;
    }

    public void aab(che che2) {
        this.peb = che2;
    }

    public void aaa(cgq cgq2) {
        this.pcl = cgq2;
    }

    public void aaa(SFGUID sFGUID, asq[] asqArray) {
        if (sFGUID == null) {
            nhv.aav(5, "SFTitleCollectionManager", "createTitleCollection() CollectionGUID is null.");
            return;
        }
        if (asqArray == null) {
            nhv.aav(5, "SFTitleCollectionManager", "createTitleCollection() PropertyUpdates array is null.");
            return;
        }
        chs chs2 = (chs)this.pea.get(sFGUID);
        if (chs2 != null) {
            nhv.aav(5, "SFTitleCollectionManager", "createTitleCollection() TitleCollection " + String.valueOf(sFGUID) + " already exists.");
            return;
        }
        chs2 = new chs();
        chs2.GUID = sFGUID;
        chs2.pdx = chs2.GUID.getOSGUID();
        chs2.aaa(asqArray);
        this.pea.put(chs2.GUID, chs2);
        if (this.pbn != null) {
            this.pbn.aab(chs2);
        }
    }

    public chs ava(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.aav(5, "SFTitleCollectionManager", "getTitleCollection() ObjectGUID is null.");
            return null;
        }
        for (chs chs2 : this.pea.values()) {
            if (!chs2.pdx.equalsObjectSpace(sFGUID)) continue;
            return chs2;
        }
        nhv.aav(5, "SFTitleCollectionManager", "getTitleCollection() Could not find titlecollection for objectGUID " + String.valueOf(sFGUID));
        return null;
    }

    public int size() {
        return this.pea.size();
    }

    public chs avb(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        int n = sFGUID.getObjectSpaceGUID();
        if (n == 0) {
            return null;
        }
        for (chs chs2 : this.pea.values()) {
            if (chs2.pdx.getObjectSpaceGUID() != n) continue;
            return chs2;
        }
        return null;
    }

    public void avc(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.aav(5, "SFTitleCollectionManager", "removeTitleCollection() CollectionGUID is null.");
            return;
        }
        chs chs2 = (chs)this.pea.remove(sFGUID);
        if (chs2 == null) {
            nhv.aav(5, "SFTitleCollectionManager", "removeTitleCollection() TitleCollection " + String.valueOf(sFGUID) + " was not found.");
            return;
        }
        if (this.pbn != null) {
            this.pbn.aac(chs2);
        }
    }

    public void aab(SFGUID sFGUID, asq[] asqArray) {
        if (sFGUID == null) {
            nhv.aav(5, "SFTitleCollectionManager", "updateTitleCollection() CollectionGUID is null.");
            return;
        }
        if (asqArray == null) {
            nhv.aav(5, "SFTitleCollectionManager", "updateTitleCollection() PropertyUpdates array is null.");
            return;
        }
        chs chs2 = (chs)this.pea.get(sFGUID);
        if (chs2 == null) {
            nhv.aav(5, "SFTitleCollectionManager", "updateTitleCollection() TitleCollection " + String.valueOf(sFGUID) + " was not found.");
            return;
        }
        chs2.aaa(asqArray);
        if (this.pbn != null) {
            this.pbn.aad(chs2);
        }
        if (this.ozu != null) {
            this.ozu.aad(chs2);
        }
        if (chs2.pdx.equalsObjectSpace(this.ozu.fxb())) {
            // empty if block
        }
    }
}

