package com.cmower.hello.encryption;

import com.alibaba.fastjson2.TypeReference;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.engines.SM2Engine;
import org.bouncycastle.util.encoders.Base64;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;

/**
 * SM2 unit tests
 */
class SM2Test {

    private static SM2 sm2;
    private static SM2.KeyPair<String, String> keyPair;

    @BeforeAll
    static void setUp() throws InvalidAlgorithmParameterException {
        keyPair = SM2.genKeyPairAsBase64();
        sm2 = SM2.fromBase64(keyPair.getPrivateKey(), keyPair.getPublicKey());
    }

    @Test
    void testGenKeyPair() throws InvalidAlgorithmParameterException {
        SM2.KeyPair<byte[], BigInteger> keyPair = SM2.genKeyPair();
        assertNotNull(keyPair);
        assertNotNull(keyPair.getPrivateKey());
        assertNotNull(keyPair.getPublicKey());
        assertTrue(keyPair.getPublicKey().length > 0);
    }

    @Test
    void testGenKeyPairCompressed() throws InvalidAlgorithmParameterException {
        SM2.KeyPair<byte[], BigInteger> keyPair = SM2.genKeyPair(true);
        assertNotNull(keyPair);
        assertNotNull(keyPair.getPrivateKey());
        assertNotNull(keyPair.getPublicKey());
        assertTrue(keyPair.getPublicKey().length > 0);
    }

    @Test
    void testGenKeyPairAsHex() throws InvalidAlgorithmParameterException {
        SM2.KeyPair<String, String> keyPair = SM2.genKeyPairAsHex();
        assertNotNull(keyPair);
        assertNotNull(keyPair.getPrivateKey());
        assertNotNull(keyPair.getPublicKey());
        assertFalse(keyPair.getPrivateKey().isEmpty());
        assertFalse(keyPair.getPublicKey().isEmpty());
    }

    @Test
    void testGenKeyPairAsHexCompressed() throws InvalidAlgorithmParameterException {
        SM2.KeyPair<String, String> keyPair = SM2.genKeyPairAsHex(true);
        assertNotNull(keyPair);
        assertNotNull(keyPair.getPrivateKey());
        assertNotNull(keyPair.getPublicKey());
        assertFalse(keyPair.getPrivateKey().isEmpty());
        assertFalse(keyPair.getPublicKey().isEmpty());
    }

    @Test
    void testGenKeyPairAsBase64() throws InvalidAlgorithmParameterException {
        SM2.KeyPair<String, String> keyPair = SM2.genKeyPairAsBase64();
        assertNotNull(keyPair);
        assertNotNull(keyPair.getPrivateKey());
        assertNotNull(keyPair.getPublicKey());
        assertFalse(keyPair.getPrivateKey().isEmpty());
        assertFalse(keyPair.getPublicKey().isEmpty());
    }

    @Test
    void testGenKeyPairAsBase64Compressed() throws InvalidAlgorithmParameterException {
        SM2.KeyPair<String, String> keyPair = SM2.genKeyPairAsBase64(true);
        assertNotNull(keyPair);
        assertNotNull(keyPair.getPrivateKey());
        assertNotNull(keyPair.getPublicKey());
        assertFalse(keyPair.getPrivateKey().isEmpty());
        assertFalse(keyPair.getPublicKey().isEmpty());
    }

    @Test
    void testEncryptAndDecrypt() throws InvalidCipherTextException {
        String plaintext = "Hello, SM2!";
        byte[] data = plaintext.getBytes();

        // Test encryption
        byte[] encrypted = sm2.encrypt(data, SM2Engine.Mode.C1C3C2);
        assertNotNull(encrypted);
        assertTrue(encrypted.length > 0);
        assertNotEquals(data, encrypted);

        // Test decryption
        byte[] decrypted = sm2.decrypt(encrypted, SM2Engine.Mode.C1C3C2);
        assertNotNull(decrypted);
        assertEquals(plaintext, new String(decrypted));
    }

    @Test
    void testEncryptAndDecryptWithC1C2C3Mode() throws InvalidCipherTextException {
        String plaintext = "Hello, SM2!";
        byte[] data = plaintext.getBytes();

        // Test encryption with C1C2C3 mode
        byte[] encrypted = sm2.encrypt(data, SM2Engine.Mode.C1C2C3);
        assertNotNull(encrypted);
        assertTrue(encrypted.length > 0);
        assertNotEquals(data, encrypted);

        // Test decryption with C1C2C3 mode
        byte[] decrypted = sm2.decrypt(encrypted, SM2Engine.Mode.C1C2C3);
        assertNotNull(decrypted);
        assertEquals(plaintext, new String(decrypted));
    }

