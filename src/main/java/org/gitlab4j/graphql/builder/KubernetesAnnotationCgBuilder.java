package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Annotation to apply to associated Kubernetes objects of a workspace.
 */
public class KubernetesAnnotationCgBuilder extends CgTypeBuilder<KubernetesAnnotationCgBuilder> {

    public KubernetesAnnotationCgBuilder() {
        super("KubernetesAnnotation");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public KubernetesAnnotationCgBuilder $_addAllFields() {
        $_field("key");
        $_field("value");
        return this;
    }

    /**
     * Key of the annotation.
     */
    public KubernetesAnnotationCgBuilder key() {
        return $_field("key");
    }

    /**
     * Key of the annotation.
     */
    public KubernetesAnnotationCgBuilder key(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("key", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Value of the annotation.
     */
    public KubernetesAnnotationCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value of the annotation.
     */
    public KubernetesAnnotationCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }
}
