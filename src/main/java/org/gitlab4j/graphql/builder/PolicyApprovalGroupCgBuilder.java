package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class PolicyApprovalGroupCgBuilder extends CgTypeBuilder<PolicyApprovalGroupCgBuilder> {

    public PolicyApprovalGroupCgBuilder() {
        super("PolicyApprovalGroup");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PolicyApprovalGroupCgBuilder $_addAllFields() {
        $_field("avatarUrl");
        $_field("fullPath");
        $_field("id");
        $_field("webUrl");
        return this;
    }

    /**
     * Avatar URL of the group.
     */
    public PolicyApprovalGroupCgBuilder avatarUrl() {
        return $_field("avatarUrl");
    }

    /**
     * Avatar URL of the group.
     */
    public PolicyApprovalGroupCgBuilder avatarUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("avatarUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Full path of the namespace.
     */
    public PolicyApprovalGroupCgBuilder fullPath() {
        return $_field("fullPath");
    }

    /**
     * Full path of the namespace.
     */
    public PolicyApprovalGroupCgBuilder fullPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fullPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the namespace.
     */
    public PolicyApprovalGroupCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the namespace.
     */
    public PolicyApprovalGroupCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL of the group.
     */
    public PolicyApprovalGroupCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * Web URL of the group.
     */
    public PolicyApprovalGroupCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }
}
