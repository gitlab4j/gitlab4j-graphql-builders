package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the status of a secret token found in a security finding
 */
public class SecurityFindingTokenStatusCgBuilder extends CgTypeBuilder<SecurityFindingTokenStatusCgBuilder> {

    public SecurityFindingTokenStatusCgBuilder() {
        super("SecurityFindingTokenStatus");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SecurityFindingTokenStatusCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("id");
        $_field("lastVerifiedAt");
        $_field("status");
        $_field("updatedAt");
        return this;
    }

    /**
     * When the token status was created.
     */
    public SecurityFindingTokenStatusCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * When the token status was created.
     */
    public SecurityFindingTokenStatusCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the finding token status.
     */
    public SecurityFindingTokenStatusCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the finding token status.
     */
    public SecurityFindingTokenStatusCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When the token was last verified with the issuing service.
     */
    public SecurityFindingTokenStatusCgBuilder lastVerifiedAt() {
        return $_field("lastVerifiedAt");
    }

    /**
     * When the token was last verified with the issuing service.
     */
    public SecurityFindingTokenStatusCgBuilder lastVerifiedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastVerifiedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the token (unknown, active, inactive).
     */
    public SecurityFindingTokenStatusCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of the token (unknown, active, inactive).
     */
    public SecurityFindingTokenStatusCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When the token status was last updated.
     */
    public SecurityFindingTokenStatusCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * When the token status was last updated.
     */
    public SecurityFindingTokenStatusCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
