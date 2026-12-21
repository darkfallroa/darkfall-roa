// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class quk
implements ndf {
    final /* synthetic */ jrj ciuo;

    quk(jrj jrj2) {
        this.ciuo = jrj2;
    }

    public void aag(glt glt2) {
        switch (glt2.ljy()) {
            case 0: {
                this.ciuo.aaa(glt2);
                break;
            }
            case 1: {
                this.ciuo.aab(glt2);
                break;
            }
            case 5: {
                this.ciuo.aac(glt2);
                break;
            }
            case 2: {
                this.ciuo.aad(glt2);
                break;
            }
            case 3: {
                this.ciuo.aae(glt2);
                break;
            }
            case 4: {
                this.ciuo.aaf(glt2);
                break;
            }
            case 6: {
                this.ciuo.fqm(glt2.lkn());
                this.ciuo.cab(true);
                this.ciuo.vml();
                break;
            }
            default: {
                nhv.acz("SFManagerForJournal", "WTF?");
            }
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aag((glt)object);
    }
}

