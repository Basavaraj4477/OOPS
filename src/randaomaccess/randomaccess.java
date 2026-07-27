package randaomaccess;

import java.io.FileNotFoundException;
import java.io.RandomAccessFile;
import java.net.SocketOption;
import java.util.RandomAccess;

public class randomaccess {
    public static void main(String[] arffg) throws Exception{
//ABCdEFGHIJKLMNO
            RandomAccessFile rac = new RandomAccessFile("C:\\Users\\User\\Desktop\\Student\\basava.txt", "rw");
        System.out.println( (char)rac.read());
        System.out.println( (char)rac.read());
        System.out.println( (char)rac.read());
        rac.write('d');
        System.out.println( (char)rac.read());
        rac.skipBytes(3);
        System.out.println( (char)rac.read());
        rac.seek(3);
        System.out.println( (char)rac.read());
        System.out.println( rac.getFilePointer());
        rac.seek(rac.getFilePointer()+3);
        System.out.println( (char)rac.read());
    }
}
