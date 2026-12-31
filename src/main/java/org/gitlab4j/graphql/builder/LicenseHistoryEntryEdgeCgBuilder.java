package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class LicenseHistoryEntryEdgeCgBuilder extends CgTypeBuilder<LicenseHistoryEntryEdgeCgBuilder> {

    public LicenseHistoryEntryEdgeCgBuilder() {
        super("LicenseHistoryEntryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public LicenseHistoryEntryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public LicenseHistoryEntryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public LicenseHistoryEntryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public LicenseHistoryEntryEdgeCgBuilder node(Consumer<LicenseHistoryEntryCgBuilder> selection) {
        return $_field("node", new LicenseHistoryEntryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public LicenseHistoryEntryEdgeCgBuilder node(LicenseHistoryEntryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public LicenseHistoryEntryEdgeCgBuilder node(Consumer<LicenseHistoryEntryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new LicenseHistoryEntryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public LicenseHistoryEntryEdgeCgBuilder node(LicenseHistoryEntryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
