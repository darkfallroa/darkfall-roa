import dfhost.appearance.PremiumSkins;


public final class DfPremiumSkins {
    static boolean command(beo body,String action,String argument)throws Exception{
        if(DfGankSkins.command(body,action,argument))return true;
        if(!action.equals("skinlist")&&!action.equals("skin")&&!action.equals("skinoff"))return false;
        PremiumSkins store=PremiumSkins.instance();store.refresh();
        int character=body.Kw().getGUID().getObjectSpaceGUID();
        if(action.equals("skin")||action.equals("skinoff"))store.select(character,Integer.parseInt(argument),action.equals("skin"));
        StringBuilder active=new StringBuilder();for(int id:store.active(character)){if(active.length()>0)active.append(',');active.append(id);}
        DfFigurinePlacement.say(body,"[skin-ui] active|"+active);
        if(action.equals("skinlist"))for(PremiumSkins.Entry e:store.entries()){
            StringBuilder types=new StringBuilder();for(int type:e.types){if(types.length()>0)types.append(',');types.append(type);}
            String line=e.id+"\t"+e.name+"\t"+e.resource+"\t"+e.tier+"\t"+e.model+"\t"+e.icon+"\t"+e.layer+"\t"+types;
            DfFigurinePlacement.say(body,"[skin-ui] row|"+java.util.Base64.getUrlEncoder().withoutPadding().encodeToString(line.getBytes(java.nio.charset.StandardCharsets.UTF_8)));
        }
        DfFigurinePlacement.say(body,"[skin-ui] ready");return true;
    }
}
