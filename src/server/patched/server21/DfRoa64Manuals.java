
public final class DfRoa64Manuals {
    static float gain(float level){
        if(!Float.isFinite(level)||level<1||level>=100)return 0;
        float result=(100-level)/80.0f;
        if(level>75)result+=.025f;
        return Math.min(100-level,result);
    }
    public static boolean handle(ckq function,int operation,ayz raw){
        if(!"roa64".equals(System.getProperty("dfhost.clientProfile")))return false;
        if(!(raw instanceof gfz)){if(raw!=null&&raw.Cq())function.a(raw,false);function.aAC();return true;}
        gfz request=(gfz)raw;boolean success=false;
        kof target=request.TargetObjectGUID==null?null:function.MessageDelegator.br(request.TargetObjectGUID);
        if(target instanceof beo){
            beo body=(beo)target;
            if(body.getGUID().equals(request.SourceObjectGUID)&&body.iH()!=null&&body.iH().LI()!=null&&body.iH().LI().isAlive()
                    &&body.eR()!=null&&body.eR().rK() instanceof gxu&&body.aty()!=null){
                gxu inventory=(gxu)body.eR().rK();
                buk book=request.hjw==null?null:inventory.e(request.hjw);
                kor skill=request.hjx<=0?null:body.aty().jm(request.hjx);
                if(book==null||book.jv(10384)!=request.hjx||request.hjx<=0){
                    DfFigurinePlacement.say(body,"This book has no valid skill binding.");
                }else if(skill==null){
                    DfFigurinePlacement.say(body,"Train this skill before using its book.");
                }else if(!(skill instanceof aml)&&!(skill instanceof fgx)){
                    DfFigurinePlacement.say(body,"This skill cannot gain levels from a book.");
                }else if(gain(skill.NM())<=0){
                    DfFigurinePlacement.say(body,"This skill is already at its maximum level.");
                }else if(book.eo()>0&&inventory.ccX().ix(book.getGUID())){
                    float amount=gain(skill.NM());
                    boolean removed=book.zu()?inventory.A(book.getGUID(),1):book.eo()==1&&inventory.it(book.getGUID());
                    if(removed){
                        if(skill instanceof aml)((aml)skill).bs(amount);else ((fgx)skill).bs(amount);
                        DfFigurinePlacement.say(body,skill.cdz()+" increased by "+String.format(java.util.Locale.ROOT,"%.2f",amount)+".");
                        success=true;
                    }
                }
            }
        }
        if(raw.Cq())function.a(raw,success);function.aAC();return true;
    }
    private DfRoa64Manuals(){}
}
