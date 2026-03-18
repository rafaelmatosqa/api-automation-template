package br.com.pix.report;


import com.aventstack.extentreports.ExtentTest;

public final class ExtentTestHolder {

    private static final ThreadLocal<ExtentTest> TEST = new ThreadLocal<>();

    private ExtentTestHolder() {
    }

    public static void set(ExtentTest extentTest) {
        TEST.set(extentTest);
    }

    public static ExtentTest get() {
        return TEST.get();
    }

    public static void unload() {
        TEST.remove();
    }
}
