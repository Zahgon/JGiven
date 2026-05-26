package com.tngtech.jgiven.junit5;

import com.tngtech.jgiven.base.ScenarioTestBase;
import com.tngtech.jgiven.config.AbstractJGivenConfiguration;
import com.tngtech.jgiven.config.ConfigurationUtil;
import com.tngtech.jgiven.exception.JGivenWrongUsageException;
import com.tngtech.jgiven.impl.ScenarioBase;
import com.tngtech.jgiven.impl.ScenarioHolder;
import com.tngtech.jgiven.report.impl.CommonReportHelper;
import com.tngtech.jgiven.report.model.ReportModel;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.*;
import org.junit.jupiter.api.extension.ExtensionContext.Namespace;
import java.util.EnumSet;
import java.util.Optional;
import static com.tngtech.jgiven.impl.util.ThrowableUtil.isAssumptionException;
import static com.tngtech.jgiven.report.model.ExecutionStatus.*;

/**
 * This extension enables JGiven for JUnit 5 Tests.
 * <p>
 * Just annotate your test class with {@code @ExtendWith( JGivenExtension.class )}
 * <p>
 * You can then inject stage classes by using the {@see ScenarioStage} annotation
 * <p>
 * As an alternative you can also inherit from one of the following predefined base classes:
 * <ul>
 *     <li>{@link ScenarioTest}</li>
 *     <li>{@link SimpleScenarioTest}</li>
 * </ul>
 *
 * @see ScenarioTest
 * @see SimpleScenarioTest
 */
public class JGivenExtension implements TestInstancePostProcessor, BeforeAllCallback, AfterAllCallback, BeforeEachCallback, AfterTestExecutionCallback {

    private static final Namespace NAMESPACE = Namespace.create("com.tngtech.jgiven");

    private static final String REPORT_MODEL = "report-model";

    @Override
    public void beforeAll(ExtensionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void afterAll(ExtensionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void beforeEach(ExtensionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void afterTestExecution(ExtensionContext context) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void reportPotentialExecutionException(ScenarioBase scenario, ExtensionContext context) {
        Optional<Throwable> exception = context.getExecutionException();
        if (exception.isEmpty()) {
            return;
        }
        if (isAssumptionException(exception.get())) {
            scenario.getExecutor().aborted(exception.get());
        } else if (!isAssumptionException(exception.get())) {
            scenario.getExecutor().failed(exception.get());
        }
    }

    @Override
    public void postProcessTestInstance(Object testInstance, ExtensionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void validatePerMethodLifecycle(ExtensionContext context) {
        if (isPerClassLifecycle(context)) {
            throw new JGivenWrongUsageException("JGiven does not support keeping a test instance over multiple scenarios. Please use Lifecycle '" + TestInstance.Lifecycle.PER_METHOD + "'.");
        }
    }

    private boolean isPerClassLifecycle(ExtensionContext context) {
        return context.getTestInstanceLifecycle().filter(lifecycle -> TestInstance.Lifecycle.PER_CLASS == lifecycle).isPresent();
    }

    private ScenarioBase getScenario() {
        return ScenarioHolder.get().getScenarioOfCurrentThread();
    }
}
