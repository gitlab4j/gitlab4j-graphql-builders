package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * CI/CD environment scope for a group.
 */
public class CiGroupEnvironmentScopeCgBuilder extends CgTypeBuilder<CiGroupEnvironmentScopeCgBuilder> {

    public CiGroupEnvironmentScopeCgBuilder() {
        super("CiGroupEnvironmentScope");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiGroupEnvironmentScopeCgBuilder $_addAllFields() {
        $_field("name");
        return this;
    }

    /**
     * Scope name defininig the enviromnments that can use the variable.
     */
    public CiGroupEnvironmentScopeCgBuilder name() {
        return $_field("name");
    }

    /**
     * Scope name defininig the enviromnments that can use the variable.
     */
    public CiGroupEnvironmentScopeCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
