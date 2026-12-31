package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AgentConfigurationEdgeCgBuilder extends CgTypeBuilder<AgentConfigurationEdgeCgBuilder> {

    public AgentConfigurationEdgeCgBuilder() {
        super("AgentConfigurationEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AgentConfigurationEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AgentConfigurationEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AgentConfigurationEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AgentConfigurationEdgeCgBuilder node(Consumer<AgentConfigurationCgBuilder> selection) {
        return $_field("node", new AgentConfigurationCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AgentConfigurationEdgeCgBuilder node(AgentConfigurationCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AgentConfigurationEdgeCgBuilder node(Consumer<AgentConfigurationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AgentConfigurationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AgentConfigurationEdgeCgBuilder node(AgentConfigurationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
