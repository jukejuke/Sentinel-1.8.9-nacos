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
import com.alibaba.csp.sentinel.dashboard.rule.DynamicRulePublisher;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.nacos.api.NacosFactory;
import com.alibaba.nacos.api.PropertyKeyConst;
import com.alibaba.nacos.api.config.ConfigService;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Nacos degrade rule publisher
 * 将降级规则发布到Nacos
 *
 * @author Eric Zhao
 */
@Component("degradeRuleNacosPublisher")
public class NacosDegradeRulePublisher implements DynamicRulePublisher<List<DegradeRuleEntity>> {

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
    public void publish(String app, List<DegradeRuleEntity> rules) throws Exception {
        if (StringUtil.isBlank(app)) {
            return;
        }
        
        Properties properties = new Properties();
        properties.setProperty(PropertyKeyConst.SERVER_ADDR, serverAddr);
        if (StringUtil.isNotBlank(namespace)) {
            properties.setProperty(PropertyKeyConst.NAMESPACE, namespace);
        }
        properties.setProperty(PropertyKeyConst.USERNAME, username);
        properties.setProperty(PropertyKeyConst.PASSWORD, password);
        
        ConfigService configService = NacosFactory.createConfigService(properties);
        String dataId = app + "-degrade-rules";
        String content = JSON.toJSONString(rules, true);
        configService.publishConfig(dataId, groupId, content);
    }
}
