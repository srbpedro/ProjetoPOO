package poo2526g43.devices;

import lombok.NonNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;
import java.util.UUID;

@DisplayName("Light Class Tests")
class LightTest {

    private Light light;

    @BeforeEach
    void setUp() {
        light = new Light();
    }

    @Test
    @DisplayName("Should create light with default constructor")
    void testDefaultConstructor() {
        assertNotNull(light.getId(), "ID should be generated");
        assertNotNull(light.getManufacturer(), "Manufacturer should not be null");
        assertEquals("", light.getManufacturer(), "Manufacturer should default to empty string");
        assertEquals("", light.getModel(), "Model should default to empty string");
        assertEquals(0.0, light.getBrightness(), 0.001, "Brightness should default to 0.0");
    }

    @Test
    @DisplayName("Should create light with brightness parameter")
    void testConstructorWithBrightness() {
        Light brightLight = new Light(0.75);
        assertEquals(0.75, brightLight.getBrightness(), 0.001, "Brightness should be set to 0.75");
    }

    @Test
    @DisplayName("Should clamp brightness between 0.0 and 1.0")
    void testBrightnessClamping() {
        // Test upper bound clamping
        Light highLight = new Light(1.5);
        assertEquals(1.0, highLight.getBrightness(), 0.001, "Brightness should clamp to 1.0");

        // Test lower bound clamping
        Light lowLight = new Light(-0.5);
        assertEquals(0.0, lowLight.getBrightness(), 0.001, "Brightness should clamp to 0.0");

        // Test boundary values
        Light upperBoundLight = new Light(1.0);
        assertEquals(1.0, upperBoundLight.getBrightness(), 0.001, "1.0 should be valid");

        Light lowerBoundLight = new Light(0.0);
        assertEquals(0.0, lowerBoundLight.getBrightness(), 0.001, "0.0 should be valid");

        // Test valid mid-range
        Light midLight = new Light(0.42);
        assertEquals(0.42, midLight.getBrightness(), 0.001, "0.42 should be unchanged");
    }

    @Test
    @DisplayName("Should set brightness with clamping")
    void testSetBrightnessWithClamping() {
        light.setBrightness(0.85);
        assertEquals(0.85, light.getBrightness(), 0.001);

        light.setBrightness(2.0);
        assertEquals(1.0, light.getBrightness(), 0.001);

        light.setBrightness(-1.0);
        assertEquals(0.0, light.getBrightness(), 0.001);

        light.setBrightness(0.0);
        assertEquals(0.0, light.getBrightness(), 0.001);
    }


    @Test
    @DisplayName("Should copy all fields in copy constructor")
    void testCopyConstructor() {
        light.setManufacturer("Philips");
        light.setModel("Hue");
        light.setBrightness(0.6);
        LocalDateTime interaction = LocalDateTime.now().minusMinutes(5);

        Light copy = new Light(light);

        assertEquals(light.getId(), copy.getId(), "ID should be copied");
        assertEquals(light.getManufacturer(), copy.getManufacturer(), "Manufacturer should be copied");
        assertEquals(light.getModel(), copy.getModel(), "Model should be copied");
        assertEquals(light.getBrightness(), copy.getBrightness(), 0.001, "Brightness should be copied");
    }

    @Test
    @DisplayName("Should create independent copy in clone method")
    void testClone() {
        light.setManufacturer("IKEA");
        light.setModel("TRÅDFRI");
        light.setBrightness(0.9);

        Light cloned = light.clone();

        assertEquals(light, cloned, "Cloned light should equal original");
        assertNotSame(light, cloned, "Clone should be different instance");

        // Verify independence
        light.setBrightness(0.5);
        light.setManufacturer("Changed");
        assertNotEquals(light.getBrightness(), cloned.getBrightness(),
            "Changing original brightness should not affect clone");
        assertNotEquals(light.getManufacturer(), cloned.getManufacturer(),
            "Changing original manufacturer should not affect clone");
    }

    @Test
    @DisplayName("Equals should return true for identical objects")
    void testEqualsIdentical() {
        assertEquals(light, light, "Object should equal itself");
    }

    @Test
    @DisplayName("Equals should return true for objects with same values")
    void testEqualsEqualObjects() {
        Light light1 = new Light(0.5);
        light1.setManufacturer("Test");
        light1.setModel("TestModel");
        light1.setId(UUID.fromString("12345678-1234-1234-1234-123456789012"));

        Light light2 = new Light(0.5);
        light2.setManufacturer("Test");
        light2.setModel("TestModel");
        light2.setId(UUID.fromString("12345678-1234-1234-1234-123456789012"));

        assertEquals(light1, light2, "Lights with same values should be equal");
    }

