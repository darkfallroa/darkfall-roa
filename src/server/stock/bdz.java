// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class bdz
extends axw {
    public final gmv clY;
    public final int clZ;
    public final int cma;

    public bdz(gmv gmv2, int n2) {
        assert (gmv2 != null);
        assert (n2 > 160);
        this.clY = gmv2;
        this.clZ = nc.k(n2, 2);
        this.cma = n2;
    }

    @Override
    public final gct Gf() {
        return this.clY;
    }

    @Override
    public final void d(gct gct2) {
    }

    public final boolean equals(Object object) {
        if (object instanceof bdz) {
            bdz bdz2 = (bdz)object;
            if (!this.clY.getGUID().equals(bdz2.clY.getGUID())) {
                return false;
            }
            return this.cma == bdz2.cma;
        }
        return false;
    }

    public final String getAttributeName() {
        return nc.bg(this.cma);
    }

    @Override
    public final void E(List list) {
        lme lme2 = (lme)this.clY.wE(this.clZ);
        lme lme3 = (lme)this.clY.wE(this.cma);
        assert (lme2 != null);
        assert (lme3 != null);
        adn adn2 = new adn();
        adn2.tj = this.cma;
        adn2.aGI = 8;
        adn2.akd = ((efr)lme2.cnq()).OX();
        adn2.ake = ((efr)lme3.cnq()).OX();
        list.add(adn2);
    }

    @Override
    public final void b(int n2, List list) {
        lme lme2 = (lme)this.clY.wE(this.clZ);
        lme lme3 = (lme)this.clY.wE(this.cma);
        assert (lme2 != null);
        assert (lme3 != null);
        boolean bl2 = false;
        if (lme2.ur(8) > this.bor) {
            bl2 = true;
        } else if (lme3.ur(8) > this.bor) {
            bl2 = true;
        }
        if (bl2) {
            adn adn2 = new adn();
            adn2.tj = this.cma;
            adn2.aGI = 8;
            adn2.akd = ((efr)lme2.cnq()).OX();
            adn2.ake = ((efr)lme3.cnq()).OX();
            list.add(adn2);
            this.bor = n2;
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFStateObjectLinkToAttribute: SO=");
        stringBuilder.append(this.clY.getGUID());
        stringBuilder.append(" Attribute='");
        stringBuilder.append(this.getAttributeName());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

