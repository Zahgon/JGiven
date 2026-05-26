package com.tngtech.jgiven.report.html5;

import com.tngtech.jgiven.report.AbstractReportConfig;
import com.tngtech.jgiven.report.config.CommandLineOptionBuilder;
import com.tngtech.jgiven.report.config.ConfigOption;
import com.tngtech.jgiven.report.config.ConfigOptionBuilder;
import com.tngtech.jgiven.report.config.converter.ToBoolean;
import com.tngtech.jgiven.report.config.converter.ToFile;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.io.File;

public class Html5ReportConfig extends AbstractReportConfig {

    private static final Logger log = LoggerFactory.getLogger(Html5ReportConfig.class);

    private File customCss;

    private File customJs;

    private boolean showThumbnails;

    Html5ReportConfig(String... args) {
        super(args);
    }

    public Html5ReportConfig() {
        super();
        setShowThumbnails(true);
    }

    public void additionalConfigOptions(List<ConfigOption> configOptions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void useConfigMap(Map<String, Object> configMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public File getCustomCss() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCustomCss(File customCss) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public File getCustomJs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCustomJs(File customJs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean getShowThumbnails() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setShowThumbnails(boolean showThumbnails) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
