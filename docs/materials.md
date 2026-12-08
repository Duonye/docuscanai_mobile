# DocuScanAI: materials reconciliation

## Provenance

**Project class: Coursework.**

**Assignment type: Course-assigned individual final project.**

**Build ownership: Individually built.**

The owner confirmed that this was a final project assigned for the course, rather than a project developed progressively through the semester.

INFO-5126 — Mobile Development Advanced, semester 6.

Reviewed source materials are kept in the project owner's `6th/Mob Dev/DocuScanAI/Materials` folder. Source document names are recorded here so their provenance remains clear without requiring public access to a private Drive folder.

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

- The requirement file identifies INFO-5126; the reconciled spreadsheet uses this course code.
- The misplaced DocuScanAI structure document was recovered from semester 5 into this project's Materials folder; it is not WanderList's architecture.
- A dependency or directory match is static evidence, not a claim that every assignment requirement passes.

## Evidence quality and repository hygiene

The obsolete Plan.txt, Project Logs.txt, and System Design.txt placeholders are not maintained. Keep requirements, decisions, and dated verification evidence in the project's current documentation and review records. Do not present reconstructed events or proposed architecture as delivery history.

This reconciliation summarizes course context rather than republishing complete assignment handouts. Keep provided tests, starter code, libraries, and their notices attributable to their original sources. Do not add a blanket license to material whose ownership has not been established.

Generated dependency/build/IDE files are excluded by the repository ignore rules. Intentional source assets, lockfiles, wrapper files, migrations, and test fixtures remain part of the source archive. Deployment artifacts already tracked outside generated build directories need an explicit packaging decision; their presence does not establish an active deployment.
