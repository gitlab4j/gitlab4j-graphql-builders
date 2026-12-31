package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents vulnerability letter grades with associated projects
 */
public class VulnerableProjectsByGradeCgBuilder extends CgTypeBuilder<VulnerableProjectsByGradeCgBuilder> {

    public VulnerableProjectsByGradeCgBuilder() {
        super("VulnerableProjectsByGrade");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public VulnerableProjectsByGradeCgBuilder $_addAllFields() {
        $_field("count");
        $_field("grade");
        return this;
    }

    /**
     * Number of projects within the grade.
     */
    public VulnerableProjectsByGradeCgBuilder count() {
        return $_field("count");
    }

    /**
     * Number of projects within the grade.
     */
    public VulnerableProjectsByGradeCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Grade based on the highest severity vulnerability present.
     */
    public VulnerableProjectsByGradeCgBuilder grade() {
        return $_field("grade");
    }

    /**
     * Grade based on the highest severity vulnerability present.
     */
    public VulnerableProjectsByGradeCgBuilder grade(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("grade", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Projects within the grade.
     */
    public VulnerableProjectsByGradeCgBuilder projects(Consumer<ProjectConnectionCgBuilder> selection) {
        return $_field("projects", new ProjectConnectionCgBuilder(), selection);
    }

    /**
     * Projects within the grade.
     */
    public VulnerableProjectsByGradeCgBuilder projects(ProjectConnectionCgBuilder selection) {
        return $_field("projects", selection);
    }

    /**
     * Projects within the grade.
     */
    public VulnerableProjectsByGradeCgBuilder projects(Consumer<ProjectConnectionCgBuilder> selection, Consumer<ProjectsArgs> options) {
        return $_field("projects", new ProjectConnectionCgBuilder(), selection, new ProjectsArgs(), options);
    }

    /**
     * Projects within the grade.
     */
    public VulnerableProjectsByGradeCgBuilder projects(ProjectConnectionCgBuilder selection, Consumer<ProjectsArgs> options) {
        return $_field("projects", selection, new ProjectsArgs(), options);
    }

    /**
     * Arguments of <code>projects</code>. The required ones are always parameters of the method.
     */
    public static class ProjectsArgs extends CgFieldBuilder<ProjectsArgs> {

        public ProjectsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
