package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Alternative branch of a Duo Agent Platform session, created by retrying a message
 */
public class DuoWorkflowBranchCgBuilder extends CgTypeBuilder<DuoWorkflowBranchCgBuilder> {

    public DuoWorkflowBranchCgBuilder() {
        super("DuoWorkflowBranch");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoWorkflowBranchCgBuilder $_addAllFields() {
        $_field("forkThreadTs");
        return this;
    }

    /**
     * Identifier of the checkpoint to resume the session from to switch to the branch.
     */
    public DuoWorkflowBranchCgBuilder forkThreadTs() {
        return $_field("forkThreadTs");
    }

    /**
     * Identifier of the checkpoint to resume the session from to switch to the branch.
     */
    public DuoWorkflowBranchCgBuilder forkThreadTs(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("forkThreadTs", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Messages the branch added after the point it diverged, oldest first.
     */
    public DuoWorkflowBranchCgBuilder messages(Consumer<DuoMessageCgBuilder> selection) {
        return $_field("messages", new DuoMessageCgBuilder(), selection);
    }

    /**
     * Messages the branch added after the point it diverged, oldest first.
     */
    public DuoWorkflowBranchCgBuilder messages(DuoMessageCgBuilder selection) {
        return $_field("messages", selection);
    }

    /**
     * Messages the branch added after the point it diverged, oldest first.
     */
    public DuoWorkflowBranchCgBuilder messages(Consumer<DuoMessageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("messages", new DuoMessageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Messages the branch added after the point it diverged, oldest first.
     */
    public DuoWorkflowBranchCgBuilder messages(DuoMessageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("messages", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
