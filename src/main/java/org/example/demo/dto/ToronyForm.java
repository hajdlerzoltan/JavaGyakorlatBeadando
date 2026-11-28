
package org.example.demo.dto;

public class ToronyForm {

    private Integer helyszinId;
    private Integer darab;
    private Integer teljesitmeny;
    private Integer kezdev;

    public ToronyForm() {
    }

    public ToronyForm(Integer helyszinId,
                      Integer darab,
                      Integer teljesitmeny,
                      Integer kezdev) {

        this.helyszinId = helyszinId;
        this.darab = darab;
        this.teljesitmeny = teljesitmeny;
        this.kezdev = kezdev;
    }

    public Integer getHelyszinId() {
        return helyszinId;
    }

    public void setHelyszinId(Integer helyszinId) {
        this.helyszinId = helyszinId;
    }

    public Integer getDarab() {
        return darab;
    }

    public void setDarab(Integer darab) {
        this.darab = darab;
    }

    public Integer getTeljesitmeny() {
        return teljesitmeny;
    }

    public void setTeljesitmeny(Integer teljesitmeny) {
        this.teljesitmeny = teljesitmeny;
    }

    public Integer getKezdev() {
        return kezdev;
    }

    public void setKezdev(Integer kezdev) {
        this.kezdev = kezdev;
    }
}
