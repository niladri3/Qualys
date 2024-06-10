package com.qualys.nac.model.signature;

public enum SignaturePath {

    none_none,
    ntp_none,
    dns_a,
    smtp_xmailer,
    smtp_hello220,
    http_post,
    http_server,
    ssh_client_proto_vers,
    ssh_server_proto_vers,
    upnp_user_agent,
    upnp_server,
    upnp_response,
    upnp_discovery,
    upnp_discoveryResponse,
    sip_register_user_agent,
    sip_server,
    dhcp_vendor_class_identifier,
    dhcp_dhcp_option55,
    dhcp_dhcp_request_options,
    smtp_welcome220,
    telnet_banner_data,
    telnet_sel_data,
    http_user_agent,
    cdp_softwareVersion,
    lldp_sysDescription,
    snmp_sysDescription,
    mdns_service_txt,
    wsd_wsd_response,
    wsd_wsd_hello,
    wsd_wsd_probe_match

}
