package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Representation of a GitLab deploy key.
 */
public class AccessLevelDeployKeyCgBuilder extends CgTypeBuilder<AccessLevelDeployKeyCgBuilder> {

    public AccessLevelDeployKeyCgBuilder() {
        super("AccessLevelDeployKey");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AccessLevelDeployKeyCgBuilder $_addAllFields() {
        $_field("expiresAt");
        $_field("id");
        $_field("title");
        return this;
    }

    /**
     * Expiration date of the deploy key.
     */
    public AccessLevelDeployKeyCgBuilder expiresAt() {
        return $_field("expiresAt");
    }

    /**
     * Expiration date of the deploy key.
     */
    public AccessLevelDeployKeyCgBuilder expiresAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("expiresAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the deploy key.
     */
    public AccessLevelDeployKeyCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the deploy key.
     */
    public AccessLevelDeployKeyCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Title of the deploy key.
     */
    public AccessLevelDeployKeyCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title of the deploy key.
     */
    public AccessLevelDeployKeyCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User assigned to the deploy key.
     */
    public AccessLevelDeployKeyCgBuilder user(Consumer<AccessLevelUserCgBuilder> selection) {
        return $_field("user", new AccessLevelUserCgBuilder(), selection);
    }

    /**
     * User assigned to the deploy key.
     */
    public AccessLevelDeployKeyCgBuilder user(AccessLevelUserCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User assigned to the deploy key.
     */
    public AccessLevelDeployKeyCgBuilder user(Consumer<AccessLevelUserCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new AccessLevelUserCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User assigned to the deploy key.
     */
    public AccessLevelDeployKeyCgBuilder user(AccessLevelUserCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
