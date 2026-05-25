package LoginTest;

import com.mycompany.chatapppart2.Message;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {

    @Test
    public void testMessageLengthSuccess() {

        Message msg = new Message(
                "+27718693002",
                "Hi Mike can you join us for dinner tonight?"
        );

        assertEquals(
                "Message ready to send",
                msg.checkMessageLength()
        );
    }

    @Test
    public void testRecipientNumberSuccess() {

        Message msg = new Message(
                "+27718693002",
                "Hello"
        );

        assertEquals(
                "Cellphone number successfully captured",
                msg.checkRecipientCell()
        );
    }

    @Test
    public void testRecipientNumberFail() {

        Message msg = new Message(
                "08575975889",
                "Hello"
        );

        assertEquals(
                "Cellphone number is not correctly formatted or doesnt contain an international code. please correct the number and try again.",
                msg.checkRecipientCell()
        );
    }

    @Test
    public void testMessageID() {

        Message msg = new Message(
                "+27718693002",
                "Hello"
        );

        assertTrue(msg.checkMessageID());
    }

    @Test
    public void testSendMessage() {

        Message msg = new Message(
                "+27718693002",
                "Hello"
        );

        assertEquals(
                "Message successfully sent",
                msg.sentMessage(1)
        );
    }
}