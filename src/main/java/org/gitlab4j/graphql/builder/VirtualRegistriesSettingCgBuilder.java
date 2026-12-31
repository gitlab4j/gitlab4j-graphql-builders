package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Root group level virtual registries settings
 */
public class VirtualRegistriesSettingCgBuilder extends CgTypeBuilder<VirtualRegistriesSettingCgBuilder> {

    public VirtualRegistriesSettingCgBuilder() {
        super("VirtualRegistriesSetting");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public VirtualRegistriesSettingCgBuilder $_addAllFields() {
        $_field("enabled");
        return this;
    }

    /**
     * Indicates whether virtual registries are enabled for the group.
     */
    public VirtualRegistriesSettingCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Indicates whether virtual registries are enabled for the group.
     */
    public VirtualRegistriesSettingCgBuilder enabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabled", new CgFieldBuilder.WithoutArgs(), options);
    }
}
