package com.tngtech.jgiven.report.html5;

import java.util.Map;
import com.google.common.base.Objects;
import com.google.common.collect.Maps;
import com.tngtech.jgiven.report.model.Tag;

public class TagFile {

    private Map<String, Tag> tagTypeMap = Maps.newLinkedHashMap();

    private Map<String, TagInstance> tags = Maps.newLinkedHashMap();

    private static class TagInstance {

        String tagType;

        String value;

        String description;

        String href;
    }

    public void fill(Map<String, Tag> tagIdMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
