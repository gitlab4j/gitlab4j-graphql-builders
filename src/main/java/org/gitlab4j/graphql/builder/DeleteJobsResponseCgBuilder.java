package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The response from the AdminSidekiqQueuesDeleteJobs mutation
 */
public class DeleteJobsResponseCgBuilder extends CgTypeBuilder<DeleteJobsResponseCgBuilder> {

    public DeleteJobsResponseCgBuilder() {
        super("DeleteJobsResponse");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DeleteJobsResponseCgBuilder $_addAllFields() {
        $_field("completed");
        $_field("deletedJobs");
        $_field("queueSize");
        return this;
    }

    /**
     * Whether or not the entire queue was processed in time; if not, retrying the same request is safe.
     */
    public DeleteJobsResponseCgBuilder completed() {
        return $_field("completed");
    }

    /**
     * Whether or not the entire queue was processed in time; if not, retrying the same request is safe.
     */
    public DeleteJobsResponseCgBuilder completed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("completed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of matching jobs deleted.
     */
    public DeleteJobsResponseCgBuilder deletedJobs() {
        return $_field("deletedJobs");
    }

    /**
     * Number of matching jobs deleted.
     */
    public DeleteJobsResponseCgBuilder deletedJobs(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deletedJobs", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Queue size after processing.
     */
    public DeleteJobsResponseCgBuilder queueSize() {
        return $_field("queueSize");
    }

    /**
     * Queue size after processing.
     */
    public DeleteJobsResponseCgBuilder queueSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("queueSize", new CgFieldBuilder.WithoutArgs(), options);
    }
}
