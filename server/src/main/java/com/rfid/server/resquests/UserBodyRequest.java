package com.rfid.server.resquests;

public class UserBodyRequest {

    private String name;
    private String cpf;
    private String tagUid;
    private int tikets;

    public String getCpf() {
        return cpf;
    }

    public String getName() {
        return name;
    }

    public int getTikets() {
        return tikets;
    }

    public String getTagUid() {
        return tagUid;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setTagUid(String tagUid) {
        this.tagUid = tagUid;
    }

    public void setTikets(int tikets) {
        this.tikets = tikets;
    }
}
