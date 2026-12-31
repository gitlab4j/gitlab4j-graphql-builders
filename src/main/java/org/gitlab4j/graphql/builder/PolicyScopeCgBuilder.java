package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class PolicyScopeCgBuilder extends CgTypeBuilder<PolicyScopeCgBuilder> {

    public PolicyScopeCgBuilder() {
        super("PolicyScope");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PolicyScopeCgBuilder $_addAllFields() {
        $_field("excludingArchivedProjects");
        $_field("excludingPersonalProjects");
        return this;
    }

    /**
     * Compliance Frameworks linked to the policy.
     */
    public PolicyScopeCgBuilder complianceFrameworks(Consumer<ComplianceFrameworkConnectionCgBuilder> selection) {
        return $_field("complianceFrameworks", new ComplianceFrameworkConnectionCgBuilder(), selection);
    }

    /**
     * Compliance Frameworks linked to the policy.
     */
    public PolicyScopeCgBuilder complianceFrameworks(ComplianceFrameworkConnectionCgBuilder selection) {
        return $_field("complianceFrameworks", selection);
    }

    /**
     * Compliance Frameworks linked to the policy.
     */
    public PolicyScopeCgBuilder complianceFrameworks(Consumer<ComplianceFrameworkConnectionCgBuilder> selection, Consumer<ComplianceFrameworksArgs> options) {
        return $_field("complianceFrameworks", new ComplianceFrameworkConnectionCgBuilder(), selection, new ComplianceFrameworksArgs(), options);
    }

    /**
     * Compliance Frameworks linked to the policy.
     */
    public PolicyScopeCgBuilder complianceFrameworks(ComplianceFrameworkConnectionCgBuilder selection, Consumer<ComplianceFrameworksArgs> options) {
        return $_field("complianceFrameworks", selection, new ComplianceFrameworksArgs(), options);
    }

    /**
     * Application security attributes that the policy does not apply to. Introduced in GitLab 19.0: Status: Experiment.
     */
    public PolicyScopeCgBuilder excludingApplicationAttributes(Consumer<SecurityAttributeConnectionCgBuilder> selection) {
        return $_field("excludingApplicationAttributes", new SecurityAttributeConnectionCgBuilder(), selection);
    }

    /**
     * Application security attributes that the policy does not apply to. Introduced in GitLab 19.0: Status: Experiment.
     */
    public PolicyScopeCgBuilder excludingApplicationAttributes(SecurityAttributeConnectionCgBuilder selection) {
        return $_field("excludingApplicationAttributes", selection);
    }

    /**
     * Application security attributes that the policy does not apply to. Introduced in GitLab 19.0: Status: Experiment.
     */
    public PolicyScopeCgBuilder excludingApplicationAttributes(Consumer<SecurityAttributeConnectionCgBuilder> selection, Consumer<ExcludingApplicationAttributesArgs> options) {
        return $_field("excludingApplicationAttributes", new SecurityAttributeConnectionCgBuilder(), selection, new ExcludingApplicationAttributesArgs(), options);
    }

    /**
     * Application security attributes that the policy does not apply to. Introduced in GitLab 19.0: Status: Experiment.
     */
    public PolicyScopeCgBuilder excludingApplicationAttributes(SecurityAttributeConnectionCgBuilder selection, Consumer<ExcludingApplicationAttributesArgs> options) {
        return $_field("excludingApplicationAttributes", selection, new ExcludingApplicationAttributesArgs(), options);
    }

    /**
     * Boolean indicating whether archived projects are excluded from the policy.
     */
    public PolicyScopeCgBuilder excludingArchivedProjects() {
        return $_field("excludingArchivedProjects");
    }

    /**
     * Boolean indicating whether archived projects are excluded from the policy.
     */
    public PolicyScopeCgBuilder excludingArchivedProjects(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("excludingArchivedProjects", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Business Impact security attributes that the policy does not apply to. Introduced in GitLab 18.11: Status: Experiment.
     */
    public PolicyScopeCgBuilder excludingBusinessImpactAttributes(Consumer<SecurityAttributeConnectionCgBuilder> selection) {
        return $_field("excludingBusinessImpactAttributes", new SecurityAttributeConnectionCgBuilder(), selection);
    }

    /**
     * Business Impact security attributes that the policy does not apply to. Introduced in GitLab 18.11: Status: Experiment.
     */
    public PolicyScopeCgBuilder excludingBusinessImpactAttributes(SecurityAttributeConnectionCgBuilder selection) {
        return $_field("excludingBusinessImpactAttributes", selection);
    }

    /**
     * Business Impact security attributes that the policy does not apply to. Introduced in GitLab 18.11: Status: Experiment.
     */
    public PolicyScopeCgBuilder excludingBusinessImpactAttributes(Consumer<SecurityAttributeConnectionCgBuilder> selection, Consumer<ExcludingBusinessImpactAttributesArgs> options) {
        return $_field("excludingBusinessImpactAttributes", new SecurityAttributeConnectionCgBuilder(), selection, new ExcludingBusinessImpactAttributesArgs(), options);
    }

    /**
     * Business Impact security attributes that the policy does not apply to. Introduced in GitLab 18.11: Status: Experiment.
     */
    public PolicyScopeCgBuilder excludingBusinessImpactAttributes(SecurityAttributeConnectionCgBuilder selection, Consumer<ExcludingBusinessImpactAttributesArgs> options) {
        return $_field("excludingBusinessImpactAttributes", selection, new ExcludingBusinessImpactAttributesArgs(), options);
    }

    /**
     * Business Unit security attributes that the policy does not apply to. Introduced in GitLab 19.1: Status: Experiment.
     */
    public PolicyScopeCgBuilder excludingBusinessUnitAttributes(Consumer<SecurityAttributeConnectionCgBuilder> selection) {
        return $_field("excludingBusinessUnitAttributes", new SecurityAttributeConnectionCgBuilder(), selection);
    }

    /**
     * Business Unit security attributes that the policy does not apply to. Introduced in GitLab 19.1: Status: Experiment.
     */
    public PolicyScopeCgBuilder excludingBusinessUnitAttributes(SecurityAttributeConnectionCgBuilder selection) {
        return $_field("excludingBusinessUnitAttributes", selection);
    }

    /**
     * Business Unit security attributes that the policy does not apply to. Introduced in GitLab 19.1: Status: Experiment.
     */
    public PolicyScopeCgBuilder excludingBusinessUnitAttributes(Consumer<SecurityAttributeConnectionCgBuilder> selection, Consumer<ExcludingBusinessUnitAttributesArgs> options) {
        return $_field("excludingBusinessUnitAttributes", new SecurityAttributeConnectionCgBuilder(), selection, new ExcludingBusinessUnitAttributesArgs(), options);
    }

    /**
     * Business Unit security attributes that the policy does not apply to. Introduced in GitLab 19.1: Status: Experiment.
     */
    public PolicyScopeCgBuilder excludingBusinessUnitAttributes(SecurityAttributeConnectionCgBuilder selection, Consumer<ExcludingBusinessUnitAttributesArgs> options) {
        return $_field("excludingBusinessUnitAttributes", selection, new ExcludingBusinessUnitAttributesArgs(), options);
    }

    /**
     * Exposure security attributes that the policy does not apply to. Introduced in GitLab 19.1: Status: Experiment.
     */
    public PolicyScopeCgBuilder excludingExposureAttributes(Consumer<SecurityAttributeConnectionCgBuilder> selection) {
        return $_field("excludingExposureAttributes", new SecurityAttributeConnectionCgBuilder(), selection);
    }

    /**
     * Exposure security attributes that the policy does not apply to. Introduced in GitLab 19.1: Status: Experiment.
     */
    public PolicyScopeCgBuilder excludingExposureAttributes(SecurityAttributeConnectionCgBuilder selection) {
        return $_field("excludingExposureAttributes", selection);
    }

    /**
     * Exposure security attributes that the policy does not apply to. Introduced in GitLab 19.1: Status: Experiment.
     */
    public PolicyScopeCgBuilder excludingExposureAttributes(Consumer<SecurityAttributeConnectionCgBuilder> selection, Consumer<ExcludingExposureAttributesArgs> options) {
        return $_field("excludingExposureAttributes", new SecurityAttributeConnectionCgBuilder(), selection, new ExcludingExposureAttributesArgs(), options);
    }

    /**
     * Exposure security attributes that the policy does not apply to. Introduced in GitLab 19.1: Status: Experiment.
     */
    public PolicyScopeCgBuilder excludingExposureAttributes(SecurityAttributeConnectionCgBuilder selection, Consumer<ExcludingExposureAttributesArgs> options) {
        return $_field("excludingExposureAttributes", selection, new ExcludingExposureAttributesArgs(), options);
    }

    /**
     * Groups to which the policy should not be applied.
     */
    public PolicyScopeCgBuilder excludingGroups(Consumer<GroupConnectionCgBuilder> selection) {
        return $_field("excludingGroups", new GroupConnectionCgBuilder(), selection);
    }

    /**
     * Groups to which the policy should not be applied.
     */
    public PolicyScopeCgBuilder excludingGroups(GroupConnectionCgBuilder selection) {
        return $_field("excludingGroups", selection);
    }

    /**
     * Groups to which the policy should not be applied.
     */
    public PolicyScopeCgBuilder excludingGroups(Consumer<GroupConnectionCgBuilder> selection, Consumer<ExcludingGroupsArgs> options) {
        return $_field("excludingGroups", new GroupConnectionCgBuilder(), selection, new ExcludingGroupsArgs(), options);
    }

    /**
     * Groups to which the policy should not be applied.
     */
    public PolicyScopeCgBuilder excludingGroups(GroupConnectionCgBuilder selection, Consumer<ExcludingGroupsArgs> options) {
        return $_field("excludingGroups", selection, new ExcludingGroupsArgs(), options);
    }

    /**
     * Boolean indicating whether personal projects are excluded from the policy.
     */
    public PolicyScopeCgBuilder excludingPersonalProjects() {
        return $_field("excludingPersonalProjects");
    }

    /**
     * Boolean indicating whether personal projects are excluded from the policy.
     */
    public PolicyScopeCgBuilder excludingPersonalProjects(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("excludingPersonalProjects", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Projects to which the policy should not be applied.
     */
    public PolicyScopeCgBuilder excludingProjects(Consumer<ProjectConnectionCgBuilder> selection) {
        return $_field("excludingProjects", new ProjectConnectionCgBuilder(), selection);
    }

    /**
     * Projects to which the policy should not be applied.
     */
    public PolicyScopeCgBuilder excludingProjects(ProjectConnectionCgBuilder selection) {
        return $_field("excludingProjects", selection);
    }

    /**
     * Projects to which the policy should not be applied.
     */
    public PolicyScopeCgBuilder excludingProjects(Consumer<ProjectConnectionCgBuilder> selection, Consumer<ExcludingProjectsArgs> options) {
        return $_field("excludingProjects", new ProjectConnectionCgBuilder(), selection, new ExcludingProjectsArgs(), options);
    }

    /**
     * Projects to which the policy should not be applied.
     */
    public PolicyScopeCgBuilder excludingProjects(ProjectConnectionCgBuilder selection, Consumer<ExcludingProjectsArgs> options) {
        return $_field("excludingProjects", selection, new ExcludingProjectsArgs(), options);
    }

    /**
     * Application security attributes that the policy applies to. Introduced in GitLab 19.0: Status: Experiment.
     */
    public PolicyScopeCgBuilder includingApplicationAttributes(Consumer<SecurityAttributeConnectionCgBuilder> selection) {
        return $_field("includingApplicationAttributes", new SecurityAttributeConnectionCgBuilder(), selection);
    }

    /**
     * Application security attributes that the policy applies to. Introduced in GitLab 19.0: Status: Experiment.
     */
    public PolicyScopeCgBuilder includingApplicationAttributes(SecurityAttributeConnectionCgBuilder selection) {
        return $_field("includingApplicationAttributes", selection);
    }

    /**
     * Application security attributes that the policy applies to. Introduced in GitLab 19.0: Status: Experiment.
     */
    public PolicyScopeCgBuilder includingApplicationAttributes(Consumer<SecurityAttributeConnectionCgBuilder> selection, Consumer<IncludingApplicationAttributesArgs> options) {
        return $_field("includingApplicationAttributes", new SecurityAttributeConnectionCgBuilder(), selection, new IncludingApplicationAttributesArgs(), options);
    }

    /**
     * Application security attributes that the policy applies to. Introduced in GitLab 19.0: Status: Experiment.
     */
    public PolicyScopeCgBuilder includingApplicationAttributes(SecurityAttributeConnectionCgBuilder selection, Consumer<IncludingApplicationAttributesArgs> options) {
        return $_field("includingApplicationAttributes", selection, new IncludingApplicationAttributesArgs(), options);
    }

    /**
     * Business Impact security attributes that the policy applies to. Introduced in GitLab 18.11: Status: Experiment.
     */
    public PolicyScopeCgBuilder includingBusinessImpactAttributes(Consumer<SecurityAttributeConnectionCgBuilder> selection) {
        return $_field("includingBusinessImpactAttributes", new SecurityAttributeConnectionCgBuilder(), selection);
    }

    /**
     * Business Impact security attributes that the policy applies to. Introduced in GitLab 18.11: Status: Experiment.
     */
    public PolicyScopeCgBuilder includingBusinessImpactAttributes(SecurityAttributeConnectionCgBuilder selection) {
        return $_field("includingBusinessImpactAttributes", selection);
    }

    /**
     * Business Impact security attributes that the policy applies to. Introduced in GitLab 18.11: Status: Experiment.
     */
    public PolicyScopeCgBuilder includingBusinessImpactAttributes(Consumer<SecurityAttributeConnectionCgBuilder> selection, Consumer<IncludingBusinessImpactAttributesArgs> options) {
        return $_field("includingBusinessImpactAttributes", new SecurityAttributeConnectionCgBuilder(), selection, new IncludingBusinessImpactAttributesArgs(), options);
    }

    /**
     * Business Impact security attributes that the policy applies to. Introduced in GitLab 18.11: Status: Experiment.
     */
    public PolicyScopeCgBuilder includingBusinessImpactAttributes(SecurityAttributeConnectionCgBuilder selection, Consumer<IncludingBusinessImpactAttributesArgs> options) {
        return $_field("includingBusinessImpactAttributes", selection, new IncludingBusinessImpactAttributesArgs(), options);
    }

    /**
     * Business Unit security attributes that the policy applies to. Introduced in GitLab 19.1: Status: Experiment.
     */
    public PolicyScopeCgBuilder includingBusinessUnitAttributes(Consumer<SecurityAttributeConnectionCgBuilder> selection) {
        return $_field("includingBusinessUnitAttributes", new SecurityAttributeConnectionCgBuilder(), selection);
    }

    /**
     * Business Unit security attributes that the policy applies to. Introduced in GitLab 19.1: Status: Experiment.
     */
    public PolicyScopeCgBuilder includingBusinessUnitAttributes(SecurityAttributeConnectionCgBuilder selection) {
        return $_field("includingBusinessUnitAttributes", selection);
    }

    /**
     * Business Unit security attributes that the policy applies to. Introduced in GitLab 19.1: Status: Experiment.
     */
    public PolicyScopeCgBuilder includingBusinessUnitAttributes(Consumer<SecurityAttributeConnectionCgBuilder> selection, Consumer<IncludingBusinessUnitAttributesArgs> options) {
        return $_field("includingBusinessUnitAttributes", new SecurityAttributeConnectionCgBuilder(), selection, new IncludingBusinessUnitAttributesArgs(), options);
    }

    /**
     * Business Unit security attributes that the policy applies to. Introduced in GitLab 19.1: Status: Experiment.
     */
    public PolicyScopeCgBuilder includingBusinessUnitAttributes(SecurityAttributeConnectionCgBuilder selection, Consumer<IncludingBusinessUnitAttributesArgs> options) {
        return $_field("includingBusinessUnitAttributes", selection, new IncludingBusinessUnitAttributesArgs(), options);
    }

    /**
     * Exposure security attributes that the policy applies to. Introduced in GitLab 19.1: Status: Experiment.
     */
    public PolicyScopeCgBuilder includingExposureAttributes(Consumer<SecurityAttributeConnectionCgBuilder> selection) {
        return $_field("includingExposureAttributes", new SecurityAttributeConnectionCgBuilder(), selection);
    }

    /**
     * Exposure security attributes that the policy applies to. Introduced in GitLab 19.1: Status: Experiment.
     */
    public PolicyScopeCgBuilder includingExposureAttributes(SecurityAttributeConnectionCgBuilder selection) {
        return $_field("includingExposureAttributes", selection);
    }

    /**
     * Exposure security attributes that the policy applies to. Introduced in GitLab 19.1: Status: Experiment.
     */
    public PolicyScopeCgBuilder includingExposureAttributes(Consumer<SecurityAttributeConnectionCgBuilder> selection, Consumer<IncludingExposureAttributesArgs> options) {
        return $_field("includingExposureAttributes", new SecurityAttributeConnectionCgBuilder(), selection, new IncludingExposureAttributesArgs(), options);
    }

    /**
     * Exposure security attributes that the policy applies to. Introduced in GitLab 19.1: Status: Experiment.
     */
    public PolicyScopeCgBuilder includingExposureAttributes(SecurityAttributeConnectionCgBuilder selection, Consumer<IncludingExposureAttributesArgs> options) {
        return $_field("includingExposureAttributes", selection, new IncludingExposureAttributesArgs(), options);
    }

    /**
     * Groups to which the policy should be applied.
     */
    public PolicyScopeCgBuilder includingGroups(Consumer<GroupConnectionCgBuilder> selection) {
        return $_field("includingGroups", new GroupConnectionCgBuilder(), selection);
    }

    /**
     * Groups to which the policy should be applied.
     */
    public PolicyScopeCgBuilder includingGroups(GroupConnectionCgBuilder selection) {
        return $_field("includingGroups", selection);
    }

    /**
     * Groups to which the policy should be applied.
     */
    public PolicyScopeCgBuilder includingGroups(Consumer<GroupConnectionCgBuilder> selection, Consumer<IncludingGroupsArgs> options) {
        return $_field("includingGroups", new GroupConnectionCgBuilder(), selection, new IncludingGroupsArgs(), options);
    }

    /**
     * Groups to which the policy should be applied.
     */
    public PolicyScopeCgBuilder includingGroups(GroupConnectionCgBuilder selection, Consumer<IncludingGroupsArgs> options) {
        return $_field("includingGroups", selection, new IncludingGroupsArgs(), options);
    }

    /**
     * Projects to which the policy should be applied.
     */
    public PolicyScopeCgBuilder includingProjects(Consumer<ProjectConnectionCgBuilder> selection) {
        return $_field("includingProjects", new ProjectConnectionCgBuilder(), selection);
    }

    /**
     * Projects to which the policy should be applied.
     */
    public PolicyScopeCgBuilder includingProjects(ProjectConnectionCgBuilder selection) {
        return $_field("includingProjects", selection);
    }

    /**
     * Projects to which the policy should be applied.
     */
    public PolicyScopeCgBuilder includingProjects(Consumer<ProjectConnectionCgBuilder> selection, Consumer<IncludingProjectsArgs> options) {
        return $_field("includingProjects", new ProjectConnectionCgBuilder(), selection, new IncludingProjectsArgs(), options);
    }

    /**
     * Projects to which the policy should be applied.
     */
    public PolicyScopeCgBuilder includingProjects(ProjectConnectionCgBuilder selection, Consumer<IncludingProjectsArgs> options) {
        return $_field("includingProjects", selection, new IncludingProjectsArgs(), options);
    }

    /**
     * Specifies how multiple policy scope conditions are combined. Introduced in GitLab 18.10: Status: Experiment.
     */
    public PolicyScopeCgBuilder matchMode() {
        return $_field("matchMode");
    }

    /**
     * Specifies how multiple policy scope conditions are combined. Introduced in GitLab 18.10: Status: Experiment.
     */
    public PolicyScopeCgBuilder matchMode(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("matchMode", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>complianceFrameworks</code>. The required ones are always parameters of the method.
     */
    public static class ComplianceFrameworksArgs extends CgFieldBuilder<ComplianceFrameworksArgs> {

        public ComplianceFrameworksArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ComplianceFrameworksArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ComplianceFrameworksArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ComplianceFrameworksArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ComplianceFrameworksArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ComplianceFrameworksArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ComplianceFrameworksArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ComplianceFrameworksArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ComplianceFrameworksArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>excludingApplicationAttributes</code>. The required ones are always parameters of the method.
     */
    public static class ExcludingApplicationAttributesArgs extends CgFieldBuilder<ExcludingApplicationAttributesArgs> {

        public ExcludingApplicationAttributesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ExcludingApplicationAttributesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ExcludingApplicationAttributesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ExcludingApplicationAttributesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ExcludingApplicationAttributesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ExcludingApplicationAttributesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ExcludingApplicationAttributesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ExcludingApplicationAttributesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ExcludingApplicationAttributesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>excludingBusinessImpactAttributes</code>. The required ones are always parameters of the method.
     */
    public static class ExcludingBusinessImpactAttributesArgs extends CgFieldBuilder<ExcludingBusinessImpactAttributesArgs> {

        public ExcludingBusinessImpactAttributesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ExcludingBusinessImpactAttributesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ExcludingBusinessImpactAttributesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ExcludingBusinessImpactAttributesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ExcludingBusinessImpactAttributesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ExcludingBusinessImpactAttributesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ExcludingBusinessImpactAttributesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ExcludingBusinessImpactAttributesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ExcludingBusinessImpactAttributesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>excludingBusinessUnitAttributes</code>. The required ones are always parameters of the method.
     */
    public static class ExcludingBusinessUnitAttributesArgs extends CgFieldBuilder<ExcludingBusinessUnitAttributesArgs> {

        public ExcludingBusinessUnitAttributesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ExcludingBusinessUnitAttributesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ExcludingBusinessUnitAttributesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ExcludingBusinessUnitAttributesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ExcludingBusinessUnitAttributesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ExcludingBusinessUnitAttributesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ExcludingBusinessUnitAttributesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ExcludingBusinessUnitAttributesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ExcludingBusinessUnitAttributesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>excludingExposureAttributes</code>. The required ones are always parameters of the method.
     */
    public static class ExcludingExposureAttributesArgs extends CgFieldBuilder<ExcludingExposureAttributesArgs> {

        public ExcludingExposureAttributesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ExcludingExposureAttributesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ExcludingExposureAttributesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ExcludingExposureAttributesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ExcludingExposureAttributesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ExcludingExposureAttributesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ExcludingExposureAttributesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ExcludingExposureAttributesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ExcludingExposureAttributesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>excludingGroups</code>. The required ones are always parameters of the method.
     */
    public static class ExcludingGroupsArgs extends CgFieldBuilder<ExcludingGroupsArgs> {

        public ExcludingGroupsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ExcludingGroupsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ExcludingGroupsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ExcludingGroupsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ExcludingGroupsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ExcludingGroupsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ExcludingGroupsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ExcludingGroupsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ExcludingGroupsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>excludingProjects</code>. The required ones are always parameters of the method.
     */
    public static class ExcludingProjectsArgs extends CgFieldBuilder<ExcludingProjectsArgs> {

        public ExcludingProjectsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ExcludingProjectsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ExcludingProjectsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ExcludingProjectsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ExcludingProjectsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ExcludingProjectsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ExcludingProjectsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ExcludingProjectsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ExcludingProjectsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>includingApplicationAttributes</code>. The required ones are always parameters of the method.
     */
    public static class IncludingApplicationAttributesArgs extends CgFieldBuilder<IncludingApplicationAttributesArgs> {

        public IncludingApplicationAttributesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IncludingApplicationAttributesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IncludingApplicationAttributesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IncludingApplicationAttributesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IncludingApplicationAttributesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IncludingApplicationAttributesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IncludingApplicationAttributesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IncludingApplicationAttributesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IncludingApplicationAttributesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>includingBusinessImpactAttributes</code>. The required ones are always parameters of the method.
     */
    public static class IncludingBusinessImpactAttributesArgs extends CgFieldBuilder<IncludingBusinessImpactAttributesArgs> {

        public IncludingBusinessImpactAttributesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IncludingBusinessImpactAttributesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IncludingBusinessImpactAttributesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IncludingBusinessImpactAttributesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IncludingBusinessImpactAttributesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IncludingBusinessImpactAttributesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IncludingBusinessImpactAttributesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IncludingBusinessImpactAttributesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IncludingBusinessImpactAttributesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>includingBusinessUnitAttributes</code>. The required ones are always parameters of the method.
     */
    public static class IncludingBusinessUnitAttributesArgs extends CgFieldBuilder<IncludingBusinessUnitAttributesArgs> {

        public IncludingBusinessUnitAttributesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IncludingBusinessUnitAttributesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IncludingBusinessUnitAttributesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IncludingBusinessUnitAttributesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IncludingBusinessUnitAttributesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IncludingBusinessUnitAttributesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IncludingBusinessUnitAttributesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IncludingBusinessUnitAttributesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IncludingBusinessUnitAttributesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>includingExposureAttributes</code>. The required ones are always parameters of the method.
     */
    public static class IncludingExposureAttributesArgs extends CgFieldBuilder<IncludingExposureAttributesArgs> {

        public IncludingExposureAttributesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IncludingExposureAttributesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IncludingExposureAttributesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IncludingExposureAttributesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IncludingExposureAttributesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IncludingExposureAttributesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IncludingExposureAttributesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IncludingExposureAttributesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IncludingExposureAttributesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>includingGroups</code>. The required ones are always parameters of the method.
     */
    public static class IncludingGroupsArgs extends CgFieldBuilder<IncludingGroupsArgs> {

        public IncludingGroupsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IncludingGroupsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IncludingGroupsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IncludingGroupsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IncludingGroupsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IncludingGroupsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IncludingGroupsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IncludingGroupsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IncludingGroupsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>includingProjects</code>. The required ones are always parameters of the method.
     */
    public static class IncludingProjectsArgs extends CgFieldBuilder<IncludingProjectsArgs> {

        public IncludingProjectsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IncludingProjectsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IncludingProjectsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IncludingProjectsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IncludingProjectsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IncludingProjectsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IncludingProjectsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IncludingProjectsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IncludingProjectsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
