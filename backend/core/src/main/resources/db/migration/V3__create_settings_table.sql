CREATE TABLE IF NOT EXISTS syssettings (
  cdsyssettings INTEGER PRIMARY KEY,
  cdstoragecfg BIGINT NOT NULL,
  cdcachecfg BIGINT,
  CONSTRAINT validate_one_settings_line CHECK (cdsyssettings = 1),
  CONSTRAINT fk_syssettings_storagecfg FOREIGN KEY (cdstoragecfg) REFERENCES storagecfg(cdstoragecfg)
);

INSERT INTO storagecfg (idstoragecfg, connectiondata, fgstoragetype) VALUES ('DATABASE - BOOT CONFIGURATION', '{}', 1);

INSERT INTO syssettings (cdsyssettings, cdstoragecfg) VALUES (1, (SELECT cdstoragecfg FROM STORAGECFG WHERE idstoragecfg = 'DATABASE - BOOT CONFIGURATION'));