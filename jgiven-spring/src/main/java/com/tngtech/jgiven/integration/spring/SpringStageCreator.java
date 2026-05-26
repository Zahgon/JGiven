package com.tngtech.jgiven.integration.spring;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.NoSuchBeanDefinitionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.util.ClassUtils;
import com.tngtech.jgiven.impl.ByteBuddyStageClassCreator;
import com.tngtech.jgiven.impl.DefaultStageCreator;
import com.tngtech.jgiven.impl.CachingStageClassCreator;
import com.tngtech.jgiven.impl.intercept.StepInterceptor;

/**
 *  Main class of JGiven for executing scenarios with spring support.
 *  See below on how to configure this bean.
 *  <p>
 *  Sample Configuration:
 *  <pre>
 * 	{@literal @}Bean
 * 	{@literal @}Scope("prototype")
 * 	public SpringStageCreator springScenarioExecutor() {
 * 	    return new SpringStageCreator();
 * 	}
 *  </pre>
 *  <p>
 *  <strong>The SpringStageCreator is stateful, and thus should use "prototype" scope</strong>
 *  @since 0.8.0
 */
public class SpringStageCreator extends DefaultStageCreator {

    private static final Logger log = LoggerFactory.getLogger(SpringStageCreator.class);

    private static final CachingStageClassCreator fallBackStageClassCreator = new CachingStageClassCreator(new ByteBuddyStageClassCreator());

    @Autowired
    private ApplicationContext applicationContext;

    public SpringStageCreator() {
        super(fallBackStageClassCreator);
    }

    @Override
    public <T> T createStage(Class<T> stageClass, StepInterceptor stepInterceptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
