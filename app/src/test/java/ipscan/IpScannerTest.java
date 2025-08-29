package ipscan;

import org.junit.Test;
import static org.junit.Assert.*;

public class IpScannerTest {
    @Test public void appHasAGreeting() {
        assertNotNull("scan testing", IpScanner.scanRange("10.20.100.", 1, 254, 1000));
    }
}