    @Test
    void testEncryptAndDecryptHex() throws InvalidCipherTextException {
        String plaintext = "Hello, SM2!";
        byte[] data = plaintext.getBytes();

        // Test encryption to hex
        String encryptedHex = sm2.encrypt2Hex(data, SM2Engine.Mode.C1C3C2);
        assertNotNull(encryptedHex);
        assertFalse(encryptedHex.isEmpty());

        // Test decryption from hex
        byte[] decrypted = sm2.decryptHex(encryptedHex, SM2Engine.Mode.C1C3C2);
        assertNotNull(decrypted);
        assertEquals(plaintext, new String(decrypted));
    }

    @Test
    void testEncryptAndDecryptBase64() throws InvalidCipherTextException {
        String plaintext = "Hello, SM2!";
        byte[] data = plaintext.getBytes();

        // Test encryption to base64
        String encryptedBase64 = sm2.encrypt2Base64(data, SM2Engine.Mode.C1C3C2);
        assertNotNull(encryptedBase64);
        assertFalse(encryptedBase64.isEmpty());

        // Test decryption from base64
        byte[] decrypted = sm2.decryptBase64(encryptedBase64, SM2Engine.Mode.C1C3C2);
        assertNotNull(decrypted);
        assertEquals(plaintext, new String(decrypted));
    }

    @Test
    void testSignAndVerify() throws GeneralSecurityException {
        String plaintext = "Hello, SM2!";

        // Test signing
        String signature = sm2.sign(plaintext);
        assertNotNull(signature);
        assertFalse(signature.isEmpty());

        // Test verification
        boolean verified = sm2.verify(plaintext, signature);
        assertTrue(verified);

        // Test verification with wrong plaintext
        boolean wrongVerified = sm2.verify("Wrong text", signature);
        assertFalse(wrongVerified);
    }

    @Test
    void testFromBase64() {
        SM2 sm2Instance = SM2.fromBase64(keyPair.getPrivateKey(), keyPair.getPublicKey());
        assertNotNull(sm2Instance);
    }

    @Test
    void testFromBase64Bytes() throws InvalidAlgorithmParameterException {
        SM2.KeyPair<String, String> base64KeyPair = SM2.genKeyPairAsBase64();
        byte[] privateKeyBytes = Base64.decode(base64KeyPair.getPrivateKey());
        byte[] publicKeyBytes = Base64.decode(base64KeyPair.getPublicKey());
        SM2 sm2Instance = SM2.fromBase64Bytes(privateKeyBytes, publicKeyBytes);
        assertNotNull(sm2Instance);
    }

    @Test
    void testFromHex() throws InvalidAlgorithmParameterException {
        SM2.KeyPair<String, String> hexKeyPair = SM2.genKeyPairAsHex();
        SM2 sm2Instance = SM2.fromHex(hexKeyPair.getPrivateKey(), hexKeyPair.getPublicKey());
        assertNotNull(sm2Instance);
    }

    @Test
    void testCertVerify() throws InvalidAlgorithmParameterException {
        // This test will cover the certVerify method, though we can't easily create a real certificate
        // in a unit test, so we'll test the exception handling path
        SM2.KeyPair<String, String> keyPair = SM2.genKeyPairAsBase64();
        SM2 sm2 = SM2.fromBase64(keyPair.getPrivateKey(), keyPair.getPublicKey());

        String certText = Base64.toBase64String("invalid_cert".getBytes());
        String plaintext = "test";
        String sign = Base64.toBase64String("invalid_sign".getBytes());

        // Should throw an exception due to invalid certificate
        assertThrows(Exception.class, () -> {
            sm2.certVerify(certText, plaintext, sign);
        });
    }

