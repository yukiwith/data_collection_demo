package org.example.data_collection_demo.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "dc_pdm_design", schema = "shucai")
public class PdmDesignEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String productCode;

    private String productName;

    private String productIndex;

    private String remark;

    private String editUnit;

    private String cmatNumber;

    private String cmatDown;

    private String cmatCode;

    private String cmatSupplyStatus;

    private String cmatUp;

    private String cmatTechStatus;

    private String cmatSpec;

    private String cmatCondition;

    private String cmat;

    private String cmatMarknumber;

    private String cmatQualityLevel;

    private String setmark;

    private String versionState;

    private String phaseNow;

    private String keyComponent;

    private String ctype;

    private String secret;

    private String matchUnit;

    private String designUnit;

    private String achiving;

    private String model;

    private String cindex;

    private String modelSpec;

    private String creator;

    private String modifier;

    private String version;

    private String revision;

    private String signHuiqian;

    private LocalDateTime createDate;

    private LocalDateTime modifyDate;

    private String bomType;

    @Column(name = "view")
    private String viewName;

    private String coverVersion;

    private String docType;

    private String profession;

    private String department;

    private String designCode;

    private String frame;

    private String modelIndex;

    private String standard;
}
