
package org.example.demo.dto;

public class ToronyResponseDto {

    private final Integer id;
    private final Integer helyszinId;
    private final String helyszin;
    private final String megye;
    private final String regio;
    private final Integer darab;
    private final Integer teljesitmeny;
    private final Integer kezdev;

    public ToronyResponseDto(Integer id,
                             Integer helyszinId,
                             String helyszin,
                             String megye,
                             String regio,
                             Integer darab,
                             Integer teljesitmeny,
                             Integer kezdev) {

        this.id = id;
        this.helyszinId = helyszinId;
        this.helyszin = helyszin;
        this.megye = megye;
        this.regio = regio;
        this.darab = darab;
        this.teljesitmeny = teljesitmeny;
        this.kezdev = kezdev;
    }

    public Integer getId() {
        return id;
    }

    public Integer getHelyszinId() {
        return helyszinId;
    }

    public String getHelyszin() {
        return helyszin;
    }

    public String getMegye() {
        return megye;
    }

    public String getRegio() {
        return regio;
    }

    public Integer getDarab() {
        return darab;
    }

    public Integer getTeljesitmeny() {
        return teljesitmeny;
    }

    public Integer getKezdev() {
        return kezdev;
    }
}