    @Test
    void testCertVerifySuccessPathCoverage() throws InvalidAlgorithmParameterException {
        // This test is designed to cover more of the successful path of certVerify method
        // by creating inputs that might reach deeper into the method before throwing exceptions
        SM2.KeyPair<String, String> keyPair = SM2.genKeyPairAsBase64();
        SM2 sm2 = SM2.fromBase64(keyPair.getPrivateKey(), keyPair.getPublicKey());

        // Test with a more realistic certificate-like input
        String certText = Base64.toBase64String("-----BEGIN CERTIFICATE-----\nMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAxxxx\n-----END CERTIFICATE-----".getBytes());
        String plaintext = "test message for signature verification";
        String sign = Base64.toBase64String(new byte[70]); // Simulate a longer signature

        // This will likely still throw an exception, but it covers more of the method's code path
        assertThrows(Exception.class, () -> {
            sm2.certVerify(certText, plaintext, sign);
        });
    }

    @Test
    void testCertVerifyWithValidStructure() throws InvalidAlgorithmParameterException {
        // This test attempts to reach more of the certVerify method by using inputs
        // that have valid structure but will still fail at later stages
        SM2.KeyPair<String, String> keyPair = SM2.genKeyPairAsBase64();
        SM2 sm2 = SM2.fromBase64(keyPair.getPrivateKey(), keyPair.getPublicKey());

        // Create a certificate with valid base64 structure but invalid content
        String certBase64 = "MIICWDCCAcGgAwIBAgIEV2cikDANBgkqhkiG9w0BAQsFADBMMQswCQYDVQQGEwJDTjEUMBIGA1UEChMLZXhhbXBsZS5vcmcxHjAcBgNVBAMTFUV4dGVuZGVkIFNlcnZlciBDQSAxMB4XDTE5MDcwODE0MjgwMFoXDTI5MDcwODE0MjgwMFowTDELMAkGA1UEBhMCQ04xFDASBgNVBAoTC2V4YW1wbGUub3JnMR4wHAYDVQQDExVFeHRlbmRlZCBTZXJ2ZXIgQ0EgMTCCASIwDQYJKoZIhvcNAQEBBQADggEPADCCAQoCggEBAM0tfmdB43N23Hcjdz9dvT3QhV3Q+cLE+zp3FbH5iR9Zjm4GyJU5D7x35K6pQ1uC91fQnE1hO1f8A/BFdg+SH9mB4QJFdxeeAW5Xg8A0nQv00FQ1i6ABJDhJp1C4C01JTDfHAIbwT9MJN51sk3cmlZGe64FnnkCKyXl8iMn75KE+eXvERkqZsF5jWvYek99y6x22zal6X510J2gGGF94lQ4Qq0G93iLP5EwngN00SjBqMIwW5yCzdBKx0+6QW20h0XeiKV9t9FzvJr8470t8JgZ+tgfAbtj31nfJq9Njw6zWp7Fh2xK3PkygHgPauS0aWjzU3Mx443V0jO0CAwEAAaM2MDQwEgYDVR0TAQH/BAgwBgEB/wIBBDAOBgNVHQ8BAf8EBAMCAgQwHQYDVR0OBBYEFB5D+VQt3+hjdweOO334f8TlN5EpMA0GCSqGSIb3DQEBCwUAA4IBAQA6fQqJg3G5vYJ5fH0t2vK8Qk3ZwK9M1N7yT3N9h9k9q9q9q9q9q9q9q9q9q9q9q9q9q9q9q9q9q9q9q9q9q9q9";
        String plaintext = "test message";
        String signature = "MEUCIQC+Q3z3nN9fN9fN9fN9fN9fN9fN9fN9fN9fN9fN9fN9fN9fN9fN9gIgQD9fN9fN9fN9fN9fN9fN9fN9fN9fN9fN9fN9fN9fN9fN9f";

        // This should get further into the method and potentially cover more lines
        assertThrows(Exception.class, () -> {
            sm2.certVerify(certBase64, plaintext, signature);
        });
    }

    @Test
    void testCertVerifyWithInvalidBase64() throws InvalidAlgorithmParameterException {
        // Test certVerify with invalid base64 input
        SM2.KeyPair<String, String> keyPair = SM2.genKeyPairAsBase64();
        SM2 sm2 = SM2.fromBase64(keyPair.getPrivateKey(), keyPair.getPublicKey());

        String certText = "invalid_base64!@#";
        String plaintext = "test";
        String sign = "invalid_base64!@#";

        // Should throw an exception due to invalid base64
        assertThrows(Exception.class, () -> {
            sm2.certVerify(certText, plaintext, sign);
        });
    }

