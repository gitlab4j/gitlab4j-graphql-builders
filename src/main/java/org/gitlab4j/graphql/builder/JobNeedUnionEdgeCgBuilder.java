package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class JobNeedUnionEdgeCgBuilder extends CgTypeBuilder<JobNeedUnionEdgeCgBuilder> {

    public JobNeedUnionEdgeCgBuilder() {
        super("JobNeedUnionEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public JobNeedUnionEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public JobNeedUnionEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public JobNeedUnionEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public JobNeedUnionEdgeCgBuilder node(Consumer<JobNeedUnionCgBuilder> selection) {
        return $_field("node", new JobNeedUnionCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public JobNeedUnionEdgeCgBuilder node(JobNeedUnionCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public JobNeedUnionEdgeCgBuilder node(Consumer<JobNeedUnionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new JobNeedUnionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public JobNeedUnionEdgeCgBuilder node(JobNeedUnionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
