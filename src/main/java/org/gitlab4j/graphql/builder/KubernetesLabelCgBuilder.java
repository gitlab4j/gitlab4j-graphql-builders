package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Label to apply to associated Kubernetes objects of a workspace.
 */
public class KubernetesLabelCgBuilder extends CgTypeBuilder<KubernetesLabelCgBuilder> {

    public KubernetesLabelCgBuilder() {
        super("KubernetesLabel");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public KubernetesLabelCgBuilder $_addAllFields() {
        $_field("key");
        $_field("value");
        return this;
    }

    /**
     * Key of the label.
     */
    public KubernetesLabelCgBuilder key() {
        return $_field("key");
    }

    /**
     * Key of the label.
     */
    public KubernetesLabelCgBuilder key(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("key", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Value of the label.
     */
    public KubernetesLabelCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value of the label.
     */
    public KubernetesLabelCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }
}
