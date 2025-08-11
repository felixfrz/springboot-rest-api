# Spring Boot REST API with DevOps Pipeline

A complete Spring Boot REST API project with comprehensive DevOps pipeline including SonarQube code analysis, Ansible infrastructure automation, and Concourse CI/CD.

## 🚀 Features

- **Spring Boot REST API** with Student management endpoints
- **Docker containerization** with multi-stage builds
- **SonarQube integration** for code quality and coverage analysis
- **Ansible automation** for infrastructure provisioning
- **Concourse CI/CD pipeline** with automated deployments
- **Multi-environment support** (staging, production)
- **Health checks** and monitoring

## 📋 Prerequisites

- Java 21+
- Maven 3.9+
- Docker & Docker Compose
- Ansible 2.9+
- Concourse CI server
- SonarQube server (can be deployed via Ansible)

## 🏗️ Project Structure

```
├── src/main/java/              # Spring Boot application source
├── src/test/java/              # Unit tests
├── ansible/                    # Ansible automation
│   ├── playbooks/             # Ansible playbooks
│   ├── inventory/             # Host inventories
│   ├── templates/             # Configuration templates
│   └── ansible.cfg            # Ansible configuration
├── concourse/                 # Concourse CI/CD
│   ├── pipelines/             # Pipeline definitions
│   └── tasks/                 # Task definitions
├── docker-compose.yml         # Multi-service setup
├── Dockerfile                 # Application containerization
├── sonar-project.properties   # SonarQube configuration
└── pom.xml                    # Maven configuration
```

## 🚀 Quick Start

### 1. Local Development

```bash
# Clone the repository
git clone <repository-url>
cd springboot-rest-api

# Run tests
mvn clean test

# Build application
mvn clean package

# Run locally
mvn spring-boot:run
```

### 2. Docker Deployment

```bash
# Build and run with Docker Compose (includes SonarQube)
docker-compose up -d

# Access services
# - Spring Boot App: http://localhost:8080
# - SonarQube: http://localhost:9000 (admin/admin)
```

### 3. SonarQube Analysis

```bash
# Run SonarQube analysis
mvn clean verify sonar:sonar \
  -Dsonar.host.url=http://localhost:9000 \
  -Dsonar.login=admin \
  -Dsonar.password=admin
```

## 📊 API Endpoints

### Student Management
- `GET /students` - Get all students
- `GET /students/student` - Get single student
- `GET /students/{id}/{firstName}/{lastName}` - Get student by path variables
- `GET /students/query` - Get student by query parameters
- `POST /students/create` - Create new student
- `PUT /students/{id}/update` - Update student
- `DELETE /students/{id}/delete` - Delete student

### Health Check
- `GET /actuator/health` - Application health status

## 🔧 Configuration

### Environment Variables

```bash
# Spring Boot
SPRING_PROFILES_ACTIVE=development|staging|production

# SonarQube
SONAR_HOST_URL=http://sonarqube:9000
SONAR_TOKEN=your-sonar-token

# Docker Registry
DOCKER_REGISTRY=your-registry
DOCKER_USERNAME=your-username
DOCKER_PASSWORD=your-password
```

### Concourse Variables

Configure the following variables in your Concourse pipeline:

```
github-username=your-github-username
github-repo-name=springboot-rest-api
github-private-key=your-github-private-key
docker-registry=your-docker-registry
docker-username=your-docker-username
docker-password=your-docker-password
sonar-host-url=http://your-sonar-server:9000
sonar-login=your-sonar-username
sonar-password=your-sonar-password
ansible-vault-password=your-vault-password
```

## 🏗️ Infrastructure Setup

### Deploy SonarQube with Ansible

```bash
cd ansible

# Update inventory with your hosts
vim inventory/hosts.yml

# Deploy SonarQube infrastructure
ansible-playbook -i inventory/hosts.yml playbooks/sonarqube-setup.yml

# For specific environment
ansible-playbook -i inventory/hosts.yml playbooks/sonarqube-setup.yml --limit=development
```

### Concourse Pipeline Setup

```bash
# Set pipeline
fly -t your-target set-pipeline \
  -p springboot-pipeline \
  -c concourse/pipelines/springboot-pipeline.yml \
  --var github-username=your-username \
  --var github-repo-name=springboot-rest-api \
  --var docker-registry=your-registry

# Unpause pipeline
fly -t your-target unpause-pipeline -p springboot-pipeline
```

## 🔄 CI/CD Workflow

### Concourse Pipeline

1. **Source Control** → Pull from GitHub repository
2. **Test & Build** → Maven test and build with version management
3. **SonarQube Analysis** → Code quality and coverage analysis with quality gate validation
4. **Docker Image Build** → Build and push container image to registry
5. **Staging Deployment** → Automatic deployment to staging environment
6. **Production Deployment** → Manual deployment to production with rollback capability

## 🚀 Deployment

### Staging Deployment

```bash
# Automatic deployment triggered by successful pipeline execution
# Push to main branch triggers the pipeline automatically
git push origin main

# Manual trigger via Concourse
fly -t your-target trigger-job -j springboot-pipeline/test-and-build
```

### Production Deployment

```bash
# Manual trigger via Concourse (requires staging deployment to pass)
fly -t your-target trigger-job -j springboot-pipeline/deploy-production

# Check pipeline status
fly -t your-target pipelines
```

## 📊 Monitoring & Health Checks

### Application Health
```bash
# Health check endpoint
curl http://localhost:8080/actuator/health

# Application info
curl http://localhost:8080/actuator/info
```

### SonarQube Metrics
- Code Coverage
- Code Smells  
- Bugs & Vulnerabilities
- Security Hotspots
- Technical Debt

## 🔒 Security

- Non-root Docker user execution
- Ansible Vault for sensitive data
- GitHub Secrets for credentials
- SonarQube quality gates
- SSL/TLS ready configuration

## 🛠️ Troubleshooting

### Common Issues

1. **Docker Build Fails**
   ```bash
   # Check Docker daemon
   docker info
   
   # Clean build cache
   docker builder prune
   ```

2. **SonarQube Connection Issues**
   ```bash
   # Check SonarQube status
   curl http://localhost:9000/api/system/status
   
   # Verify credentials
   curl -u admin:admin http://localhost:9000/api/authentication/validate
   ```

3. **Ansible Playbook Fails**
   ```bash
   # Test connectivity
   ansible all -m ping -i inventory/hosts.yml
   
   # Run with verbose output
   ansible-playbook -i inventory/hosts.yml playbooks/sonarqube-setup.yml -vvv
   ```

4. **Concourse Pipeline Issues**
   ```bash
   # Check pipeline status
   fly -t your-target pipelines
   
   # View job logs
   fly -t your-target watch -j springboot-pipeline/test-and-build
   ```

## 📝 Development Guidelines

### Code Quality Standards
- Minimum 80% test coverage
- SonarQube quality gate must pass
- All tests must pass before merge
- Follow Spring Boot best practices

### Git Workflow
- Feature branches for new development
- Pull requests required for main branch
- Automated CI/CD on main branch
- Semantic versioning for releases

## 🤝 Contributing

1. Fork the repository
2. Create feature branch (`git checkout -b feature/amazing-feature`)
3. Commit changes (`git commit -m 'Add amazing feature'`)
4. Push to branch (`git push origin feature/amazing-feature`)
5. Open Pull Request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 📞 Support

For support and questions:
- Create an issue in the repository
- Contact the development team
- Check the troubleshooting section

---

**Built with ❤️ using Spring Boot, Docker, SonarQube, Ansible, and Concourse CI**