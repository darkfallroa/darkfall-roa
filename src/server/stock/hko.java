// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFGUID;

public class hko
extends esw {
    private Map inJ = kvs.cgz();
    private lle inK = null;
    private hiv inL = null;
    private jkf inM = null;

    public void a(lle lle2) {
        this.inK = lle2;
    }

    public void a(hiv hiv2) {
        this.inL = hiv2;
    }

    public jkf brW() {
        return this.inM;
    }

    public void a(jkf jkf2) {
        this.inM = jkf2;
    }

    public void a(SFGUID sFGUID, enm[] enmArray) {
        if (sFGUID == null) {
            dkh.c(5, "SFTitleCollectionManager", "createTitleCollection() CollectionGUID is null.");
            return;
        }
        if (enmArray == null) {
            dkh.c(5, "SFTitleCollectionManager", "createTitleCollection() PropertyUpdates array is null.");
            return;
        }
        cxo cxo2 = (cxo)this.inJ.get(sFGUID);
        if (cxo2 != null) {
            dkh.c(5, "SFTitleCollectionManager", "createTitleCollection() TitleCollection " + sFGUID + " already exists.");
            return;
        }
        cxo2 = new cxo();
        cxo2.GUID = sFGUID;
        cxo2.cKV = cxo2.GUID.getOSGUID();
        cxo2.b(enmArray);
        this.inJ.put(cxo2.GUID, cxo2);
        if (this.inK != null) {
            this.inK.c(cxo2);
        }
    }

    public cxo jb(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c(5, "SFTitleCollectionManager", "getTitleCollection() ObjectGUID is null.");
            return null;
        }
        for (cxo cxo2 : this.inJ.values()) {
            if (!cxo2.cKV.equalsObjectSpace(sFGUID)) continue;
            return cxo2;
        }
        dkh.c(5, "SFTitleCollectionManager", "getTitleCollection() Could not find titlecollection for objectGUID " + sFGUID);
        return null;
    }

    public void jc(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c(5, "SFTitleCollectionManager", "removeTitleCollection() CollectionGUID is null.");
            return;
        }
        cxo cxo2 = (cxo)this.inJ.remove(sFGUID);
        if (cxo2 == null) {
            dkh.c(5, "SFTitleCollectionManager", "removeTitleCollection() TitleCollection " + sFGUID + " was not found.");
            return;
        }
        if (this.inK != null) {
            this.inK.d(cxo2);
        }
    }

    public void b(SFGUID sFGUID, enm[] enmArray) {
        if (sFGUID == null) {
            dkh.c(5, "SFTitleCollectionManager", "updateTitleCollection() CollectionGUID is null.");
            return;
        }
        if (enmArray == null) {
            dkh.c(5, "SFTitleCollectionManager", "updateTitleCollection() PropertyUpdates array is null.");
            return;
        }
        cxo cxo2 = (cxo)this.inJ.get(sFGUID);
        if (cxo2 == null) {
            dkh.c(5, "SFTitleCollectionManager", "updateTitleCollection() TitleCollection " + sFGUID + " was not found.");
            return;
        }
        cxo2.b(enmArray);
        if (this.inK != null) {
            this.inK.b(cxo2);
        }
        if (this.inL != null) {
            this.inL.b(cxo2);
        }
        if (cxo2.cKV.equalsObjectSpace(this.inL.ado())) {
            // empty if block
        }
    }
}

