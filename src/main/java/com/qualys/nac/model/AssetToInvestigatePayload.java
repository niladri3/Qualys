package com.qualys.nac.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.discovery.AssetAttribute;
import com.qualys.nac.model.discovery.Device;
import com.qualys.nac.model.discovery.NetworkInterface;
import com.qualys.nac.model.discovery.OperatingSystem;
import com.qualys.nac.model.osdevicev2.OSDeviceDetails;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;
import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AssetToInvestigatePayload {

    private String customerUuid;
    private String assetUuid;
    private String ipAddress;
    private String macAddress;
    private String hostname;
    private Boolean isBulky;
    private Boolean isManaged;
    private String podInfo;
    private Map<String, NetworkInterface> networkInterfaces;
    private Source source;
    private Set<String> appProtocols;
    private Map<Predictor, Set<String>> predictor;
    private OperatingSystem operatingSystem;
    private Device device;

    private Map<String, AssetAttribute> sslSignatures;
    private Map<String, AssetAttribute> ipTcpUdpSynAckSignatures;
    private Map<String, AssetAttribute> ipTcpUdpSignatures;

    private Map<String, OSDeviceDetails> mappedHttpUserAgents;
    private Map<String, OSDeviceDetails> unmappedHttpUserAgents;
    private Map<String, OSDeviceDetails> httpUserAgentsVerdict;

    private Map<String, OSDeviceDetails> mappedHttpServerAgents;
    private Map<String, OSDeviceDetails> unmappedHttpServerAgents;
    private Map<String, OSDeviceDetails> httpServerAgentsVerdict;

    private Map<String, OSDeviceDetails> mappedUpnpUserAgents;
    private Map<String, OSDeviceDetails> unmappedUpnpUserAgents;
    private Map<String, OSDeviceDetails> upnpUserAgentsVerdict;

    private Map<String, OSDeviceDetails> mappedUpnpServerAgents;
    private Map<String, OSDeviceDetails> unmappedUpnpServerAgents;
    private Map<String, OSDeviceDetails> upnpServerAgentsVerdict;

    private Map<String, OSDeviceDetails> mappedDhcpReqOptSeq;
    private Map<String, OSDeviceDetails> unmappedDhcpReqOptSeq;
    private Map<String, OSDeviceDetails> dhcpReqOptSeqVerdict;

    private Map<String, OSDeviceDetails> mappedDhcpReqOpt55Params;
    private Map<String, OSDeviceDetails> unmappedDhcpReqOpt55Params;
    private Map<String, OSDeviceDetails> dhcpReqOpt55ParamsVerdict;

    private Map<String, OSDeviceDetails> mappedVendorClassDHCPReq;
    private Map<String, OSDeviceDetails> unmappedVendorClassDHCPReq;
    private Map<String, OSDeviceDetails> vendorClassDHCPReqVerdict;

    private Map<String, OSDeviceDetails> unmappedDhcpReqOpt124Params;
    private Map<String, OSDeviceDetails> mappedDhcpReqOpt124Params;
    private Map<String, OSDeviceDetails> dhcpReqOpt124ParamsVerdict;

    private Map<String, OSDeviceDetails> unmappedDhcpReqOpt125Params;
    private Map<String, OSDeviceDetails> mappedDhcpReqOpt125Params;
    private Map<String, OSDeviceDetails> dhcpReqOpt125ParamsVerdict;

    private Map<String, OSDeviceDetails> unmappedServerSSH;
    private Map<String, OSDeviceDetails> mappedServerSSH;
    private Map<String, OSDeviceDetails> serverSSHVerdict;

    private Map<String, OSDeviceDetails> unmappedClientSSH;
    private Map<String, OSDeviceDetails> mappedClientSSH;
    private Map<String, OSDeviceDetails> clientSSHVerdict;

    private Map<String, OSDeviceDetails> unmappedSipUserAgents;
    private Map<String, OSDeviceDetails> mappedSipUserAgents;
    private Map<String, OSDeviceDetails> sipUserAgentsVerdict;

    private Map<String, OSDeviceDetails> unmappedSipServerAgents;
    private Map<String, OSDeviceDetails> mappedSipServerAgents;
    private Map<String, OSDeviceDetails> sipServerAgentsVerdict;

    private Map<String, OSDeviceDetails> unmappedSmtpXmailer;
    private Map<String, OSDeviceDetails> mappedSmtpXmailer;
    private Map<String, OSDeviceDetails> smtpXmailerVerdict;

    private Map<String, OSDeviceDetails> unmappedSmtpWelcome220;
    private Map<String, OSDeviceDetails> mappedSmtpWelcome220;
    private Map<String, OSDeviceDetails> smtpWelcome220Verdict;

    private Map<String,OSDeviceDetails> mappedMDNS;
    private Map<String,OSDeviceDetails> unmappedMDNS;
    private Map<String, OSDeviceDetails> mdnsVerdict;

    private Map<String, OSDeviceDetails> protocolOSDevice;

    private Map<String, OSDeviceDetails> mappedWSDResponse;
    private Map<String, OSDeviceDetails> unmappedWSDResponse;

    private Map<String, OSDeviceDetails> mappedWSDProbeMatch;
    private Map<String, OSDeviceDetails> unmappedWSDProbeMatch;

    private Map<String, OSDeviceDetails> mappedWSDHello;
    private Map<String, OSDeviceDetails> unmappedWSDHello;

    private Map<String, OSDeviceDetails> mappedUpnpResponse;
    private Map<String, OSDeviceDetails> unmappedUpnpResponse;

    private Map<String,OSDeviceDetails> mappedUpnpDiscovery;
    private Map<String,OSDeviceDetails> unmappedUpnpDiscovery;

    private Map<String,OSDeviceDetails> mappedUpnpDiscoveryResponse;
    private Map<String,OSDeviceDetails> unmappedUpnpDiscoveryResponse;
}
