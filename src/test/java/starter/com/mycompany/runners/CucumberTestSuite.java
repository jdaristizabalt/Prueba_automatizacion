package com.mycompany.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "classpath:features/search/datepicker",
        glue = "starter.com.mycompany.runners.steps"
)
public class CucumberTestSuite {}
