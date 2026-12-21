
public final class DfRoa64Items {
    public static boolean protectedTool(int type){return "roa64".equals(System.getProperty("dfhost.clientProfile")) && type>=100372 && type<=100375;}
    public static boolean disabledHomestead(String name){return "roa64".equals(System.getProperty("dfhost.clientProfile")) && name!=null && name.toLowerCase(java.util.Locale.ROOT).contains("homestead");}
    public static ayz onUse(yr function,ayz request){
        if(!(request instanceof ghu) || request.SourceObjectGUID==null || !request.SourceObjectGUID.equalsObjectSpace(function.GUID))return request;
        kof source=function.MessageDelegator.br(request.SourceObjectGUID);if(!(source instanceof beo))return request;
        beo body=(beo)source;gxu inv=DfLootBoxes.inventory(body);buk item=inv==null?null:inv.e(((ghu)request).hoB);
        if(item!=null&&DfTalismans.sealed(item.br())){
            boolean success=DfTalismans.identify(body,inv,item);
            if(request.Cq())DfTesterToken.reply(function,request,success);
            return null;
        }
        if(item==null || !disabledHomestead(hsj.bvJ().getName(item.br())))return request;
        DfFigurinePlacement.say(body,"Homesteads are disabled on this server. The item was not consumed.");if(request.Cq())DfTesterToken.reply(function,request,false);return null;
    }
    private DfRoa64Items(){}
}
