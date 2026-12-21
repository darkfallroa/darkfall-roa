// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import javax.swing.Action;
import javax.swing.JPopupMenu;
import javax.swing.JSeparator;
import javax.swing.tree.DefaultTreeModel;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectFactory;
import spenefett.util.SFGamelogicInfo;

public class nbo
extends nbu {
    public static final String boku = "SpecialEffectNodes";
    private Action bokv;
    private Action bohu;
    private Action bokw;
    SFSpecialEffectFactory bitp = new SFSpecialEffectFactory();
    String[] yah = SFSpecialEffectConstants.jcu();
    Map bitq = SFGamelogicInfo.scn();
    Map yii = SFGamelogicInfo.jde();
    private List bokx = ner.rzj();
    private Map boky = null;

    public nbo(mxm mxm2) {
        super(mxm2);
    }

    @Override
    public void ack() {
        super.ack();
        this.bolh.setCellRenderer(new mwx());
    }

    @Override
    protected DefaultTreeModel rul() {
        Serializable serializable;
        block3: {
            Object object2;
            this.bolj = new mys(16, 0, boku);
            this.boky = ner.rzk();
            this.boky.put(this.bolj.getName().toLowerCase(), this.bolj);
            Map map2 = ner.rzk();
            for (Object object2 : this.yii.values()) {
                serializable = this.aac((SFSpecialEffect)object2, false);
                map2.put(serializable.getName().toLowerCase(), serializable);
            }
            lzj lzj2 = new lzj();
            object2 = "xml-files/common/specialeffect/specialeffecttree.xml";
            try {
                lzj2.aaa((String)object2, this.boky, map2);
            }
            catch (acf acf2) {
                nhv.aad("SFXMLSpecialEffectTreeView", acf2);
                if (bokz) break block3;
                throw new AssertionError();
            }
        }
        serializable = new DefaultTreeModel(this.bolj);
        return serializable;
    }

    @Override
    protected JPopupMenu rum() {
        JPopupMenu jPopupMenu = super.rum();
        jPopupMenu.add(new JSeparator());
        this.bols = new nbp(this, "Add Node");
        this.bokv = new nbq(this, "Add ChildNodeCopy");
        this.bohu = new nbr(this, "Create NodeCopy");
        this.bolt = new nbs(this, "Delete Node");
        this.bokw = new nbt(this, "Save SpecialEffectTree");
        jPopupMenu.add(this.bols);
        jPopupMenu.add(this.bokv);
        jPopupMenu.add(this.bohu);
        jPopupMenu.add(this.bokw);
        jPopupMenu.add(this.bolv);
        jPopupMenu.addSeparator();
        jPopupMenu.add(this.bolt);
        return jPopupMenu;
    }

    private SFSpecialEffect createSpecialEffect(int n) {
        SFSpecialEffect sFSpecialEffect = this.bitp.createSpecialEffect(n);
        if (sFSpecialEffect == null) {
            nhv.aav(5, "SFXMLSpecialEffectTreeView", "createSpecialEffect() Unknown EffectClassType provided: " + n);
            return null;
        }
        sFSpecialEffect.setDefaultValues();
        return sFSpecialEffect;
    }

    mys aac(SFSpecialEffect sFSpecialEffect, boolean bl) {
        mys mys2 = null;
        if (bl) {
            mys2 = new mys(21, sFSpecialEffect.getSpecialEffectType(), sFSpecialEffect.getEffectClassName() + "  (Sub)", sFSpecialEffect);
            sFSpecialEffect.setSubEffect(true);
        } else {
            mys2 = new mys(19, sFSpecialEffect.getSpecialEffectType(), sFSpecialEffect.getSpecialEffectName(), sFSpecialEffect);
        }
        if (sFSpecialEffect.getContainerManager() != null) {
            SFSpecialEffect[] sFSpecialEffectArray = sFSpecialEffect.getContainerManager().jfl();
            assert (sFSpecialEffectArray != null);
            mys mys3 = null;
            int n = sFSpecialEffectArray.length;
            for (int i = 0; i < n; ++i) {
                mys3 = this.aac(sFSpecialEffectArray[i], true);
                mys2.add(mys3);
            }
        }
        return mys2;
    }

    mys acs(String string, String string2) {
        int n = SFSpecialEffectConstants.getEffectClassType(string2);
        if (n <= 0) {
            nhv.aav(5, "SFXMLSpecialEffectTreeView", "createSpecialEffectNode() EffectClassName '" + string2 + "' is invalid.");
            return null;
        }
        int n2 = SFSpecialEffectConstants.ark(string);
        if (n2 <= 0) {
            nhv.aav(5, "SFXMLSpecialEffectTreeView", "createSpecialEffectNode() Unable to create mapping for the specialeffect.");
            return null;
        }
        SFSpecialEffect sFSpecialEffect = this.createSpecialEffect(n);
        if (sFSpecialEffect == null) {
            nhv.aav(5, "SFXMLSpecialEffectTreeView", "createSpecialEffectNode() An instance of EffectClass'" + string2 + "' could not be created.");
            return null;
        }
        sFSpecialEffect.setSpecialEffectType(n2);
        return new mys(19, n2, string, sFSpecialEffect);
    }
}

