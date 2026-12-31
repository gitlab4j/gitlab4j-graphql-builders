package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A scan profile trigger and its effective configuration.
 */
public class ScanProfileTriggerSettingCgBuilder extends CgTypeBuilder<ScanProfileTriggerSettingCgBuilder> {

    public ScanProfileTriggerSettingCgBuilder() {
        super("ScanProfileTriggerSetting");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ScanProfileTriggerSettingCgBuilder $_addAllFields() {
        $_field("triggerType");
        return this;
    }

    /**
     * Effective configuration for the trigger. Null for scan types without a typed configuration.
     */
    public ScanProfileTriggerSettingCgBuilder configuration(Consumer<ScanProfileConfigurationCgBuilder> selection) {
        return $_field("configuration", new ScanProfileConfigurationCgBuilder(), selection);
    }

    /**
     * Effective configuration for the trigger. Null for scan types without a typed configuration.
     */
    public ScanProfileTriggerSettingCgBuilder configuration(ScanProfileConfigurationCgBuilder selection) {
        return $_field("configuration", selection);
    }

    /**
     * Effective configuration for the trigger. Null for scan types without a typed configuration.
     */
    public ScanProfileTriggerSettingCgBuilder configuration(Consumer<ScanProfileConfigurationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("configuration", new ScanProfileConfigurationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Effective configuration for the trigger. Null for scan types without a typed configuration.
     */
    public ScanProfileTriggerSettingCgBuilder configuration(ScanProfileConfigurationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("configuration", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the trigger.
     */
    public ScanProfileTriggerSettingCgBuilder triggerType() {
        return $_field("triggerType");
    }

    /**
     * Type of the trigger.
     */
    public ScanProfileTriggerSettingCgBuilder triggerType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("triggerType", new CgFieldBuilder.WithoutArgs(), options);
    }
}
