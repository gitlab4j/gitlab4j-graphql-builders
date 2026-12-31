package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Contains release-related statistics about a group
 */
public class GroupReleaseStatsCgBuilder extends CgTypeBuilder<GroupReleaseStatsCgBuilder> {

    public GroupReleaseStatsCgBuilder() {
        super("GroupReleaseStats");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GroupReleaseStatsCgBuilder $_addAllFields() {
        $_field("releasesCount");
        $_field("releasesPercentage");
        return this;
    }

    /**
     * Total number of releases in all descendant projects of the group.
     */
    public GroupReleaseStatsCgBuilder releasesCount() {
        return $_field("releasesCount");
    }

    /**
     * Total number of releases in all descendant projects of the group.
     */
    public GroupReleaseStatsCgBuilder releasesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("releasesCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Percentage of the group's descendant projects that have at least one release.
     */
    public GroupReleaseStatsCgBuilder releasesPercentage() {
        return $_field("releasesPercentage");
    }

    /**
     * Percentage of the group's descendant projects that have at least one release.
     */
    public GroupReleaseStatsCgBuilder releasesPercentage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("releasesPercentage", new CgFieldBuilder.WithoutArgs(), options);
    }
}
