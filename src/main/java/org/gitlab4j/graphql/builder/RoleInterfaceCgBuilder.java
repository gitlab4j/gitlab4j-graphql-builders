package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class RoleInterfaceCgBuilder extends CgTypeBuilder<RoleInterfaceCgBuilder> {

    public RoleInterfaceCgBuilder() {
        super("RoleInterface");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public RoleInterfaceCgBuilder $_addAllFields() {
        $_field("description");
        $_field("id");
        $_field("name");
        return this;
    }

    /**
     * Role description.
     */
    public RoleInterfaceCgBuilder description() {
        return $_field("description");
    }

    /**
     * Role description.
     */
    public RoleInterfaceCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL path to the role details webpage. Introduced in GitLab 17.4: Status: Experiment.
     */
    public RoleInterfaceCgBuilder detailsPath() {
        return $_field("detailsPath");
    }

    /**
     * URL path to the role details webpage. Introduced in GitLab 17.4: Status: Experiment.
     */
    public RoleInterfaceCgBuilder detailsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("detailsPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Role ID.
     */
    public RoleInterfaceCgBuilder id() {
        return $_field("id");
    }

    /**
     * Role ID.
     */
    public RoleInterfaceCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Role name.
     */
    public RoleInterfaceCgBuilder name() {
        return $_field("name");
    }

    /**
     * Role name.
     */
    public RoleInterfaceCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    public RoleInterfaceCgBuilder $_onAdminMemberRole(Consumer<AdminMemberRoleCgBuilder> selection) {
        return $_on(new AdminMemberRoleCgBuilder(), selection);
    }

    public RoleInterfaceCgBuilder $_onAdminMemberRole(AdminMemberRoleCgBuilder selection) {
        return $_on(selection);
    }

    public RoleInterfaceCgBuilder $_onMemberRole(Consumer<MemberRoleCgBuilder> selection) {
        return $_on(new MemberRoleCgBuilder(), selection);
    }

    public RoleInterfaceCgBuilder $_onMemberRole(MemberRoleCgBuilder selection) {
        return $_on(selection);
    }

    public RoleInterfaceCgBuilder $_onStandardRole(Consumer<StandardRoleCgBuilder> selection) {
        return $_on(new StandardRoleCgBuilder(), selection);
    }

    public RoleInterfaceCgBuilder $_onStandardRole(StandardRoleCgBuilder selection) {
        return $_on(selection);
    }
}
