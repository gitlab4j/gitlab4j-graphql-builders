package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CustomRoleInterfaceCgBuilder extends CgTypeBuilder<CustomRoleInterfaceCgBuilder> {

    public CustomRoleInterfaceCgBuilder() {
        super("CustomRoleInterface");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CustomRoleInterfaceCgBuilder $_addAllFields() {
        $_field("createdAt");
        return this;
    }

    /**
     * Timestamp of when the member role was created.
     */
    public CustomRoleInterfaceCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the member role was created.
     */
    public CustomRoleInterfaceCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web UI path to edit the custom role. Introduced in GitLab 16.11: Status: Experiment.
     */
    public CustomRoleInterfaceCgBuilder editPath() {
        return $_field("editPath");
    }

    /**
     * Web UI path to edit the custom role. Introduced in GitLab 16.11: Status: Experiment.
     */
    public CustomRoleInterfaceCgBuilder editPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("editPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    public CustomRoleInterfaceCgBuilder $_onAdminMemberRole(Consumer<AdminMemberRoleCgBuilder> selection) {
        return $_on(new AdminMemberRoleCgBuilder(), selection);
    }

    public CustomRoleInterfaceCgBuilder $_onAdminMemberRole(AdminMemberRoleCgBuilder selection) {
        return $_on(selection);
    }

    public CustomRoleInterfaceCgBuilder $_onMemberRole(Consumer<MemberRoleCgBuilder> selection) {
        return $_on(new MemberRoleCgBuilder(), selection);
    }

    public CustomRoleInterfaceCgBuilder $_onMemberRole(MemberRoleCgBuilder selection) {
        return $_on(selection);
    }
}
