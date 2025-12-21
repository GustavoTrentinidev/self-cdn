CREATE TABLE IF NOT EXISTS storagecfg (
  cdstoragecfg BIGSERIAL PRIMARY KEY,
  idstoragecfg TEXT NOT NULL,
  connectiondata JSON NOT NULL,
  fgstoragetype INT NOT NULL,
  dtcreated TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  dtupdated TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS imgstoragecfg (
  cdimgstoragecfg BIGSERIAL PRIMARY KEY,
  storagetype INT NOT NULL,
  cdstoragecfg BIGINT NOT NULL,
  FOREIGN KEY (cdstoragecfg) REFERENCES storagecfg(cdstoragecfg)
);

CREATE TABLE IF NOT EXISTS images (
    cdimage BIGSERIAL PRIMARY KEY,
    oid TEXT NOT NULL,
    file BYTEA,
    extension TEXT NOT NULL,
    cdimgstoragecfg BIGINT NOT NULL,
    FOREIGN KEY (cdimgstoragecfg) REFERENCES imgstoragecfg(cdimgstoragecfg),
    dtcreated TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    dtupdated TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_images_oid ON images(oid);