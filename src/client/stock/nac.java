// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import javax.swing.Action;
import javax.swing.JPopupMenu;
import javax.swing.JSeparator;
import javax.swing.tree.DefaultTreeModel;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class nac
extends nbu {
    private Action bohu;
    private Action bohv;
    private Action bohw;
    Map bohx = null;
    Map bohy = null;
    SFListItemTree ResourceTree = SFGamelogicInfo.sby();
    SFListItemTree kps = SFGamelogicInfo.sbz();

    public nac(mxm mxm2) {
        super(mxm2);
    }

    @Override
    public void ack() {
        super.ack();
        this.bolh.setCellRenderer(new mwu());
    }

    @Override
    protected DefaultTreeModel rul() {
        this.bolj = new mys(16, 0, "Recipes");
        DefaultTreeModel defaultTreeModel = new DefaultTreeModel(this.bolj);
        return defaultTreeModel;
    }

    mys aak(deh deh2) {
        mys mys2 = new mys(12, deh2);
        this.aaa((deg)deh2, mys2);
        if (deh2.igb() != null) {
            this.aaa(deh2, mys2);
        }
        return mys2;
    }

    mys aac(dei dei2) {
        mys mys2 = new mys(13, dei2);
        this.aaa((deg)dei2, mys2);
        this.aaa(dei2, mys2);
        return mys2;
    }

    private void aaa(dei dei2, mys mys2) {
    }

    private void aaa(deg deg2, mys mys2) {
        assert (deg2 != null);
        assert (mys2 != null);
        assert (deg2.Ingredients != null);
        ddz[] ddzArray = deg2.Ingredients;
        for (int i = 0; i < ddzArray.length; ++i) {
            mys2.add(new mys(7, ddzArray[i]));
        }
    }

    private void aaa(deh deh2, mys mys2) {
        assert (deh2 != null);
        assert (mys2 != null);
        assert (deh2.igb() != null);
        dek[] dekArray = deh2.igb();
        for (int i = 0; i < dekArray.length; ++i) {
            mys2.add(new mys(14, dekArray[i]));
        }
    }

    @Override
    protected JPopupMenu rum() {
        JPopupMenu jPopupMenu = super.rum();
        jPopupMenu.add(new JSeparator());
        this.bols = new nad(this, "Add Node");
        this.bohu = new nae(this, "Create NodeCopy");
        this.bolt = new naf(this, "Delete Node");
        this.bohv = new nag(this, "Save RecipeCraftingTree");
        this.bohw = new nah(this, "Save RecipeEnchantingTree");
        jPopupMenu.add(this.bols);
        jPopupMenu.add(this.bohu);
        jPopupMenu.add(this.bolv);
        jPopupMenu.add(this.bohv);
        jPopupMenu.add(this.bohw);
        jPopupMenu.addSeparator();
        jPopupMenu.add(this.bolt);
        return jPopupMenu;
    }

    int rxl() {
        if (this.bohy.isEmpty()) {
            return 1;
        }
        Iterator iterator = this.bohy.entrySet().iterator();
        Map.Entry entry = null;
        int n = 0;
        while (iterator.hasNext()) {
            int n2;
            entry = iterator.next();
            if (!(entry.getKey() instanceof Integer) || (n2 = ((Integer)entry.getKey()).intValue()) <= n) continue;
            n = n2;
        }
        return ++n;
    }
}

