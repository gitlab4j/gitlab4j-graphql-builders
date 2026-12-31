package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ScanExecutionPolicyEdgeCgBuilder extends CgTypeBuilder<ScanExecutionPolicyEdgeCgBuilder> {

    public ScanExecutionPolicyEdgeCgBuilder() {
        super("ScanExecutionPolicyEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ScanExecutionPolicyEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ScanExecutionPolicyEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ScanExecutionPolicyEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ScanExecutionPolicyEdgeCgBuilder node(Consumer<ScanExecutionPolicyCgBuilder> selection) {
        return $_field("node", new ScanExecutionPolicyCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ScanExecutionPolicyEdgeCgBuilder node(ScanExecutionPolicyCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ScanExecutionPolicyEdgeCgBuilder node(Consumer<ScanExecutionPolicyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ScanExecutionPolicyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ScanExecutionPolicyEdgeCgBuilder node(ScanExecutionPolicyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
