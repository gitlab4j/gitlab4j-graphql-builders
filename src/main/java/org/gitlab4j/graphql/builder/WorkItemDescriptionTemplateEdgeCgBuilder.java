package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class WorkItemDescriptionTemplateEdgeCgBuilder extends CgTypeBuilder<WorkItemDescriptionTemplateEdgeCgBuilder> {

    public WorkItemDescriptionTemplateEdgeCgBuilder() {
        super("WorkItemDescriptionTemplateEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemDescriptionTemplateEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public WorkItemDescriptionTemplateEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public WorkItemDescriptionTemplateEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemDescriptionTemplateEdgeCgBuilder node(Consumer<WorkItemDescriptionTemplateCgBuilder> selection) {
        return $_field("node", new WorkItemDescriptionTemplateCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemDescriptionTemplateEdgeCgBuilder node(WorkItemDescriptionTemplateCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemDescriptionTemplateEdgeCgBuilder node(Consumer<WorkItemDescriptionTemplateCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new WorkItemDescriptionTemplateCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemDescriptionTemplateEdgeCgBuilder node(WorkItemDescriptionTemplateCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
