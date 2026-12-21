// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import javax.swing.text.AttributeSet;
import javax.swing.text.DefaultStyledDocument;
import javax.swing.text.Element;

public class gdx
extends DefaultStyledDocument {
    private static final char[] hge = new char[]{'\n'};
    private List hgf = kvs.cgy();

    public void a(String string, AttributeSet attributeSet) {
        attributeSet = attributeSet.copyAttributes();
        char[] cArray = string.toCharArray();
        this.hgf.add(new DefaultStyledDocument.ElementSpec(attributeSet, 3, cArray, 0, string.length()));
    }

    public void a(AttributeSet attributeSet) {
        this.hgf.add(new DefaultStyledDocument.ElementSpec(attributeSet, 3, hge, 0, 1));
        Element element = this.getParagraphElement(0);
        AttributeSet attributeSet2 = element.getAttributes();
        this.hgf.add(new DefaultStyledDocument.ElementSpec(null, 2));
        this.hgf.add(new DefaultStyledDocument.ElementSpec(attributeSet2, 1));
    }

    public void vI(int n2) {
        DefaultStyledDocument.ElementSpec[] elementSpecArray = new DefaultStyledDocument.ElementSpec[this.hgf.size()];
        this.hgf.toArray(elementSpecArray);
        super.insert(n2, elementSpecArray);
        this.hgf.clear();
    }
}