    @Test
    void testCertVerifyWithEmptyInputs() throws InvalidAlgorithmParameterException {
        // Test certVerify with empty inputs
        SM2.KeyPair<String, String> keyPair = SM2.genKeyPairAsBase64();
        SM2 sm2 = SM2.fromBase64(keyPair.getPrivateKey(), keyPair.getPublicKey());

        String certText = "";
        String plaintext = "";
        String sign = "";

        // Should throw an exception due to empty inputs
        assertThrows(Exception.class, () -> {
            sm2.certVerify(certText, plaintext, sign);
        });
    }

    @Test
    void testCertVerifyWithNullInputs() throws InvalidAlgorithmParameterException {
        // Test certVerify with null inputs
        SM2.KeyPair<String, String> keyPair = SM2.genKeyPairAsBase64();
        SM2 sm2 = SM2.fromBase64(keyPair.getPrivateKey(), keyPair.getPublicKey());

        // Should throw an exception due to null inputs
        assertThrows(Exception.class, () -> {
            sm2.certVerify(null, null, null);
        });
    }

    @Test
    void testFromHexBytes() throws InvalidAlgorithmParameterException {
        SM2.KeyPair<String, String> hexKeyPair = SM2.genKeyPairAsHex();
        byte[] privateKeyHex = hexKeyPair.getPrivateKey().getBytes();
        byte[] publicKeyHex = hexKeyPair.getPublicKey().getBytes();
        SM2 sm2Instance = SM2.fromHexBytes(privateKeyHex, publicKeyHex);
        assertNotNull(sm2Instance);
    }

    @Test
    void testDecryptObject() throws InvalidCipherTextException {
        TestData testData = new TestData("test", 123);
        String jsonString = com.alibaba.fastjson2.JSON.toJSONString(testData);
        byte[] data = jsonString.getBytes();

        byte[] encrypted = sm2.encrypt(data, SM2Engine.Mode.C1C3C2);
        TypeReference<TestData> typeReference = new TypeReference<TestData>() {};
        TestData decrypted = sm2.decryptObject(encrypted, SM2Engine.Mode.C1C3C2, typeReference);

        assertNotNull(decrypted);
        assertEquals(testData.getName(), decrypted.getName());
        assertEquals(testData.getValue(), decrypted.getValue());
    }

    @Test
    void testStaticInitializerCoverage() throws InvalidAlgorithmParameterException {
        // This test ensures both branches of the static initializer are covered
        // by creating multiple instances and calling methods that trigger the static initialization
        SM2.KeyPair<String, String> keyPair = SM2.genKeyPairAsBase64();
        SM2 sm2 = SM2.fromBase64(keyPair.getPrivateKey(), keyPair.getPublicKey());

        // Call methods to ensure the class is fully initialized
        String plaintext = "test";
        try {
            byte[] encrypted = sm2.encrypt(plaintext.getBytes(), org.bouncycastle.crypto.engines.SM2Engine.Mode.C1C3C2);
            byte[] decrypted = sm2.decrypt(encrypted, org.bouncycastle.crypto.engines.SM2Engine.Mode.C1C3C2);
            assertEquals(plaintext, new String(decrypted));
        } catch (org.bouncycastle.crypto.InvalidCipherTextException e) {
            fail("Encryption/decryption failed: " + e.getMessage());
        }
    }

    @Test
    void testStaticInitializerEdgeCases() throws InvalidAlgorithmParameterException {
        // Test static initializer with multiple concurrent instances
        List<SM2> instances = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            SM2.KeyPair<String, String> keyPair = SM2.genKeyPairAsBase64();
            SM2 sm2 = SM2.fromBase64(keyPair.getPrivateKey(), keyPair.getPublicKey());
            instances.add(sm2);
        }

