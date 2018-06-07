package com.qualys.nac.model.management;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@JsonInclude(JsonInclude.Include.NON_NULL)
public class IPV4Network {
    @JsonProperty("INTRANET_SCANNER_DETAILS_ID")
    private String intranetScannerDetailsId;

    @JsonProperty("LAN_DHCP")
    private String lanDHCP;

    @JsonProperty("LAN_MASK")
    private String lanMask;

    @JsonProperty("LAN_GW")
    private String lanGw;

    @JsonProperty("LAN_DNS_P")
    private String lanDSNp;

    @JsonProperty("LAN_DNS_S")
    private String lanDNSs;

    @JsonProperty("LAN_WINS_P")
    private String lanWINSp;

    @JsonProperty("LAN_WINS_S")
    private String lanWINSs;

    @JsonProperty("DOMAIN_NAME")
    private String domainName;

    @JsonProperty("WAN_DHCP")
    private String wanDHCP;

    @JsonProperty("WAN_MASK")
    private String wanMask;

    @JsonProperty("WAN_GW")
    private String wanGW;

    @JsonProperty("WAN_DNS_P")
    private String wasDNSp;

    @JsonProperty("WAN_DNS_S")
    private String wanDNSs;

    @JsonProperty("PROXY_PORT")
    private String proxyPort;

    @JsonProperty("PROXY_USER")
    private String proxyUser;

    @JsonProperty("PROXY_IP_ADDRESS")
    private String proxyIPAddress;

    @JsonProperty("PROXY2_IP_ADDRESS")
    private String proxy2IPAddress;

    @JsonProperty("PROXY2_PORT")
    private String proxy2Port;

    @JsonProperty("PROXY2_USER")
    private String proxy2User;

    @JsonProperty("LAN_DUPLEX")
    private String lanDuplex;

    @JsonProperty("LAN_SPEED")
    private String lanSpeed;

    @JsonProperty("WAN_DUPLEX")
    private String wanDuplex;

    @JsonProperty("WAN_SPEED")
    private String wanSpeed;

    @JsonProperty("PROXY_EC2_PROTOCOL")
    private String proxyEC2Protocol;

    @JsonProperty("PROXY_EC2_HOSTNAME")
    private String proxyEC2Hostname;

    @JsonProperty("PROXY_EC2_IP_INT")
    private String proxyEC2IPInt;

    @JsonProperty("PROXY_EC2_PORT")
    private String proxyEVPort;

    @JsonProperty("PROXY_EC2_USERNAME")
    private String proxyEC2Username;

    @JsonProperty("PROXY_EC2_PASSWORD")
    private String proxyEC2Password;
}
