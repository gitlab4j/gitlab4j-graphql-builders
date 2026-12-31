package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Labels for the Node Pool of a GKE cluster.
 */
public class GoogleCloudNodePoolLabelCgBuilder extends CgInputBuilder<GoogleCloudNodePoolLabelCgBuilder> {

    public GoogleCloudNodePoolLabelCgBuilder() {
        super("GoogleCloudNodePoolLabel");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public GoogleCloudNodePoolLabelCgBuilder $_addAllFields() {
        $_field("key");
        $_field("value");
        return this;
    }

    /**
     * Key of the label.
     */
    public GoogleCloudNodePoolLabelCgBuilder key() {
        return $_field("key");
    }

    /**
     * Key of the label.
     */
    public GoogleCloudNodePoolLabelCgBuilder key(Consumer<CgInputFieldBuilder> options) {
        return $_field("key", options);
    }

    /**
     * Value of the label.
     */
    public GoogleCloudNodePoolLabelCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value of the label.
     */
    public GoogleCloudNodePoolLabelCgBuilder value(Consumer<CgInputFieldBuilder> options) {
        return $_field("value", options);
    }
}
