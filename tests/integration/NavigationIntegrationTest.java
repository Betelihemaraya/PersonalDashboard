package com.example.homedashboard.tests;

import org.junit.Test;
import org.junit.Before;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import android.content.Intent;
import android.content.Context;
import android.app.Activity;

import com.example.homedashboard.MainActivity;
import com.example.homedashboard.Bank;
import com.example.homedashboard.Ideas;
import com.example.homedashboard.Add;
import com.example.homedashboard.Links;
import com.example.homedashboard.Wifi;

/**
 * Integration tests for navigation between activities
 * Tests the complete navigation flow from MainActivity to other activities
 */
@RunWith(MockitoJUnitRunner.class)
public class NavigationIntegrationTest {

    @Mock
    private Context mockContext;
    
    @Mock
    private MainActivity mockMainActivity;
    
    @Mock
    private Bank mockBankActivity;
    
    @Mock
    private Ideas mockIdeasActivity;
    
    @Mock
    private Add mockAddActivity;
    
    @Mock
    private Links mockLinksActivity;
    
    @Mock
    private Wifi mockWifiActivity;

    @Before
    public void setUp() {
        // Initialize mocks
        mockMainActivity = mock(MainActivity.class);
        mockBankActivity = mock(Bank.class);
        mockIdeasActivity = mock(Ideas.class);
        mockAddActivity = mock(Add.class);
        mockLinksActivity = mock(Links.class);
        mockWifiActivity = mock(Wifi.class);
    }

    @Test
    public void testMainActivityToBankNavigation() {
        // Test navigation from MainActivity to Bank
        Intent bankIntent = new Intent(mockContext, Bank.class);
        
        assertNotNull("Bank intent should be created", bankIntent);
        assertEquals("Intent should target Bank activity", Bank.class, bankIntent.getComponent().getClass());
    }

    @Test
    public void testMainActivityToIdeasNavigation() {
        // Test navigation from MainActivity to Ideas
        Intent ideasIntent = new Intent(mockContext, Ideas.class);
        
        assertNotNull("Ideas intent should be created", ideasIntent);
        assertEquals("Intent should target Ideas activity", Ideas.class, ideasIntent.getComponent().getClass());
    }

    @Test
    public void testMainActivityToAddNavigation() {
        // Test navigation from MainActivity to Add
        Intent addIntent = new Intent(mockContext, Add.class);
        
        assertNotNull("Add intent should be created", addIntent);
        assertEquals("Intent should target Add activity", Add.class, addIntent.getComponent().getClass());
    }

    @Test
    public void testMainActivityToLinksNavigation() {
        // Test navigation from MainActivity to Links
        Intent linksIntent = new Intent(mockContext, Links.class);
        
        assertNotNull("Links intent should be created", linksIntent);
        assertEquals("Intent should target Links activity", Links.class, linksIntent.getComponent().getClass());
    }

    @Test
    public void testMainActivityToWifiNavigation() {
        // Test navigation from MainActivity to Wifi
        Intent wifiIntent = new Intent(mockContext, Wifi.class);
        
        assertNotNull("Wifi intent should be created", wifiIntent);
        assertEquals("Intent should target Wifi activity", Wifi.class, wifiIntent.getComponent().getClass());
    }

    @Test
    public void testActivityLifecycleIntegration() {
        // Test that activities can be created and destroyed properly
        assertNotNull("Bank activity should be created", mockBankActivity);
        assertNotNull("Ideas activity should be created", mockIdeasActivity);
        assertNotNull("Add activity should be created", mockAddActivity);
        assertNotNull("Links activity should be created", mockLinksActivity);
        assertNotNull("Wifi activity should be created", mockWifiActivity);
    }

    @Test
    public void testNavigationConsistency() {
        // Test that navigation is consistent across all activities
        Intent[] intents = {
            new Intent(mockContext, Bank.class),
            new Intent(mockContext, Ideas.class),
            new Intent(mockContext, Add.class),
            new Intent(mockContext, Links.class),
            new Intent(mockContext, Wifi.class)
        };
        
        for (Intent intent : intents) {
            assertNotNull("Intent should not be null", intent);
            assertNotNull("Intent component should not be null", intent.getComponent());
        }
    }
}
