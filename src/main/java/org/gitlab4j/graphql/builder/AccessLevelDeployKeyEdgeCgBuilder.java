package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AccessLevelDeployKeyEdgeCgBuilder extends CgTypeBuilder<AccessLevelDeployKeyEdgeCgBuilder> {

    public AccessLevelDeployKeyEdgeCgBuilder() {
        super("AccessLevelDeployKeyEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AccessLevelDeployKeyEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AccessLevelDeployKeyEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AccessLevelDeployKeyEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AccessLevelDeployKeyEdgeCgBuilder node(Consumer<AccessLevelDeployKeyCgBuilder> selection) {
        return $_field("node", new AccessLevelDeployKeyCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AccessLevelDeployKeyEdgeCgBuilder node(AccessLevelDeployKeyCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AccessLevelDeployKeyEdgeCgBuilder node(Consumer<AccessLevelDeployKeyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AccessLevelDeployKeyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AccessLevelDeployKeyEdgeCgBuilder node(AccessLevelDeployKeyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
