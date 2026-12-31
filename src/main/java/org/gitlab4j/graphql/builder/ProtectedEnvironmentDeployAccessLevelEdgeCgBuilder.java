package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ProtectedEnvironmentDeployAccessLevelEdgeCgBuilder extends CgTypeBuilder<ProtectedEnvironmentDeployAccessLevelEdgeCgBuilder> {

    public ProtectedEnvironmentDeployAccessLevelEdgeCgBuilder() {
        super("ProtectedEnvironmentDeployAccessLevelEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProtectedEnvironmentDeployAccessLevelEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ProtectedEnvironmentDeployAccessLevelEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ProtectedEnvironmentDeployAccessLevelEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ProtectedEnvironmentDeployAccessLevelEdgeCgBuilder node(Consumer<ProtectedEnvironmentDeployAccessLevelCgBuilder> selection) {
        return $_field("node", new ProtectedEnvironmentDeployAccessLevelCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ProtectedEnvironmentDeployAccessLevelEdgeCgBuilder node(ProtectedEnvironmentDeployAccessLevelCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ProtectedEnvironmentDeployAccessLevelEdgeCgBuilder node(Consumer<ProtectedEnvironmentDeployAccessLevelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ProtectedEnvironmentDeployAccessLevelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ProtectedEnvironmentDeployAccessLevelEdgeCgBuilder node(ProtectedEnvironmentDeployAccessLevelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
