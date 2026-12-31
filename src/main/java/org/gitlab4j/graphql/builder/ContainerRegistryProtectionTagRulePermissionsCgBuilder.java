package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ContainerRegistryProtectionTagRulePermissionsCgBuilder extends CgTypeBuilder<ContainerRegistryProtectionTagRulePermissionsCgBuilder> {

    public ContainerRegistryProtectionTagRulePermissionsCgBuilder() {
        super("ContainerRegistryProtectionTagRulePermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ContainerRegistryProtectionTagRulePermissionsCgBuilder $_addAllFields() {
        $_field("destroyContainerRegistryProtectionTagRule");
        return this;
    }

    /**
     * If `true`, the user can perform `destroy_container_registry_protection_tag_rule` on this resource
     */
    public ContainerRegistryProtectionTagRulePermissionsCgBuilder destroyContainerRegistryProtectionTagRule() {
        return $_field("destroyContainerRegistryProtectionTagRule");
    }

    /**
     * If `true`, the user can perform `destroy_container_registry_protection_tag_rule` on this resource
     */
    public ContainerRegistryProtectionTagRulePermissionsCgBuilder destroyContainerRegistryProtectionTagRule(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("destroyContainerRegistryProtectionTagRule", new CgFieldBuilder.WithoutArgs(), options);
    }
}
