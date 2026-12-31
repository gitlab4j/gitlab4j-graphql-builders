package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ValueStreamMetricLinkTypeCgBuilder extends CgTypeBuilder<ValueStreamMetricLinkTypeCgBuilder> {

    public ValueStreamMetricLinkTypeCgBuilder() {
        super("ValueStreamMetricLinkType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ValueStreamMetricLinkTypeCgBuilder $_addAllFields() {
        $_field("docsLink");
        $_field("label");
        $_field("name");
        $_field("url");
        return this;
    }

    /**
     * Link to the metric documentation.
     */
    public ValueStreamMetricLinkTypeCgBuilder docsLink() {
        return $_field("docsLink");
    }

    /**
     * Link to the metric documentation.
     */
    public ValueStreamMetricLinkTypeCgBuilder docsLink(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("docsLink", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Label for the link.
     */
    public ValueStreamMetricLinkTypeCgBuilder label() {
        return $_field("label");
    }

    /**
     * Label for the link.
     */
    public ValueStreamMetricLinkTypeCgBuilder label(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("label", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the link group.
     */
    public ValueStreamMetricLinkTypeCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the link group.
     */
    public ValueStreamMetricLinkTypeCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Drill-down URL.
     */
    public ValueStreamMetricLinkTypeCgBuilder url() {
        return $_field("url");
    }

    /**
     * Drill-down URL.
     */
    public ValueStreamMetricLinkTypeCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }
}
