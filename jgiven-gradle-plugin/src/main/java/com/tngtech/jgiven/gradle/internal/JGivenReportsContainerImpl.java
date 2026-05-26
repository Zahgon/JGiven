package com.tngtech.jgiven.gradle.internal;

import com.tngtech.jgiven.gradle.JGivenReport;
import com.tngtech.jgiven.gradle.JGivenReportsContainer;
import groovy.lang.Closure;
import groovyjarjarantlr4.v4.runtime.misc.NotNull;
import org.gradle.api.InvalidUserDataException;
import org.gradle.api.NamedDomainObjectSet;
import org.gradle.api.NonNullApi;
import org.gradle.api.Task;
import org.gradle.api.internal.DefaultNamedDomainObjectSet;
import org.gradle.api.internal.project.ProjectInternal;
import org.gradle.api.reporting.Report;
import org.gradle.api.reporting.ReportContainer;
import org.gradle.internal.instantiation.InstanceGenerator;
import org.gradle.internal.instantiation.InstantiatorFactory;
import org.gradle.internal.service.ServiceRegistry;
import org.gradle.util.internal.ConfigureUtil;
import javax.inject.Inject;
import java.util.Map;
import static org.gradle.api.internal.CollectionCallbackActionDecorator.NOOP;

@NonNullApi
public class JGivenReportsContainerImpl extends DefaultNamedDomainObjectSet<JGivenReport> implements JGivenReportsContainer {

    private final NamedDomainObjectSet<JGivenReport> enabled;

    @Inject
    public JGivenReportsContainerImpl(Task task) {
        super(JGivenReport.class, locateInstantiator(task), Report::getName, NOOP);
        add(JGivenHtmlReportImpl.class, task);
        add(JGivenTextReportImpl.class, task);
        add(JGivenAsciiDocReportImpl.class, task);
        enabled = this.matching(element -> element.getRequired().get());
    }

    @Override
    public JGivenHtmlReportImpl getHtml() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JGivenTextReportImpl getText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JGivenAsciiDocReportImpl getAsciiDoc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static InstanceGenerator locateInstantiator(Task task) {
        ServiceRegistry projectServices = ((ProjectInternal) task.getProject()).getServices();
        return ((InstantiatorFactory) projectServices.get(InstantiatorFactory.class)).decorateLenient(projectServices);
    }

    protected void assertMutableCollectionContents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedDomainObjectSet<JGivenReport> getEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ReportContainer<JGivenReport> configure(Closure cl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <N extends JGivenReport> N add(Class<N> clazz, Object... constructionArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    public Map<String, JGivenReport> getEnabledReports() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
