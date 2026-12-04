package com.demo.app.controller;

import org.junit.jupiter.api.Test;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class SQLiUserControllerReturnTypeTest {

    @Test
    public void testMethodReturnTypes() throws NoSuchMethodException {
        Class<?> clazz = SQLiUserController.class;

        // Test for method: findUser(String email)
        Method findUserMethod = clazz.getDeclaredMethod("findUser", String.class);
        assertEquals(List.class, findUserMethod.getReturnType(), "Return type of findUser(String) should be List.");
    }
}