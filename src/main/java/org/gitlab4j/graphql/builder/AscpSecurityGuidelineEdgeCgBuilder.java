package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AscpSecurityGuidelineEdgeCgBuilder extends CgTypeBuilder<AscpSecurityGuidelineEdgeCgBuilder> {

    public AscpSecurityGuidelineEdgeCgBuilder() {
        super("AscpSecurityGuidelineEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AscpSecurityGuidelineEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AscpSecurityGuidelineEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AscpSecurityGuidelineEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AscpSecurityGuidelineEdgeCgBuilder node(Consumer<AscpSecurityGuidelineCgBuilder> selection) {
        return $_field("node", new AscpSecurityGuidelineCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AscpSecurityGuidelineEdgeCgBuilder node(AscpSecurityGuidelineCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AscpSecurityGuidelineEdgeCgBuilder node(Consumer<AscpSecurityGuidelineCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AscpSecurityGuidelineCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AscpSecurityGuidelineEdgeCgBuilder node(AscpSecurityGuidelineCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
