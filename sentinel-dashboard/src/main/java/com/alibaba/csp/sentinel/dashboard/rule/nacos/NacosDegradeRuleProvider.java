/*
 * Copyright 1999-2018 Alibaba Group Holding Ltd.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.alibaba.csp.sentinel.dashboard.rule.nacos;

import java.util.List;
import java.util.Properties;

import com.alibaba.csp.sentinel.dashboard.datasource.entity.rule.DegradeRuleEntity;
import com.alibaba.csp.sentinel.dashboard.rule.DynamicRuleProvider;
import com.alibaba.csp.sentinel.datasource.nacos.NacosDataSource;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.nacos.api.PropertyKeyConst;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Nacos degrade rule provider
 * 从Nacos读取降级规则
 *
 * @author Eric Zhao
 */
@Component("degradeRuleNacosProvider")
public class NacosDegradeRuleProvider implements DynamicRuleProvider<List<DegradeRuleEntity>> {

    @Value("${nacos.server-addr:localhost:8848}")
    private String serverAddr;

    @Value("${nacos.namespace:}")
    private String namespace;

    @Value("${nacos.group-id:SENTINEL_GROUP}")
    private String groupId;
    
    @Value("${nacos.username:nacos}")
    private String username;
    
    @Value("${nacos.password:nacos}")
    private String password;

    @Override
    public List<DegradeRuleEntity> getRules(String appName) throws Exception {
        if (StringUtil.isBlank(appName)) {
            return null;
        }
        
        Properties properties = new Properties();
        properties.setProperty(PropertyKeyConst.SERVER_ADDR, serverAddr);
        if (StringUtil.isNotBlank(namespace)) {
            properties.setProperty(PropertyKeyConst.NAMESPACE, namespace);
        }
        properties.setProperty(PropertyKeyConst.USERNAME, username);
        properties.setProperty(PropertyKeyConst.PASSWORD, password);
        
        NacosDataSource<List<DegradeRuleEntity>> dataSource = new NacosDataSource<>(
            properties,
            groupId,
            appName + "-degrade-rules",
            source -> JSON.parseArray(source, DegradeRuleEntity.class)
        );
        
        List<DegradeRuleEntity> rules = dataSource.loadConfig();
        dataSource.close();
        return rules;
    }
}
