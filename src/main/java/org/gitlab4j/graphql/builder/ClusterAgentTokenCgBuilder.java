package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ClusterAgentTokenCgBuilder extends CgTypeBuilder<ClusterAgentTokenCgBuilder> {

    public ClusterAgentTokenCgBuilder() {
        super("ClusterAgentToken");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ClusterAgentTokenCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("description");
        $_field("id");
        $_field("lastUsedAt");
        $_field("name");
        $_field("status");
        return this;
    }

    /**
     * Cluster agent the token is associated with.
     */
    public ClusterAgentTokenCgBuilder clusterAgent(Consumer<ClusterAgentCgBuilder> selection) {
        return $_field("clusterAgent", new ClusterAgentCgBuilder(), selection);
    }

    /**
     * Cluster agent the token is associated with.
     */
    public ClusterAgentTokenCgBuilder clusterAgent(ClusterAgentCgBuilder selection) {
        return $_field("clusterAgent", selection);
    }

    /**
     * Cluster agent the token is associated with.
     */
    public ClusterAgentTokenCgBuilder clusterAgent(Consumer<ClusterAgentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("clusterAgent", new ClusterAgentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Cluster agent the token is associated with.
     */
    public ClusterAgentTokenCgBuilder clusterAgent(ClusterAgentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("clusterAgent", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp the token was created.
     */
    public ClusterAgentTokenCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp the token was created.
     */
    public ClusterAgentTokenCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who created the token.
     */
    public ClusterAgentTokenCgBuilder createdByUser(Consumer<UserCoreCgBuilder> selection) {
        return $_field("createdByUser", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who created the token.
     */
    public ClusterAgentTokenCgBuilder createdByUser(UserCoreCgBuilder selection) {
        return $_field("createdByUser", selection);
    }

    /**
     * User who created the token.
     */
    public ClusterAgentTokenCgBuilder createdByUser(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdByUser", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who created the token.
     */
    public ClusterAgentTokenCgBuilder createdByUser(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdByUser", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the token.
     */
    public ClusterAgentTokenCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the token.
     */
    public ClusterAgentTokenCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the token.
     */
    public ClusterAgentTokenCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the token.
     */
    public ClusterAgentTokenCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp the token was last used.
     */
    public ClusterAgentTokenCgBuilder lastUsedAt() {
        return $_field("lastUsedAt");
    }

    /**
     * Timestamp the token was last used.
     */
    public ClusterAgentTokenCgBuilder lastUsedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastUsedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name given to the token.
     */
    public ClusterAgentTokenCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name given to the token.
     */
    public ClusterAgentTokenCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Current status of the token.
     */
    public ClusterAgentTokenCgBuilder status() {
        return $_field("status");
    }

    /**
     * Current status of the token.
     */
    public ClusterAgentTokenCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }
}