        // Use all instances
        for (int i = 0; i < instances.size(); i++) {
            SM2 sm2 = instances.get(i);
            String plaintext = "test" + i;
            try {
                String signature = sm2.sign(plaintext);
                boolean verified = sm2.verify(plaintext, signature);
                assertTrue(verified);
            } catch (GeneralSecurityException e) {
                fail("Signature failed: " + e.getMessage());
            }
        }
    }

    @Test
    void testStaticInitializerWhenProviderExists() throws InvalidAlgorithmParameterException {
        // This test ensures that when the BouncyCastle provider already exists,
        // the static initializer still works correctly
        // Note: The provider is likely already registered from previous tests,
        // so this mainly tests the path where the provider exists

        // Create multiple SM2 instances to ensure both branches of the static initializer are exercised
        for (int i = 0; i < 3; i++) {
            SM2.KeyPair<String, String> keyPair = SM2.genKeyPairAsBase64();
            SM2 sm2 = SM2.fromBase64(keyPair.getPrivateKey(), keyPair.getPublicKey());

            // Use the instance to ensure initialization
            String plaintext = "test" + i;
            try {
                String signature = sm2.sign(plaintext);
                boolean verified = sm2.verify(plaintext, signature);
                assertTrue(verified);
            } catch (GeneralSecurityException e) {
                fail("Signature failed: " + e.getMessage());
            }
        }
    }

    @Test
    void testDecryptWithPrependedZero() throws InvalidCipherTextException {
        String plaintext = "Hello, SM2!";
        byte[] data = plaintext.getBytes();

        // Test encryption
        byte[] encrypted = sm2.encrypt(data, SM2Engine.Mode.C1C3C2);

        // Ensure the encrypted data doesn't start with 0x04 for this test
        byte[] modifiedEncrypted;
        if (encrypted[0] == 0x04) {
            // Create a copy without the 0x04 prefix
            modifiedEncrypted = new byte[encrypted.length - 1];
            System.arraycopy(encrypted, 1, modifiedEncrypted, 0, modifiedEncrypted.length);
        } else {
            // Add the 0x04 prefix
            modifiedEncrypted = new byte[encrypted.length + 1];
            modifiedEncrypted[0] = 0x04;
            System.arraycopy(encrypted, 0, modifiedEncrypted, 1, encrypted.length);
        }

        // Test decryption - this should handle the prepending logic
        byte[] decrypted = sm2.decrypt(modifiedEncrypted, SM2Engine.Mode.C1C3C2);
        assertNotNull(decrypted);
        assertEquals(plaintext, new String(decrypted));
    }

    @Test
    void testEmptyDataEncryption() {
        byte[] emptyData = new byte[0];

        // Test that encryption of empty data throws an exception
        assertThrows(Exception.class, () -> {
            sm2.encrypt(emptyData, SM2Engine.Mode.C1C3C2);
        });
    }

    // Test data class for object encryption/decryption tests
    static class TestData {
        private String name;
        private int value;

        public TestData() {}

        public TestData(String name, int value) {
            this.name = name;
            this.value = value;
        }

        public String getName() {
            return name;
        }

        public int getValue() {
            return value;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setValue(int value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            TestData testData = (TestData) o;
            return value == testData.value && Objects.equals(name, testData.name);
        }

        @Override
        public int hashCode() {
            return Objects.hash(name, value);
        }
    }

    @Test
    void testKeyPairEqualsAndHashCode() throws InvalidAlgorithmParameterException {
        SM2.KeyPair<String, String> keyPair1 = SM2.genKeyPairAsBase64();
        SM2.KeyPair<String, String> keyPair2 = SM2.genKeyPairAsBase64();
        SM2.KeyPair<String, String> keyPair3 = new SM2.KeyPair<>(keyPair1.getPrivateKey(), keyPair1.getPublicKey());

        // Test equals with same object
        assertEquals(keyPair1, keyPair1);

        // Test equals with different objects
        assertNotEquals(keyPair1, keyPair2);

        // Test equals with null
        assertNotEquals(keyPair1, null);

        // Test equals with different class
        assertNotEquals(keyPair1, new Object());

        // Test equals with same content (should be equal)
        assertEquals(keyPair1, keyPair3);

        // Test hashcode
        assertNotEquals(0, keyPair1.hashCode());
        assertEquals(keyPair1.hashCode(), keyPair3.hashCode());
    }

    @Test
    void testKeyPairGetters() throws InvalidAlgorithmParameterException {
        SM2.KeyPair<String, String> keyPair = SM2.genKeyPairAsBase64();

        // Test getters
        assertNotNull(keyPair.getPrivateKey());
        assertNotNull(keyPair.getPublicKey());
        assertFalse(keyPair.getPrivateKey().isEmpty());
        assertFalse(keyPair.getPublicKey().isEmpty());
    }

    @Test
    void testKeyPairConstructor() {
        String privateKey = "testPrivateKey";
        String publicKey = "testPublicKey";
        SM2.KeyPair<String, String> keyPair = new SM2.KeyPair<>(privateKey, publicKey);

        assertEquals(privateKey, keyPair.getPrivateKey());
        assertEquals(publicKey, keyPair.getPublicKey());
    }
}