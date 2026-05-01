package hooks;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import factory.DriverFactory;

public class Hooks {

    @Before
    public void setup(){
        DriverFactory.initDriver();
    }

    @After
    public void close(){
        DriverFactory.quitDriver();
    }
}