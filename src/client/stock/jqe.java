// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import java.util.TreeSet;

class jqe
implements ndf {
    final /* synthetic */ jqd avmi;

    jqe(jqd jqd2) {
        this.avmi = jqd2;
    }

    public void aaa(has has2) {
        for (Map.Entry object2 : has2.akfi.entrySet()) {
            if (((cce)object2.getValue()).fft) {
                boolean cce2;
                this.avmi.aawb.add((Integer)object2.getKey());
                boolean bl = cce2 = ((cce)object2.getValue()).ofv.length > 0 || ((cce)object2.getValue()).ofu.length > 0;
                if (!((cce)object2.getValue()).Repeatable && !cce2) {
                    this.avmi.aawc.remove(object2.getKey());
                }
            }
            this.avmi.aawc.put((Integer)object2.getKey(), (cce)object2.getValue());
        }
        TreeSet treeSet = ner.rzu();
        treeSet.addAll(this.avmi.avmf);
        this.avmi.avmf.clear();
        Iterator iterator = treeSet.iterator();
        while (iterator.hasNext()) {
            cce cce2 = (cce)iterator.next();
            this.avmi.avmf.add((cce)this.avmi.aawc.get(cce2.ID));
        }
        this.avmi.avmb.say();
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((has)object);
    }
}

