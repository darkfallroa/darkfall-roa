import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.Base64;
import java.util.function.ToDoubleFunction;
import java.util.function.Function;


public final class ProgressionRequirements {
    public static boolean met(String expression,ToDoubleFunction<String> skills,ToDoubleFunction<String> attributes){
        if(expression.isEmpty())return true;
        ArrayDeque<Boolean> stack=new ArrayDeque<>();
        for(String token:expression.split(";")){
            String[] f=token.split(",",-1);
            if(f[0].equals("S")||f[0].equals("T")){
                String name=decode(f[1]);double required=Double.parseDouble(f[2]);
                stack.push((f[0].equals("S")?skills:attributes).applyAsDouble(name)+.0001>=required);
            }else{
                boolean all=f[0].equals("A"),result=all;int count=Integer.parseInt(f[1]);
                if(!all&&!f[0].equals("O")||count<1||stack.size()<count)throw new IllegalArgumentException("Invalid training rule");
                for(int i=0;i<count;i++){boolean next=stack.pop();result=all?result&&next:result||next;}
                stack.push(result);
            }
        }
        if(stack.size()!=1)throw new IllegalArgumentException("Invalid training rule");
        return stack.pop();
    }
    public static String describe(String expression){
        return describe(expression,name->name.replaceFirst("^s_",""));
    }
    public static String describe(String expression,Function<String,String> display){
        if(expression.isEmpty())return "No school or weapon prerequisites";
        ArrayDeque<String> stack=new ArrayDeque<>();
        for(String token:expression.split(";")){
            String[] f=token.split(",",-1);
            if(f[0].equals("S")||f[0].equals("T"))stack.push(display.apply(decode(f[1]))+" "+format(Double.parseDouble(f[2])));
            else{
                int count=Integer.parseInt(f[1]);String[] parts=new String[count];
                for(int i=count-1;i>=0;i--)parts[i]=stack.pop();
                stack.push("("+String.join(f[0].equals("A")?" and ":" or ",parts)+")");
            }
        }
        return stack.pop();
    }
    private static String format(double n){return n==(long)n?Long.toString((long)n):Double.toString(n);}
    private static String decode(String name){return new String(Base64.getUrlDecoder().decode(name),StandardCharsets.UTF_8);}
    private ProgressionRequirements(){}
}
