package com.qualys.nac.model.signature;

public enum SignatureType {

    none_none,
    ntp_none,
    dns_a,
    smtp_xmailer,
    smtp_hello220,
    http_post,
    http_server,
    ssh_client_proto_vers,
    ssh_server_proto_vers,
    upnp_useragent,
    upnp_serveragent;

}
