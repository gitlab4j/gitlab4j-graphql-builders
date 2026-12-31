package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Count of distinct prevented packages at one severity level.
 */
public class DependencyFirewallSeverityCountCgBuilder extends CgTypeBuilder<DependencyFirewallSeverityCountCgBuilder> {

    public DependencyFirewallSeverityCountCgBuilder() {
        super("DependencyFirewallSeverityCount");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DependencyFirewallSeverityCountCgBuilder $_addAllFields() {
        $_field("count");
        $_field("severity");
        return this;
    }

    /**
     * Number of distinct packages whose highest carried severity matches the severity field.
     */
    public DependencyFirewallSeverityCountCgBuilder count() {
        return $_field("count");
    }

    /**
     * Number of distinct packages whose highest carried severity matches the severity field.
     */
    public DependencyFirewallSeverityCountCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Severity level of the count.
     */
    public DependencyFirewallSeverityCountCgBuilder severity() {
        return $_field("severity");
    }

    /**
     * Severity level of the count.
     */
    public DependencyFirewallSeverityCountCgBuilder severity(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("severity", new CgFieldBuilder.WithoutArgs(), options);
    }
}
