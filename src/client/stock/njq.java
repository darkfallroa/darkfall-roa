// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillCategoryTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillModeTypes;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFRectangle;

public class njq
extends ngx
implements cfn {
    private boolean btwl = false;
    private nkh Texture;
    private boolean btwm = false;
    private boolean btwn = false;
    private SFSkillConstants$MagicSkillCategoryTypes btwo = SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_UNDEFINED;
    private SFSkillConstants$MagicSkillModeTypes btwp = SFSkillConstants$MagicSkillModeTypes.MODE_NONE;
    private float btwq = 0.0f;
    private boolean btwr = false;
    private boolean cyjw = true;
    private dmy[] btws = null;
    private static SFListItemTree kps = SFGamelogicInfo.sbz();

    public boolean mjr() {
        return this.btwl;
    }

    public void bpj(boolean bl) {
        this.btwl = bl;
    }

    @Override
    public nkh fja() {
        return this.Texture;
    }

    public void aaa(nkh nkh2) {
        assert (nkh2 != null);
        this.Texture = nkh2;
    }

    @Override
    public boolean ftt() {
        return this.btwm;
    }

    public void bpk(boolean bl) {
        this.btwm = bl;
    }

    public boolean sjv() {
        return this.btwn;
    }

    public void bpl(boolean bl) {
        this.btwn = bl;
    }

    public SFSkillConstants$MagicSkillCategoryTypes sjw() {
        return this.btwo;
    }

    public void aaa(SFSkillConstants$MagicSkillCategoryTypes sFSkillConstants$MagicSkillCategoryTypes) {
        this.btwo = sFSkillConstants$MagicSkillCategoryTypes;
    }

    public SFSkillConstants$MagicSkillModeTypes sjx() {
        return this.btwp;
    }

    public void aab(SFSkillConstants$MagicSkillModeTypes sFSkillConstants$MagicSkillModeTypes) {
        this.btwp = sFSkillConstants$MagicSkillModeTypes;
    }

    public float sjy() {
        return this.btwq;
    }

    public void aye(float f) {
        this.btwq = f;
    }

    public boolean sjz() {
        return this.btwr;
    }

    public void bpm(boolean bl) {
        this.btwr = bl;
    }

    public boolean yrs() {
        return this.cyjw;
    }

    public void caw(boolean bl) {
        this.cyjw = bl;
    }

    public dmy[] ska() {
        return this.btws;
    }

    public void aaa(dmy[] dmyArray) {
        this.btws = dmyArray;
    }

    public dmy dyf(int n) {
        if (this.btws == null) {
            return null;
        }
        int n2 = this.btws.length;
        for (int i = 0; i < n2; ++i) {
            if (this.btws[i] == null || this.btws[i].xpw != n) continue;
            return this.btws[i];
        }
        return null;
    }

    @Override
    public nei ftv() {
        return SFDarkfallConfig.san();
    }

    @Override
    public SFRectangle ftw() {
        return new SFRectangle(0, 0, this.Texture.btxx);
    }

    public SFRectangle miu() {
        return new SFRectangle(0, 0, this.Texture.btxx);
    }

    @Override
    public cfi ftu() {
        int n = kps.dxi(this.Type);
        if (n < 0) {
            return null;
        }
        return (cfi)((Object)kps.dxj(n));
    }

    @Override
    public cfn fua() {
        return (cfn)this.ftu();
    }

    public cfh bnk(SFGUID sFGUID) {
        assert (false) : sFGUID;
        return null;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Name='");
        stringBuilder.append(this.getName());
        stringBuilder.append("' Description='");
        stringBuilder.append(this.getDescription());
        stringBuilder.append("' Texture='");
        stringBuilder.append(this.Texture);
        stringBuilder.append(" Activatable=");
        stringBuilder.append(this.btwm);
        return stringBuilder.toString();
    }
}

