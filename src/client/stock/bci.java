// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerAttackInfo$ValidTargets;
import spenefett.gamelogic.framework.object.physicalobject.guardtowers.SFGuardTowerKOSPolicy;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public interface bci {
    public boolean aag(Set var1);

    public boolean aah(Set var1);

    public boolean aai(Set var1);

    public boolean aae(Set var1);

    public void afx(boolean var1);

    public boolean aja(SFGUID var1);

    public boolean ajb(SFGUID var1);

    public boolean ajc(SFGUID var1);

    public boolean aiy(SFGUID var1);

    public void cra();

    public void crb();

    public void crc();

    public void cqi();

    public void cqj();

    public void cqk();

    public void cql();

    public SFGUID auz();

    public SFVector3 getPosition();

    public float getRadius();

    public boolean cqn();

    public boolean cqo();

    public boolean cqp();

    public boolean ajd(SFGUID var1);

    public boolean aje(SFGUID var1);

    public boolean ajf(SFGUID var1);

    public boolean aiz(SFGUID var1);

    public void afv(boolean var1);

    public void ahp(SFGUID var1);

    public void afw(boolean var1);

    public void aaa(SFGuardTowerKOSPolicy var1);

    public void aaa(SFAIGuardTowerAttackInfo$ValidTargets var1);

    public void aab(SFAIGuardTowerAttackInfo$ValidTargets var1);

    public void ack(float var1, float var2);
}