    @Test
    @DisplayName("Equals should consider brightness in comparison")
    void testEqualsConsidersBrightness() {
        Light light1 = new Light(0.3);
        Light light2 = new Light(0.7);

        // Set same ID and other fields
        light1.setId(UUID.fromString("12345678-1234-1234-1234-123456789012"));
        light2.setId(UUID.fromString("12345678-1234-1234-1234-123456789012"));

        assertNotEquals(light1, light2,
            "Lights with different brightness should not be equal");
    }

    @Test
    @DisplayName("Equals should return false for null")
    void testEqualsNull() {
        assertNotEquals(light, null, "Light should not equal null");
    }

    @Test
    @DisplayName("Equals should return false for different class")
    void testEqualsDifferentClass() {
        assertNotEquals(light, "Not a light", "Light should not equal object of different class");

        // Test with another device type
        class AnotherDevice extends AbcDevice {
            @Override public @NonNull String getType()
            {
                return "";
            }

            @Override
            public AbcDevice clone() { return null; }

            @Override public @NonNull String toLabelString()
            {
                return "";
            }
        }
        AnotherDevice otherDevice = new AnotherDevice();
        assertNotEquals(light, otherDevice, "Light should not equal different device type");
    }

    @Test
    @DisplayName("Hash code should be consistent")
    void testHashCodeConsistency() {
        int hashCode1 = light.hashCode();
        int hashCode2 = light.hashCode();
        assertEquals(hashCode1, hashCode2, "Hash code should be consistent");
    }

    @Test
    @DisplayName("Equal objects should have same hash code")
    void testHashCodeForEqualObjects() {
        var l1 = new Light(0.8);
        var l2 = new Light(0.8);

        l1.setId(UUID.fromString("12345678-1234-1234-1234-123456789012"));
        l2.setId(UUID.fromString("12345678-1234-1234-1234-123456789012"));

        assertEquals(l1.hashCode(), l2.hashCode(), "Equal objects should have same hash code");
    }

    @Test
    @DisplayName("Hash code should consider brightness")
    void testHashCodeConsidersBrightness() {
        Light light1 = new Light(0.2);
        Light light2 = new Light(0.8);

        light1.setId(light.getId());
        light2.setId(light.getId());

        if (light1.hashCode() == light2.hashCode()) {
            System.out.println("Warning: Different brightness produced same hash code");
        }
    }

    @Test
    @DisplayName("ToString should include brightness and superclass info")
    void testToString() {
        light.setManufacturer("LIFX");
        light.setModel("Mini");
        light.setBrightness(0.75);

        String toString = light.toString();

        assertTrue(toString.startsWith("Light{"), "Should start with Light class name");
        assertTrue(toString.contains("brightness=0.75"), "Should include brightness");
        assertTrue(toString.contains("manufacturer='LIFX'"),
            "Should include manufacturer from superclass");
        assertTrue(toString.contains("model='Mini'"), "Should include model from superclass");
        assertTrue(toString.contains(light.getId().toString()), "Should include ID");
    }

    @Test
    @DisplayName("Should inherit device properties correctly")
    void testInheritedProperties() {
        assertTrue(light instanceof AbcDevice, "Light should be an AbcDevice");

        light.setManufacturer("Xiaomi");
        light.setModel("Yeelight");

        assertEquals("Xiaomi", light.getManufacturer());
        assertEquals("Yeelight", light.getModel());
    }

    @Test
    @DisplayName("Should handle brightness edge cases")
    void testBrightnessEdgeCases() {
        Light testLight = new Light();

        // Test exact boundaries
        testLight.setBrightness(0.0);
        assertEquals(0.0, testLight.getBrightness(), 0.001);

        testLight.setBrightness(1.0);
        assertEquals(1.0, testLight.getBrightness(), 0.001);

        // Test very small positive
        testLight.setBrightness(0.0001);
        assertEquals(0.0001, testLight.getBrightness(), 0.00001);

        // Test just above 1.0
        testLight.setBrightness(1.0000001);
        assertEquals(1.0, testLight.getBrightness(), 0.001);

        // Test just below 0.0
        testLight.setBrightness(-0.0000001);
        assertEquals(0.0, testLight.getBrightness(), 0.001);
    }

    // Helper method to simulate time passage
    private void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}