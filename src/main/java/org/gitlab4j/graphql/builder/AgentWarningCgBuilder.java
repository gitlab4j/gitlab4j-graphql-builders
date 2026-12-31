package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Warning object for a connected Agent
 */
public class AgentWarningCgBuilder extends CgTypeBuilder<AgentWarningCgBuilder> {

    public AgentWarningCgBuilder() {
        super("AgentWarning");
    }

    /**
     * Agent warning related to the version.
     */
    public AgentWarningCgBuilder version(Consumer<AgentVersionWarningCgBuilder> selection) {
        return $_field("version", new AgentVersionWarningCgBuilder(), selection);
    }

    /**
     * Agent warning related to the version.
     */
    public AgentWarningCgBuilder version(AgentVersionWarningCgBuilder selection) {
        return $_field("version", selection);
    }

    /**
     * Agent warning related to the version.
     */
    public AgentWarningCgBuilder version(Consumer<AgentVersionWarningCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", new AgentVersionWarningCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Agent warning related to the version.
     */
    public AgentWarningCgBuilder version(AgentVersionWarningCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
