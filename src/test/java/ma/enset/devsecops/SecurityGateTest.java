package ma.enset.devsecops;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.fail;

class SecurityGateTest {
    @Test
    void deliberatelyFailsToVerifyBranchProtection() {
        fail("Intentional test failure to verify the required ci-tests check");
    }
}
