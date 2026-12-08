# Deployment guide (Azure App Service)

The repository includes a manual GitHub Actions workflow for deploying the packaged JAR to an Azure Web App. It runs only when a maintainer explicitly starts `Deploy to Azure` from the Actions tab.

## One-time setup

1. Create an Azure Web App configured for Java 21 on Linux.
2. Configure app settings for `SPRING_PROFILES_ACTIVE=mysql`, `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, `COPILOT_STUDIO_ENDPOINT`, and `COPILOT_STUDIO_BEARER_TOKEN` as applicable.
3. Store `AZURE_WEBAPP_NAME` and `AZURE_WEBAPP_PUBLISH_PROFILE` as GitHub Actions secrets.
4. Restrict database access to the application environment and require HTTPS.
5. Run the CI workflow and review its test reports before starting deployment.

## Deploy

Use GitHub Actions > Deploy to Azure > Run workflow. The workflow packages the JAR and deploys it. Verify the health endpoint and browser page, then retain the workflow run and deployment screenshots with the project evidence.
