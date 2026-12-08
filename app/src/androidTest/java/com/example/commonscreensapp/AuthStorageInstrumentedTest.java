package com.example.commonscreensapp;

import android.content.Context;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

@RunWith(AndroidJUnit4.class)
public class AuthStorageInstrumentedTest {

    private Context context;

    @Before
    public void setUp() {
        context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        context.getSharedPreferences("UserAccount", Context.MODE_PRIVATE)
                .edit()
                .clear()
                .commit();
    }

    @Test
    public void testRegistrationAndLoginFlow() {
        assertFalse(AuthStorage.accountExists(context, "test@example.com"));

        AuthStorage.register(context, "John Doe", "test@example.com", "password123");

        assertTrue(AuthStorage.accountExists(context, "test@example.com"));
        assertTrue(AuthStorage.isLoggedIn(context));
        assertEquals("John Doe", AuthStorage.getName(context));
        assertEquals("test@example.com", AuthStorage.getEmail(context));

        assertTrue(AuthStorage.login(context, "test@example.com", "password123"));
        assertFalse(AuthStorage.login(context, "test@example.com", "wrongpassword"));

        AuthStorage.logout(context);
        assertFalse(AuthStorage.isLoggedIn(context));
    }

    @Test
    public void testPasswordUpdate() {
        AuthStorage.register(context, "Jane Doe", "jane@example.com", "oldPassword");
        assertTrue(AuthStorage.updatePassword(context, "jane@example.com", "newPassword123"));

        assertFalse(AuthStorage.login(context, "jane@example.com", "oldPassword"));
        assertTrue(AuthStorage.login(context, "jane@example.com", "newPassword123"));
    }

    @Test
    public void testProfileUpdate() {
        AuthStorage.register(context, "Alice", "alice@example.com", "pass12345");
        AuthStorage.updateProfile(context, "Alice Smith", "alice.smith@example.com");

        assertEquals("Alice Smith", AuthStorage.getName(context));
        assertEquals("alice.smith@example.com", AuthStorage.getEmail(context));
    }
}
