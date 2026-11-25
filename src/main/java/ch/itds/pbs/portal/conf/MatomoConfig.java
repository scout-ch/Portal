package ch.itds.pbs.portal.conf;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "matomo")
public class MatomoConfig {
    private String baseUrl;
    private Long siteId;

}
