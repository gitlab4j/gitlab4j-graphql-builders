package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgTypeBuilder;

public class RegistrableCgBuilder extends CgTypeBuilder<RegistrableCgBuilder> {

    public RegistrableCgBuilder() {
        super("Registrable");
    }

    public RegistrableCgBuilder $_onAbuseReportUploadRegistry(Consumer<AbuseReportUploadRegistryCgBuilder> selection) {
        return $_on(new AbuseReportUploadRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onAbuseReportUploadRegistry(AbuseReportUploadRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onAchievementUploadRegistry(Consumer<AchievementUploadRegistryCgBuilder> selection) {
        return $_on(new AchievementUploadRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onAchievementUploadRegistry(AchievementUploadRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onAiVectorizableFileUploadRegistry(Consumer<AiVectorizableFileUploadRegistryCgBuilder> selection) {
        return $_on(new AiVectorizableFileUploadRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onAiVectorizableFileUploadRegistry(AiVectorizableFileUploadRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onAlertManagementMetricImageUploadRegistry(Consumer<AlertManagementMetricImageUploadRegistryCgBuilder> selection) {
        return $_on(new AlertManagementMetricImageUploadRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onAlertManagementMetricImageUploadRegistry(AlertManagementMetricImageUploadRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onAppearanceUploadRegistry(Consumer<AppearanceUploadRegistryCgBuilder> selection) {
        return $_on(new AppearanceUploadRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onAppearanceUploadRegistry(AppearanceUploadRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onBulkImportExportUploadUploadRegistry(Consumer<BulkImportExportUploadUploadRegistryCgBuilder> selection) {
        return $_on(new BulkImportExportUploadUploadRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onBulkImportExportUploadUploadRegistry(BulkImportExportUploadUploadRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onCiSecureFileRegistry(Consumer<CiSecureFileRegistryCgBuilder> selection) {
        return $_on(new CiSecureFileRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onCiSecureFileRegistry(CiSecureFileRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onContainerRepositoryRegistry(Consumer<ContainerRepositoryRegistryCgBuilder> selection) {
        return $_on(new ContainerRepositoryRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onContainerRepositoryRegistry(ContainerRepositoryRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onDependencyListExportPartUploadRegistry(Consumer<DependencyListExportPartUploadRegistryCgBuilder> selection) {
        return $_on(new DependencyListExportPartUploadRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onDependencyListExportPartUploadRegistry(DependencyListExportPartUploadRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onDependencyListExportUploadRegistry(Consumer<DependencyListExportUploadRegistryCgBuilder> selection) {
        return $_on(new DependencyListExportUploadRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onDependencyListExportUploadRegistry(DependencyListExportUploadRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onDependencyProxyBlobRegistry(Consumer<DependencyProxyBlobRegistryCgBuilder> selection) {
        return $_on(new DependencyProxyBlobRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onDependencyProxyBlobRegistry(DependencyProxyBlobRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onDependencyProxyManifestRegistry(Consumer<DependencyProxyManifestRegistryCgBuilder> selection) {
        return $_on(new DependencyProxyManifestRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onDependencyProxyManifestRegistry(DependencyProxyManifestRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onDesignManagementActionUploadRegistry(Consumer<DesignManagementActionUploadRegistryCgBuilder> selection) {
        return $_on(new DesignManagementActionUploadRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onDesignManagementActionUploadRegistry(DesignManagementActionUploadRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onDesignManagementRepositoryRegistry(Consumer<DesignManagementRepositoryRegistryCgBuilder> selection) {
        return $_on(new DesignManagementRepositoryRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onDesignManagementRepositoryRegistry(DesignManagementRepositoryRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onGroupUploadRegistry(Consumer<GroupUploadRegistryCgBuilder> selection) {
        return $_on(new GroupUploadRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onGroupUploadRegistry(GroupUploadRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onGroupWikiRepositoryRegistry(Consumer<GroupWikiRepositoryRegistryCgBuilder> selection) {
        return $_on(new GroupWikiRepositoryRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onGroupWikiRepositoryRegistry(GroupWikiRepositoryRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onImportExportUploadUploadRegistry(Consumer<ImportExportUploadUploadRegistryCgBuilder> selection) {
        return $_on(new ImportExportUploadUploadRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onImportExportUploadUploadRegistry(ImportExportUploadUploadRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onIssuableMetricImageUploadRegistry(Consumer<IssuableMetricImageUploadRegistryCgBuilder> selection) {
        return $_on(new IssuableMetricImageUploadRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onIssuableMetricImageUploadRegistry(IssuableMetricImageUploadRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onJobArtifactRegistry(Consumer<JobArtifactRegistryCgBuilder> selection) {
        return $_on(new JobArtifactRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onJobArtifactRegistry(JobArtifactRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onLfsObjectRegistry(Consumer<LfsObjectRegistryCgBuilder> selection) {
        return $_on(new LfsObjectRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onLfsObjectRegistry(LfsObjectRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onMergeRequestDiffRegistry(Consumer<MergeRequestDiffRegistryCgBuilder> selection) {
        return $_on(new MergeRequestDiffRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onMergeRequestDiffRegistry(MergeRequestDiffRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onOrganizationDetailUploadRegistry(Consumer<OrganizationDetailUploadRegistryCgBuilder> selection) {
        return $_on(new OrganizationDetailUploadRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onOrganizationDetailUploadRegistry(OrganizationDetailUploadRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onPackageFileRegistry(Consumer<PackageFileRegistryCgBuilder> selection) {
        return $_on(new PackageFileRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onPackageFileRegistry(PackageFileRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onPackagesDebianProjectComponentFileRegistry(Consumer<PackagesDebianProjectComponentFileRegistryCgBuilder> selection) {
        return $_on(new PackagesDebianProjectComponentFileRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onPackagesDebianProjectComponentFileRegistry(PackagesDebianProjectComponentFileRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onPackagesHelmMetadataCacheRegistry(Consumer<PackagesHelmMetadataCacheRegistryCgBuilder> selection) {
        return $_on(new PackagesHelmMetadataCacheRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onPackagesHelmMetadataCacheRegistry(PackagesHelmMetadataCacheRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onPackagesNugetSymbolRegistry(Consumer<PackagesNugetSymbolRegistryCgBuilder> selection) {
        return $_on(new PackagesNugetSymbolRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onPackagesNugetSymbolRegistry(PackagesNugetSymbolRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onPagesDeploymentRegistry(Consumer<PagesDeploymentRegistryCgBuilder> selection) {
        return $_on(new PagesDeploymentRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onPagesDeploymentRegistry(PagesDeploymentRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onPersonalSnippetUploadRegistry(Consumer<PersonalSnippetUploadRegistryCgBuilder> selection) {
        return $_on(new PersonalSnippetUploadRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onPersonalSnippetUploadRegistry(PersonalSnippetUploadRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onPipelineArtifactRegistry(Consumer<PipelineArtifactRegistryCgBuilder> selection) {
        return $_on(new PipelineArtifactRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onPipelineArtifactRegistry(PipelineArtifactRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onProjectImportExportRelationExportUploadUploadRegistry(Consumer<ProjectImportExportRelationExportUploadUploadRegistryCgBuilder> selection) {
        return $_on(new ProjectImportExportRelationExportUploadUploadRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onProjectImportExportRelationExportUploadUploadRegistry(ProjectImportExportRelationExportUploadUploadRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onProjectRepositoryRegistry(Consumer<ProjectRepositoryRegistryCgBuilder> selection) {
        return $_on(new ProjectRepositoryRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onProjectRepositoryRegistry(ProjectRepositoryRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onProjectTopicUploadRegistry(Consumer<ProjectTopicUploadRegistryCgBuilder> selection) {
        return $_on(new ProjectTopicUploadRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onProjectTopicUploadRegistry(ProjectTopicUploadRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onProjectUploadRegistry(Consumer<ProjectUploadRegistryCgBuilder> selection) {
        return $_on(new ProjectUploadRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onProjectUploadRegistry(ProjectUploadRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onProjectWikiRepositoryRegistry(Consumer<ProjectWikiRepositoryRegistryCgBuilder> selection) {
        return $_on(new ProjectWikiRepositoryRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onProjectWikiRepositoryRegistry(ProjectWikiRepositoryRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onSnippetRepositoryRegistry(Consumer<SnippetRepositoryRegistryCgBuilder> selection) {
        return $_on(new SnippetRepositoryRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onSnippetRepositoryRegistry(SnippetRepositoryRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onTerraformStateVersionRegistry(Consumer<TerraformStateVersionRegistryCgBuilder> selection) {
        return $_on(new TerraformStateVersionRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onTerraformStateVersionRegistry(TerraformStateVersionRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onUploadRegistry(Consumer<UploadRegistryCgBuilder> selection) {
        return $_on(new UploadRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onUploadRegistry(UploadRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onUserPermissionExportUploadUploadRegistry(Consumer<UserPermissionExportUploadUploadRegistryCgBuilder> selection) {
        return $_on(new UserPermissionExportUploadUploadRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onUserPermissionExportUploadUploadRegistry(UserPermissionExportUploadUploadRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onUserUploadRegistry(Consumer<UserUploadRegistryCgBuilder> selection) {
        return $_on(new UserUploadRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onUserUploadRegistry(UserUploadRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onVulnerabilityArchiveExportUploadRegistry(Consumer<VulnerabilityArchiveExportUploadRegistryCgBuilder> selection) {
        return $_on(new VulnerabilityArchiveExportUploadRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onVulnerabilityArchiveExportUploadRegistry(VulnerabilityArchiveExportUploadRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onVulnerabilityExportPartUploadRegistry(Consumer<VulnerabilityExportPartUploadRegistryCgBuilder> selection) {
        return $_on(new VulnerabilityExportPartUploadRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onVulnerabilityExportPartUploadRegistry(VulnerabilityExportPartUploadRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onVulnerabilityExportUploadRegistry(Consumer<VulnerabilityExportUploadRegistryCgBuilder> selection) {
        return $_on(new VulnerabilityExportUploadRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onVulnerabilityExportUploadRegistry(VulnerabilityExportUploadRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistrableCgBuilder $_onVulnerabilityRemediationUploadRegistry(Consumer<VulnerabilityRemediationUploadRegistryCgBuilder> selection) {
        return $_on(new VulnerabilityRemediationUploadRegistryCgBuilder(), selection);
    }

    public RegistrableCgBuilder $_onVulnerabilityRemediationUploadRegistry(VulnerabilityRemediationUploadRegistryCgBuilder selection) {
        return $_on(selection);
    }
}
