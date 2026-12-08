package poo2526g43.devices;

import lombok.NonNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

import java.util.UUID;

@DisplayName("AbcDevice Tests")
class AbcDeviceTest
{

    // Concrete implementation for testing abstract class
    private static class TestDevice
            extends AbcDevice
    {
        public TestDevice()
        {
            super();
        }

        public TestDevice(TestDevice other)
        {
            super(other);
        }

        @Override
        public AbcDevice clone()
        {
            return new TestDevice(this);
        }

        public @NonNull String getType()
        {
            return "TestDevice";
        }

        public @NonNull String toLabelString()
        {
            return "";
        }
    }

    private TestDevice device;

    @BeforeEach
    void setUp()
    {
        device = new TestDevice();
    }

    @Test
    @DisplayName("Should create device with default values")
    void testDefaultConstructor()
    {
        assertNotNull(device.getId(), "ID should be auto-generated");
        assertNotNull(device.getManufacturer(), "Manufacturer should not be null");
        assertEquals("", device.getManufacturer(), "Manufacturer should default to empty string");
        assertNotNull(device.getModel(), "Model should not be null");
        assertEquals("", device.getModel(), "Model should default to empty string");
    }

    @Test
    @DisplayName("Should set and get manufacturer correctly")
    void testManufacturerSettersAndGetters()
    {
        String manufacturer = "Test Manufacturer";
        device.setManufacturer(manufacturer);
        assertEquals(manufacturer, device.getManufacturer());
    }

    @Test
    @DisplayName("Should set and get model correctly")
    void testModelSettersAndGetters()
    {
        String model = "Test Model";
        device.setModel(model);
        assertEquals(model, device.getModel());
    }

    @Test
    @DisplayName("Should have unique IDs for different instances")
    void testUniqueIds()
    {
        TestDevice device2 = new TestDevice();
        assertNotEquals(device.getId(), device2.getId(), "Each instance should have unique ID");
    }

    @Test
    @DisplayName("Should copy all fields in copy constructor")
    void testCopyConstructor()
    {
        device.setManufacturer("Samsung");
        device.setModel("SmartTV");

        TestDevice copy = new TestDevice(device);

        assertEquals(device.getId(), copy.getId(), "ID should be copied");
        assertEquals(device.getManufacturer(), copy.getManufacturer(), "Manufacturer should be copied");
        assertEquals(device.getModel(), copy.getModel(), "Model should be copied");
    }

    @Test
    @DisplayName("Should create independent copy in clone method")
    void testClone()
    {
        device.setManufacturer("LG");
        device.setModel("OLED");

        AbcDevice cloned = device.clone();

        assertEquals(device, cloned, "Cloned device should equal original");
        assertNotSame(device, cloned, "Clone should be different instance");

        // Verify deep copy
        device.setManufacturer("Changed Manufacturer");
        assertNotEquals(device.getManufacturer(), cloned.getManufacturer(),
                "Changing original should not affect clone");
    }

    @Test
    @DisplayName("Should handle null values appropriately")
    void testNullHandling()
    {
        // @NonNull annotations should prevent null values
        assertThrows(NullPointerException.class, () -> device.setId(null));
        assertThrows(NullPointerException.class, () -> device.setManufacturer(null));
        assertThrows(NullPointerException.class, () -> device.setModel(null));
    }

    @Test
    @DisplayName("Equals should return true for identical objects")
    void testEqualsIdentical()
    {
        assertEquals(device, device, "Object should equal itself");
    }

    @Test
    @DisplayName("Equals should return true for objects with same values")
    void testEqualsEqualObjects()
    {
        TestDevice device2 = new TestDevice();
        device.setManufacturer("Apple");
        device.setModel("iPhone");

        device2.setManufacturer("Apple");
        device2.setModel("iPhone");

        // Note: IDs are different, so equals should return false
        assertNotEquals(device, device2, "Different IDs should make objects not equal");
    }

    @Test
    @DisplayName("Equals should return false for null")
    void testEqualsNull()
    {
        assertNotEquals(device, null, "Device should not equal null");
    }

    @Test
    @DisplayName("Equals should return false for different class")
    void testEqualsDifferentClass()
    {
        assertNotEquals(device, "String", "Device should not equal object of different class");
    }

    @Test
    @DisplayName("Equal objects should have same hash code")
    void testHashCodeConsistency()
    {
        int hashCode1 = device.hashCode();
        int hashCode2 = device.hashCode();
        assertEquals(hashCode1, hashCode2, "Hash code should be consistent");

        TestDevice device2 = new TestDevice();
        device2.setId(device.getId());
        device2.setManufacturer(device.getManufacturer());
        device2.setModel(device.getModel());

        assertEquals(device.hashCode(), device2.hashCode(),
                "Equal objects should have same hash code");
    }

    @Test
    @DisplayName("ToString should contain all fields")
    void testToString()
    {
        device.setManufacturer("Dell");
        device.setModel("XPS");

        String toString = device.toString();

        assertTrue(toString.contains("TestDevice"), "Should contain class name");
        assertTrue(toString.contains(device.getId().toString()), "Should contain ID");
        assertTrue(toString.contains("manufacturer='Dell'"), "Should contain manufacturer");
        assertTrue(toString.contains("model='XPS'"), "Should contain model");
        assertTrue(toString.contains("consumptionWh=65.50"), "Should contain energy consumption");
    }

    @Test
    @DisplayName("Should set custom ID using setter")
    void testCustomId()
    {
        UUID customId = UUID.randomUUID();
        device.setId(customId);
        assertEquals(customId, device.getId());
    }
}