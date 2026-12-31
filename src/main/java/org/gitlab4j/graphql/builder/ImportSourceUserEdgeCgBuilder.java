package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ImportSourceUserEdgeCgBuilder extends CgTypeBuilder<ImportSourceUserEdgeCgBuilder> {

    public ImportSourceUserEdgeCgBuilder() {
        super("ImportSourceUserEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ImportSourceUserEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ImportSourceUserEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ImportSourceUserEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ImportSourceUserEdgeCgBuilder node(Consumer<ImportSourceUserCgBuilder> selection) {
        return $_field("node", new ImportSourceUserCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ImportSourceUserEdgeCgBuilder node(ImportSourceUserCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ImportSourceUserEdgeCgBuilder node(Consumer<ImportSourceUserCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ImportSourceUserCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ImportSourceUserEdgeCgBuilder node(ImportSourceUserCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
