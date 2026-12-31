package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Attributes for defining Node Pool in GKE
 */
public class GoogleCloudNodePoolCgBuilder extends CgInputBuilder<GoogleCloudNodePoolCgBuilder> {

    public GoogleCloudNodePoolCgBuilder() {
        super("GoogleCloudNodePool");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public GoogleCloudNodePoolCgBuilder $_addAllFields() {
        $_field("imageType");
        $_field("labels");
        $_field("machineType");
        $_field("name");
        $_field("nodeCount");
        return this;
    }

    /**
     * Image to use on the pool.
     */
    public GoogleCloudNodePoolCgBuilder imageType() {
        return $_field("imageType");
    }

    /**
     * Image to use on the pool.
     */
    public GoogleCloudNodePoolCgBuilder imageType(Consumer<CgInputFieldBuilder> options) {
        return $_field("imageType", options);
    }

    /**
     * Labels for the node pool of the runner.
     */
    public GoogleCloudNodePoolCgBuilder labels() {
        return $_field("labels");
    }

    /**
     * Labels for the node pool of the runner.
     */
    public GoogleCloudNodePoolCgBuilder labels(Consumer<GoogleCloudNodePoolLabelCgBuilder> selection) {
        return $_field("labels", new GoogleCloudNodePoolLabelCgBuilder(), selection);
    }

    /**
     * Labels for the node pool of the runner.
     */
    public GoogleCloudNodePoolCgBuilder labels(Consumer<GoogleCloudNodePoolLabelCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("labels", new GoogleCloudNodePoolLabelCgBuilder(), selection, options);
    }

    /**
     * Machine type to use.
     */
    public GoogleCloudNodePoolCgBuilder machineType() {
        return $_field("machineType");
    }

    /**
     * Machine type to use.
     */
    public GoogleCloudNodePoolCgBuilder machineType(Consumer<CgInputFieldBuilder> options) {
        return $_field("machineType", options);
    }

    /**
     * Name of the node pool.
     */
    public GoogleCloudNodePoolCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the node pool.
     */
    public GoogleCloudNodePoolCgBuilder name(Consumer<CgInputFieldBuilder> options) {
        return $_field("name", options);
    }

    /**
     * Node count of the pool.
     */
    public GoogleCloudNodePoolCgBuilder nodeCount() {
        return $_field("nodeCount");
    }

    /**
     * Node count of the pool.
     */
    public GoogleCloudNodePoolCgBuilder nodeCount(Consumer<CgInputFieldBuilder> options) {
        return $_field("nodeCount", options);
    }
}
