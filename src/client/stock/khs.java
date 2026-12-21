// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFGUID;

public class khs {
    private static final String ayig = "SFControllerJournalFriends";
    khk ayih;
    private boolean ayii = false;
    private boolean ayij = false;
    private boolean ayik = false;
    private boolean ayil = false;
    private final Set cllu = new HashSet();
    private final ndk ayim = new kht(this);
    private final ndk ayin = new khu(this);
    private final ndk ayio = new khv(this);
    private final ndq ayip = new khw(this);

    public void aaa(khk khk2) {
        this.ayih = khk2;
    }

    public void initialize() {
        this.bal(true);
        this.imx();
        jrg jrg2 = this.pfj();
        if (jrg2 != null) {
            jrg2.oqk();
        }
    }

    public void abg() {
        this.bal(false);
    }

    public boolean pfi() {
        jrg jrg2 = this.pfj();
        if (jrg2 == null) {
            nhv.aav(5, ayig, "requestPendingRefresh() ManagerForFriends not available; cannot send.");
            return false;
        }
        nhv.aav(3, ayig, "requestPendingRefresh() sending typed PendingListRequestMessage.");
        return jrg2.oqk();
    }

    public void imx() {
        if (this.ayih == null) {
            return;
        }
        cij cij2 = cij.fys();
        if (cij2 == null) {
            this.ayih.aac(khs.pfk(), khs.pfk());
            this.ayih.aad(khs.pfl(), khs.pfl());
            this.ayih.aax(khs.pfk());
            return;
        }
        Map map2 = cij2.fyx();
        Map map3 = cij2.fyy();
        this.ayih.aac(map2 == null ? khs.pfk() : map2, map3 == null ? khs.pfk() : map3);
        this.aaa(cij2, map2, map3);
        LinkedHashMap linkedHashMap = cij2.fza();
        LinkedHashMap linkedHashMap2 = cij2.fzb();
        this.ayih.aad(linkedHashMap == null ? khs.pfl() : linkedHashMap, linkedHashMap2 == null ? khs.pfl() : linkedHashMap2);
        Map map4 = cij2.fyz();
        this.ayih.aax(map4 == null ? khs.pfk() : map4);
    }

    public boolean abv(String string, String string2) {
        jrg jrg2 = this.pfj();
        if (jrg2 == null) {
            nhv.aav(5, ayig, "requestFriendAdd() ManagerForFriends not available; cannot send.");
            return false;
        }
        return jrg2.abq(string, string2);
    }

    public boolean abw(String string, String string2) {
        jrg jrg2 = this.pfj();
        if (jrg2 == null) {
            nhv.aav(5, ayig, "requestFriendRemove() ManagerForFriends not available; cannot send.");
            return false;
        }
        return jrg2.abr(string, string2);
    }

    public boolean aao(int n, String string, String string2) {
        jrg jrg2 = this.pfj();
        if (jrg2 == null) {
            return false;
        }
        return jrg2.aaj(n, string, string2);
    }

    public boolean aap(int n, String string, String string2) {
        jrg jrg2 = this.pfj();
        if (jrg2 == null) {
            return false;
        }
        return jrg2.aak(n, string, string2);
    }

    public boolean abx(String string, String string2) {
        jrg jrg2 = this.pfj();
        if (jrg2 == null) {
            return false;
        }
        return jrg2.abs(string, string2);
    }

    public boolean aby(String string, String string2) {
        jrg jrg2 = this.pfj();
        if (jrg2 == null) {
            return false;
        }
        return jrg2.abt(string, string2);
    }

    public boolean aaq(int n, String string, String string2) {
        jrg jrg2 = this.pfj();
        if (jrg2 == null) {
            return false;
        }
        return jrg2.aal(n, string, string2);
    }

    private jrg pfj() {
        SFGuiManagerDarkfall sFGuiManagerDarkfall = SFGuiManagerDarkfall.aoff;
        if (sFGuiManagerDarkfall == null) {
            return null;
        }
        if (sFGuiManagerDarkfall.mkz() == null) {
            return null;
        }
        if (sFGuiManagerDarkfall.mkz().mfz() == null) {
            return null;
        }
        return sFGuiManagerDarkfall.mkz().mfz().aogd;
    }

    private void bal(boolean bl) {
        nfo nfo2;
        nfo nfo3;
        nfr nfr2;
        cij cij2 = cij.fys();
        if (cij2 == null) {
            this.ayii = false;
            this.ayij = false;
            return;
        }
        nfo nfo4 = cij2.fyt();
        if (nfo4 != null) {
            if (bl && !this.ayii) {
                nfo4.aaa(true, this.ayim);
                this.ayii = true;
            } else if (!bl && this.ayii) {
                nfo4.aaa(false, this.ayim);
                this.ayii = false;
            }
        }
        if ((nfr2 = cij2.fyu()) != null) {
            if (bl && !this.ayij) {
                nfr2.aaa(true, this.ayip);
                this.ayij = true;
            } else if (!bl && this.ayij) {
                nfr2.aaa(false, this.ayip);
                this.ayij = false;
            }
        }
        if ((nfo3 = cij2.fyv()) != null) {
            if (bl && !this.ayik) {
                nfo3.aaa(true, this.ayin);
                this.ayik = true;
            } else if (!bl && this.ayik) {
                nfo3.aaa(false, this.ayin);
                this.ayik = false;
            }
        }
        if ((nfo2 = cij2.fyw()) != null) {
            if (bl && !this.ayil) {
                nfo2.aaa(true, this.ayio);
                this.ayil = true;
            } else if (!bl && this.ayil) {
                nfo2.aaa(false, this.ayio);
                this.ayil = false;
            }
        }
    }

    private void aaa(cij cij2, Map map2, Map map3) {
        if (cij2 == null) {
            return;
        }
        boolean bl = this.abv(map2);
        boolean bl2 = this.abv(map3);
        if (!bl && !bl2) {
            return;
        }
        jrg jrg2 = this.pfj();
        if (jrg2 != null) {
            jrg2.oql();
        }
    }

    private boolean abv(Map map2) {
        if (map2 == null) {
            return false;
        }
        boolean bl = false;
        for (SFGUID sFGUID : map2.keySet()) {
            Integer n;
            if (sFGUID == null || !this.cllu.add(n = Integer.valueOf(sFGUID.getObjectSpaceGUID()))) continue;
            bl = true;
        }
        return bl;
    }

    private static Map pfk() {
        return Collections.unmodifiableMap(new LinkedHashMap());
    }

    private static Map pfl() {
        return Collections.unmodifiableMap(new LinkedHashMap());
    }
}

