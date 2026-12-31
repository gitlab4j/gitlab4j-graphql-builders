package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * AI sessions and developers for one agent or flow type.
 */
public class AiGovernanceSessionDistributionSliceCgBuilder extends CgTypeBuilder<AiGovernanceSessionDistributionSliceCgBuilder> {

    public AiGovernanceSessionDistributionSliceCgBuilder() {
        super("AiGovernanceSessionDistributionSlice");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiGovernanceSessionDistributionSliceCgBuilder $_addAllFields() {
        $_field("developers");
        $_field("name");
        $_field("sessions");
        return this;
    }

    /**
     * Number of distinct developers with sessions in the slice.
     */
    public AiGovernanceSessionDistributionSliceCgBuilder developers() {
        return $_field("developers");
    }

    /**
     * Number of distinct developers with sessions in the slice.
     */
    public AiGovernanceSessionDistributionSliceCgBuilder developers(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("developers", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the slice. Version-less flow type for `INTERNAL_DAP`, agent type for `EXTERNAL`. For `ALL`, `gitlab_duo` for GitLab Duo sessions and agent type for external sessions.
     */
    public AiGovernanceSessionDistributionSliceCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the slice. Version-less flow type for `INTERNAL_DAP`, agent type for `EXTERNAL`. For `ALL`, `gitlab_duo` for GitLab Duo sessions and agent type for external sessions.
     */
    public AiGovernanceSessionDistributionSliceCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of sessions in the slice.
     */
    public AiGovernanceSessionDistributionSliceCgBuilder sessions() {
        return $_field("sessions");
    }

    /**
     * Number of sessions in the slice.
     */
    public AiGovernanceSessionDistributionSliceCgBuilder sessions(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sessions", new CgFieldBuilder.WithoutArgs(), options);
    }
}
