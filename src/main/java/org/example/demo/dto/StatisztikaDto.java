
package org.example.demo.dto;

public class StatisztikaDto {

    private final String label;
    private final Long value;

    public StatisztikaDto(String label, Long value) {
        this.label = label;
        this.value = value;
    }

    public String getLabel() {
        return label;
    }

    public Long getValue() {
        return value;
    }
}
