// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ActivatableActions;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFRectangle;

public class njb
extends ngx
implements cfm {
    private nkh Texture = null;
    private nkh btpc = null;
    private String qno = null;
    private SFInventoryConstants$ActivatableActions btpd = null;
    private SFInventoryConstants$ActivatableActions btpe = null;
    private boolean btpf = false;
    private boolean btpg = false;
    private boolean clug = false;
    private SFPaperdollConstants$LayerTypes hdo = SFPaperdollConstants$LayerTypes.LAYER_NONE;
    private float btph = 0.0f;
    private nei btpi;
    private SFRectangle btpj;
    private SFRectangle btpk;
    private int btpl = 0;
    private int btpm = 0;
    private String bsyr = null;
    private String btpn = null;
    private agi btpo = null;
    private static SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    @Override
    public nkh fja() {
        return this.Texture;
    }

    public void aaa(nkh nkh2) {
        assert (nkh2 != null);
        this.Texture = nkh2;
    }

    public nkh sjc() {
        return this.btpc;
    }

    public void aal(nkh nkh2) {
        assert (nkh2 != null);
        this.btpc = nkh2;
    }

    public String kfe() {
        return this.qno;
    }

    public void ata(String string) {
        assert (string != null);
        this.qno = string;
    }

    @Override
    public boolean ftt() {
        if (this.btpd == null) {
            return false;
        }
        return this.btpd != SFInventoryConstants$ActivatableActions.ACTIVATABLE_ACTION_NONE;
    }

    public SFInventoryConstants$ActivatableActions sjd() {
        return this.btpd;
    }

    public void aaa(SFInventoryConstants$ActivatableActions sFInventoryConstants$ActivatableActions) {
        assert (sFInventoryConstants$ActivatableActions != null);
        this.btpd = sFInventoryConstants$ActivatableActions;
    }

    public boolean mjp() {
        if (this.btpe == null) {
            return false;
        }
        return this.btpe != SFInventoryConstants$ActivatableActions.ACTIVATABLE_ACTION_NONE;
    }

    public SFInventoryConstants$ActivatableActions sje() {
        return this.btpe;
    }

    public void aab(SFInventoryConstants$ActivatableActions sFInventoryConstants$ActivatableActions) {
        assert (sFInventoryConstants$ActivatableActions != null);
        this.btpe = sFInventoryConstants$ActivatableActions;
    }

    public boolean sjf() {
        return this.btpf;
    }

    public void bph(boolean bl) {
        this.btpf = bl;
    }

    @Override
    public boolean fnz() {
        return this.btpg;
    }

    public boolean whr() {
        return this.clug;
    }

    @Override
    public boolean fnx() {
        return ResourceTree.adz(this.Type, SFResourceConstants.ukc);
    }

    public boolean mje() {
        if (ResourceTree.adz(this.Type, SFResourceConstants.urt)) {
            return true;
        }
        if (ResourceTree.adz(this.Type, SFResourceConstants.vaj)) {
            return true;
        }
        if (ResourceTree.adz(this.Type, SFResourceConstants.ukc)) {
            return true;
        }
        if (ResourceTree.adz(this.Type, SFResourceConstants.ulz)) {
            return true;
        }
        return ResourceTree.adz(this.Type, SFResourceConstants.ule);
    }

    @Override
    public nkh ftz() {
        return SFResourceConstants.bsr(this.Type);
    }

    public void bpi(boolean bl) {
        this.btpg = bl;
    }

    public void bvs(boolean bl) {
        this.clug = bl;
    }

    @Override
    public SFPaperdollConstants$LayerTypes fnn() {
        return this.hdo;
    }

    public void aac(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        this.hdo = sFPaperdollConstants$LayerTypes;
    }

    public float sjg() {
        return this.btph;
    }

    public void ayd(float f) {
        this.btph = f;
    }

    public int mjm() {
        return this.btpl;
    }

    public void cxm(int n) {
        this.btpl = n;
    }

    public int mjn() {
        return this.btpm;
    }

    public void cxn(int n) {
        this.btpm = n;
    }

    @Override
    public nei ftv() {
        return this.btpi;
    }

    public void aab(nei nei2) {
        assert (nei2 != null);
        this.btpi = nei2;
    }

    @Override
    public SFRectangle ftw() {
        assert (this.btpj != null);
        return new SFRectangle(this.btpj);
    }

    public SFRectangle miu() {
        assert (this.btpk != null);
        return new SFRectangle(this.btpk);
    }

    public void aas(SFRectangle sFRectangle) {
        assert (sFRectangle != null);
        assert (sFRectangle.X >= 0);
        assert (sFRectangle.Y >= 0);
        assert (sFRectangle.W <= this.Texture.btxx.W);
        assert (sFRectangle.H <= this.Texture.btxx.H);
        assert (sFRectangle.X + sFRectangle.W <= this.Texture.btxx.W);
        assert (sFRectangle.Y + sFRectangle.H <= this.Texture.btxx.H);
        this.btpj = sFRectangle;
    }

    public void aat(SFRectangle sFRectangle) {
        assert (sFRectangle != null);
        assert (sFRectangle.X >= 0);
        assert (sFRectangle.Y >= 0);
        assert (sFRectangle.W <= this.Texture.btxx.W);
        assert (sFRectangle.H <= this.Texture.btxx.H);
        assert (sFRectangle.X + sFRectangle.W <= this.Texture.btxx.W);
        assert (sFRectangle.Y + sFRectangle.H <= this.Texture.btxx.H);
        this.btpk = sFRectangle;
    }

    public String sav() {
        return this.bsyr;
    }

    public void bqy(String string) {
        this.bsyr = string;
    }

    public String sjh() {
        return this.btpn;
    }

    public void bss(String string) {
        this.btpn = string;
    }

    public void aaf(njb njb2) {
        njb2.aaa(this.Texture);
        njb2.aal(this.btpc);
        njb2.ata(this.qno);
        njb2.aaa(this.btpd);
        njb2.bph(this.btpf);
        njb2.bpi(this.btpg);
        njb2.bvs(this.clug);
        njb2.aac(this.hdo);
        njb2.aab(this.btpi);
        njb2.aas(this.btpj);
        njb2.aat(this.btpk);
    }

    @Override
    public deh bde(int n) {
        return dhc.aeb(n, this.Type);
    }

    @Override
    public cfi ftu() {
        int n = ResourceTree.dxi(this.Type);
        if (n < 0) {
            return null;
        }
        return (cfi)((Object)ResourceTree.dxj(n));
    }

    @Override
    public cfm fty() {
        return (cfm)this.ftu();
    }

    @Override
    public boolean ftx() {
        return this.hdo != SFPaperdollConstants$LayerTypes.LAYER_NONE;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFFResourceListItem - ");
        stringBuilder.append("super=");
        stringBuilder.append(super.toString());
        stringBuilder.append(", ResourceType: ");
        stringBuilder.append(this.Type);
        stringBuilder.append("', Description: '");
        stringBuilder.append(this.getDescription());
        stringBuilder.append("', Texture: '");
        stringBuilder.append(this.Texture);
        stringBuilder.append("', Stackable: ");
        stringBuilder.append(this.btpg);
        return stringBuilder.toString();
    }

    private agi sji() {
        agi agi2;
        if (this.btpf && (agi2 = (agi)SFResourceConstants.adv(this.Type, 1328)) != null) {
            return agi2;
        }
        return this.sjj();
    }

    private agi sjj() {
        agi agi2 = new agi();
        agi2.setType(1328);
        agi2.ach(SFResourceConstants.aam(this.Type, this.getName()));
        return agi2;
    }

    @Override
    public boolean aaa(cfm cfm2) {
        return ResourceTree.adz(this.Type, cfm2.getType());
    }

    public boolean sjk() {
        return ResourceTree.adz(this.Type, SFResourceConstants.ugo);
    }

    public boolean sjl() {
        return ResourceTree.adz(this.Type, SFResourceConstants.ulo);
    }

    public boolean sjm() {
        return ResourceTree.adz(this.Type, SFResourceConstants.ujb);
    }

    public boolean sjn() {
        return ResourceTree.adz(this.Type, SFResourceConstants.urr) || ResourceTree.adz(this.Type, SFResourceConstants.urq) || ResourceTree.adz(this.Type, SFResourceConstants.urp);
    }

    public boolean mjh() {
        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = SFInventoryConstants$WeaponTypes.getWeaponType(this.Type);
        if (sFInventoryConstants$WeaponTypes == null) {
            return false;
        }
        return SFInventoryConstants$WeaponTypes.isOneHandedWeapon(sFInventoryConstants$WeaponTypes);
    }

    public boolean mji() {
        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = SFInventoryConstants$WeaponTypes.getWeaponType(this.Type);
        if (sFInventoryConstants$WeaponTypes == null) {
            return false;
        }
        return SFInventoryConstants$WeaponTypes.isTwoHandedWeapon(sFInventoryConstants$WeaponTypes);
    }
}

