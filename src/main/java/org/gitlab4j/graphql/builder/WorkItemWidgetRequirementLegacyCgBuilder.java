package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a legacy requirement widget
 */
public class WorkItemWidgetRequirementLegacyCgBuilder extends CgTypeBuilder<WorkItemWidgetRequirementLegacyCgBuilder> {

    public WorkItemWidgetRequirementLegacyCgBuilder() {
        super("WorkItemWidgetRequirementLegacy");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetRequirementLegacyCgBuilder $_addAllFields() {
        $_field("type");
        return this;
    }

    /**
     * Legacy requirement IID associated with the work item. Deprecated in GitLab 15.9: Use Work Item IID instead.
     *
     * @deprecated Use Work Item IID instead. Deprecated in GitLab 15.9.
     */
    @Deprecated
    public WorkItemWidgetRequirementLegacyCgBuilder legacyIid() {
        return $_field("legacyIid");
    }

    /**
     * Legacy requirement IID associated with the work item. Deprecated in GitLab 15.9: Use Work Item IID instead.
     *
     * @deprecated Use Work Item IID instead. Deprecated in GitLab 15.9.
     */
    @Deprecated
    public WorkItemWidgetRequirementLegacyCgBuilder legacyIid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("legacyIid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetRequirementLegacyCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetRequirementLegacyCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}
