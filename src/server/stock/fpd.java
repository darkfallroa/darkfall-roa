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
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectFactory;

public class fpd
extends hjq {
    public static final String glk = "SpecialEffectNodes";
    private Action gll;
    private Action cQk;
    private Action glm;
    private SFSpecialEffectFactory gln = new SFSpecialEffectFactory();
    private String[] glo = lut.cra();
    private Map WD = hsj.bvZ();
    private Map alw = hsj.bvN();
    private List glp = kvs.cgy();
    private Map glq = null;

    public fpd(fwq fwq2) {
        super(fwq2);
    }

    @Override
    public void init() {
        super.init();
        this.dSS.setCellRenderer(new cmf());
    }

    @Override
    protected DefaultTreeModel Mb() {
        Serializable serializable;
        block3: {
            Object object2;
            this.imx = new og(16, 0, glk);
            this.glq = kvs.cgz();
            this.glq.put(this.imx.getName().toLowerCase(), this.imx);
            Map map2 = kvs.cgz();
            for (Object object2 : this.alw.values()) {
                serializable = this.a((SFSpecialEffect)object2, false);
                map2.put(serializable.getName().toLowerCase(), serializable);
            }
            jal jal2 = new jal();
            object2 = "xml-files/common/specialeffect/specialeffecttree.xml";
            try {
                jal2.a((String)object2, this.glq, map2);
            }
            catch (iyg iyg2) {
                dkh.log("SFXMLSpecialEffectTreeView", iyg2);
                if (s) break block3;
                throw new AssertionError();
            }
        }
        serializable = new DefaultTreeModel(this.imx);
        return serializable;
    }

    @Override
    protected JPopupMenu Mc() {
        JPopupMenu jPopupMenu = super.Mc();
        jPopupMenu.add(new JSeparator());
        this.imC = new drl(this, "Add Node");
        this.gll = new drm(this, "Add ChildNodeCopy");
        this.cQk = new drq(this, "Create NodeCopy");
        this.imD = new drr(this, "Delete Node");
        this.glm = new dro(this, "Save SpecialEffectTree");
        jPopupMenu.add(this.imC);
        jPopupMenu.add(this.gll);
        jPopupMenu.add(this.cQk);
        jPopupMenu.add(this.glm);
        jPopupMenu.add(this.imF);
        jPopupMenu.addSeparator();
        jPopupMenu.add(this.imD);
        return jPopupMenu;
    }

    private SFSpecialEffect createSpecialEffect(int n2) {
        SFSpecialEffect sFSpecialEffect = this.gln.createSpecialEffect(n2);
        if (sFSpecialEffect == null) {
            dkh.c(5, "SFXMLSpecialEffectTreeView", "createSpecialEffect() Unknown EffectClassType provided: " + n2);
            return null;
        }
        sFSpecialEffect.setDefaultValues();
        return sFSpecialEffect;
    }

    private og a(SFSpecialEffect sFSpecialEffect, boolean bl2) {
        og og2 = null;
        if (bl2) {
            og2 = new og(21, sFSpecialEffect.getSpecialEffectType(), sFSpecialEffect.getEffectClassName() + "  (Sub)", sFSpecialEffect);
            sFSpecialEffect.setSubEffect(true);
        } else {
            og2 = new og(19, sFSpecialEffect.getSpecialEffectType(), sFSpecialEffect.getSpecialEffectName(), sFSpecialEffect);
        }
        if (sFSpecialEffect.getContainerManager() != null) {
            SFSpecialEffect[] sFSpecialEffectArray = sFSpecialEffect.getContainerManager().bUg();
            assert (sFSpecialEffectArray != null);
            og og3 = null;
            int n2 = sFSpecialEffectArray.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                og3 = this.a(sFSpecialEffectArray[i2], true);
                og2.add(og3);
            }
        }
        return og2;
    }

    private og A(String string, String string2) {
        int n2 = lut.getEffectClassType(string2);
        if (n2 <= 0) {
            dkh.c(5, "SFXMLSpecialEffectTreeView", "createSpecialEffectNode() EffectClassName '" + string2 + "' is invalid.");
            return null;
        }
        int n3 = lut.sl(string);
        if (n3 <= 0) {
            dkh.c(5, "SFXMLSpecialEffectTreeView", "createSpecialEffectNode() Unable to create mapping for the specialeffect.");
            return null;
        }
        SFSpecialEffect sFSpecialEffect = this.createSpecialEffect(n2);
        if (sFSpecialEffect == null) {
            dkh.c(5, "SFXMLSpecialEffectTreeView", "createSpecialEffectNode() An instance of EffectClass'" + string2 + "' could not be created.");
            return null;
        }
        sFSpecialEffect.setSpecialEffectType(n3);
        return new og(19, n3, string, sFSpecialEffect);
    }

    static /* synthetic */ String[] a(fpd fpd2) {
        return fpd2.glo;
    }

    static /* synthetic */ Map b(fpd fpd2) {
        return fpd2.WD;
    }

    static /* synthetic */ og a(fpd fpd2, String string, String string2) {
        return fpd2.A(string, string2);
    }

    static /* synthetic */ Map c(fpd fpd2) {
        return fpd2.alw;
    }

    static /* synthetic */ SFSpecialEffectFactory d(fpd fpd2) {
        return fpd2.gln;
    }

    static /* synthetic */ og a(fpd fpd2, SFSpecialEffect sFSpecialEffect, boolean bl2) {
        return fpd2.a(sFSpecialEffect, bl2);
    }
}

