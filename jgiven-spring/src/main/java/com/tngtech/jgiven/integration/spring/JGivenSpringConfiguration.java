package com.tngtech.jgiven.integration.spring;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * {@code @Configuration} class that registers all beans an post-processors
 * for full JGiven Spring support
 *
 * @since 0.9.4
 */
@Configuration
public class JGivenSpringConfiguration {

    @Bean
    public SpringStageCreator springStageCreator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Bean
    public static JGivenBeanFactoryPostProcessor jGivenPostBeanProcessor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
