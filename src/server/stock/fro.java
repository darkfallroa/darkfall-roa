// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.util.SFGUID;

public class fro {
    private final boolean bX = false;
    public static final int gPZ = 0;
    public static final int gQa = 1;
    public static final int gQb = 2;
    private static final int gQc = 1000000;
    private static final int gQd = 1048575;
    public static final int gQe = 800;
    public static final int gQf = 10000;
    private static final int gQg = 10000;
    private static final int gQh = 1000000;
    private static final int gQi = 10000;
    private static final int gQj = 1048575;
    public static final int gQk = 2000;
    private int gQl = Integer.MAX_VALUE;
    private int gQm = Integer.MIN_VALUE;
    public static final int gQn = 0;
    private int gQo = -1;
    private final SFGUID gQp;
    protected int NodeID = -1;
    private final int gQq;
    private int gQr = 10000;
    private int gQs = 800;
    private final Set gQt = kvs.cgA();
    private boolean gQu = true;
    private lp aFx = lp.hR();
    private boolean Initialized = false;

    fro(int n2, int n3) {
        this.NodeID = n2;
        this.gQq = n3;
        this.gQp = new SFGUID(this.NodeID, this.gQq, 0);
    }

    void initialize(int n2) {
        assert (!this.Initialized);
        this.gQo = n2;
        if (this.gQo == 0) {
            this.gQl = 10000;
            this.gQm = 1048575;
            this.gQr = this.gQl;
        } else if (this.gQo == 1) {
            this.gQl = 1000000;
            this.gQm = 1048575;
            this.gQr = this.gQl;
        } else if (this.gQo == 2) {
            this.gQl = 10000;
            this.gQm = 1000000;
            this.gQr = this.gQl;
        } else {
            String string = "GUIDServer Type [" + this.gQo + "] not supported!";
            dkh.c(5, this.getClass().getName(), "initialize() : " + string);
            assert (false) : string;
        }
        this.Initialized = true;
    }

    public SFGUID bk(SFGUID sFGUID) {
        assert (this.NodeID != -1) : "NodeID is -1 !";
        assert (this.gQo != -1) : "GUIDServerType is -1 !";
        if (sFGUID == null) {
            return null;
        }
        SFGUID sFGUID2 = null;
        sFGUID2 = sFGUID.getObjectSpaceGUID() != this.gQq ? this.aFx.i(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID()).DT() : this.p(this.gQl, this.gQm, sFGUID.getObjectSpaceGUID());
        return sFGUID2;
    }

    public SFGUID ul(int n2) {
        assert (this.NodeID != -1) : "NodeID is -1 !";
        assert (this.gQo != -1) : "GUIDServerType is -1 !";
        SFGUID sFGUID = null;
        sFGUID = new SFGUID(this.NodeID, this.gQq, n2);
        return sFGUID;
    }

    public SFGUID DT() {
        assert (this.NodeID != -1) : "NodeID is -1 !";
        assert (this.gQo != -1) : "GUIDServerType is -1 !";
        SFGUID sFGUID = this.p(this.gQl, this.gQm, this.gQq);
        return sFGUID;
    }

    public SFGUID aKl() {
        Object object;
        assert (this.NodeID != -1) : "NodeID is -1 !";
        assert (this.gQo != -1) : "GUIDServerType is -1 !";
        int n2 = 800;
        int n3 = 10000;
        if (this.gQs < n2 || this.gQs >= n3) {
            object = "ObjectGUIDIndex [" + this.gQs + "]is outside the Range Min = " + n2 + ", Max = " + n3;
            dkh.c(5, this.getClass().getName(), "createRangedGUID() : " + (String)object);
            assert (false) : object;
        }
        object = null;
        ++this.gQs;
        if (this.gQs >= n3) {
            this.gQs = n2;
        }
        object = new SFGUID(this.NodeID, this.gQq, this.gQs);
        int n4 = 0;
        while (this.hg((SFGUID)object)) {
            ++this.gQs;
            if (this.gQs >= n3) {
                this.gQs = n2;
            }
            object = new SFGUID(this.NodeID, this.gQq, this.gQs);
            if (++n4 <= n3) continue;
            dkh.c(0, this.getClass().getSimpleName(), "createPersistentGUID() : Been thorugh the whole Range [" + n2 + " - " + n3 + "]. SanityCounter = " + n4 + ". NO FREE GUIDS in Range!");
            assert (false);
            return null;
        }
        this.ho((SFGUID)object);
        return object;
    }

    private SFGUID p(int n2, int n3, int n4) {
        Object object;
        if (this.gQr < n2 || this.gQr >= n3) {
            object = "ObjectGUIDIndex [" + this.gQr + "]is outside the Range Min = " + n2 + ", Max = " + n3;
            dkh.c(5, this.getClass().getName(), "createRangedGUID() : " + (String)object);
            assert (false) : object;
        }
        object = null;
        ++this.gQr;
        if (this.gQr >= n3) {
            this.gQr = n2;
            dkh.c(3, this.getClass().getSimpleName(), "createRangedGUID() : RESETING GUID TO -> " + n2 + " for NewObjectSpaceID = " + n4 + ". GUID Rollover done. UsedGUIDs.size() = " + this.gQt.size());
        }
        int n5 = 0;
        object = new SFGUID(this.NodeID, n4, this.gQr);
        while (this.hg((SFGUID)object)) {
            ++this.gQr;
            if (this.gQr >= n3) {
                this.gQr = n2;
            }
            object = new SFGUID(this.NodeID, n4, this.gQr);
            if (++n5 <= n3 - n2) continue;
            String string = "Been thorugh the whole Range [" + n2 + " - " + n3 + "]. SanityCounter = " + n5 + ". NO FREE GUIDS in Range for NewObjectSpaceID = " + n4 + ". UsedGUIDs.size() = " + this.gQt.size();
            dkh.c(0, this.getClass().getSimpleName(), "createRangedGUID() : " + string);
            dkh.od(0);
            assert (false) : string;
            return null;
        }
        this.ho((SFGUID)object);
        return object;
    }

    public SFGUID aVQ() {
        assert (this.NodeID != -1) : "NodeID is -1 !";
        assert (this.gQq != 0) : "ObjectSpaceID is 0 !";
        SFGUID sFGUID = new SFGUID(this.NodeID, this.gQq, 0);
        return sFGUID;
    }

    public void ho(SFGUID sFGUID) {
        if (this.gQu) {
            if (sFGUID == null) {
                dkh.c(5, "SFGUIDServer", "addUsedGUID() UsedGUID is null.");
                return;
            }
            if (!this.gQt.add(sFGUID)) {
                return;
            }
        }
    }

    public void aiX() {
    }

    public boolean hg(SFGUID sFGUID) {
        return this.gQt.contains(sFGUID);
    }

    public boolean hp(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c(5, "SFGUIDServer", "releaseGUID() UsedGUID is null.");
            return false;
        }
        boolean bl2 = this.gQt.remove(sFGUID);
        return bl2;
    }

    public final boolean aVR() {
        return this.gQu;
    }

    public final void jb(boolean bl2) {
        this.gQu = bl2;
    }

    public final void a(lp lp2) {
        if (this.aFx == null) {
            this.aFx = lp2;
        } else {
            dkh.c(5, this.getClass().getName(), "setGUIDServerManager() : GUIDManager is already set! Cannot set again.");
        }
    }

    public final SFGUID aVS() {
        return this.gQp;
    }

    public boolean aVT() {
        this.gQt.clear();
        return this.aFx.B(this.gQp);
    }

    public int aVU() {
        return this.gQt.size();
    }
}

