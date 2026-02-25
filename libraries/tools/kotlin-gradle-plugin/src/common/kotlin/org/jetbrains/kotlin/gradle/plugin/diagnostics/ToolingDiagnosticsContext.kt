/*
 * Copyright 2010-2025 JetBrains s.r.o. and Kotlin Programming Language contributors.
 * Use of this source code is governed by the Apache 2.0 license that can be found in the license/LICENSE.txt file.
 */

package org.jetbrains.kotlin.gradle.plugin.diagnostics

import org.gradle.api.Project
import java.io.Serializable

internal data class ToolingDiagnosticsContext(
    val projectPath: String,
    val projectName: String,
    val renderingOptions: ToolingDiagnosticRenderingOptions,
) : Serializable {
    companion object {
        fun create(
            projectPath: String,
            projectName: String,
            renderingOptions: ToolingDiagnosticRenderingOptions,
        ): ToolingDiagnosticsContext {
            return ToolingDiagnosticsContext(projectPath, projectName, renderingOptions)
        }

        fun fromProject(project: Project): ToolingDiagnosticsContext {
            return create(
                projectPath = project.path,
                projectName = project.name,
                renderingOptions = ToolingDiagnosticRenderingOptions.forProject(project),
            )
        }
    }
}

internal val Project.toolingDiagnosticsContext: ToolingDiagnosticsContext
    get() = ToolingDiagnosticsContext.fromProject(this)
