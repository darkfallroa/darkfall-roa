// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import javax.swing.JTabbedPane;

public abstract class kxu
extends dqj {
    protected JTabbedPane kPn = new JTabbedPane();

    public kxu() {
        this.ezQ.add((Component)this.kPn, "Center");
    }

    public void addTab(String string, Component component) {
        this.kPn.add(string, component);
    }

    public void a(Component component) {
        this.kPn.remove(component);
    }

    public kxu(boolean bl2) {
        super(false);
        this.ezQ.add((Component)this.kPn, "Center");
    }
}

