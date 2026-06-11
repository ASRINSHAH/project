package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class copypaste {

	public static void main(String[] args) {
		ChromeDriver driver =new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Register.html");
		WebElement first=driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[1]/div[1]/input"));
		first.sendKeys("asrin");
		WebElement last=driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[1]/div[2]/input"));
		Actions act=new Actions(driver);
		act.keyDown(first,Keys.CONTROL).sendKeys("a").sendKeys("c").keyUp(Keys.CONTROL).perform();
		act.keyDown(last,Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();
		WebElement hov=driver.findElement(By.xpath("//*[@id=\"header\"]/nav/div/div[2]/ul/li[4]/a"));
		act.moveToElement(hov).build().perform();
		

	}

}
