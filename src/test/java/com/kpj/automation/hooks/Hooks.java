
package com.kpj.automation.hooks;

import com.kpj.automation.driver.DriverFactory;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

    @Before
    public void setUp() {

        System.out.println("Starting Mobile Automation Test");

        DriverFactory.getDriver();

        System.out.println("Appium Driver Started Successfully");
    }

    @After
    public void tearDown() {

        System.out.println("Ending Mobile Automation Test");

        DriverFactory.quitDriver();

        System.out.println("Appium Driver Closed Successfully");
    }
}
