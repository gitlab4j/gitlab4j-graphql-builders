package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CiCdSettingsCgBuilder extends CgTypeBuilder<CiCdSettingsCgBuilder> {

    public CiCdSettingsCgBuilder() {
        super("CiCdSettings");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiCdSettingsCgBuilder $_addAllFields() {
        $_field("pipelineVariablesDefaultRole");
        return this;
    }

    /**
     * Indicates the default minimum role required to override pipeline variables in the namespace.
     */
    public CiCdSettingsCgBuilder pipelineVariablesDefaultRole() {
        return $_field("pipelineVariablesDefaultRole");
    }

    /**
     * Indicates the default minimum role required to override pipeline variables in the namespace.
     */
    public CiCdSettingsCgBuilder pipelineVariablesDefaultRole(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipelineVariablesDefaultRole", new CgFieldBuilder.WithoutArgs(), options);
    }
}
