package com.demo.runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features",
    glue = "com.demo.steps",
    plugin = {"pretty", "summary"}
)
public class RunCucumberTest {
    @Test
    public void dummy() {
        // Dummy test to see if class is picked up
    }
}
