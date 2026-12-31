package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Tags for a given deployment
 */
public class DeploymentTagCgBuilder extends CgTypeBuilder<DeploymentTagCgBuilder> {

    public DeploymentTagCgBuilder() {
        super("DeploymentTag");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DeploymentTagCgBuilder $_addAllFields() {
        $_field("name");
        $_field("path");
        $_field("webPath");
        return this;
    }

    /**
     * Name of the git tag.
     */
    public DeploymentTagCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the git tag.
     */
    public DeploymentTagCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path for the tag.
     */
    public DeploymentTagCgBuilder path() {
        return $_field("path");
    }

    /**
     * Path for the tag.
     */
    public DeploymentTagCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path for the tag.
     */
    public DeploymentTagCgBuilder webPath() {
        return $_field("webPath");
    }

    /**
     * Web path for the tag.
     */
    public DeploymentTagCgBuilder webPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webPath", new CgFieldBuilder.WithoutArgs(), options);
    }
}
