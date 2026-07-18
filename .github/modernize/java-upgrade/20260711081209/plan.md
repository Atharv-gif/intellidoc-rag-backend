# Upgrade Plan: document-rag-backend (20260711081209)

- **Generated**: 2026-07-11 08:12:09
- **HEAD Branch**: N/A
- **HEAD Commit ID**: N/A

## Available Tools

**JDKs**
- JDK 17.0.15: C:\Program Files\Eclipse Adoptium\jdk-17.0.15.6-hotspot (current project JDK, used for baseline)
- JDK 25: **<TO_BE_INSTALLED>** (required for final target)

**Build Tools**
- Maven Wrapper: 3.9.16 (configured in .mvn/wrapper/maven-wrapper.properties)

## Guidelines

- Upgrade the Java target to the latest LTS version supported by the current Spring Boot build.
- Keep the change focused on Maven/compiler configuration and avoid unrelated refactors.
- Preserve existing application behavior and test coverage.

> Note: You can add any specific guidelines or constraints for the upgrade process here if needed, bullet points are preferred.

## Options

- Working branch: appmod/java-upgrade-20260711081209
- Run tests before and after the upgrade: true

## Upgrade Goals

- Java 25

## Technology Stack

| Technology/Dependency | Current | Min Compatible Version | Why Incompatible |
| ---------------------- | ------- | ---------------------- | ---------------- |
| Java                   | 17      | 25                     | User requested latest LTS |
| Spring Boot            | 4.1.0   | 4.1.0                  | Already on a modern line; Java target needs to be aligned |
| Maven Wrapper          | 3.9.16  | 3.9.16                 | Compatible with the target runtime |

## Derived Upgrades

- Java 25 target requires the build to compile with a Java 25-compatible compiler and Maven toolchain settings.
- The Maven compiler configuration should explicitly use the requested release level.

## Impact Analysis

### Dependency Changes

| File | Dependency | Current | Action | Target | Reason |
|------|-----------|---------|--------|--------|--------|
| pom.xml | java.version | 17 | upgrade | 25 | User requested latest LTS |

### Source Code Changes

| File | Location | Current | Required Change | Reason |
|------|----------|---------|----------------|--------|
| pom.xml | properties and compiler plugin | java.version=17 | Set Java target to 25 and configure compiler release | Ensure Maven compiles with the requested JDK |

### Configuration Changes

| File | Property/Setting | Current | Required Change | Reason |
|------|------------------|---------|----------------|--------|
| pom.xml | compiler configuration | default plugin behavior | Add explicit release setting derived from java.version | Make the build target deterministic |

### Risks & Warnings

- The environment currently exposes JDK 17 and JDK 24, but not JDK 25; the build must be verified with the installed target runtime after setup.
- The project is very small, so a focused compiler/build change is expected to be sufficient.

## Upgrade Steps

- Step 1: Setup Environment
  - **Rationale**: The target JDK must be available before verification can be performed.
  - **Changes to Make**: Install JDK 25 and confirm it is available to the build.
  - **Verification**: Use the installed JDK path with the Maven wrapper and confirm the toolchain is visible.

- Step 2: Setup Baseline
  - **Rationale**: Capture the current build state before changing the Java target.
  - **Changes to Make**: Run the existing Maven build with the current JDK 17 toolchain.
  - **Verification**: `./mvnw -q clean compile test-compile` and `./mvnw -q clean test`

- Step 3: Upgrade Java Target in Maven
  - **Rationale**: The Maven build still targets Java 17, so it must be updated to the requested LTS release.
  - **Changes to Make**: Update pom.xml to target Java 25 and configure the compiler plugin to use the matching release level.
  - **Verification**: `./mvnw -q clean compile test-compile` and `./mvnw -q clean test`

- Step 4: Final Validation
  - **Rationale**: Ensure the project still builds and tests successfully with the new target.
  - **Changes to Make**: Resolve any build or test issues caused by the new Java target.
  - **Verification**: `./mvnw -q clean test`
