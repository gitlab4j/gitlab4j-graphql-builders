package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Work item settings for a namespace.
 */
public class WorkItemSettingsCgBuilder extends CgTypeBuilder<WorkItemSettingsCgBuilder> {

    public WorkItemSettingsCgBuilder() {
        super("WorkItemSettings");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemSettingsCgBuilder $_addAllFields() {
        $_field("customizableTypeVisibility");
        return this;
    }

    /**
     * Whether namespace admins can configure per-type work item visibility.
     */
    public WorkItemSettingsCgBuilder customizableTypeVisibility() {
        return $_field("customizableTypeVisibility");
    }

    /**
     * Whether namespace admins can configure per-type work item visibility.
     */
    public WorkItemSettingsCgBuilder customizableTypeVisibility(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("customizableTypeVisibility", new CgFieldBuilder.WithoutArgs(), options);
    }
}
