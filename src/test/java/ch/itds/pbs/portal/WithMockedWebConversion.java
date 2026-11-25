package ch.itds.pbs.portal;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

@TestConfiguration
public class WithMockedWebConversion {
    @Bean
    public MockedWebConversion mockedWebConversion() {
        return new MockedWebConversion();
    }
}
