package stepDefinitions;

import factory.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
    @Before
    public void setUp() {
        BaseClass.initDriver();
    }

    @After
    public void tearDown() {
        BaseClass.quitDriver();
    }
}
