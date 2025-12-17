package com.vel.automation.runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
  features = "src/test/resources/features",
  glue = "com.vel.automation.steps",
  plugin = {"pretty","html:target/cucumber-report.html"}
)
public class TestRunner {}
