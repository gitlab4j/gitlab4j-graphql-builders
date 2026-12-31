package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class JiraServiceCgBuilder extends CgTypeBuilder<JiraServiceCgBuilder> {

    public JiraServiceCgBuilder() {
        super("JiraService");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public JiraServiceCgBuilder $_addAllFields() {
        $_field("active");
        $_field("serviceType");
        $_field("type");
        return this;
    }

    /**
     * Indicates if the service is active.
     */
    public JiraServiceCgBuilder active() {
        return $_field("active");
    }

    /**
     * Indicates if the service is active.
     */
    public JiraServiceCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of all Jira projects fetched through Jira REST API.
     */
    public JiraServiceCgBuilder projects(Consumer<JiraProjectConnectionCgBuilder> selection) {
        return $_field("projects", new JiraProjectConnectionCgBuilder(), selection);
    }

    /**
     * List of all Jira projects fetched through Jira REST API.
     */
    public JiraServiceCgBuilder projects(JiraProjectConnectionCgBuilder selection) {
        return $_field("projects", selection);
    }

    /**
     * List of all Jira projects fetched through Jira REST API.
     */
    public JiraServiceCgBuilder projects(Consumer<JiraProjectConnectionCgBuilder> selection, Consumer<ProjectsArgs> options) {
        return $_field("projects", new JiraProjectConnectionCgBuilder(), selection, new ProjectsArgs(), options);
    }

    /**
     * List of all Jira projects fetched through Jira REST API.
     */
    public JiraServiceCgBuilder projects(JiraProjectConnectionCgBuilder selection, Consumer<ProjectsArgs> options) {
        return $_field("projects", selection, new ProjectsArgs(), options);
    }

    /**
     * Type of the service.
     */
    public JiraServiceCgBuilder serviceType() {
        return $_field("serviceType");
    }

    /**
     * Type of the service.
     */
    public JiraServiceCgBuilder serviceType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("serviceType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Class name of the service.
     */
    public JiraServiceCgBuilder type() {
        return $_field("type");
    }

    /**
     * Class name of the service.
     */
    public JiraServiceCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>projects</code>. The required ones are always parameters of the method.
     */
    public static class ProjectsArgs extends CgFieldBuilder<ProjectsArgs> {

        public ProjectsArgs $_addAllArgs() {
            $_arg("name");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Project name or key.
         */
        public ProjectsArgs name() {
            return $_arg("name");
        }

        /**
         * Project name or key.
         */
        public ProjectsArgs name(Consumer<CgArgBuilder> options) {
            return $_arg("name", options);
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
