package javaSDET.testng;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Topic_01_Assert {
    @Test
    public void TC_01() {
        String name = "Automation FC";
        boolean status = true;

        //Kiểm tra tính đúng sai
        Assert.assertTrue(name.contains("FC"));
        Assert.assertFalse(name.contains("FFC"));

        Assert.assertTrue(status);

        //Kiểm tra bằng nhau
        Assert.assertEquals(name, "Automation");
    }
}
