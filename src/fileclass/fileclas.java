package fileclass;

import java.io.File;

public class fileclas {
    public static void main(String[] args) throws Exception{
        File f=new File("C:\\Users\\User\\Desktop\\Student\\fileclasss.txt");
        System.out.println(f.isDirectory());
        File list[]=f.listFiles();
        for(File x:list){
            System.out.println(x.getName()+" ");
            System.out.println(x.getParent()+" ");
        }
    }
}
