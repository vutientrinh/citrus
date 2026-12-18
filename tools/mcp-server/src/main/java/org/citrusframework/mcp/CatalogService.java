/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.citrusframework.mcp;

import java.util.Map;

import jakarta.enterprise.context.ApplicationScoped;
import org.citrusframework.catalog.CitrusCatalog;
import org.citrusframework.catalog.ComponentDefinition;

/**
 * CDI wrapper around {@link CitrusCatalog} for use in the Quarkus MCP server.
 */
@ApplicationScoped
public class CatalogService {

    private final CitrusCatalog catalog = new CitrusCatalog();

    public void loadCatalog(String version) {
        catalog.loadCatalog(version);
    }

    public Map<String, ComponentDefinition> getTestActions() {
        return catalog.getTestActions();
    }

    public Map<String, ComponentDefinition> getTestContainers() {
        return catalog.getTestContainers();
    }

    public Map<String, ComponentDefinition> getEndpoints() {
        return catalog.getEndpoints();
    }

    public Map<String, ComponentDefinition> getFunctions() {
        return catalog.getFunctions();
    }

    public Map<String, ComponentDefinition> getValidationMatcher() {
        return catalog.getValidationMatcher();
    }

    public String getSchema(String name) {
        return catalog.getSchema(name);
    }

    public String getVersion() {
        return catalog.getVersion();
    }

    public String resolveName(String name, String group) {
        return catalog.resolveName(name, group);
    }
}
