package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a weight widget definition
 */
public class WorkItemWidgetDefinitionWeightCgBuilder extends CgTypeBuilder<WorkItemWidgetDefinitionWeightCgBuilder> {

    public WorkItemWidgetDefinitionWeightCgBuilder() {
        super("WorkItemWidgetDefinitionWeight");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetDefinitionWeightCgBuilder $_addAllFields() {
        $_field("type");
        return this;
    }

    /**
     * Indicates whether editable weight is available. Deprecated in GitLab 18.11: All work item types with weight widget now support editing.
     *
     * @deprecated All work item types with weight widget now support editing. Deprecated in GitLab 18.11.
     */
    @Deprecated
    public WorkItemWidgetDefinitionWeightCgBuilder editable() {
        return $_field("editable");
    }

    /**
     * Indicates whether editable weight is available. Deprecated in GitLab 18.11: All work item types with weight widget now support editing.
     *
     * @deprecated All work item types with weight widget now support editing. Deprecated in GitLab 18.11.
     */
    @Deprecated
    public WorkItemWidgetDefinitionWeightCgBuilder editable(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("editable", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether rolled up weight is available. Deprecated in GitLab 18.11: All work item types with weight widget now support rolled up weight.
     *
     * @deprecated All work item types with weight widget now support rolled up weight. Deprecated in GitLab 18.11.
     */
    @Deprecated
    public WorkItemWidgetDefinitionWeightCgBuilder rollUp() {
        return $_field("rollUp");
    }

    /**
     * Indicates whether rolled up weight is available. Deprecated in GitLab 18.11: All work item types with weight widget now support rolled up weight.
     *
     * @deprecated All work item types with weight widget now support rolled up weight. Deprecated in GitLab 18.11.
     */
    @Deprecated
    public WorkItemWidgetDefinitionWeightCgBuilder rollUp(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rollUp", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetDefinitionWeightCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetDefinitionWeightCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}
