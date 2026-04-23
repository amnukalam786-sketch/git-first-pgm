package Step_Def;

import org.junit.runner.RunWith;

@RunWith(Cucumber.Class)
@CucumberOptions(features="src/test/resources/Features/demo.feature",glue={"Step_Def"},
monoChrome=true)


public class RunnerClass {

}
