package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ScanResultPolicyEdgeCgBuilder extends CgTypeBuilder<ScanResultPolicyEdgeCgBuilder> {

    public ScanResultPolicyEdgeCgBuilder() {
        super("ScanResultPolicyEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ScanResultPolicyEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ScanResultPolicyEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ScanResultPolicyEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ScanResultPolicyEdgeCgBuilder node(Consumer<ScanResultPolicyCgBuilder> selection) {
        return $_field("node", new ScanResultPolicyCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ScanResultPolicyEdgeCgBuilder node(ScanResultPolicyCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ScanResultPolicyEdgeCgBuilder node(Consumer<ScanResultPolicyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ScanResultPolicyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ScanResultPolicyEdgeCgBuilder node(ScanResultPolicyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
