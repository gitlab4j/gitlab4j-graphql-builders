package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * AI session activity of a single user.
 */
public class AiGovernanceUserActivityCgBuilder extends CgTypeBuilder<AiGovernanceUserActivityCgBuilder> {

    public AiGovernanceUserActivityCgBuilder() {
        super("AiGovernanceUserActivity");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiGovernanceUserActivityCgBuilder $_addAllFields() {
        $_field("sessionCount");
        return this;
    }

    /**
     * Number of AI sessions the user started in the selected timeframe.
     */
    public AiGovernanceUserActivityCgBuilder sessionCount() {
        return $_field("sessionCount");
    }

    /**
     * Number of AI sessions the user started in the selected timeframe.
     */
    public AiGovernanceUserActivityCgBuilder sessionCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sessionCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User the sessions belong to.
     */
    public AiGovernanceUserActivityCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User the sessions belong to.
     */
    public AiGovernanceUserActivityCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User the sessions belong to.
     */
    public AiGovernanceUserActivityCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User the sessions belong to.
     */
    public AiGovernanceUserActivityCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
