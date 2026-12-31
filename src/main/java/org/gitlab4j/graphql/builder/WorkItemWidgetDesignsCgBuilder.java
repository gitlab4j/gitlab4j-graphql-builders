package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents designs widget
 */
public class WorkItemWidgetDesignsCgBuilder extends CgTypeBuilder<WorkItemWidgetDesignsCgBuilder> {

    public WorkItemWidgetDesignsCgBuilder() {
        super("WorkItemWidgetDesigns");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetDesignsCgBuilder $_addAllFields() {
        $_field("type");
        return this;
    }

    /**
     * Collection of design images associated with the issue.
     */
    public WorkItemWidgetDesignsCgBuilder designCollection(Consumer<DesignCollectionCgBuilder> selection) {
        return $_field("designCollection", new DesignCollectionCgBuilder(), selection);
    }

    /**
     * Collection of design images associated with the issue.
     */
    public WorkItemWidgetDesignsCgBuilder designCollection(DesignCollectionCgBuilder selection) {
        return $_field("designCollection", selection);
    }

    /**
     * Collection of design images associated with the issue.
     */
    public WorkItemWidgetDesignsCgBuilder designCollection(Consumer<DesignCollectionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("designCollection", new DesignCollectionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Collection of design images associated with the issue.
     */
    public WorkItemWidgetDesignsCgBuilder designCollection(DesignCollectionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("designCollection", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetDesignsCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetDesignsCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}
