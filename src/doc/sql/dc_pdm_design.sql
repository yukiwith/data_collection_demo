CREATE TABLE "shucai"."dc_pdm_design"
(
    "id"                 int GENERATED ALWAYS AS IDENTITY,

    "product_code"       text COLLATE "pg_catalog"."default",
    "product_name"       text COLLATE "pg_catalog"."default",
    "product_index"      text COLLATE "pg_catalog"."default",
    "remark"             text COLLATE "pg_catalog"."default",

    "edit_unit"          text COLLATE "pg_catalog"."default",

    "cmat_number"        text COLLATE "pg_catalog"."default",
    "cmat_down"          text COLLATE "pg_catalog"."default",
    "cmat_code"          text COLLATE "pg_catalog"."default",
    "cmat_supply_status" text COLLATE "pg_catalog"."default",
    "cmat_up"            text COLLATE "pg_catalog"."default",
    "cmat_tech_status"   text COLLATE "pg_catalog"."default",
    "cmat_spec"          text COLLATE "pg_catalog"."default",
    "cmat_condition"     text COLLATE "pg_catalog"."default",
    "cmat"               text COLLATE "pg_catalog"."default",
    "cmat_marknumber"    text COLLATE "pg_catalog"."default",
    "cmat_quality_level" text COLLATE "pg_catalog"."default",

    "setmark"            text COLLATE "pg_catalog"."default",
    "version_state"      text COLLATE "pg_catalog"."default",
    "phase_now"          text COLLATE "pg_catalog"."default",

    "key_component"      text COLLATE "pg_catalog"."default",
    "ctype"              text COLLATE "pg_catalog"."default",
    "secret"             text COLLATE "pg_catalog"."default",

    "match_unit"         text COLLATE "pg_catalog"."default",
    "design_unit"        text COLLATE "pg_catalog"."default",

    "achiving"           text COLLATE "pg_catalog"."default",
    "model"              text COLLATE "pg_catalog"."default",
    "cindex"             text COLLATE "pg_catalog"."default",
    "model_spec"         text COLLATE "pg_catalog"."default",

    "creator"            text COLLATE "pg_catalog"."default",
    "modifier"           text COLLATE "pg_catalog"."default",
    "version"            text COLLATE "pg_catalog"."default",
    "revision"           text COLLATE "pg_catalog"."default",

    "sign_huiqian"       text COLLATE "pg_catalog"."default",

    "create_date"        timestamp(0),
    "modify_date"        timestamp(0),

    "bom_type"           text COLLATE "pg_catalog"."default",
    "view"               text COLLATE "pg_catalog"."default",
    "cover_version"      text COLLATE "pg_catalog"."default",
    "doc_type"           text COLLATE "pg_catalog"."default",

    "profession"         text COLLATE "pg_catalog"."default",
    "department"         text COLLATE "pg_catalog"."default",
    "design_code"        text COLLATE "pg_catalog"."default",
    "frame"              text COLLATE "pg_catalog"."default",
    "model_index"        text COLLATE "pg_catalog"."default",
    "standard"           text COLLATE "pg_catalog"."default",

    CONSTRAINT "dc_pdm_design_pkey" PRIMARY KEY ("id")
);
