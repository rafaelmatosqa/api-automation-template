package br.com.pix.support;

import br.com.pix.report.ExtentTestHolder;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.markuputils.CodeLanguage;
import com.aventstack.extentreports.markuputils.MarkupHelper;

public final class ExtentLogger {

    private ExtentLogger() {
    }

    private static ExtentTest getCurrentTest() {
        return ExtentTestHolder.get();
    }

    private static boolean hasActiveTest() {
        return getCurrentTest() != null;
    }

    public static void info(String message) {
        if (hasActiveTest()) {
            getCurrentTest().info(message);
        }
    }

    public static void textBlock(String title, String content) {
        if (hasActiveTest()) {
            getCurrentTest().info(title);
            getCurrentTest().info(MarkupHelper.createCodeBlock(content));
        }
    }

    public static void jsonBlock(String title, String json) {
        if (hasActiveTest()) {
            getCurrentTest().info(title);
            getCurrentTest().info(MarkupHelper.createCodeBlock(json, CodeLanguage.JSON));
        }
    }
}