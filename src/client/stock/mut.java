// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import javax.swing.text.AttributeSet;
import javax.swing.text.DefaultStyledDocument;
import javax.swing.text.Element;

public class mut
extends DefaultStyledDocument {
    private static final char[] bnky = new char[]{'\n'};
    private List bnkz = ner.rzj();

    public void aaa(String string, AttributeSet attributeSet) {
        attributeSet = attributeSet.copyAttributes();
        char[] cArray = string.toCharArray();
        this.bnkz.add(new DefaultStyledDocument.ElementSpec(attributeSet, 3, cArray, 0, string.length()));
    }

    public void aaa(AttributeSet attributeSet) {
        this.bnkz.add(new DefaultStyledDocument.ElementSpec(attributeSet, 3, bnky, 0, 1));
        Element element = this.getParagraphElement(0);
        AttributeSet attributeSet2 = element.getAttributes();
        this.bnkz.add(new DefaultStyledDocument.ElementSpec(null, 2));
        this.bnkz.add(new DefaultStyledDocument.ElementSpec(attributeSet2, 1));
    }

    public void dve(int n) {
        DefaultStyledDocument.ElementSpec[] elementSpecArray = new DefaultStyledDocument.ElementSpec[this.bnkz.size()];
        this.bnkz.toArray(elementSpecArray);
        super.insert(n, elementSpecArray);
        this.bnkz.clear();
    }
}

