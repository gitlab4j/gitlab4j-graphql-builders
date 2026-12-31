package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class EscalationPolicyTypeEdgeCgBuilder extends CgTypeBuilder<EscalationPolicyTypeEdgeCgBuilder> {

    public EscalationPolicyTypeEdgeCgBuilder() {
        super("EscalationPolicyTypeEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public EscalationPolicyTypeEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public EscalationPolicyTypeEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public EscalationPolicyTypeEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public EscalationPolicyTypeEdgeCgBuilder node(Consumer<EscalationPolicyTypeCgBuilder> selection) {
        return $_field("node", new EscalationPolicyTypeCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public EscalationPolicyTypeEdgeCgBuilder node(EscalationPolicyTypeCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public EscalationPolicyTypeEdgeCgBuilder node(Consumer<EscalationPolicyTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new EscalationPolicyTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public EscalationPolicyTypeEdgeCgBuilder node(EscalationPolicyTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
