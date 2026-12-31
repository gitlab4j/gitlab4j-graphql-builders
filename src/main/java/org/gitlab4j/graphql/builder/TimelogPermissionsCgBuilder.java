package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class TimelogPermissionsCgBuilder extends CgTypeBuilder<TimelogPermissionsCgBuilder> {

    public TimelogPermissionsCgBuilder() {
        super("TimelogPermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TimelogPermissionsCgBuilder $_addAllFields() {
        $_field("adminTimelog");
        return this;
    }

    /**
     * If `true`, the user can perform `admin_timelog` on this resource
     */
    public TimelogPermissionsCgBuilder adminTimelog() {
        return $_field("adminTimelog");
    }

    /**
     * If `true`, the user can perform `admin_timelog` on this resource
     */
    public TimelogPermissionsCgBuilder adminTimelog(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminTimelog", new CgFieldBuilder.WithoutArgs(), options);
    }
}
