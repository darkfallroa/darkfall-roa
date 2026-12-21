// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class nga {
    private final boolean btak = false;
    public static final int btal = 0;
    public static final int btam = 1;
    public static final int btan = 2;
    public static final int btao = 1000000;
    private static final int btap = 1048575;
    public static final int btaq = 800;
    public static final int btar = 10000;
    private static final int btas = 10000;
    private static final int btat = 1000000;
    private static final int btau = 10000;
    private static final int btav = 1048575;
    public static final int btaw = 2000;
    private int btax = Integer.MAX_VALUE;
    private int btay = Integer.MIN_VALUE;
    public static final int btaz = 0;
    private int btba = -1;
    private final SFGUID btbb;
    protected int NodeID = -1;
    private final int btbc;
    private int btbd = 10000;
    private int btbe = 800;
    private final Set btbf = ner.rzl();
    private boolean btbg = true;
    private ngb aahd = ngb.sbn();
    private boolean Initialized = false;
    private boolean cyji = false;

    nga(int n, int n2) {
        this.NodeID = n;
        this.btbc = n2;
        this.btbb = new SFGUID(this.NodeID, this.btbc, 0);
    }

    void dwx(int n) {
        assert (!this.Initialized);
        this.btba = n;
        if (this.btba == 0) {
            this.btax = 10000;
            this.btay = 1048575;
            this.btbd = this.btax;
        } else if (this.btba == 1) {
            this.btax = 1000000;
            this.btay = 1048575;
            this.btbd = this.btax;
        } else if (this.btba == 2) {
            this.btax = 10000;
            this.btay = 1000000;
            this.btbd = this.btax;
        } else {
            String string = "GUIDServer Type [" + this.btba + "] not supported!";
            nhv.aav(5, this.getClass().getName(), "initialize() : " + string);
            assert (false) : string;
        }
        this.Initialized = true;
    }

    public SFGUID azx(SFGUID sFGUID) {
        assert (this.NodeID != -1) : "NodeID is -1 !";
        assert (this.btba != -1) : "GUIDServerType is -1 !";
        if (sFGUID == null) {
            return null;
        }
        SFGUID sFGUID2 = null;
        sFGUID2 = sFGUID.getObjectSpaceGUID() != this.btbc ? this.aahd.ajt(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID()).kbu() : this.abg(this.btax, this.btay, sFGUID.getObjectSpaceGUID());
        return sFGUID2;
    }

    public SFGUID dlu(int n) {
        assert (this.NodeID != -1) : "NodeID is -1 !";
        assert (this.btba != -1) : "GUIDServerType is -1 !";
        SFGUID sFGUID = null;
        sFGUID = new SFGUID(this.NodeID, this.btbc, n);
        return sFGUID;
    }

    public SFGUID kbu() {
        assert (this.NodeID != -1) : "NodeID is -1 !";
        assert (this.btba != -1) : "GUIDServerType is -1 !";
        SFGUID sFGUID = this.abg(this.btax, this.btay, this.btbc);
        return sFGUID;
    }

    public SFGUID kbv() {
        Object object;
        assert (this.NodeID != -1) : "NodeID is -1 !";
        assert (this.btba != -1) : "GUIDServerType is -1 !";
        int n = 800;
        int n2 = 10000;
        if (this.btbe < n || this.btbe >= n2) {
            object = "ObjectGUIDIndex [" + this.btbe + "]is outside the Range Min = " + n + ", Max = " + n2;
            nhv.aav(5, this.getClass().getName(), "createRangedGUID() : " + (String)object);
            assert (false) : object;
        }
        object = null;
        ++this.btbe;
        if (this.btbe >= n2) {
            this.btbe = n;
        }
        object = new SFGUID(this.NodeID, this.btbc, this.btbe);
        int n3 = 0;
        while (this.blo((SFGUID)object)) {
            ++this.btbe;
            if (this.btbe >= n2) {
                this.btbe = n;
            }
            object = new SFGUID(this.NodeID, this.btbc, this.btbe);
            if (++n3 <= n2) continue;
            nhv.aav(0, this.getClass().getSimpleName(), "createPersistentGUID() : Been thorugh the whole Range [" + n + " - " + n2 + "]. SanityCounter = " + n3 + ". NO FREE GUIDS in Range!");
            assert (false);
            return null;
        }
        this.azw((SFGUID)object);
        return object;
    }

    private SFGUID abg(int n, int n2, int n3) {
        Object object;
        if (this.btbd < n || this.btbd >= n2) {
            object = "ObjectGUIDIndex [" + this.btbd + "]is outside the Range Min = " + n + ", Max = " + n2;
            nhv.aav(5, this.getClass().getName(), "createRangedGUID() : " + (String)object);
            assert (false) : object;
        }
        object = null;
        ++this.btbd;
        if (this.btbd >= n2) {
            this.btbd = n;
            nhv.aav(3, this.getClass().getSimpleName(), "createRangedGUID() : RESETING GUID TO -> " + n + " for NewObjectSpaceID = " + n3 + ". GUID Rollover done. UsedGUIDs.size() = " + this.btbf.size());
        }
        int n4 = 0;
        object = new SFGUID(this.NodeID, n3, this.btbd);
        while (this.blo((SFGUID)object)) {
            ++this.btbd;
            if (this.btbd >= n2) {
                this.btbd = n;
            }
            object = new SFGUID(this.NodeID, n3, this.btbd);
            if (++n4 <= n2 - n) continue;
            String string = "Been thorugh the whole Range [" + n + " - " + n2 + "]. SanityCounter = " + n4 + ". NO FREE GUIDS in Range for NewObjectSpaceID = " + n3 + ". UsedGUIDs.size() = " + this.btbf.size();
            if (!this.cyji) {
                this.cyji = true;
                nhv.aav(5, this.getClass().getSimpleName(), "createRangedGUID() : " + string + " - returning null from now on (reported once).");
            }
            nhv.aav(0, this.getClass().getSimpleName(), "createRangedGUID() : " + string);
            nhv.dxp(0);
            assert (false) : string;
            return null;
        }
        this.azw((SFGUID)object);
        return object;
    }

    public SFGUID sbi() {
        assert (this.NodeID != -1) : "NodeID is -1 !";
        assert (this.btbc != 0) : "ObjectSpaceID is 0 !";
        SFGUID sFGUID = new SFGUID(this.NodeID, this.btbc, 0);
        return sFGUID;
    }

    public void azw(SFGUID sFGUID) {
        if (this.btbg) {
            if (sFGUID == null) {
                nhv.aav(5, "SFGUIDServer", "addUsedGUID() UsedGUID is null.");
                return;
            }
            if (!this.btbf.add(sFGUID)) {
                return;
            }
            nfz.bmx(sFGUID);
        }
    }

    public void blh() {
    }

    public boolean blo(SFGUID sFGUID) {
        return this.btbf.contains(sFGUID);
    }

    public boolean bna(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.aav(5, "SFGUIDServer", "releaseGUID() UsedGUID is null.");
            return false;
        }
        boolean bl = this.btbf.remove(sFGUID);
        if (net.bmq(sFGUID)) {
            if (bl) {
                nfz.bmz(sFGUID);
            } else if (!SFDarkfallConfig.yrj()) {
                nhv.acz("SFGUIDServer", "Failed to release GUID " + String.valueOf(sFGUID));
            }
        }
        return bl;
    }

    public final boolean sbj() {
        return this.btbg;
    }

    public final void bpf(boolean bl) {
        this.btbg = bl;
    }

    public final void aaa(ngb ngb2) {
        if (this.aahd == null) {
            this.aahd = ngb2;
        } else {
            nhv.aav(5, this.getClass().getName(), "setGUIDServerManager() : GUIDManager is already set! Cannot set again.");
        }
    }

    public final SFGUID sbk() {
        return this.btbb;
    }

    public boolean sbl() {
        this.btbf.clear();
        return this.aahd.bnb(this.btbb);
    }

    public int sbm() {
        return this.btbf.size();
    }
}

