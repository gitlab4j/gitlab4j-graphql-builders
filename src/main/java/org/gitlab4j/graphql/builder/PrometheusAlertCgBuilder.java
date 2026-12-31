package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The alert condition for Prometheus
 */
public class PrometheusAlertCgBuilder extends CgTypeBuilder<PrometheusAlertCgBuilder> {

    public PrometheusAlertCgBuilder() {
        super("PrometheusAlert");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PrometheusAlertCgBuilder $_addAllFields() {
        $_field("humanizedText");
        $_field("id");
        return this;
    }

    /**
     * Human-readable text of the alert condition.
     */
    public PrometheusAlertCgBuilder humanizedText() {
        return $_field("humanizedText");
    }

    /**
     * Human-readable text of the alert condition.
     */
    public PrometheusAlertCgBuilder humanizedText(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("humanizedText", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the alert condition.
     */
    public PrometheusAlertCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the alert condition.
     */
    public PrometheusAlertCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }
}
