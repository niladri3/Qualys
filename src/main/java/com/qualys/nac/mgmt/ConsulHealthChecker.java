/*package com.qualys.nac.mgmt;

import com.ecwid.consul.v1.ConsulClient;
import com.ecwid.consul.v1.QueryParams;
import com.ecwid.consul.v1.Response;
import com.ecwid.consul.v1.agent.model.Self;

import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;*/

//public class ConsulHealthChecker extends AbstractHealthChecker {

   // private AtomicInteger consul_successCounter = new AtomicInteger(0);
    //private AtomicInteger consul_failedCounter = new AtomicInteger(0);

    //private ConsulClient consulClient;
    //private String applicationName;

    //public ConsulHealthChecker(ConsulClient consulClient, String applicationName) {
      //  this.consulClient = consulClient;
       // this.applicationName = applicationName;
    //}

   /* public boolean doHealthCheck(Map<String, Object> healthMap) {
        try {
            Response e = consulClient.getAgentSelf();
            Self.Config config = ((Self)e.getValue()).getConfig();
            Self.DebugConfig debugConfig = ((Self) e.getValue()).getDebugConfig();
            Response services = consulClient.getCatalogServices(QueryParams.DEFAULT);

            healthMap.put(STATUS, HealthStatus.UP);
            healthMap.put(UP_COUNT, consul_successCounter.incrementAndGet());
            healthMap.put(DOWN_COUNT, consul_failedCounter.get());

            if(services.getValue() != null) {
                Object object = ((Map)services.getValue()).get(applicationName);
                healthMap.put(applicationName, object);
            }
            healthMap.put("nodeName", config.getNodeName());
            healthMap.put("datacenter", config.getDatacenter());
            healthMap.put("bindAddress", debugConfig.getBindAddress());
            healthMap.put("clientAddress", debugConfig.getClientAddresses());
        } catch (Exception e) {
            healthMap.put(STATUS, HealthStatus.DOWN);
            healthMap.put(UP_COUNT, consul_successCounter.get());
            healthMap.put(DOWN_COUNT, consul_failedCounter.incrementAndGet());
            return false;
        }
        return true;
    }
}*/
