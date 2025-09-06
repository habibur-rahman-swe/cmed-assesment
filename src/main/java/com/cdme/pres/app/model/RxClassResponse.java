package com.cdme.pres.app.model;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RxClassResponse {
    private RxClassMinConceptList rxclassMinConceptList;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class RxClassMinConceptList {
        private List<RxClassMinConcept> rxclassMinConcept;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor	
    public static class RxClassMinConcept {
        private String classId;
        private String className;
        private String classType;
    }
}