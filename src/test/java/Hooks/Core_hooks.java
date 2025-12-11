package Hooks;
import Core.Driverfactory;
import Core.UtilityClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import Core.Driverfactory;

import java.io.IOException;

public class Core_hooks {
    @Before
    public void openbrowser()
    {
        Driverfactory.initializebrowser("chrome");
    }
    @After
public void closeBrowser(Scenario sce) throws IOException {
//    if (sce.isFailed())
//    {
//        UtilityClass.captureSS(sce);
//    }

    Driverfactory.driver.quit();
}
}
