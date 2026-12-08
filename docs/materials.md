# DocuScanAI: materials reconciliation

## Provenance

INFO-5126 — Mobile Development Advanced, semester 6.

Reviewed source materials are kept in the project owner's `6th/Mob Dev/Materials` folder. Source document names are recorded here so their provenance remains clear without requiring public access to a private Drive folder.

- INFO-5126 ProjectF2025.docx

The School Projects spreadsheet provides project identity/context; checked-in source and manifests determine the current implementation and toolchain. Requirements describe intended behavior. They do not establish tested behavior.

## Requirement and source mapping

| Requirement or project component | Repository evidence | Verification status |
|---|---|---|
| AI/ML requirement | app/src/main/java/com/example/docuscanai/services/GeminiAIService.kt; CameraActivity.kt | Static source evidence; behavior not executed in this review. |
| MVVM, ViewBinding, and coroutines | app/build.gradle.kts; app/src/main/java/com/example/docuscanai/viewmodels/ | Static source evidence; behavior not executed in this review. |
| Local storage and document listing | app/src/main/java/com/example/docuscanai/data/; repository/ | Static source evidence; behavior not executed in this review. |

For split projects, `client:` and `server:` refer to the corresponding companion repositories listed in the root README.

## Reconciled differences and remaining work

- The requirement file identifies INFO-5126; the spreadsheet's INFO-5156 label should be reviewed.
- The fifth-semester mobile Materials folder contains a DocuScanAI structure document too. That misplaced copy is not the project source of truth.
- A dependency or directory match is static evidence, not a claim that every assignment requirement passes.

## Evidence quality and repository hygiene

Materials named Plan.txt, Project Logs.txt, or System Design.txt may be templates or incomplete notes. Do not present placeholder content, a proposed architecture, or reconstructed events as an actual delivery history. Record new validation results with their actual date, environment, command, and outcome.

This reconciliation summarizes course context rather than republishing complete assignment handouts. Keep provided tests, starter code, libraries, and their notices attributable to their original sources. Do not add a blanket license to material whose ownership has not been established.

Generated dependency/build/IDE files are excluded by the repository ignore rules. Intentional source assets, lockfiles, wrapper files, migrations, and test fixtures remain part of the source archive. Deployment artifacts already tracked outside generated build directories need an explicit packaging decision; their presence does not establish an active deployment.
