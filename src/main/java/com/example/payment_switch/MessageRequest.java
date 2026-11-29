import org.jpos.iso.ISOException;
import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOUtil;
import org.jpos.iso.packager.GenericPackager;
import java.io.InputStream;


public class MessageRequest {
    public static void main(String[] args) {
        try {
            // 1. Load the packager from the XML file
            InputStream is = MessageRequest.class.getResourceAsStream("/packager.xml");
            GenericPackager packager = new GenericPackager(is);

            // 2. Create the message
            ISOMsg msg = new ISOMsg();
            msg.setPackager(packager);

            // 3. Set the fields based on our requirements
            msg.setMTI("0100");
            msg.set(2, "4111111111111111"); // Card Number
            msg.set(3, "000000");           // Purchase
            msg.set(4, "000000005000");     // $50.00 (in minor units, 12 digits)
            msg.set(7, "1129231500");       // Nov 29, 23:15:00
            msg.set(11, "123456");          // STAN
            msg.set(41, "TERM0001");        // Terminal ID
            msg.set(49, "840");             // USD

            // 4. Pack the message
            byte[] packed = msg.pack();

            // 5. Print it
            System.out.println("Packed Message (Hex): " + ISOUtil.hexString(packed));
            System.out.println("Packed Message (String representation): " + new String(packed));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}