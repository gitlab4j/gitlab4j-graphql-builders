package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a vulnerabilities widget
 */
public class WorkItemWidgetVulnerabilitiesCgBuilder extends CgTypeBuilder<WorkItemWidgetVulnerabilitiesCgBuilder> {

    public WorkItemWidgetVulnerabilitiesCgBuilder() {
        super("WorkItemWidgetVulnerabilities");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetVulnerabilitiesCgBuilder $_addAllFields() {
        $_field("type");
        return this;
    }

    /**
     * Related vulnerabilities of the work item. Introduced in GitLab 17.10: Status: Experiment.
     */
    public WorkItemWidgetVulnerabilitiesCgBuilder relatedVulnerabilities(Consumer<CountableVulnerabilityConnectionCgBuilder> selection) {
        return $_field("relatedVulnerabilities", new CountableVulnerabilityConnectionCgBuilder(), selection);
    }

    /**
     * Related vulnerabilities of the work item. Introduced in GitLab 17.10: Status: Experiment.
     */
    public WorkItemWidgetVulnerabilitiesCgBuilder relatedVulnerabilities(CountableVulnerabilityConnectionCgBuilder selection) {
        return $_field("relatedVulnerabilities", selection);
    }

    /**
     * Related vulnerabilities of the work item. Introduced in GitLab 17.10: Status: Experiment.
     */
    public WorkItemWidgetVulnerabilitiesCgBuilder relatedVulnerabilities(Consumer<CountableVulnerabilityConnectionCgBuilder> selection, Consumer<RelatedVulnerabilitiesArgs> options) {
        return $_field("relatedVulnerabilities", new CountableVulnerabilityConnectionCgBuilder(), selection, new RelatedVulnerabilitiesArgs(), options);
    }

    /**
     * Related vulnerabilities of the work item. Introduced in GitLab 17.10: Status: Experiment.
     */
    public WorkItemWidgetVulnerabilitiesCgBuilder relatedVulnerabilities(CountableVulnerabilityConnectionCgBuilder selection, Consumer<RelatedVulnerabilitiesArgs> options) {
        return $_field("relatedVulnerabilities", selection, new RelatedVulnerabilitiesArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetVulnerabilitiesCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetVulnerabilitiesCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>relatedVulnerabilities</code>. The required ones are always parameters of the method.
     */
    public static class RelatedVulnerabilitiesArgs extends CgFieldBuilder<RelatedVulnerabilitiesArgs> {

        public RelatedVulnerabilitiesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RelatedVulnerabilitiesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RelatedVulnerabilitiesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RelatedVulnerabilitiesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RelatedVulnerabilitiesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RelatedVulnerabilitiesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RelatedVulnerabilitiesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RelatedVulnerabilitiesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RelatedVulnerabilitiesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
