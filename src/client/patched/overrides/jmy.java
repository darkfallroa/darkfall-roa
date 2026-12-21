// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.Map;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.SFStore;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jmy {
    public static final nhw auyh = hhq.akxy;
    private final int auyi = 10;
    private final njj auyj;
    private final SFManagerForCharacter auyk;
    private final jjx auyl;
    private final jon auym;
    private final nfo auyn = new nfo();
    private final nfo auyo = new nfo();
    private final nfo auyp = new nfo();
    private final LinkedList auyq = ner.rzo();
    private Map auyr = ner.rzk();
    private jtn auys;
    private int auyt = 0;
    private final ndf auyu = new jmz(this);
    private final ndk auyv = new jna(this);
    private final ndk auyw = new jnb(this);
    private SFGUID auyx;
    private hsa[] auyy;
    private hry anzj;
    private boolean auyz;
    private htr auza;

    public jmy(njj njj2, SFManagerForCharacter sFManagerForCharacter, jjx jjx2, jon jon2) {
        this.auyj = njj2;
        this.auyk = sFManagerForCharacter;
        this.auyl = jjx2;
        this.auym = jon2;
        this.bal(true);
    }

    public void dispose() {
        this.bal(false);
        assert (this.auyn.saz());
        if (this.auza != null && this.auza.aomn != null) {
            this.auza.aomn.bbg(false);
            this.auza.aomn = null;
            this.auza = null;
        }
    }

    public final boolean aad(gko gko2) {
        if (this.auyx == null) {
            return false;
        }
        if (!gko2.aej().equals((Object)this.auyx)) {
            return false;
        }
        this.vcb();
        return true;
    }

    private void vcb() {
        this.auyy = null;
        this.anzj = null;
        if (this.auza != null) {
            this.auza.mmk();
        }
        this.auyn.say();
    }

    public final boolean ohm() {
        return this.auyy != null;
    }

    public final htr ohn() {
        return this.auza;
    }

    public final hsa[] oho() {
        assert (this.ohm());
        return this.auyy;
    }

    public final hry ohp() {
        assert (this.ohm());
        return this.anzj;
    }

    public final boolean aaa(nky nky2, hsf hsf2, hry hry2) {
        hry hry3 = (hry)nky2.abw((Object)hry2);
        if (hry3 == null) {
            return this.aaa(hsf2, hry2);
        }
        while (hry3 != null) {
            if (this.aaa(nky2, hsf2, hry3)) {
                return true;
            }
            hry3 = (hry)nky2.abx((Object)hry3);
        }
        return false;
    }

    public final boolean aaa(hsf hsf2, hry hry2) {
        if (hsf2 == null || hry2 == null) {
            return false;
        }
        if (!hsf2.aab(hry2)) {
            return false;
        }
        deh deh2 = hry2.cxl(hsf2.mkl().aod());
        if (deh2 == null) {
            return false;
        }
        if (deh2.igc() && !this.agt(deh2.getResourceType())) {
            return false;
        }
        ddz[] ddzArray = hsf2.aae(deh2);
        assert (ddzArray != null);
        int[] nArray = hsf2.aaf(deh2);
        assert (nArray != null);
        assert (ddzArray.length == nArray.length) : ddzArray.length;
        for (int i = 0; i < ddzArray.length; ++i) {
            if (nArray[i] >= ddzArray[i].gjm) continue;
            return false;
        }
        return true;
    }

    public final void ohq() {
        gkp gkp2 = gkp.aaq((ndj)this.auyj.btqa, (SFGUID)this.auyk.aumn);
        gkp2.ajgh = true;
        this.auyj.btqb.aah((Object)gkp2);
    }

    public final ndi ohr() {
        return this.auyn;
    }

    public final ndi ohs() {
        return this.auyo;
    }

    public final ndi oht() {
        return this.auyp;
    }

    public final void aac(SFGUID sFGUID, SFGUID sFGUID2, boolean bl) {
        grh grh2 = grh.aae((ndj)this.auyj.btqa);
        grh2.SkillType = SFSkillConstants.wdv;
        grh2.ConfigType = 388;
        grh2.TargetObjectGUID = sFGUID;
        grh2.xok = sFGUID2;
        grh2.xoi = bl;
        grh2.bfa(this.auyk.aumn);
        this.auyj.btqb.aah((Object)grh2);
    }

    public final void aaa(SFGUID[] sFGUIDArray, SFGUID[] sFGUIDArray2, boolean[] blArray) {
        grh grh2 = grh.aae((ndj)this.auyj.btqa);
        grh2.SkillType = SFSkillConstants.wdv;
        grh2.ConfigType = 512;
        grh2.xol = sFGUIDArray;
        grh2.xom = sFGUIDArray2;
        grh2.xon = blArray;
        grh2.bfa(this.auyk.aumn);
        this.auyj.btqb.aah((Object)grh2);
    }

    public final void aaa(hsa hsa2, hry hry2, int n) {
        this.aaa(hsa2, hry2, n, 0, null);
    }

    public final void aaa(hsa hsa2, hry hry2, int n, int n2, int[] nArray) {
        if (this.auyq.size() >= 10) {
            return;
        }
        int n3 = rne.aaa((int)n, (int)n2, (int[])nArray);
        if (n3 < 0) {
            auyh.bro("craftingRequestStart() Choices out of range: count " + n + ", combination " + n2);
            return;
        }
        grh grh2 = grh.aae((ndj)this.auyj.btqa);
        grh2.SkillType = hsa2.Type;
        grh2.ConfigType = 16;
        grh2.xep = hry2.Type;
        grh2.xeq = n3;
        grh2.bfa(this.auyk.aumn);
        hsf hsf2 = this.auyk.aag(hsa2);
        if (hsf2 == null) {
            return;
        }
        deh deh2 = hry2.cxl(hsf2.mkl().aod());
        if (deh2 == null) {
            return;
        }
        kok kok2 = deh2.fdh(rne.fdb((int)n3));
        if (kok2 == null) {
            auyh.bro("craftingRequestStart() Recipe has no such choices: combination " + n2);
            return;
        }
        Map map = ner.rzk();
        for (ddz ddz2 : kok2) {
            map.put(ddz2.ResourceType, ddz2.gjm * (n + 1));
        }
        kok kok3 = new kok(this.auyk.oeq().mkz(), null, SFPoint.ZERO, new SFSize(320, 38), grh2, this.auyt++, map, hsf2, deh2);
        if (!this.aae(kok3)) {
            return;
        }
        this.aac(kok3);
        this.auyp.say();
        this.ohz();
    }

    public final void aag(grh grh2) {
        this.auyj.btqb.aah((Object)grh2);
    }

    public final LinkedList ohu() {
        return this.auyq;
    }

    public final void aab(kok kok2) {
        if (kok2 != null) {
            boolean bl = kok2.pki();
            if (this.auys == null) {
                this.auys = this.auyk.oeq().mkz().ansa;
            }
            if (bl && this.auyz) {
                this.auyk.odw();
                return;
            }
            for (Map.Entry entry : kok2.pkk().entrySet()) {
                int n = (Integer)entry.getKey();
                int n2 = (Integer)entry.getValue();
                this.ahe(n, n2);
            }
            this.auyq.remove(kok2);
            if (this.auys != null) {
                this.auys.aaf(kok2);
            }
            this.ohz();
            this.auyp.say();
        }
    }

    public void ohv() {
        this.ohz();
        this.auyp.say();
    }

    public final void ohw() {
        this.auyq.clear();
        this.auyr.clear();
        if (this.auyz) {
            this.auyk.odw();
        }
        this.auyp.say();
    }

    public void ohx() {
        this.ohz();
    }

    public final boolean ohy() {
        return this.auyz;
    }

    private void aac(kok kok2) {
        for (Map.Entry entry : kok2.pkk().entrySet()) {
            int n = (Integer)entry.getKey();
            int n2 = (Integer)entry.getValue();
            this.ahd(n, n2);
        }
        this.auyq.add(kok2);
    }

    private void ahd(int n, int n2) {
        Integer n3 = (Integer)this.auyr.get(n);
        int n4 = n3 == null ? n2 : n3 + n2;
        this.auyr.put(n, n4);
    }

    private void ahe(int n, int n2) {
        int n3;
        Integer n4 = (Integer)this.auyr.remove(n);
        int n5 = n3 = n4 == null ? 0 : n4 - n2;
        if (n3 > 0) {
            this.auyr.put(n, n3);
        }
    }

    private void aad(kok kok2) {
        for (Map.Entry entry : kok2.pkk().entrySet()) {
            int n;
            int n2 = (Integer)entry.getKey();
            int n3 = (Integer)entry.getValue();
            Integer n4 = (Integer)this.auyr.get(n2);
            int n5 = n = n4 == null ? 0 : n4 - n3;
            if (n > 0) {
                this.auyr.put(n2, n);
                continue;
            }
            this.auyr.remove(n2);
        }
    }

    void ohz() {
        if (this.auyz) {
            return;
        }
        if (this.auyq.isEmpty()) {
            return;
        }
        kok kok2 = (kok)this.auyq.get(0);
        if (kok2 == null) {
            auyh.bro("CraftingQueue item is null?!");
            return;
        }
        this.oib();
        if (!kok2.pkj()) {
            this.oia();
            return;
        }
        for (Map.Entry entry : kok2.pkk().entrySet()) {
            int n = (Integer)entry.getKey();
            int n2 = (Integer)entry.getValue();
            Integer n3 = (Integer)this.auyr.get(n);
            this.auyr.put(n, n3 == null ? n2 : n2 + n3);
        }
        kok2.bgb(true);
        this.aag(kok2.azkf);
        this.auyp.say();
    }

    private void oia() {
        kok kok2 = null;
        for (kok kok3 : this.auyq) {
            if (!kok3.pkj()) continue;
            kok2 = kok3;
            break;
        }
        if (kok2 != null) {
            this.auyq.remove(kok2);
            this.auyq.addFirst(kok2);
        }
    }

    void oib() {
        this.auyr.clear();
        for (kok kok2 : this.auyq) {
            this.aae(kok2);
        }
    }

    private boolean aae(kok kok2) {
        Map map = kok2.pkk();
        for (Map.Entry entry : map.entrySet()) {
            int n = (Integer)entry.getKey();
            int n2 = (Integer)entry.getValue();
            Integer n3 = (Integer)this.auyr.get(n);
            int n4 = dhc.aaa(kok2.pkm().mkl(), n);
            if (n3 != null) {
                n4 -= n3.intValue();
            }
            if (n2 > n4) {
                if (kok2.pki()) {
                    this.auyk.odw();
                }
                kok2.bgc(false);
                return false;
            }
            kok2.bgc(true);
        }
        return true;
    }

    public boolean agt(int n) {
        return SFClientStateInfo.kaj().agt(n);
    }

    void aaa(SFGUID sFGUID, int[] nArray, int n, SFGUID sFGUID2, int[] nArray2) {
        if (this.auyy != null) {
            this.vcb();
        }
        this.auyx = sFGUID;
        SFClientStateInfo.kaj().abj(nArray2);
        LinkedList<hsa> linkedList = new LinkedList<hsa>();
        for (int i = 0; i < nArray.length; ++i) {
            int n2 = nArray[i];
            hsa hsa2 = hsa.cxo((int)n2);
            linkedList.add(hsa2);
        }
        this.auyy = new hsa[linkedList.size()];
        linkedList.toArray(this.auyy);
        this.anzj = hry.cxk((int)n);
        if (sFGUID2 != null) {
            hsc hsc2 = this.auym.avfe.aaa(sFGUID2, SFStore.Expected.Failure);
            this.auza = new htr(null, this.auyj, this.auym, (hua)this.auyk.aumq, hsc2, hsc2, SFInventoryConstants.InventoryType.INVENTORY_CONTAINER_EXCHANGE, null, true);
            this.auza.mmi();
        }
        this.auyn.say();
    }

    void mxz() {
        boolean bl = false;
        hjv hjv2 = this.auyl.oaf();
        if (hjv2.alji && hjv2.aljh.aobs.aab((SFGuiItemClass)hsa.aoeg)) {
            bl = true;
        }
        if (bl != this.auyz) {
            this.auyz = bl;
            this.auyo.say();
            if (!bl && !this.auyq.isEmpty()) {
                this.aab((kok)this.auyq.get(0));
            }
        }
    }

    public void aab(ipi ipi2) {
        this.auyk.oeq().mkz().ansb.aab(ipi2);
    }

    private void bal(boolean bl) {
        this.auyj.btpz.aab(bl, gkb.class, this.auyu);
        this.auyl.oae().aaa(bl, (ndm)this.auyv);
        this.auyk.aumq.mma().aaa(bl, (ndm)this.auyw);
    }
}

