/*
 * Copyright 2026 Yggdracity projects
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.yggdracity.architecture;

import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

import static com.tngtech.archunit.library.dependencies.SlicesRuleDefinition.slices;

/**
 * アーキテクチャ上のパッケージ間に循環依存がないことを検証するテストを定義します。
 */
@AnalyzeClasses(packages = "org.yggdracity")
public class ArchitectureTest {

    /**
     * {@code org.yggdracity} 配下のパッケージ間に循環依存がないことを検証するルールです。
     */
    @ArchTest
    static final ArchRule check =
        slices()
            .matching("org.yggdracity.(*)..")
            .should()
            .beFreeOfCycles();
}
