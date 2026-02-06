package com.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.StepDefinitions", "com.helper"},
        tags = "@test",
        plugin = {
                "pretty",
                "json:target/jsonReport/testreport.json"
        },
        monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {
}
