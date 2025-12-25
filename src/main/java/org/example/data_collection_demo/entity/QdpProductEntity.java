package org.example.data_collection_demo.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "dc_qdp_product", schema = "shucai")
public class QdpProductEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String productCode;
    private String productName;
    private String productIndex;
    private String workState;
    private String testItem;
    private String testData;
    private String successMax;
    private String successMin;
    private String resultState;
    private String changeType;
    private String changeContent;
    private String excuteState;
    private String checkPerson;
    private String remark;

    private String materialNameDesign;
    private String materialModelDesign;
    private String materialNameActual;
    private String materialModelActual;

    private String replaceMaterialName;
    private String replaceReason;
    private String replacePaihao;
    private String approver;

    private String outsourcedUnit;
    private String qualityDocument;
    private String outsourcedProduct;
    private String outsourcedProductAmount;

    private String qualifiedState;
    private String qualityResult;
    private String produceDate;
    private String serviceLife;

    private String jsyq;
    private String plccDescribe;
    private String plccReason;
    private String plccCode;
    private String reasonType;
    private String sourceSystem;

    private String gjxnName;
    private String gjxnExpect;
    private String gjxnActual;

    private String hfLevel;
    private String hfAmount;
    private String excuteStandard;
    private String xCheckState;
    private String qxccHanddle;
    private String uncheckPart;
    private String pzsy;

    private String hfCode;
    private String hfType;

    private String sxjcbgCode;
    private String llValue;
    private String llActual;
    private String llCheckCode;

    private String bhState;
    private String gxCode;

    private String connectSite;
    private String connectStandard;
    private String connectNorm;
    private String connectMaterial;

    private String ljValue;
    private String ljActual;

    private String fsFs;
    private String fsDate;

    private String checkName;
    private String checkType;
    private String checkProject;
    private String checkMethod;
    private String checkRule;
    private String checkResult;
    private String checkConclusion;
    private String checkBaogao;

    private String sxjlPart;
    private String sxjlDate;
    private String sxjlName;
    private String sxjlCode;

    private String dywGxmc;
    private String dywSjyq;
    private String dywGyyq;
    private String dywCzyq;
    private String dywKnzl;
    private String dywPzyq;
    private String dywJcff;

    private String jxyZyfl;
    private String jxyContent;
    private String jxyReason;
    private String jxyLevel;
    private String jxyAffect;
    private String jxyCuoshi;
    private String jxyXinzeng;
    private String jxyXinzengReason;
    private String jxyState;

    private String gjtxDesign;
    private String gjtxProduct;
    private String gjtxProductRange;
    private String gjtxZbgl;
    private String gjtxMethod;
    private String gjtxKzcs;
    private String gjtxJyff;

    private String partCode;
    private String partName;
    private String function;
    private String partGzms;
    private String partFfcs;

    private String cppsContent;
    private String cppsDbsx;
    private String cppsProduct;
    private String cppsUnit;

    private String modelName;
    private String modelType;
    private String productState;

    private String problemFxjd;
    private String problemCsjd;
    private String problemName;
    private String problemUnit;
    private String problemContent;
    private String problemYyfx;
    private String problemJzcs;
    private String problemLscs;

    private String belongTo;
    private String problemGuiling;

    private LocalDateTime createData;
    private LocalDateTime modifyDate;
    private String expect;
    private LocalDateTime recordDate;

    private String qbdName;
    private String qbdMark;
}
