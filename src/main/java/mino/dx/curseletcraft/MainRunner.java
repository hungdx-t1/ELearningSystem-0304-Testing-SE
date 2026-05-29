package mino.dx.curseletcraft;

import lombok.extern.slf4j.Slf4j;
import org.testng.TestNG;

import java.util.List;

@Slf4j
public class MainRunner {

    public static void main(String[] args) {
        log.info("Starting E2E Tests for ELearning...");

        TestNG testng = new TestNG();
        testng.setTestSuites(List.of("src/test/resources/testng.xml"));
        testng.run();

        log.info("E2E Tests completed.");
    }
}
