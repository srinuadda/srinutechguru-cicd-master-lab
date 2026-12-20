# SrinuTechGuru CI/CD Master Lab (2026)

Reference stack: Apple Silicon Mac mini | Java 17 | Maven 3 | Jenkins | SonarQube (9000) | Nexus 3 (8081) | Tomcat 11 (8088) | OrbStack | KinD (`cka`) | ArgoCD (`argocd.localhost`)

## Projects
1. `p01-maven-war-tomcat11` - Reference Jenkinsfile -> SonarQube -> Nexus -> Derby -> Tomcat 11
2. `p02-maven-war-docker-trivy` - Multi-arch Docker Buildx + Trivy fs/image scans
3. `p03-kustomize-kind-6env` - Kustomize base + 6 overlays (`dev` to `prod`)
4. `p04-argocd-gitops-hooks` - ArgoCD ApplicationSet, sync-waves, hooks & Slack alerts
