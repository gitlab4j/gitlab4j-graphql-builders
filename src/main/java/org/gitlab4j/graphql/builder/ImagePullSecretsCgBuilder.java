package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ImagePullSecretsCgBuilder extends CgTypeBuilder<ImagePullSecretsCgBuilder> {

    public ImagePullSecretsCgBuilder() {
        super("ImagePullSecrets");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ImagePullSecretsCgBuilder $_addAllFields() {
        $_field("name");
        $_field("namespace");
        return this;
    }

    /**
     * Name of the Kubernetes image pull secret.
     */
    public ImagePullSecretsCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the Kubernetes image pull secret.
     */
    public ImagePullSecretsCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace of the kubernetes image pull secret.
     */
    public ImagePullSecretsCgBuilder namespace() {
        return $_field("namespace");
    }

    /**
     * Namespace of the kubernetes image pull secret.
     */
    public ImagePullSecretsCgBuilder namespace(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", new CgFieldBuilder.WithoutArgs(), options);
    }
}
