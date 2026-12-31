package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Edge for a paginated dependency path for SBOM occurrences
 */
public class DependencyPathEdgeCgBuilder extends CgTypeBuilder<DependencyPathEdgeCgBuilder> {

    public DependencyPathEdgeCgBuilder() {
        super("DependencyPathEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DependencyPathEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * Cursor for use in pagination.
     */
    public DependencyPathEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * Cursor for use in pagination.
     */
    public DependencyPathEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Dependency path node.
     */
    public DependencyPathEdgeCgBuilder node(Consumer<DependencyPathCgBuilder> selection) {
        return $_field("node", new DependencyPathCgBuilder(), selection);
    }

    /**
     * Dependency path node.
     */
    public DependencyPathEdgeCgBuilder node(DependencyPathCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * Dependency path node.
     */
    public DependencyPathEdgeCgBuilder node(Consumer<DependencyPathCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new DependencyPathCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Dependency path node.
     */
    public DependencyPathEdgeCgBuilder node(DependencyPathCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
