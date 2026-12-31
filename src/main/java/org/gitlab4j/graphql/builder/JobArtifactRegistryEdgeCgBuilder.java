package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class JobArtifactRegistryEdgeCgBuilder extends CgTypeBuilder<JobArtifactRegistryEdgeCgBuilder> {

    public JobArtifactRegistryEdgeCgBuilder() {
        super("JobArtifactRegistryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public JobArtifactRegistryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public JobArtifactRegistryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public JobArtifactRegistryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public JobArtifactRegistryEdgeCgBuilder node(Consumer<JobArtifactRegistryCgBuilder> selection) {
        return $_field("node", new JobArtifactRegistryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public JobArtifactRegistryEdgeCgBuilder node(JobArtifactRegistryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public JobArtifactRegistryEdgeCgBuilder node(Consumer<JobArtifactRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new JobArtifactRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public JobArtifactRegistryEdgeCgBuilder node(JobArtifactRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
