// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillCategoryTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillModeTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFRectangle;

public class big
extends fcv
implements gau {
    private boolean ctW = false;
    private lzk hO;
    private boolean ctX = false;
    private boolean ctY = false;
    private SFSkillConstants$MagicSkillCategoryTypes ctZ = SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_UNDEFINED;
    private SFSkillConstants$MagicSkillModeTypes cua = SFSkillConstants$MagicSkillModeTypes.MODE_NONE;
    private float cub = 0.0f;
    private boolean cuc = false;
    private lig[] cud = null;
    private static dux Xl = hsj.bvK();

    public boolean Nl() {
        return this.ctW;
    }

    public void cC(boolean bl2) {
        this.ctW = bl2;
    }

    @Override
    public lzk kS() {
        assert (this.hO != null);
        return this.hO;
    }

    public void b(lzk lzk2) {
        assert (lzk2 != null);
        this.hO = lzk2;
    }

    @Override
    public boolean kT() {
        return this.ctX;
    }

    public void cD(boolean bl2) {
        this.ctX = bl2;
    }

    public boolean Nq() {
        return this.ctY;
    }

    public void cE(boolean bl2) {
        this.ctY = bl2;
    }

    public SFSkillConstants$MagicSkillCategoryTypes Nr() {
        return this.ctZ;
    }

    public void a(SFSkillConstants$MagicSkillCategoryTypes sFSkillConstants$MagicSkillCategoryTypes) {
        this.ctZ = sFSkillConstants$MagicSkillCategoryTypes;
    }

    public SFSkillConstants$MagicSkillModeTypes Ns() {
        return this.cua;
    }

    public void a(SFSkillConstants$MagicSkillModeTypes sFSkillConstants$MagicSkillModeTypes) {
        this.cua = sFSkillConstants$MagicSkillModeTypes;
    }

    public float Nt() {
        return this.cub;
    }

    public void cp(float f2) {
        this.cub = f2;
    }

    public boolean Nu() {
        return this.cuc;
    }

    public void cF(boolean bl2) {
        this.cuc = bl2;
    }

    public lig[] Nv() {
        return this.cud;
    }

    public void a(lig[] ligArray) {
        this.cud = ligArray;
    }

    public lig hQ(int n2) {
        if (this.cud == null) {
            return null;
        }
        int n3 = this.cud.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (this.cud[i2] == null || this.cud[i2].lkv != n2) continue;
            return this.cud[i2];
        }
        return null;
    }

    @Override
    public kyi kU() {
        return hip.bqF();
    }

    @Override
    public SFRectangle kV() {
        return new SFRectangle(0, 0, this.hO.ang);
    }

    public SFRectangle kW() {
        return new SFRectangle(0, 0, this.hO.ang);
    }

    @Override
    public ffv Nw() {
        int n2 = Xl.ph(this.Type);
        if (n2 < 0) {
            return null;
        }
        return (ffv)((Object)Xl.pi(n2));
    }

    @Override
    public gau Nx() {
        return (gau)this.Nw();
    }

    public fbg cV(SFGUID sFGUID) {
        assert (false) : sFGUID;
        return null;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Name='");
        stringBuilder.append(this.getName());
        stringBuilder.append("' Description='");
        stringBuilder.append(this.cIj);
        stringBuilder.append("' Texture='");
        stringBuilder.append(this.hO);
        stringBuilder.append(" Activatable=");
        stringBuilder.append(this.ctX);
        return stringBuilder.toString();
    }
}

