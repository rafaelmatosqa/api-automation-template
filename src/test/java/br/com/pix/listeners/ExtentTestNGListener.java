package br.com.pix.listeners;

import br.com.pix.report.ExtentManager;
import br.com.pix.report.ExtentTestHolder;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExtentTestNGListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        ExtentManager.getInstance();
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String description = result.getMethod().getDescription();

        ExtentTest test = ExtentManager.getInstance().createTest(testName);

        if (description != null && !description.isBlank()) {
            test.info(description);
        }

        String[] groups = result.getMethod().getGroups();
        if (groups != null && groups.length > 0) {
            test.assignCategory(groups);
        }

        ExtentTestHolder.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        if (ExtentTestHolder.get() != null) {
            ExtentTestHolder.get().log(Status.PASS, "Teste executado com sucesso");
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        if (ExtentTestHolder.get() != null) {
            ExtentTestHolder.get().fail(result.getThrowable());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        if (ExtentTestHolder.get() != null) {
            ExtentTestHolder.get().skip("Teste ignorado");
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentManager.getInstance().flush();
        ExtentTestHolder.unload();
    }
}