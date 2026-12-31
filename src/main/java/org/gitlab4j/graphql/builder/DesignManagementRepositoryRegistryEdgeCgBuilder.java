package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class DesignManagementRepositoryRegistryEdgeCgBuilder extends CgTypeBuilder<DesignManagementRepositoryRegistryEdgeCgBuilder> {

    public DesignManagementRepositoryRegistryEdgeCgBuilder() {
        super("DesignManagementRepositoryRegistryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DesignManagementRepositoryRegistryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public DesignManagementRepositoryRegistryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public DesignManagementRepositoryRegistryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DesignManagementRepositoryRegistryEdgeCgBuilder node(Consumer<DesignManagementRepositoryRegistryCgBuilder> selection) {
        return $_field("node", new DesignManagementRepositoryRegistryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DesignManagementRepositoryRegistryEdgeCgBuilder node(DesignManagementRepositoryRegistryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DesignManagementRepositoryRegistryEdgeCgBuilder node(Consumer<DesignManagementRepositoryRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new DesignManagementRepositoryRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DesignManagementRepositoryRegistryEdgeCgBuilder node(DesignManagementRepositoryRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
