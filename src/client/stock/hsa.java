// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.SFGuiItemClass$Kind;
import spenefett.gui.darkfall.SFStore;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFRectangle;

public class hsa
extends SFGuiItemClass {
    public static final hrx aoed = new hrx();
    public static final hsa aoee = hsa.cxo(SFSkillConstants.wdk);
    public static final hsa aoef = hsa.cxo(SFSkillConstants.wdl);
    public static final hsa aoeg = hsa.cxo(SFSkillConstants.wdc);
    public static final hsa aoeh = hsa.cxo(SFSkillConstants.wdp);
    public static final hsa aoei = hsa.cxo(SFSkillConstants.wdo);
    public static final hsa aoej = hsa.cxo(SFSkillConstants.wdn);

    public static hsa cxo(int n) {
        assert (SFGamelogicInfo.sbz().dxh(n));
        return (hsa)hsa.aab(n, SFGuiItemClass$Kind.Skill);
    }

    public hsa(int n) {
        super(n);
    }

    @Override
    public SFGuiItemClass$Kind min() {
        return SFGuiItemClass$Kind.Skill;
    }

    public final boolean mjr() {
        return this.mjv().mjr();
    }

    public final hsa mjs() {
        ngx ngx2 = SFGamelogicInfo.sca().aag(this.mjv());
        if (ngx2 == null) {
            return null;
        }
        return new hsa(ngx2.getType());
    }

    public final hsa mjt() {
        ngx ngx2 = SFGamelogicInfo.sca().aah(this.mjv());
        if (ngx2 == null) {
            return null;
        }
        return new hsa(ngx2.getType());
    }

    public final boolean mju() {
        return SFGamelogicInfo.sca().dxh(this.Type);
    }

    @Override
    public nkh fja() {
        return this.mjv().fja();
    }

    @Override
    public nkh mis() {
        return this.mjv().fja();
    }

    @Override
    public boolean ftt() {
        return this.mjv().ftt();
    }

    @Override
    public nei ftv() {
        return SFDarkfallConfig.san();
    }

    @Override
    public SFRectangle ftw() {
        return this.mjv().ftw();
    }

    @Override
    public SFRectangle miu() {
        return this.mjv().miu();
    }

    @Override
    public boolean aga(int n, int n2) {
        assert (nfe.dwt(n + n2));
        return false;
    }

    @Override
    public hrv aaa(SFStore sFStore, SFGUID sFGUID) {
        return new hsf(sFStore, sFGUID, this);
    }

    @Override
    public SFGuiItemClass cxj(int n) {
        return new hsa(n);
    }

    @Override
    public SFListItemTree mix() {
        return SFGamelogicInfo.sbz();
    }

    private njq mjv() {
        return (njq)SFGamelogicInfo.sbz().dxj(this.Type);
    }
}

