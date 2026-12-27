package dev.marwen.agent;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest(properties = "spring.ai.anthropic.api-key=cle-de-test")
@ActiveProfiles("test")
class AgentFacturesApplicationTests {

    @Test
    void contextLoads() {
    }
}