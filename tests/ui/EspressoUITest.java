package com.example.homedashboard.tests;

import org.junit.Test;
import org.junit.Rule;
import org.junit.runner.RunWith;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static androidx.test.espresso.intent.Intents.intended;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.espresso.intent.Intents;

import com.example.homedashboard.MainActivity;
import com.example.homedashboard.Bank;
import com.example.homedashboard.Ideas;
import com.example.homedashboard.Add;
import com.example.homedashboard.Links;
import com.example.homedashboard.Wifi;

/**
 * UI tests using Espresso for testing user interactions
 * Tests the complete user interface and navigation flows
 */
@RunWith(AndroidJUnit4.class)
public class EspressoUITest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule = 
        new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void testMainActivityDisplay() {
        // Test that main activity displays correctly
        onView(withText("HomeDashboard"))
            .check(matches(isDisplayed()));
        
        // Test that all cards are displayed
        onView(withId(R.id.bank_card))
            .check(matches(isDisplayed()));
        
        onView(withId(R.id.ideas_card))
            .check(matches(isDisplayed()));
        
        onView(withId(R.id.add_card))
            .check(matches(isDisplayed()));
        
        onView(withId(R.id.links_card))
            .check(matches(isDisplayed()));
        
        onView(withId(R.id.wifi_card))
            .check(matches(isDisplayed()));
    }

    @Test
    public void testBankCardClick() {
        // Initialize intents
        Intents.init();
        
        // Test bank card click
        onView(withId(R.id.bank_card))
            .perform(click());
        
        // Verify navigation to Bank activity
        intended(hasComponent(Bank.class.getName()));
        
        // Clean up
        Intents.release();
    }

    @Test
    public void testIdeasCardClick() {
        // Initialize intents
        Intents.init();
        
        // Test ideas card click
        onView(withId(R.id.ideas_card))
            .perform(click());
        
        // Verify navigation to Ideas activity
        intended(hasComponent(Ideas.class.getName()));
        
        // Clean up
        Intents.release();
    }

    @Test
    public void testAddCardClick() {
        // Initialize intents
        Intents.init();
        
        // Test add card click
        onView(withId(R.id.add_card))
            .perform(click());
        
        // Verify navigation to Add activity
        intended(hasComponent(Add.class.getName()));
        
        // Clean up
        Intents.release();
    }

    @Test
    public void testLinksCardClick() {
        // Initialize intents
        Intents.init();
        
        // Test links card click
        onView(withId(R.id.links_card))
            .perform(click());
        
        // Verify navigation to Links activity
        intended(hasComponent(Links.class.getName()));
        
        // Clean up
        Intents.release();
    }

    @Test
    public void testWifiCardClick() {
        // Initialize intents
        Intents.init();
        
        // Test wifi card click
        onView(withId(R.id.wifi_card))
            .perform(click());
        
        // Verify navigation to Wifi activity
        intended(hasComponent(Wifi.class.getName()));
        
        // Clean up
        Intents.release();
    }

    @Test
    public void testCardContentDisplay() {
        // Test that card content is displayed correctly
        onView(withText("Banking"))
            .check(matches(isDisplayed()));
        
        onView(withText("Ideas"))
            .check(matches(isDisplayed()));
        
        onView(withText("Add"))
            .check(matches(isDisplayed()));
        
        onView(withText("Links"))
            .check(matches(isDisplayed()));
        
        onView(withText("Wifi"))
            .check(matches(isDisplayed()));
    }

    @Test
    public void testCardDescriptions() {
        // Test that card descriptions are displayed
        onView(withText("Check your bank activities"))
            .check(matches(isDisplayed()));
    }

    @Test
    public void testNavigationFlow() {
        // Test complete navigation flow
        Intents.init();
        
        // Test all card clicks in sequence
        onView(withId(R.id.bank_card)).perform(click());
        intended(hasComponent(Bank.class.getName()));
        
        // Return to main activity and test next card
        onView(withId(R.id.ideas_card)).perform(click());
        intended(hasComponent(Ideas.class.getName()));
        
        // Clean up
        Intents.release();
    }
}
