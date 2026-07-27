package typecast;

public class deno {
    /* type casting the process of converting the one data type to another data type is called as the type casting.
    type casting is of two types they are premitive type casting and non premitive type casting.
    premetive type casting consisting of two types and they are wideining andnarrowowing;
    widing smaller data type to bigger datatype
    byte>short>int>long>float>double
    ex char to int and  int to float etc
    narrowing converting large data type to smaller datatype
    ex float to int we need to do it explicitly..
non preemitive type casting there are two types sthey are upcasting and down casting
     */
    public static void main(String[] args){
        char c='a';
        int v=c;
        System.out.println(v);
        int i=89;
        float f=i;
        System.out.println(f);
        byte o=99;
        int a=o;
        System.out.println(a);
        
    }
}
