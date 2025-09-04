package com.book.core;

import com.phonebook.utils.PropertiesLoader;
import io.restassured.RestAssured;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Properties;

public class TestBase {

    //public static final String TOKEN = "eyJhbGciOiJIUzI1NiJ9.eyJyb2xlcyI6WyJST0xFX1VTRVIiXSwic3ViIjoiaWdyZWNrMjVAbWFpbC5jb20iLCJpc3MiOiJSZWd1bGFpdCIsImV4cCI6MTc1NzQzNDkzNCwiaWF0IjoxNzU2ODM0OTM0fQ.K8ZoNvSy1MXK0z7uhlZ6_8cCWhiw9HmHhpmQTgjvTFw";
    public static final String AUTH = "Authorization";

    public static Logger logger = LoggerFactory.getLogger(TestBase.class);

    @BeforeMethod
    public void init(Method method, Object[] p){
        RestAssured.baseURI =PropertiesLoader.loadProperty("uri");
        RestAssured.basePath = PropertiesLoader.loadProperty("path");

        logger.info("Start test: {} with data: {}", method.getName(), Arrays.asList(p));
    }

    @AfterMethod
    public void stopTest(ITestResult result){
        if (result.isSuccess()){
            logger.info("PASSED: {}", result.getMethod().getMethodName());
        }else {
            logger.error("FAILED: {}", result.getMethod().getMethodName());
        }
        logger.info("*************************************");
    }
}
