// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.SFTileRatingConstraint;
import spenefett.gamelogic.framework.object.structure.SFStructureModifierScope;

public class bbk {
    private SFStructureModifierScope hxp;
    private int AttributeType;
    private float cxp;
    private SFTileRatingConstraint hxq = SFTileRatingConstraint.None;

    private bbk() {
    }

    public bbk(SFStructureModifierScope sFStructureModifierScope, String string, float f) {
        this.aaa(sFStructureModifierScope);
        this.agk(string);
        this.adq(f);
    }

    public bbk(SFStructureModifierScope sFStructureModifierScope, String string, float f, SFTileRatingConstraint sFTileRatingConstraint) {
        this.aaa(sFStructureModifierScope);
        this.agk(string);
        this.adq(f);
        this.aaa(sFTileRatingConstraint);
    }

    public int cdo() {
        return this.AttributeType;
    }

    public void agk(String string) {
        this.AttributeType = SFAttributeTypes.ace(string);
        assert (this.AttributeType >= 0);
    }

    public SFStructureModifierScope coc() {
        return this.hxp;
    }

    public void aaa(SFStructureModifierScope sFStructureModifierScope) {
        this.hxp = sFStructureModifierScope;
    }

    public float cod() {
        return this.cxp;
    }

    public void adq(float f) {
        this.cxp = f;
    }

    public boolean coe() {
        return this.AttributeType == 9824;
    }

    public boolean cof() {
        return this.hxp == SFStructureModifierScope.GlobalPlayerScope;
    }

    public void aaa(SFTileRatingConstraint sFTileRatingConstraint) {
        this.hxq = sFTileRatingConstraint;
    }

    public SFTileRatingConstraint cog() {
        return this.hxq;
    }
}

