package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class PackagesProtectionRuleEdgeCgBuilder extends CgTypeBuilder<PackagesProtectionRuleEdgeCgBuilder> {

    public PackagesProtectionRuleEdgeCgBuilder() {
        super("PackagesProtectionRuleEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PackagesProtectionRuleEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public PackagesProtectionRuleEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public PackagesProtectionRuleEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PackagesProtectionRuleEdgeCgBuilder node(Consumer<PackagesProtectionRuleCgBuilder> selection) {
        return $_field("node", new PackagesProtectionRuleCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PackagesProtectionRuleEdgeCgBuilder node(PackagesProtectionRuleCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PackagesProtectionRuleEdgeCgBuilder node(Consumer<PackagesProtectionRuleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new PackagesProtectionRuleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PackagesProtectionRuleEdgeCgBuilder node(PackagesProtectionRuleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
