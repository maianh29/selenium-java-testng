package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic_03_Locator {
    WebDriver driver;

    @BeforeClass
    public void initBrowser(){
        //Arrange: Pre-Condition
        //Mở browser
        driver = new FirefoxDriver();

        //Mở Page
        driver.get("https://live.techpanda.org/index.php/customer/account/create/");
    }

    @Test
    public void TC_01_Selenium_Locator() {
        //Action
        //Tìm element để thao tác

        /*
        By firstNameBy = By.id("firstName");
        driver.findElement(firstNameBy);
        */
        driver.findElements(By.id("firstName"));
        driver.findElement(By.className("customer-name-middlename"));
        driver.findElement(By.name("middlename"));
        driver.findElement(By.tagName("a"));
        driver.findElement(By.linkText("MY ACCOUNT"));
        driver.findElement(By.partialLinkText("SEARCH"));
        driver.findElement(By.cssSelector("input#password"));
        driver.findElement(By.xpath("//input[@id='email_address']"));
        //xpath
        //tuyệt đối
            ///input[@title="Sign up for our newsletter"]
        //tương đối: các hàm contains(), starts-with(), string()
            ///a[text()='My Account')]
            ///a[@title='My Account')]

            //===contains()
            //***dùng cho phần text nằm ở phần đầu tiên của node đang xét
            ///a[contains(text(),'Account')]
            ///a[contains(@title,'Account')]
                //<a href="http://live.techpanda.org/index.php/customer/account/" title="My Account">My Account</a>
            ///div[@class='footer']//a[contains(@href,'account')]

            ///a[starts-with(text(),'My Account')]

            //===string()
            //***dùng cho mọi TH: text đầu, giữa, cuối, node con, cháu
            ///a[contains(string(),'Account')]
            ///a[contains(.,'Account')]

            //===concat()
            //***dùng khi có dấu ' & " trong đoạn text, dùng trái ngược nhau
            ///a[contains(string(),concat("Ứng dụng 'AI' vào doanh ngiệp",'"Phần mềm"'))]
                //<span class="concat">Hello "John", What's happened?</span>
            ///span[text()= concat('Hello "John", What',"'s happened?")]

        //===and / or / not
            ///div[text()='This is a required field.' and @id='advice-required-entry-pass']
            ///input[@type='email' or @type='password']

            ///div[not(@style='display:none;')]/div[@class='raDiv']
            ///div[starts-with(@style,'position')]/div[@class='raDiv']


        //===inside/ outside
            //https://automationfc.github.io/jquery-selectable/
            ///li[5]
            ///ol[@id='selectable']/li[5]
            ///ol[@id='selectable']/li[position()=10]
            ///ol[@id='selectable']/li[last()]
            ///ol[@id='selectable']/li[last()-1]

            ///  (//div[@class='container-inner']//h2[contains(@class,'product-name')]/a)[last()]
            //https://live.techpanda.org/index.php/mobile.html
            ///(//button[@title='Add to Cart'])[1]  => dễ fail
            ///(//button[@title='Add to Cart'])[2]
            ///(//button[@title='Add to Cart'])[3]
            ///button[@title='Add to Cart'][1]
            ///button[@title='Add to Cart'][2]
            ///button[@title='Add to Cart'][3]

        //==Axes
            //https://live.techpanda.org/index.php/customer/account/login/
            ///input[@id='email']/parent::div
            ///input[@id='email']/parent::div/parent::li
            ///input[@id='email']/parent::div/preceding-sibling::label
            ///input[@id='email']/parent::div/preceding-sibling::label/following-sibling::div

            ///input[@id='email']/ancestor::*
            ///input[@id='email']/ancestor::div
            ///input[@id='email']/ancestor::div[@class='account-login']

            ///form[@id='login-form']/child::*
            ///form[@id='login-form']/descendant::*

            //thay đổi màn hình lên/ xuống vẫn tìm được
            //cách xác định element sẽ giúp cho testcase ít bị ảnh hưởng nhất => ít fail hơn
            ///a[@title='Sony Xperia']/parent::h2/following-sibling::div[@class='actions']/button

            //https://subscription.packtpub.com/search?query=Selenium&products=Book%20%2B%20AI%20Assistant~Book&released=Available~Early%20Access
            ///div[text()='Selenium Framework Design in Data-Driven Testing']//ancestor::a/following-sibling::a//button[@class='cart-btn']

        //Assert
        //Message/ Text/ Data
    }

    @Test
    public void TC_02_Css(){
        driver.get("https://live.techpanda.org/index.php/customer/account/login/");
        driver.findElement(By.xpath("//a[@title='Create an Account']"));
        driver.findElement(By.cssSelector("a[title='Create an Account']"));

        //===Css & XPath
        ///     //input[@id='email']
        ///     input[id='email']
        //đi 1 cấp
        ///     //a[@title='Create an Account']/span
        ///     a[title='Create an Account']>span
        //đi nhiều cấp
        ///     //form[@id='login-form']//a[@title='Create an Account']
        ///     form[id='login-form'] a[title='Create an Account']
        //id
        ///     //form[@id='login-form']
        ///     form[id='login-form']
        ///     form#login-form
        ///     #login-form
        //class
        ///     //div[@class='account-login']
        ///     div[class='account-login']
        ///     div.account-login
        ///     .account-login

        ///     div[class='col-1 new-users']
        ///     div.col-1
        ///     div.new-users
        ///     div.col-1.new-users
        ///     .col-1.new-users
        //and, or, not
        ///     //input[@id='email' and @name='login[username]']
        ///     input[id='email'][name='login[username]']

        ///     //input[@id='email' or @id='pass']
        ///     input[id='email'],[id='pass']

        ///     //input[not(@type='password')]
        ///     input:not([type='password'])
        //contains, starts-with, $
        ///     //input[contains(@title,'mail Add')]
        ///     input[title*='mail Add']

        ///     //input[starts-with(@title,'Email Ad')]
        ///     input[title^='Email Ad']

        ///     input[title$='dress']
        //
        ///     //a[@title='Xperia']/following-sibling::div
        ///     a[title='Xperia']+div
        ///     a[title='Xperia']~div

        ///     //a[@title='Xperia']/following-sibling::div/h2/following-sibling::div
        ///     a[title='Xperia']+div>h2~div

        ///     //a[@title='Xperia']/following-sibling::div/h2/following-sibling::div[1]
        ///     //a[@title='Xperia']/following-sibling::div/h2/following-sibling::div[2]
        ///     //a[@title='Xperia']/following-sibling::div/h2/following-sibling::div[3]
        ///     a[title='Xperia']+div>h2~div:nth-of-type(1)
        ///     a[title='Xperia']+div>h2~div:nth-of-type(2)
        ///     a[title='Xperia']+div>h2~div:nth-of-type(3)
        ///     a[title='Xperia']+div>h2~div:first-of-type
        ///     a[title='Xperia']+div>h2~div:last-of-type
        ///     a[title='Xperia']+div>h2:nth-child(1)
        ///     a[title='Xperia']+div>div:nth-child(2)
        ///     a[title='Xperia']+div>div:nth-child(3)
        ///     a[title='Xperia']+div>div:nth-child(4)


    }

    @AfterClass
    public void closeBrowser(){
        driver.quit();
    }
}
