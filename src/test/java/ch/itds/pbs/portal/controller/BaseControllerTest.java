package ch.itds.pbs.portal.controller;

import ch.itds.pbs.portal.TestAnnotationHolder;
import ch.itds.pbs.portal.conf.MatomoConfig;
import ch.itds.pbs.portal.security.CustomUserDetailsService;
import ch.itds.pbs.portal.security.LocaleSettingAuthenticationSuccessHandler;
import ch.itds.pbs.portal.security.oauth.MidataOAuth2UserService;
import ch.itds.pbs.portal.security.tile.TileAuthenticationManager;
import ch.itds.pbs.portal.service.MessageService;
import ch.itds.pbs.portal.service.UserService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.TestInstance;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.support.FormattingConversionService;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.bean.override.mockito.MockitoSpyBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;

@TestAnnotationHolder
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public abstract class BaseControllerTest {

    @Autowired
    protected
    MockMvc mockMvc;

    //@MockitoBean
    //RestTemplateBuilder restTemplateBuilder;

    @MockitoBean(name = "messageService")
    protected // name required for thymeleaf
    MessageService messageService;

    @MockitoBean
    UserService userService;
    @MockitoBean(name = "customUserDetailsService")
    CustomUserDetailsService customUserDetailsService;
    @MockitoBean(name = "userDetailsService")
    CustomUserDetailsService userDetailsService;
    @MockitoBean
    MidataOAuth2UserService midataOAuth2UserService;
    @MockitoBean
    LocaleSettingAuthenticationSuccessHandler localeSettingAuthenticationSuccessHandler;
    @MockitoBean
    TileAuthenticationManager tileAuthenticationManager;
    @MockitoBean(name = "matomoConfig")
    MatomoConfig matomoConfig;

    @BeforeAll
    public void initBaseMocks() {
        Mockito.when(messageService.countUnreadMessages(any())).thenReturn(1);
    }

}
