package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CoverageFuzzingCorpusEdgeCgBuilder extends CgTypeBuilder<CoverageFuzzingCorpusEdgeCgBuilder> {

    public CoverageFuzzingCorpusEdgeCgBuilder() {
        super("CoverageFuzzingCorpusEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CoverageFuzzingCorpusEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CoverageFuzzingCorpusEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CoverageFuzzingCorpusEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CoverageFuzzingCorpusEdgeCgBuilder node(Consumer<CoverageFuzzingCorpusCgBuilder> selection) {
        return $_field("node", new CoverageFuzzingCorpusCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CoverageFuzzingCorpusEdgeCgBuilder node(CoverageFuzzingCorpusCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CoverageFuzzingCorpusEdgeCgBuilder node(Consumer<CoverageFuzzingCorpusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CoverageFuzzingCorpusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CoverageFuzzingCorpusEdgeCgBuilder node(CoverageFuzzingCorpusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
